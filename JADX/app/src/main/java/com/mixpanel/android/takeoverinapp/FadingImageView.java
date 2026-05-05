package com.mixpanel.android.takeoverinapp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class FadingImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Matrix f11061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f11062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Shader f11063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f11064d;
    private Shader e;
    private int f;
    private int g;
    private boolean h;

    public FadingImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.h) {
            this.f = getHeight();
            this.g = getWidth();
            this.f11061a.setScale(1.0f, View.MeasureSpec.getSize(i2));
            this.f11063c.setLocalMatrix(this.f11061a);
            this.e.setLocalMatrix(this.f11061a);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.h) {
            Rect clipBounds = canvas.getClipBounds();
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, clipBounds.width(), clipBounds.height(), null, 31);
            super.draw(canvas);
            canvas.drawRect(0.0f, 0.0f, this.g, this.f, this.f11062b);
            canvas.restoreToCount(iSaveLayer);
            return;
        }
        super.draw(canvas);
    }

    private void a() {
        this.f11061a = new Matrix();
        this.f11062b = new Paint();
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{-16777216, -16777216, -452984832, 0}, new float[]{0.0f, 0.2f, 0.4f, 1.0f}, Shader.TileMode.CLAMP);
        this.f11063c = linearGradient;
        this.f11062b.setShader(linearGradient);
        this.f11062b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f11064d = new Paint();
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{0, 0, -16777216, -16777216}, new float[]{0.0f, 0.85f, 0.98f, 1.0f}, Shader.TileMode.CLAMP);
        this.e = linearGradient2;
        this.f11064d.setShader(linearGradient2);
        this.f11062b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }
}
