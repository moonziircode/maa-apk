package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.core.g.v;
import com.google.android.material.a;
import com.google.android.material.internal.l;
import com.google.android.material.n.c;
import com.google.android.material.o.b;
import com.google.android.material.q.g;
import com.google.android.material.q.k;
import com.google.android.material.q.n;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f8405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MaterialButton f8406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f8407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8408d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private PorterDuff.Mode j;
    private ColorStateList k;
    private ColorStateList l;
    private ColorStateList m;
    private Drawable n;
    private boolean o = false;
    private boolean p = false;
    private boolean q = false;
    private boolean r;
    private LayerDrawable s;

    static {
        f8405a = Build.VERSION.SDK_INT >= 21;
    }

    a(MaterialButton materialButton, k kVar) {
        this.f8406b = materialButton;
        this.f8407c = kVar;
    }

    void a(TypedArray typedArray) {
        this.f8408d = typedArray.getDimensionPixelOffset(a.l.co, 0);
        this.e = typedArray.getDimensionPixelOffset(a.l.cp, 0);
        this.f = typedArray.getDimensionPixelOffset(a.l.cq, 0);
        this.g = typedArray.getDimensionPixelOffset(a.l.cr, 0);
        if (typedArray.hasValue(a.l.cv)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(a.l.cv, -1);
            this.h = dimensionPixelSize;
            a(this.f8407c.a(dimensionPixelSize));
            this.q = true;
        }
        this.i = typedArray.getDimensionPixelSize(a.l.cF, 0);
        this.j = l.a(typedArray.getInt(a.l.cu, -1), PorterDuff.Mode.SRC_IN);
        this.k = c.a(this.f8406b.getContext(), typedArray, a.l.ct);
        this.l = c.a(this.f8406b.getContext(), typedArray, a.l.cE);
        this.m = c.a(this.f8406b.getContext(), typedArray, a.l.cD);
        this.r = typedArray.getBoolean(a.l.cs, false);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(a.l.cw, 0);
        int i = v.i(this.f8406b);
        int paddingTop = this.f8406b.getPaddingTop();
        int iJ = v.j(this.f8406b);
        int paddingBottom = this.f8406b.getPaddingBottom();
        if (typedArray.hasValue(a.l.cn)) {
            a();
        } else {
            this.f8406b.setInternalBackground(m());
            g gVarI = i();
            if (gVarI != null) {
                gVarI.r(dimensionPixelSize2);
            }
        }
        v.a(this.f8406b, i + this.f8408d, paddingTop + this.f, iJ + this.e, paddingBottom + this.g);
    }

    void a() {
        this.p = true;
        this.f8406b.setSupportBackgroundTintList(this.k);
        this.f8406b.setSupportBackgroundTintMode(this.j);
    }

    boolean b() {
        return this.p;
    }

    private InsetDrawable a(Drawable drawable) {
        return new InsetDrawable(drawable, this.f8408d, this.f, this.e, this.g);
    }

    void a(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            if (i() != null) {
                androidx.core.graphics.drawable.a.a(i(), this.k);
            }
        }
    }

    ColorStateList c() {
        return this.k;
    }

    void a(PorterDuff.Mode mode) {
        if (this.j != mode) {
            this.j = mode;
            if (i() == null || this.j == null) {
                return;
            }
            androidx.core.graphics.drawable.a.a(i(), this.j);
        }
    }

    PorterDuff.Mode d() {
        return this.j;
    }

    void a(boolean z) {
        this.o = z;
        n();
    }

    private Drawable m() {
        g gVar = new g(this.f8407c);
        gVar.a(this.f8406b.getContext());
        androidx.core.graphics.drawable.a.a(gVar, this.k);
        PorterDuff.Mode mode = this.j;
        if (mode != null) {
            androidx.core.graphics.drawable.a.a(gVar, mode);
        }
        gVar.a(this.i, this.l);
        g gVar2 = new g(this.f8407c);
        gVar2.setTint(0);
        gVar2.a(this.i, this.o ? com.google.android.material.g.a.a(this.f8406b, a.b.o) : 0);
        if (f8405a) {
            g gVar3 = new g(this.f8407c);
            this.n = gVar3;
            androidx.core.graphics.drawable.a.a(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(b.b(this.m), a(new LayerDrawable(new Drawable[]{gVar2, gVar})), this.n);
            this.s = rippleDrawable;
            return rippleDrawable;
        }
        com.google.android.material.o.a aVar = new com.google.android.material.o.a(this.f8407c);
        this.n = aVar;
        androidx.core.graphics.drawable.a.a(aVar, b.b(this.m));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.n});
        this.s = layerDrawable;
        return a(layerDrawable);
    }

    void a(int i, int i2) {
        Drawable drawable = this.n;
        if (drawable != null) {
            drawable.setBounds(this.f8408d, this.f, i2 - this.e, i - this.g);
        }
    }

    void a(int i) {
        if (i() != null) {
            i().setTint(i);
        }
    }

    void b(ColorStateList colorStateList) {
        if (this.m != colorStateList) {
            this.m = colorStateList;
            boolean z = f8405a;
            if (z && (this.f8406b.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f8406b.getBackground()).setColor(b.b(colorStateList));
            } else {
                if (z || !(this.f8406b.getBackground() instanceof com.google.android.material.o.a)) {
                    return;
                }
                ((com.google.android.material.o.a) this.f8406b.getBackground()).setTintList(b.b(colorStateList));
            }
        }
    }

    ColorStateList e() {
        return this.m;
    }

    void c(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            n();
        }
    }

    ColorStateList f() {
        return this.l;
    }

    void b(int i) {
        if (this.i != i) {
            this.i = i;
            n();
        }
    }

    int g() {
        return this.i;
    }

    private void n() {
        g gVarI = i();
        g gVarO = o();
        if (gVarI != null) {
            gVarI.a(this.i, this.l);
            if (gVarO != null) {
                gVarO.a(this.i, this.o ? com.google.android.material.g.a.a(this.f8406b, a.b.o) : 0);
            }
        }
    }

    void c(int i) {
        if (this.q && this.h == i) {
            return;
        }
        this.h = i;
        this.q = true;
        a(this.f8407c.a(i));
    }

    int h() {
        return this.h;
    }

    private g c(boolean z) {
        LayerDrawable layerDrawable = this.s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        if (f8405a) {
            return (g) ((LayerDrawable) ((InsetDrawable) this.s.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
        }
        return (g) this.s.getDrawable(!z ? 1 : 0);
    }

    g i() {
        return c(false);
    }

    void b(boolean z) {
        this.r = z;
    }

    boolean j() {
        return this.r;
    }

    private g o() {
        return c(true);
    }

    private void b(k kVar) {
        if (i() != null) {
            i().setShapeAppearanceModel(kVar);
        }
        if (o() != null) {
            o().setShapeAppearanceModel(kVar);
        }
        if (k() != null) {
            k().setShapeAppearanceModel(kVar);
        }
    }

    public n k() {
        LayerDrawable layerDrawable = this.s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        if (this.s.getNumberOfLayers() > 2) {
            return (n) this.s.getDrawable(2);
        }
        return (n) this.s.getDrawable(1);
    }

    void a(k kVar) {
        this.f8407c = kVar;
        b(kVar);
    }

    k l() {
        return this.f8407c;
    }
}
