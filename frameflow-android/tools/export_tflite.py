"""usage: export_tflite.py PROJECT_DIR OUT_DIR [SIZE=512]. Writes fp16 TFLite models."""
import sys, json, numpy as np, tensorflow as tf
P, OUT, S = sys.argv[1], sys.argv[2], int(sys.argv[3]) if len(sys.argv) > 3 else 512
D = P + '/models/flow_fp16/'
W = [np.fromfile(D + m['file'], '<f2').reshape(m['dims']).astype(np.float32)
     for m in json.load(open(D + 'manifest.json', encoding='utf-8-sig'))]
assert len(W) == 118
act = lambda x: tf.nn.leaky_relu(x, 0.2)

def conv(x, i, s=1):
    x = tf.pad(x, [[0, 0], [1, 1], [1, 1], [0, 0]])
    return tf.nn.bias_add(tf.nn.conv2d(x, W[i].transpose(2, 3, 1, 0), s, 'VALID'), W[i + 1])

def deconv(x, i, shuffle=False):
    k, b = W[i].transpose(2, 3, 1, 0), W[i + 1]
    if shuffle:  # reorder PyTorch CRD channels to TF DCR, so depth_to_space matches PixelShuffle(2)
        p = [c * 4 + j for j in range(4) for c in range(13)]
        k, b = k[:, :, p, :], b[p]
    _, h, w, _ = x.shape
    y = tf.nn.conv2d_transpose(x, k, [1, 2 * h, 2 * w, len(b)], 2, 'SAME')
    y = tf.nn.bias_add(y, b)
    return tf.nn.depth_to_space(y, 2) if shuffle else y

def encode(x):
    for i in (0, 2, 4):
        x = act(conv(x, i, 2 if i == 0 else 1))
    return deconv(x, 6)

def block(base):
    def f(x):
        x = act(conv(act(conv(x, base, 2)), base + 2, 2))
        for i in range(8):
            x = act(conv(x, base + 4 + 2 * i) + x)
        return deconv(x, base + 20, True)
    return f

for name, fn, c, k in [('encode', encode, 3, 1)] + [(f'block{n}', block(b), 28 if n else 15, 16 >> n)
                    for n, b in enumerate((8, 30, 52, 74, 96))]:
    cf = tf.function(fn, input_signature=[tf.TensorSpec([1, S // k, S // k, c], tf.float32)]).get_concrete_function()
    cv = tf.lite.TFLiteConverter.from_concrete_functions([cf])
    cv.optimizations = [tf.lite.Optimize.DEFAULT]
    cv.target_spec.supported_types = [tf.float16]
    open(f'{OUT}/{name}.tflite', 'wb').write(cv.convert())
