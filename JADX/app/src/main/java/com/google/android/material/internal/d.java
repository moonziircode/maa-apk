package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.google.android.material.a;
import com.karumi.dexter.R;

/* JADX INFO: loaded from: classes.dex */
public class d extends LinearLayoutCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f8608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f8609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f8610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f8611d;
    private final Rect e;
    private int f;

    public d(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public d(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8611d = new Rect();
        this.e = new Rect();
        this.f = R.styleable.AppCompatTheme_windowFixedHeightMinor;
        this.f8608a = true;
        this.f8609b = false;
        TypedArray typedArrayA = k.a(context, attributeSet, a.l.bV, i, 0, new int[0]);
        this.f = typedArrayA.getInt(a.l.bX, this.f);
        Drawable drawable = typedArrayA.getDrawable(a.l.bW);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f8608a = typedArrayA.getBoolean(a.l.bY, true);
        typedArrayA.recycle();
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f;
    }

    @Override // android.view.View
    public void setForegroundGravity(int i) {
        if (this.f != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & R.styleable.AppCompatTheme_tooltipForegroundColor) == 0) {
                i |= 48;
            }
            this.f = i;
            if (i == 119 && this.f8610c != null) {
                this.f8610c.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f8610c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f8610c;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f8610c;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f8610c.setState(getDrawableState());
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f8610c;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f8610c);
            }
            this.f8610c = drawable;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f8610c;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f8609b = z | this.f8609b;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f8609b = true;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f8610c;
        if (drawable != null) {
            if (this.f8609b) {
                this.f8609b = false;
                Rect rect = this.f8611d;
                Rect rect2 = this.e;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f8608a) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.f8610c;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }
}
