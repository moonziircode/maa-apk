package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.g.v;
import com.google.android.material.a;
import com.google.android.material.a.h;
import com.google.android.material.q.k;
import com.google.android.material.q.n;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final TimeInterpolator f8560a = com.google.android.material.a.a.f8238c;
    static final int[] m = {R.attr.state_pressed, R.attr.state_enabled};
    static final int[] n = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    static final int[] o = {R.attr.state_focused, R.attr.state_enabled};
    static final int[] p = {R.attr.state_hovered, R.attr.state_enabled};
    static final int[] q = {R.attr.state_enabled};
    static final int[] r = new int[0];
    private float A;
    private int C;
    private ArrayList<Animator.AnimatorListener> E;
    private ArrayList<Animator.AnimatorListener> F;
    private ArrayList<d> G;
    private ViewTreeObserver.OnPreDrawListener L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    k f8561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    com.google.android.material.q.g f8562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Drawable f8563d;
    com.google.android.material.floatingactionbutton.a e;
    Drawable f;
    boolean g;
    float i;
    float j;
    float k;
    int l;
    final FloatingActionButton s;
    final com.google.android.material.p.b t;
    private final com.google.android.material.internal.g u;
    private h v;
    private h w;
    private Animator x;
    private h y;
    private h z;
    boolean h = true;
    private float B = 1.0f;
    private int D = 0;
    private final Rect H = new Rect();
    private final RectF I = new RectF();
    private final RectF J = new RectF();
    private final Matrix K = new Matrix();

    interface d {
        void a();

        void b();
    }

    interface e {
        void a();

        void b();
    }

    void n() {
    }

    boolean p() {
        return true;
    }

    boolean s() {
        return true;
    }

    b(FloatingActionButton floatingActionButton, com.google.android.material.p.b bVar) {
        this.s = floatingActionButton;
        this.t = bVar;
        com.google.android.material.internal.g gVar = new com.google.android.material.internal.g();
        this.u = gVar;
        gVar.a(m, a((g) new c()));
        gVar.a(n, a((g) new C0185b()));
        gVar.a(o, a((g) new C0185b()));
        gVar.a(p, a((g) new C0185b()));
        gVar.a(q, a((g) new f()));
        gVar.a(r, a((g) new a()));
        this.A = floatingActionButton.getRotation();
    }

    void a(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        com.google.android.material.q.g gVarU = u();
        this.f8562c = gVarU;
        gVarU.setTintList(colorStateList);
        if (mode != null) {
            this.f8562c.setTintMode(mode);
        }
        this.f8562c.F(-12303292);
        this.f8562c.a(this.s.getContext());
        com.google.android.material.o.a aVar = new com.google.android.material.o.a(this.f8562c.M());
        aVar.setTintList(com.google.android.material.o.b.b(colorStateList2));
        this.f8563d = aVar;
        this.f = new LayerDrawable(new Drawable[]{(Drawable) androidx.core.f.f.a(this.f8562c), aVar});
    }

    void a(ColorStateList colorStateList) {
        com.google.android.material.q.g gVar = this.f8562c;
        if (gVar != null) {
            gVar.setTintList(colorStateList);
        }
        com.google.android.material.floatingactionbutton.a aVar = this.e;
        if (aVar != null) {
            aVar.a(colorStateList);
        }
    }

    void a(PorterDuff.Mode mode) {
        com.google.android.material.q.g gVar = this.f8562c;
        if (gVar != null) {
            gVar.setTintMode(mode);
        }
    }

    void a(int i) {
        this.l = i;
    }

    void b(ColorStateList colorStateList) {
        Drawable drawable = this.f8563d;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.a(drawable, com.google.android.material.o.b.b(colorStateList));
        }
    }

    final void a(float f2) {
        if (this.i != f2) {
            this.i = f2;
            a(f2, this.j, this.k);
        }
    }

    float a() {
        return this.i;
    }

    float b() {
        return this.j;
    }

    float c() {
        return this.k;
    }

    final void b(float f2) {
        if (this.j != f2) {
            this.j = f2;
            a(this.i, f2, this.k);
        }
    }

    final void c(float f2) {
        if (this.k != f2) {
            this.k = f2;
            a(this.i, this.j, f2);
        }
    }

    final void b(int i) {
        if (this.C != i) {
            this.C = i;
            d();
        }
    }

    final void d() {
        d(this.B);
    }

    final void d(float f2) {
        this.B = f2;
        Matrix matrix = this.K;
        a(f2, matrix);
        this.s.setImageMatrix(matrix);
    }

    private void a(float f2, Matrix matrix) {
        matrix.reset();
        if (this.s.getDrawable() == null || this.C == 0) {
            return;
        }
        RectF rectF = this.I;
        RectF rectF2 = this.J;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        int i = this.C;
        rectF2.set(0.0f, 0.0f, i, i);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i2 = this.C;
        matrix.postScale(f2, f2, i2 / 2.0f, i2 / 2.0f);
    }

    final void a(k kVar) {
        this.f8561b = kVar;
        com.google.android.material.q.g gVar = this.f8562c;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(kVar);
        }
        Object obj = this.f8563d;
        if (obj instanceof n) {
            ((n) obj).setShapeAppearanceModel(kVar);
        }
        com.google.android.material.floatingactionbutton.a aVar = this.e;
        if (aVar != null) {
            aVar.a(kVar);
        }
    }

    final k e() {
        return this.f8561b;
    }

    final h f() {
        return this.y;
    }

    final void a(h hVar) {
        this.y = hVar;
    }

    final h g() {
        return this.z;
    }

    final void b(h hVar) {
        this.z = hVar;
    }

    final boolean h() {
        return !this.g || this.s.getSizeDimension() >= this.l;
    }

    boolean i() {
        return this.g;
    }

    void a(boolean z) {
        this.g = z;
    }

    void b(boolean z) {
        this.h = z;
        o();
    }

    void a(float f2, float f3, float f4) {
        o();
        e(f2);
    }

    void e(float f2) {
        com.google.android.material.q.g gVar = this.f8562c;
        if (gVar != null) {
            gVar.r(f2);
        }
    }

    void a(int[] iArr) {
        this.u.a(iArr);
    }

    void j() {
        this.u.a();
    }

    void a(Animator.AnimatorListener animatorListener) {
        if (this.E == null) {
            this.E = new ArrayList<>();
        }
        this.E.add(animatorListener);
    }

    public void b(Animator.AnimatorListener animatorListener) {
        if (this.F == null) {
            this.F = new ArrayList<>();
        }
        this.F.add(animatorListener);
    }

    void a(final e eVar, final boolean z) {
        if (w()) {
            return;
        }
        Animator animator = this.x;
        if (animator != null) {
            animator.cancel();
        }
        if (B()) {
            h hVarZ = this.z;
            if (hVarZ == null) {
                hVarZ = z();
            }
            AnimatorSet animatorSetA = a(hVarZ, 0.0f, 0.0f, 0.0f);
            animatorSetA.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.floatingactionbutton.b.1

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private boolean f8567d;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    b.this.s.a(0, z);
                    b.this.D = 1;
                    b.this.x = animator2;
                    this.f8567d = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator2) {
                    this.f8567d = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    b.this.D = 0;
                    b.this.x = null;
                    if (this.f8567d) {
                        return;
                    }
                    FloatingActionButton floatingActionButton = b.this.s;
                    boolean z2 = z;
                    floatingActionButton.a(z2 ? 8 : 4, z2);
                    e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.b();
                    }
                }
            });
            ArrayList<Animator.AnimatorListener> arrayList = this.F;
            if (arrayList != null) {
                Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                while (it.hasNext()) {
                    animatorSetA.addListener(it.next());
                }
            }
            animatorSetA.start();
            return;
        }
        this.s.a(z ? 8 : 4, z);
        if (eVar != null) {
            eVar.b();
        }
    }

    void b(final e eVar, final boolean z) {
        if (v()) {
            return;
        }
        Animator animator = this.x;
        if (animator != null) {
            animator.cancel();
        }
        if (B()) {
            if (this.s.getVisibility() != 0) {
                this.s.setAlpha(0.0f);
                this.s.setScaleY(0.0f);
                this.s.setScaleX(0.0f);
                d(0.0f);
            }
            h hVarY = this.y;
            if (hVarY == null) {
                hVarY = y();
            }
            AnimatorSet animatorSetA = a(hVarY, 1.0f, 1.0f, 1.0f);
            animatorSetA.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.floatingactionbutton.b.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    b.this.s.a(0, z);
                    b.this.D = 2;
                    b.this.x = animator2;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    b.this.D = 0;
                    b.this.x = null;
                    e eVar2 = eVar;
                    if (eVar2 != null) {
                        eVar2.a();
                    }
                }
            });
            ArrayList<Animator.AnimatorListener> arrayList = this.E;
            if (arrayList != null) {
                Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                while (it.hasNext()) {
                    animatorSetA.addListener(it.next());
                }
            }
            animatorSetA.start();
            return;
        }
        this.s.a(0, z);
        this.s.setAlpha(1.0f);
        this.s.setScaleY(1.0f);
        this.s.setScaleX(1.0f);
        d(1.0f);
        if (eVar != null) {
            eVar.a();
        }
    }

    private h y() {
        if (this.v == null) {
            this.v = h.a(this.s.getContext(), a.C0177a.f8194b);
        }
        return (h) androidx.core.f.f.a(this.v);
    }

    private h z() {
        if (this.w == null) {
            this.w = h.a(this.s.getContext(), a.C0177a.f8193a);
        }
        return (h) androidx.core.f.f.a(this.w);
    }

    private AnimatorSet a(h hVar, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.s, (Property<FloatingActionButton, Float>) View.ALPHA, f2);
        hVar.b("opacity").a((Animator) objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.s, (Property<FloatingActionButton, Float>) View.SCALE_X, f3);
        hVar.b("scale").a((Animator) objectAnimatorOfFloat2);
        a(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.s, (Property<FloatingActionButton, Float>) View.SCALE_Y, f3);
        hVar.b("scale").a((Animator) objectAnimatorOfFloat3);
        a(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        a(f4, this.K);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.s, new com.google.android.material.a.f(), new com.google.android.material.a.g() { // from class: com.google.android.material.floatingactionbutton.b.3
            @Override // com.google.android.material.a.g, android.animation.TypeEvaluator
            /* JADX INFO: renamed from: a */
            public Matrix evaluate(float f5, Matrix matrix, Matrix matrix2) {
                b.this.B = f5;
                return super.evaluate(f5, matrix, matrix2);
            }
        }, new Matrix(this.K));
        hVar.b("iconScale").a((Animator) objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        com.google.android.material.a.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    private void a(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new TypeEvaluator<Float>() { // from class: com.google.android.material.floatingactionbutton.b.4

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            FloatEvaluator f8572a = new FloatEvaluator();

            @Override // android.animation.TypeEvaluator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float evaluate(float f2, Float f3, Float f4) {
                float fFloatValue = this.f8572a.evaluate(f2, (Number) f3, (Number) f4).floatValue();
                if (fFloatValue < 0.1f) {
                    fFloatValue = 0.0f;
                }
                return Float.valueOf(fFloatValue);
            }
        });
    }

    void a(d dVar) {
        if (this.G == null) {
            this.G = new ArrayList<>();
        }
        this.G.add(dVar);
    }

    void k() {
        ArrayList<d> arrayList = this.G;
        if (arrayList != null) {
            Iterator<d> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    void l() {
        ArrayList<d> arrayList = this.G;
        if (arrayList != null) {
            Iterator<d> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    final Drawable m() {
        return this.f;
    }

    final void o() {
        Rect rect = this.H;
        a(rect);
        b(rect);
        this.t.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    void a(Rect rect) {
        int sizeDimension = this.g ? (this.l - this.s.getSizeDimension()) / 2 : 0;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(this.h ? a() + this.k : 0.0f));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(r1 * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    void b(Rect rect) {
        androidx.core.f.f.a(this.f, "Didn't initialize content background");
        if (p()) {
            this.t.a(new InsetDrawable(this.f, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            this.t.a(this.f);
        }
    }

    void q() {
        com.google.android.material.q.g gVar = this.f8562c;
        if (gVar != null) {
            com.google.android.material.q.h.a(this.s, gVar);
        }
        if (s()) {
            this.s.getViewTreeObserver().addOnPreDrawListener(A());
        }
    }

    void r() {
        ViewTreeObserver viewTreeObserver = this.s.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.L;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.L = null;
        }
    }

    void t() {
        float rotation = this.s.getRotation();
        if (this.A != rotation) {
            this.A = rotation;
            x();
        }
    }

    private ViewTreeObserver.OnPreDrawListener A() {
        if (this.L == null) {
            this.L = new ViewTreeObserver.OnPreDrawListener() { // from class: com.google.android.material.floatingactionbutton.b.5
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    b.this.t();
                    return true;
                }
            };
        }
        return this.L;
    }

    com.google.android.material.q.g u() {
        return new com.google.android.material.q.g((k) androidx.core.f.f.a(this.f8561b));
    }

    boolean v() {
        return this.s.getVisibility() != 0 ? this.D == 2 : this.D != 1;
    }

    boolean w() {
        return this.s.getVisibility() == 0 ? this.D == 1 : this.D != 2;
    }

    private ValueAnimator a(g gVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f8560a);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(gVar);
        valueAnimator.addUpdateListener(gVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    private abstract class g extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f8579a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f8581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f8582d;

        protected abstract float a();

        private g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f8579a) {
                this.f8581c = b.this.f8562c == null ? 0.0f : b.this.f8562c.T();
                this.f8582d = a();
                this.f8579a = true;
            }
            b bVar = b.this;
            float f = this.f8581c;
            bVar.e((int) (f + ((this.f8582d - f) * valueAnimator.getAnimatedFraction())));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b.this.e((int) this.f8582d);
            this.f8579a = false;
        }
    }

    private class f extends g {
        f() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.b.g
        protected float a() {
            return b.this.i;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.b$b, reason: collision with other inner class name */
    private class C0185b extends g {
        C0185b() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.b.g
        protected float a() {
            return b.this.i + b.this.j;
        }
    }

    private class c extends g {
        c() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.b.g
        protected float a() {
            return b.this.i + b.this.k;
        }
    }

    private class a extends g {
        @Override // com.google.android.material.floatingactionbutton.b.g
        protected float a() {
            return 0.0f;
        }

        a() {
            super();
        }
    }

    private boolean B() {
        return v.z(this.s) && !this.s.isInEditMode();
    }

    void x() {
        if (Build.VERSION.SDK_INT == 19) {
            if (this.A % 90.0f != 0.0f) {
                if (this.s.getLayerType() != 1) {
                    this.s.setLayerType(1, null);
                }
            } else if (this.s.getLayerType() != 0) {
                this.s.setLayerType(0, null);
            }
        }
        com.google.android.material.q.g gVar = this.f8562c;
        if (gVar != null) {
            gVar.E((int) this.A);
        }
    }
}
