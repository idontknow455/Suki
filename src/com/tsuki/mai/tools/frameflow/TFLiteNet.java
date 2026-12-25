package com.tsuki.mai.tools.frameflow;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.*;
import java.nio.*;
import java.nio.channels.FileChannel;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.gpu.GpuDelegate;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/** Loads assets/frameflow/*.tflite; GPU, then NNAPI, then CPU (XNNPACK). */
public final class TFLiteNet implements Engine.Net {
  private final Interpreter[] nets = new Interpreter[6];
  private final ByteBuffer[] in = new ByteBuffer[6], out = new ByteBuffer[6];
  public String delegate = "";

  public TFLiteNet(AssetManager assets) throws IOException {
    for (int i = 0; i < 6; i++) {
      MappedByteBuffer model;
      try (AssetFileDescriptor f = assets.openFd("frameflow/" + (i == 0 ? "encode" : "block" + (i - 1)) + ".tflite");
          FileInputStream s = new FileInputStream(f.getFileDescriptor())) {
        model = s.getChannel().map(FileChannel.MapMode.READ_ONLY, f.getStartOffset(), f.getDeclaredLength());
      }
      for (int d = 0; nets[i] == null; d++) {
        try {
          Interpreter.Options o = new Interpreter.Options();
          if (d == 0) o.addDelegate(new GpuDelegate());
          else if (d == 1) o.addDelegate(new NnApiDelegate());
          else o.setUseXNNPACK(true).setNumThreads(4);
          nets[i] = new Interpreter(model, o);
          delegate = d == 0 ? "GPU" : d == 1 ? "NNAPI" : "CPU";
          Log.i("FrameFlow", "model " + i + " on " + delegate);
        } catch (Throwable e) {
          if (d >= 2) throw new IOException(e);
        }
      }
      in[i] = ByteBuffer.allocateDirect(nets[i].getInputTensor(0).numBytes()).order(ByteOrder.nativeOrder());
      out[i] = ByteBuffer.allocateDirect(nets[i].getOutputTensor(0).numBytes()).order(ByteOrder.nativeOrder());
    }
  }

  @Override public void run(int model, float[] x, float[] y) {
    int i = model + 1;
    in[i].rewind(); out[i].rewind();
    in[i].asFloatBuffer().put(x);
    nets[i].run(in[i], out[i]);
    out[i].rewind();
    out[i].asFloatBuffer().get(y);
  }
}
