package io.supercharge.shimmerlayout;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.supercharge.shimmerlayout.a;

/* JADX INFO: loaded from: classes2.dex */
public class ShimmerLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f17306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f17307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ValueAnimator f17308d;
    private Bitmap e;
    private Bitmap f;
    private Canvas g;
    private boolean h;
    private boolean i;
    private boolean j;
    private int k;
    private int l;
    private int m;
    private float n;
    private float o;
    private ViewTreeObserver.OnPreDrawListener p;

    public ShimmerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setWillNotDraw(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a.b.f17314a, 0, 0);
        try {
            this.m = typedArrayObtainStyledAttributes.getInteger(a.b.f17315b, 20);
            this.k = typedArrayObtainStyledAttributes.getInteger(a.b.f17316c, 1500);
            this.l = typedArrayObtainStyledAttributes.getColor(a.b.e, a(a.C0266a.f17313a));
            this.j = typedArrayObtainStyledAttributes.getBoolean(a.b.f17317d, false);
            this.n = typedArrayObtainStyledAttributes.getFloat(a.b.g, 0.5f);
            this.o = typedArrayObtainStyledAttributes.getFloat(a.b.f, 0.1f);
            this.h = typedArrayObtainStyledAttributes.getBoolean(a.b.h, false);
            typedArrayObtainStyledAttributes.recycle();
            setMaskWidth(this.n);
            setGradientCenterColorWidth(this.o);
            setShimmerAngle(this.m);
            if (this.j && getVisibility() == 0) {
                a();
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        d();
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (!this.i || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            a(canvas);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            if (this.j) {
                a();
                return;
            }
            return;
        }
        b();
    }

    public void a() {
        if (this.i) {
            return;
        }
        if (getWidth() == 0) {
            this.p = new ViewTreeObserver.OnPreDrawListener() { // from class: io.supercharge.shimmerlayout.ShimmerLayout.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    ShimmerLayout.this.getViewTreeObserver().removeOnPreDrawListener(this);
                    ShimmerLayout.this.a();
                    return true;
                }
            };
            getViewTreeObserver().addOnPreDrawListener(this.p);
        } else {
            getShimmerAnimation().start();
            this.i = true;
        }
    }

    public void b() {
        if (this.p != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.p);
        }
        d();
    }

    public void setShimmerColor(int i) {
        this.l = i;
        c();
    }

    public void setShimmerAnimationDuration(int i) {
        this.k = i;
        c();
    }

    public void setAnimationReversed(boolean z) {
        this.h = z;
        c();
    }

    public void setShimmerAngle(int i) {
        if (i < -45 || 45 < i) {
            throw new IllegalArgumentException(String.format("shimmerAngle value must be between %d and %d", (byte) -45, (byte) 45));
        }
        this.m = i;
        c();
    }

    public void setMaskWidth(float f) {
        if (f <= 0.0f || 1.0f < f) {
            throw new IllegalArgumentException(String.format("maskWidth value must be higher than %d and less or equal to %d", (byte) 0, (byte) 1));
        }
        this.n = f;
        c();
    }

    public void setGradientCenterColorWidth(float f) {
        if (f <= 0.0f || 1.0f <= f) {
            throw new IllegalArgumentException(String.format("gradientCenterColorWidth value must be higher than %d and less than %d", (byte) 0, (byte) 1));
        }
        this.o = f;
        c();
    }

    private void c() {
        if (this.i) {
            d();
            a();
        }
    }

    private void a(Canvas canvas) {
        super.dispatchDraw(canvas);
        Bitmap maskBitmap = getMaskBitmap();
        this.e = maskBitmap;
        if (maskBitmap == null) {
            return;
        }
        if (this.g == null) {
            this.g = new Canvas(this.e);
        }
        this.g.drawColor(0, PorterDuff.Mode.CLEAR);
        this.g.save();
        this.g.translate(-this.f17305a, 0.0f);
        super.dispatchDraw(this.g);
        this.g.restore();
        b(canvas);
        this.e = null;
    }

    private void b(Canvas canvas) {
        f();
        canvas.save();
        canvas.translate(this.f17305a, 0.0f);
        canvas.drawRect(this.f17306b.left, 0.0f, this.f17306b.width(), this.f17306b.height(), this.f17307c);
        canvas.restore();
    }

    private void d() {
        ValueAnimator valueAnimator = this.f17308d;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f17308d.removeAllUpdateListeners();
        }
        this.f17308d = null;
        this.f17307c = null;
        this.i = false;
        e();
    }

    private void e() {
        this.g = null;
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            bitmap.recycle();
            this.f = null;
        }
    }

    private Bitmap getMaskBitmap() {
        if (this.f == null) {
            this.f = a(this.f17306b.width(), getHeight());
        }
        return this.f;
    }

    private void f() {
        if (this.f17307c != null) {
            return;
        }
        int iB = b(this.l);
        float width = (getWidth() / 2) * this.n;
        float height = this.m >= 0 ? getHeight() : 0.0f;
        float fCos = ((float) Math.cos(Math.toRadians(this.m))) * width;
        float fSin = height + (((float) Math.sin(Math.toRadians(this.m))) * width);
        int i = this.l;
        ComposeShader composeShader = new ComposeShader(new LinearGradient(0.0f, height, fCos, fSin, new int[]{iB, i, i, iB}, getGradientColorDistribution(), Shader.TileMode.CLAMP), new BitmapShader(this.e, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP), PorterDuff.Mode.DST_IN);
        Paint paint = new Paint();
        this.f17307c = paint;
        paint.setAntiAlias(true);
        this.f17307c.setDither(true);
        this.f17307c.setFilterBitmap(true);
        this.f17307c.setShader(composeShader);
    }

    private Animator getShimmerAnimation() {
        ValueAnimator valueAnimator = this.f17308d;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        if (this.f17306b == null) {
            this.f17306b = g();
        }
        int width = getWidth();
        final int i = getWidth() > this.f17306b.width() ? -width : -this.f17306b.width();
        final int iWidth = this.f17306b.width();
        int i2 = width - i;
        ValueAnimator valueAnimatorOfInt = this.h ? ValueAnimator.ofInt(i2, 0) : ValueAnimator.ofInt(0, i2);
        this.f17308d = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(this.k);
        this.f17308d.setRepeatCount(-1);
        this.f17308d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: io.supercharge.shimmerlayout.ShimmerLayout.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ShimmerLayout.this.f17305a = i + ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                if (ShimmerLayout.this.f17305a + iWidth >= 0) {
                    ShimmerLayout.this.invalidate();
                }
            }
        });
        return this.f17308d;
    }

    private Bitmap a(int i, int i2) {
        try {
            return Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
        } catch (OutOfMemoryError unused) {
            System.gc();
            return null;
        }
    }

    private int a(int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return getContext().getColor(i);
        }
        return getResources().getColor(i);
    }

    private int b(int i) {
        return Color.argb(0, Color.red(i), Color.green(i), Color.blue(i));
    }

    private Rect g() {
        return new Rect(0, 0, h(), getHeight());
    }

    private int h() {
        return (int) ((((double) ((getWidth() / 2) * this.n)) / Math.cos(Math.toRadians(Math.abs(this.m)))) + (((double) getHeight()) * Math.tan(Math.toRadians(Math.abs(this.m)))));
    }

    private float[] getGradientColorDistribution() {
        float[] fArr = {0.0f, 0.5f - (f / 2.0f), (f / 2.0f) + 0.5f, 1.0f};
        float f = this.o;
        return fArr;
    }
}
