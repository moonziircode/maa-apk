package com.google.android.material.d;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import androidx.core.g.v;
import com.google.android.material.a;
import com.google.android.material.q.d;
import com.google.android.material.q.e;
import com.google.android.material.q.g;
import com.google.android.material.q.j;
import com.google.android.material.q.k;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f8427a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final double f8428b = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f8429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f8430d;
    private final g e;
    private final g f;
    private final int g;
    private final int h;
    private int i;
    private Drawable j;
    private Drawable k;
    private ColorStateList l;
    private ColorStateList m;
    private k n;
    private ColorStateList o;
    private Drawable p;
    private LayerDrawable q;
    private g r;
    private g s;
    private boolean t;
    private boolean u;

    boolean a() {
        return this.t;
    }

    void a(boolean z) {
        this.t = z;
    }

    void a(ColorStateList colorStateList) {
        if (this.o == colorStateList) {
            return;
        }
        this.o = colorStateList;
        n();
    }

    int b() {
        ColorStateList colorStateList = this.o;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    ColorStateList c() {
        return this.o;
    }

    void a(int i) {
        if (i == this.i) {
            return;
        }
        this.i = i;
        n();
    }

    int d() {
        return this.i;
    }

    g e() {
        return this.e;
    }

    void b(ColorStateList colorStateList) {
        this.e.g(colorStateList);
    }

    ColorStateList f() {
        return this.e.N();
    }

    void c(ColorStateList colorStateList) {
        g gVar = this.f;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        gVar.g(colorStateList);
    }

    ColorStateList g() {
        return this.f.N();
    }

    void a(int i, int i2, int i3, int i4) {
        this.f8430d.set(i, i2, i3, i4);
        o();
    }

    Rect h() {
        return this.f8430d;
    }

    void i() {
        Drawable drawable = this.j;
        Drawable drawableC = this.f8429c.isClickable() ? C() : this.f;
        this.j = drawableC;
        if (drawable != drawableC) {
            b(drawableC);
        }
    }

    void a(float f) {
        a(this.n.a(f));
        this.j.invalidateSelf();
        if (A() || z()) {
            o();
        }
        if (A()) {
            m();
        }
    }

    float j() {
        return this.e.aa();
    }

    void b(float f) {
        this.e.p(f);
        g gVar = this.f;
        if (gVar != null) {
            gVar.p(f);
        }
        g gVar2 = this.s;
        if (gVar2 != null) {
            gVar2.p(f);
        }
    }

    float k() {
        return this.e.R();
    }

    void l() {
        this.e.r(this.f8429c.getCardElevation());
    }

    void m() {
        if (!a()) {
            this.f8429c.setBackgroundInternal(c(this.e));
        }
        this.f8429c.setForeground(c(this.j));
    }

    void n() {
        this.f.a(this.i, this.o);
    }

    void o() {
        int iB = (int) ((z() || A() ? B() : 0.0f) - y());
        this.f8429c.b(this.f8430d.left + iB, this.f8430d.top + iB, this.f8430d.right + iB, this.f8430d.bottom + iB);
    }

    void b(boolean z) {
        this.u = z;
    }

    boolean p() {
        return this.u;
    }

    void d(ColorStateList colorStateList) {
        this.l = colorStateList;
        F();
    }

    void e(ColorStateList colorStateList) {
        this.m = colorStateList;
        Drawable drawable = this.k;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.a(drawable, colorStateList);
        }
    }

    ColorStateList q() {
        return this.m;
    }

    ColorStateList r() {
        return this.l;
    }

    Drawable s() {
        return this.k;
    }

    void a(Drawable drawable) {
        this.k = drawable;
        if (drawable != null) {
            Drawable drawableG = androidx.core.graphics.drawable.a.g(drawable.mutate());
            this.k = drawableG;
            androidx.core.graphics.drawable.a.a(drawableG, this.m);
        }
        if (this.q != null) {
            this.q.setDrawableByLayerId(a.f.t, G());
        }
    }

    void a(int i, int i2) {
        int i3;
        int i4;
        if (this.q != null) {
            int i5 = this.g;
            int i6 = this.h;
            int iCeil = (i - i5) - i6;
            int iCeil2 = (i2 - i5) - i6;
            if ((Build.VERSION.SDK_INT < 21) || this.f8429c.getUseCompatPadding()) {
                iCeil2 -= (int) Math.ceil(v() * 2.0f);
                iCeil -= (int) Math.ceil(w() * 2.0f);
            }
            int i7 = iCeil2;
            int i8 = this.g;
            if (v.g(this.f8429c) == 1) {
                i4 = iCeil;
                i3 = i8;
            } else {
                i3 = iCeil;
                i4 = i8;
            }
            this.q.setLayerInset(2, i3, this.g, i4, i7);
        }
    }

    void t() {
        Drawable drawable = this.p;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i = bounds.bottom;
            this.p.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            this.p.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    void a(k kVar) {
        this.n = kVar;
        this.e.setShapeAppearanceModel(kVar);
        this.e.g(!r0.ae());
        g gVar = this.f;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        g gVar2 = this.s;
        if (gVar2 != null) {
            gVar2.setShapeAppearanceModel(kVar);
        }
        g gVar3 = this.r;
        if (gVar3 != null) {
            gVar3.setShapeAppearanceModel(kVar);
        }
    }

    k u() {
        return this.n;
    }

    private void b(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23 && (this.f8429c.getForeground() instanceof InsetDrawable)) {
            ((InsetDrawable) this.f8429c.getForeground()).setDrawable(drawable);
        } else {
            this.f8429c.setForeground(c(drawable));
        }
    }

    private Drawable c(Drawable drawable) {
        int iCeil;
        int i;
        if ((Build.VERSION.SDK_INT < 21) || this.f8429c.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil(v());
            iCeil = (int) Math.ceil(w());
            i = iCeil2;
        } else {
            iCeil = 0;
            i = 0;
        }
        return new InsetDrawable(drawable, iCeil, i, iCeil, i) { // from class: com.google.android.material.d.b.1
            @Override // android.graphics.drawable.Drawable
            public int getMinimumHeight() {
                return -1;
            }

            @Override // android.graphics.drawable.Drawable
            public int getMinimumWidth() {
                return -1;
            }

            @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
            public boolean getPadding(Rect rect) {
                return false;
            }
        };
    }

    private float v() {
        return (this.f8429c.getMaxCardElevation() * 1.5f) + (A() ? B() : 0.0f);
    }

    private float w() {
        return this.f8429c.getMaxCardElevation() + (A() ? B() : 0.0f);
    }

    private boolean x() {
        return Build.VERSION.SDK_INT >= 21 && this.e.ae();
    }

    private float y() {
        if (!this.f8429c.getPreventCornerOverlap()) {
            return 0.0f;
        }
        if (Build.VERSION.SDK_INT < 21 || this.f8429c.getUseCompatPadding()) {
            return (float) ((1.0d - f8428b) * ((double) this.f8429c.getCardViewRadius()));
        }
        return 0.0f;
    }

    private boolean z() {
        return this.f8429c.getPreventCornerOverlap() && !x();
    }

    private boolean A() {
        return this.f8429c.getPreventCornerOverlap() && x() && this.f8429c.getUseCompatPadding();
    }

    private float B() {
        return Math.max(Math.max(a(this.n.b(), this.e.aa()), a(this.n.c(), this.e.ab())), Math.max(a(this.n.d(), this.e.ad()), a(this.n.e(), this.e.ac())));
    }

    private float a(d dVar, float f) {
        if (dVar instanceof j) {
            return (float) ((1.0d - f8428b) * ((double) f));
        }
        if (dVar instanceof e) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    private Drawable C() {
        if (this.p == null) {
            this.p = D();
        }
        if (this.q == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.p, this.f, G()});
            this.q = layerDrawable;
            layerDrawable.setId(2, a.f.t);
        }
        return this.q;
    }

    private Drawable D() {
        if (com.google.android.material.o.b.f8670a) {
            this.s = H();
            return new RippleDrawable(this.l, null, this.s);
        }
        return E();
    }

    private Drawable E() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        g gVarH = H();
        this.r = gVarH;
        gVarH.g(this.l);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, this.r);
        return stateListDrawable;
    }

    private void F() {
        Drawable drawable;
        if (com.google.android.material.o.b.f8670a && (drawable = this.p) != null) {
            ((RippleDrawable) drawable).setColor(this.l);
            return;
        }
        g gVar = this.r;
        if (gVar != null) {
            gVar.g(this.l);
        }
    }

    private Drawable G() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable drawable = this.k;
        if (drawable != null) {
            stateListDrawable.addState(f8427a, drawable);
        }
        return stateListDrawable;
    }

    private g H() {
        return new g(this.n);
    }
}
