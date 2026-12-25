"""usage: verify_parity.py PROJECT_DIR MODEL_DIR (models exported at SIZE=256). RIFE 4.26 wiring."""
import sys, numpy as np, torch, tensorflow as tf
sys.path.insert(0, sys.argv[1] + '/reference')
from model import IFNet
net = IFNet(sys.argv[1] + '/models/flow_fp16').eval()

def lite(name, x):
    it = tf.lite.Interpreter(f'{sys.argv[2]}/{name}.tflite'); it.allocate_tensors()
    it.set_tensor(it.get_input_details()[0]['index'], x.permute(0, 2, 3, 1).numpy()); it.invoke()
    return torch.from_numpy(it.get_tensor(it.get_output_details()[0]['index'])).permute(0, 3, 1, 2)

R=lambda x,s: torch.nn.functional.interpolate(x,scale_factor=s,mode='bilinear',align_corners=False)
def run(a,b,enc,blk):
    fa,fb=enc(a),enc(b); t=torch.full_like(a[:,:1],.5); fl=m=ft=None
    for i,s in enumerate((16,8,4,2,1)):
        if i==0: x=torch.cat((a,b,fa,fb,t),1)
        else: x=torch.cat((net.warp(a,fl[:,:2]),net.warp(b,fl[:,2:]),net.warp(fa,fl[:,:2]),net.warp(fb,fl[:,2:]),t,m,ft),1)
        x=R(x,1/s)
        if i: x=torch.cat((x,R(fl,1/s)/s),1)
        o=R(blk(i,x),s); d=o[:,:4]*s; fl=d if i==0 else fl+d; m,ft=o[:,4:5],o[:,5:]
    m=torch.sigmoid(m)
    return (net.warp(a,fl[:,:2])*m+net.warp(b,fl[:,2:])*(1-m)).clamp(0,1)
with torch.no_grad():
    ok=True
    for s in range(5):
        g=torch.Generator().manual_seed(s); a,b=torch.rand(2,1,3,256,256,generator=g).unbind(0)
        d=(run(a,b,net.encode,lambda i,x:net.blocks[i](x))-run(a,b,lambda x:lite('encode',x),lambda i,x:lite(f'block{i}',x))).abs()
        print(s,d.max().item(),d.mean().item()); ok&=bool(d.max()<=.01 and d.mean()<=.002)
    print('PARITY','PASS' if ok else 'FAIL'); sys.exit(not ok)
