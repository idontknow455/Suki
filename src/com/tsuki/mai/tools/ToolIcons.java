package com.tsuki.mai.tools;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class ToolIcons {
    public static final int ICON_GENERIC = 3;
    public static final int ICON_FRAMEFLOW = 1;
    public static final int ICON_NEWTON = 2;

    private ToolIcons() {
    }

    public static View tile(Context context, int i, int i2) {
        int iM74dp = m74dp(context, i2);
        IconView iconView = new IconView(context, i);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-14999511);
        gradientDrawable.setCornerRadius(m74dp(context, 10.0f));
        gradientDrawable.setStroke(Math.max(1, m74dp(context, 1.0f)), -13880512);
        iconView.setBackground(gradientDrawable);
        iconView.setLayoutParams(new LinearLayout.LayoutParams(iM74dp, iM74dp));
        return iconView;
    }

    /* JADX INFO: renamed from: dp */
    public static int m74dp(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    private static final class IconView extends View {
        private final int kind;

        /* JADX INFO: renamed from: p */
        private final Paint f125p;

        IconView(Context context, int i) {
            super(context);
            this.f125p = new Paint(1);
            this.kind = i;
            this.f125p.setStyle(Paint.Style.STROKE);
            this.f125p.setStrokeCap(Paint.Cap.ROUND);
            this.f125p.setStrokeJoin(Paint.Join.ROUND);
            this.f125p.setColor(-4602140);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float width = getWidth();
            float height = getHeight();
            float fMin = Math.min(width, height);
            float f = width / 2.0f;
            float f2 = height / 2.0f;
            this.f125p.setStrokeWidth(Math.max(1.5f, 0.065f * fMin));
            if (this.kind != 1) {
                int i = this.kind;
                Paint paint = this.f125p;
                if (i == 2) {
                    float f3 = f2 - (0.22f * fMin);
                    paint.setAlpha(255);
                    canvas.drawCircle(f, f3, 0.045f * fMin, this.f125p);
                    float f4 = f + (0.16f * fMin);
                    float f5 = f3 + (0.26f * fMin);
                    canvas.drawLine(f, f3, f4, f5, this.f125p);
                    this.f125p.setStyle(Paint.Style.FILL);
                    canvas.drawCircle(f4, f5, fMin * 0.09f, this.f125p);
                    this.f125p.setStyle(Paint.Style.STROKE);
                    float f6 = fMin * 0.28f;
                    RectF rectF = new RectF(f - f6, f3 - f6, f + f6, f3 + f6);
                    this.f125p.setAlpha(110);
                    canvas.drawArc(rectF, 20.0f, 110.0f, false, this.f125p);
                    return;
                }
                paint.setAlpha(220);
                float f7 = fMin * 0.22f;
                canvas.drawCircle(f, f2, f7, this.f125p);
                canvas.drawLine(f - f7, f2, f + f7, f2, this.f125p);
                return;
            }
            float f8 = 0.11f * fMin;
            float f9 = (0.34f * fMin) / 2.0f;
            float f10 = f - f9;
            float f11 = (0.42f * fMin) / 2.0f;
            float f12 = f2 - f11;
            float f13 = f9 + f;
            float f14 = f11 + f2;
            RectF rectF2 = new RectF(f10 - f8, f12 - f8, f13 - f8, f14 - f8);
            RectF rectF3 = new RectF(f10 + f8, f12 + f8, f13 + f8, f14 + f8);
            this.f125p.setAlpha(120);
            float f15 = 0.07f * fMin;
            canvas.drawRoundRect(rectF2, f15, f15, this.f125p);
            this.f125p.setAlpha(255);
            canvas.drawRoundRect(rectF3, f15, f15, this.f125p);
            float f16 = (0.14f * fMin) + f;
            canvas.drawLine(f - (0.02f * fMin), f2, f16, f2, this.f125p);
            Path path = new Path();
            float f17 = f + (fMin * 0.09f);
            float f18 = fMin * 0.05f;
            path.moveTo(f17, f2 - f18);
            path.lineTo(f16, f2);
            path.lineTo(f17, f2 + f18);
            canvas.drawPath(path, this.f125p);
        }
    }
}
