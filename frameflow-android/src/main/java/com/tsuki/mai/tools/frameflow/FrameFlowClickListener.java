package com.tsuki.mai.tools.frameflow;

import android.app.Activity;
import android.content.Intent;
import android.view.View;

/** Opens FrameFlow from the existing Suki Plugins panel. */
public final class FrameFlowClickListener implements View.OnClickListener {
  private final Activity activity;

  public FrameFlowClickListener(Activity activity) {
    this.activity = activity;
  }

  @Override public void onClick(View view) {
    activity.startActivity(new Intent(activity, FrameFlowActivity.class));
  }
}
