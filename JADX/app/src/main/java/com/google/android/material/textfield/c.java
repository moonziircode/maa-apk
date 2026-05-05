package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import com.google.android.material.q.k;

/* JADX INFO: loaded from: classes.dex */
class c extends com.google.android.material.q.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f8850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f8851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8852c;

    c() {
        this(null);
    }

    c(k kVar) {
        super(kVar == null ? new k() : kVar);
        this.f8850a = new Paint(1);
        c();
        this.f8851b = new RectF();
    }

    private void c() {
        this.f8850a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f8850a.setColor(-1);
        this.f8850a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    boolean a() {
        return !this.f8851b.isEmpty();
    }

    void a(float f, float f2, float f3, float f4) {
        if (f == this.f8851b.left && f2 == this.f8851b.top && f3 == this.f8851b.right && f4 == this.f8851b.bottom) {
            return;
        }
        this.f8851b.set(f, f2, f3, f4);
        invalidateSelf();
    }

    void a(RectF rectF) {
        a(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    void b() {
        a(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // com.google.android.material.q.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        a(canvas);
        super.draw(canvas);
        canvas.drawRect(this.f8851b, this.f8850a);
        c(canvas);
    }

    private void a(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (a(callback)) {
            View view = (View) callback;
            if (view.getLayerType() != 2) {
                view.setLayerType(2, null);
                return;
            }
            return;
        }
        b(canvas);
    }

    private void b(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f8852c = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        } else {
            this.f8852c = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
        }
    }

    private void c(Canvas canvas) {
        if (a(getCallback())) {
            return;
        }
        canvas.restoreToCount(this.f8852c);
    }

    private boolean a(Drawable.Callback callback) {
        return callback instanceof View;
    }
}
