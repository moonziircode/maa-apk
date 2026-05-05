package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.a;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {
    private static final int[] e = {R.attr.colorBackground};
    private static final e f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f1691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f1692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Rect f1693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Rect f1694d;
    private boolean g;
    private boolean h;
    private final d i;

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f = new b();
        } else if (Build.VERSION.SDK_INT >= 17) {
            f = new a();
        } else {
            f = new c();
        }
        f.a();
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.C0033a.f1680a);
    }

    public CardView(Context context, AttributeSet attributeSet, int i) {
        int color;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i);
        Rect rect = new Rect();
        this.f1693c = rect;
        this.f1694d = new Rect();
        d dVar = new d() { // from class: androidx.cardview.widget.CardView.1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Drawable f1696b;

            @Override // androidx.cardview.widget.d
            public void a(Drawable drawable) {
                this.f1696b = drawable;
                CardView.this.setBackgroundDrawable(drawable);
            }

            @Override // androidx.cardview.widget.d
            public boolean a() {
                return CardView.this.getUseCompatPadding();
            }

            @Override // androidx.cardview.widget.d
            public boolean b() {
                return CardView.this.getPreventCornerOverlap();
            }

            @Override // androidx.cardview.widget.d
            public void a(int i2, int i3, int i4, int i5) {
                CardView.this.f1694d.set(i2, i3, i4, i5);
                CardView cardView = CardView.this;
                CardView.super.setPadding(i2 + cardView.f1693c.left, i3 + CardView.this.f1693c.top, i4 + CardView.this.f1693c.right, i5 + CardView.this.f1693c.bottom);
            }

            @Override // androidx.cardview.widget.d
            public void a(int i2, int i3) {
                if (i2 > CardView.this.f1691a) {
                    CardView.super.setMinimumWidth(i2);
                }
                if (i3 > CardView.this.f1692b) {
                    CardView.super.setMinimumHeight(i3);
                }
            }

            @Override // androidx.cardview.widget.d
            public Drawable c() {
                return this.f1696b;
            }

            @Override // androidx.cardview.widget.d
            public View d() {
                return CardView.this;
            }
        };
        this.i = dVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.e.f1687a, i, a.d.f1686a);
        if (typedArrayObtainStyledAttributes.hasValue(a.e.f1690d)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(a.e.f1690d);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(e);
            int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(a.b.f1682b);
            } else {
                color = getResources().getColor(a.b.f1681a);
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(a.e.e, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(a.e.f, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(a.e.g, 0.0f);
        this.g = typedArrayObtainStyledAttributes.getBoolean(a.e.i, false);
        this.h = typedArrayObtainStyledAttributes.getBoolean(a.e.h, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.j, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.l, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.n, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.m, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.k, dimensionPixelSize);
        float f2 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f1691a = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.f1688b, 0);
        this.f1692b = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.f1689c, 0);
        typedArrayObtainStyledAttributes.recycle();
        f.a(dVar, context, colorStateList, dimension, dimension2, f2);
    }

    public boolean getUseCompatPadding() {
        return this.g;
    }

    public void setUseCompatPadding(boolean z) {
        if (this.g != z) {
            this.g = z;
            f.g(this.i);
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        this.f1693c.set(i, i2, i3, i4);
        f.f(this.i);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!(f instanceof b)) {
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.b(this.i)), View.MeasureSpec.getSize(i)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.c(this.i)), View.MeasureSpec.getSize(i2)), mode2);
            }
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.f1691a = i;
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.f1692b = i;
        super.setMinimumHeight(i);
    }

    public void setCardBackgroundColor(int i) {
        f.a(this.i, ColorStateList.valueOf(i));
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f.a(this.i, colorStateList);
    }

    public ColorStateList getCardBackgroundColor() {
        return f.i(this.i);
    }

    public int getContentPaddingLeft() {
        return this.f1693c.left;
    }

    public int getContentPaddingRight() {
        return this.f1693c.right;
    }

    public int getContentPaddingTop() {
        return this.f1693c.top;
    }

    public int getContentPaddingBottom() {
        return this.f1693c.bottom;
    }

    public void setRadius(float f2) {
        f.a(this.i, f2);
    }

    public float getRadius() {
        return f.d(this.i);
    }

    public void setCardElevation(float f2) {
        f.c(this.i, f2);
    }

    public float getCardElevation() {
        return f.e(this.i);
    }

    public void setMaxCardElevation(float f2) {
        f.b(this.i, f2);
    }

    public float getMaxCardElevation() {
        return f.a(this.i);
    }

    public boolean getPreventCornerOverlap() {
        return this.h;
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.h) {
            this.h = z;
            f.h(this.i);
        }
    }
}
