package com.google.android.material.floatingactionbutton;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.google.android.material.q.k;
import com.google.android.material.q.l;

/* JADX INFO: loaded from: classes.dex */
class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f8555a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f8557c;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private k o;
    private ColorStateList p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f8556b = new l();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Path f8558d = new Path();
    private final Rect e = new Rect();
    private final RectF f = new RectF();
    private final RectF g = new RectF();
    private final C0184a h = new C0184a();
    private boolean n = true;

    a(k kVar) {
        this.o = kVar;
        Paint paint = new Paint(1);
        this.f8557c = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    public void a(float f) {
        if (this.f8555a != f) {
            this.f8555a = f;
            this.f8557c.setStrokeWidth(f * 1.3333f);
            this.n = true;
            invalidateSelf();
        }
    }

    void a(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.m = colorStateList.getColorForState(getState(), this.m);
        }
        this.p = colorStateList;
        this.n = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8557c.setColorFilter(colorFilter);
        invalidateSelf();
    }

    void a(int i, int i2, int i3, int i4) {
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.l = i4;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.n) {
            this.f8557c.setShader(b());
            this.n = false;
        }
        float strokeWidth = this.f8557c.getStrokeWidth() / 2.0f;
        copyBounds(this.e);
        this.f.set(this.e);
        float fMin = Math.min(this.o.f().a(a()), this.f.width() / 2.0f);
        if (this.o.a(a())) {
            this.f.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f, fMin, fMin, this.f8557c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.o.a(a())) {
            outline.setRoundRect(getBounds(), this.o.f().a(a()));
            return;
        }
        copyBounds(this.e);
        this.f.set(this.e);
        this.f8556b.a(this.o, 1.0f, this.f, this.f8558d);
        if (this.f8558d.isConvex()) {
            outline.setConvexPath(this.f8558d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.o.a(a())) {
            return true;
        }
        int iRound = Math.round(this.f8555a);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    protected RectF a() {
        this.g.set(getBounds());
        return this.g;
    }

    public void a(k kVar) {
        this.o = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f8557c.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f8555a > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.m)) != this.m) {
            this.n = true;
            this.m = colorForState;
        }
        if (this.n) {
            invalidateSelf();
        }
        return this.n;
    }

    private Shader b() {
        copyBounds(this.e);
        float fHeight = this.f8555a / r0.height();
        return new LinearGradient(0.0f, r0.top, 0.0f, r0.bottom, new int[]{androidx.core.graphics.a.a(this.i, this.m), androidx.core.graphics.a.a(this.j, this.m), androidx.core.graphics.a.a(androidx.core.graphics.a.b(this.j, 0), this.m), androidx.core.graphics.a.a(androidx.core.graphics.a.b(this.l, 0), this.m), androidx.core.graphics.a.a(this.l, this.m), androidx.core.graphics.a.a(this.k, this.m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.h;
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.a$a, reason: collision with other inner class name */
    private class C0184a extends Drawable.ConstantState {
        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        private C0184a() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return a.this;
        }
    }
}
