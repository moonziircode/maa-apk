package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.g.ad;
import androidx.core.g.v;
import com.google.android.material.a;
import com.google.android.material.a.k;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.l;
import com.google.android.material.n.c;
import com.google.android.material.q.g;
import com.google.android.material.q.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.a {
    private static final int g = a.k.n;
    AnimatorListenerAdapter e;
    k<FloatingActionButton> f;
    private final int h;
    private final g i;
    private Animator j;
    private Animator k;
    private int l;
    private int m;
    private boolean n;
    private final boolean o;
    private final boolean p;
    private final boolean q;
    private int r;
    private ArrayList<a> s;
    private boolean t;
    private Behavior u;
    private int v;
    private int w;
    private int x;

    interface a {
        void a(BottomAppBar bottomAppBar);

        void b(BottomAppBar bottomAppBar);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.f8199c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BottomAppBar(Context context, AttributeSet attributeSet, int i) {
        int i2 = g;
        super(com.google.android.material.theme.a.a.a(context, attributeSet, i, i2), attributeSet, i);
        g gVar = new g();
        this.i = gVar;
        this.r = 0;
        this.t = true;
        this.e = new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BottomAppBar bottomAppBar = BottomAppBar.this;
                bottomAppBar.a(bottomAppBar.l, BottomAppBar.this.t);
            }
        };
        this.f = new k<FloatingActionButton>() { // from class: com.google.android.material.bottomappbar.BottomAppBar.2
            @Override // com.google.android.material.a.k
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.i.p(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
            }

            @Override // com.google.android.material.a.k
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(FloatingActionButton floatingActionButton) {
                float translationX = floatingActionButton.getTranslationX();
                if (BottomAppBar.this.getTopEdgeTreatment().b() != translationX) {
                    BottomAppBar.this.getTopEdgeTreatment().b(translationX);
                    BottomAppBar.this.i.invalidateSelf();
                }
                float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
                if (BottomAppBar.this.getTopEdgeTreatment().c() != fMax) {
                    BottomAppBar.this.getTopEdgeTreatment().c(fMax);
                    BottomAppBar.this.i.invalidateSelf();
                }
                BottomAppBar.this.i.p(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
            }
        };
        Context context2 = getContext();
        TypedArray typedArrayA = com.google.android.material.internal.k.a(context2, attributeSet, a.l.C, i, i2, new int[0]);
        ColorStateList colorStateListA = c.a(context2, typedArrayA, a.l.D);
        int dimensionPixelSize = typedArrayA.getDimensionPixelSize(a.l.E, 0);
        float dimensionPixelOffset = typedArrayA.getDimensionPixelOffset(a.l.H, 0);
        float dimensionPixelOffset2 = typedArrayA.getDimensionPixelOffset(a.l.I, 0);
        float dimensionPixelOffset3 = typedArrayA.getDimensionPixelOffset(a.l.J, 0);
        this.l = typedArrayA.getInt(a.l.F, 0);
        this.m = typedArrayA.getInt(a.l.G, 0);
        this.n = typedArrayA.getBoolean(a.l.K, false);
        this.o = typedArrayA.getBoolean(a.l.L, false);
        this.p = typedArrayA.getBoolean(a.l.M, false);
        this.q = typedArrayA.getBoolean(a.l.N, false);
        typedArrayA.recycle();
        this.h = getResources().getDimensionPixelOffset(a.d.x);
        gVar.setShapeAppearanceModel(com.google.android.material.q.k.a().a(new com.google.android.material.bottomappbar.a(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3)).a());
        gVar.D(2);
        gVar.a(Paint.Style.FILL);
        gVar.a(context2);
        setElevation(dimensionPixelSize);
        androidx.core.graphics.drawable.a.a(gVar, colorStateListA);
        v.a(this, gVar);
        l.a(this, attributeSet, i, i2, new l.a() { // from class: com.google.android.material.bottomappbar.BottomAppBar.3
            @Override // com.google.android.material.internal.l.a
            public ad a(View view, ad adVar, l.b bVar) {
                boolean z;
                if (BottomAppBar.this.o) {
                    BottomAppBar.this.v = adVar.d();
                }
                boolean z2 = false;
                if (BottomAppBar.this.p) {
                    z = BottomAppBar.this.x != adVar.a();
                    BottomAppBar.this.x = adVar.a();
                } else {
                    z = false;
                }
                if (BottomAppBar.this.q) {
                    boolean z3 = BottomAppBar.this.w != adVar.c();
                    BottomAppBar.this.w = adVar.c();
                    z2 = z3;
                }
                if (z || z2) {
                    BottomAppBar.this.r();
                    BottomAppBar.this.s();
                    BottomAppBar.this.t();
                }
                return adVar;
            }
        });
    }

    public int getFabAlignmentMode() {
        return this.l;
    }

    public void setFabAlignmentMode(int i) {
        c(i);
        a(i, this.t);
        this.l = i;
    }

    public int getFabAnimationMode() {
        return this.m;
    }

    public void setFabAnimationMode(int i) {
        this.m = i;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        androidx.core.graphics.drawable.a.a(this.i, colorStateList);
    }

    public ColorStateList getBackgroundTint() {
        return this.i.O();
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().d();
    }

    public void setFabCradleMargin(float f) {
        if (f != getFabCradleMargin()) {
            getTopEdgeTreatment().d(f);
            this.i.invalidateSelf();
        }
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().e();
    }

    public void setFabCradleRoundedCornerRadius(float f) {
        if (f != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().e(f);
            this.i.invalidateSelf();
        }
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().c();
    }

    public void setCradleVerticalOffset(float f) {
        if (f != getCradleVerticalOffset()) {
            getTopEdgeTreatment().c(f);
            this.i.invalidateSelf();
            s();
        }
    }

    public boolean getHideOnScroll() {
        return this.n;
    }

    public void setHideOnScroll(boolean z) {
        this.n = z;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        this.i.r(f);
        getBehavior().a(this, this.i.W() - this.i.Z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        ArrayList<a> arrayList;
        int i = this.r;
        this.r = i + 1;
        if (i != 0 || (arrayList = this.s) == null) {
            return;
        }
        Iterator<a> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        ArrayList<a> arrayList;
        int i = this.r - 1;
        this.r = i;
        if (i != 0 || (arrayList = this.s) == null) {
            return;
        }
        Iterator<a> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    boolean b(int i) {
        float f = i;
        if (f == getTopEdgeTreatment().a()) {
            return false;
        }
        getTopEdgeTreatment().a(f);
        this.i.invalidateSelf();
        return true;
    }

    private void c(int i) {
        if (this.l == i || !v.z(this)) {
            return;
        }
        Animator animator = this.j;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.m == 1) {
            b(i, arrayList);
        } else {
            a(i, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.j = animatorSet;
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                BottomAppBar.this.m();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                BottomAppBar.this.n();
            }
        });
        this.j.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FloatingActionButton o() {
        View viewP = p();
        if (viewP instanceof FloatingActionButton) {
            return (FloatingActionButton) viewP;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View p() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).d(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    private boolean q() {
        FloatingActionButton floatingActionButtonO = o();
        return floatingActionButtonO != null && floatingActionButtonO.c();
    }

    protected void a(final int i, List<Animator> list) {
        FloatingActionButton floatingActionButtonO = o();
        if (floatingActionButtonO == null || floatingActionButtonO.b()) {
            return;
        }
        m();
        floatingActionButtonO.b(new FloatingActionButton.a() { // from class: com.google.android.material.bottomappbar.BottomAppBar.5
            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
            public void a(FloatingActionButton floatingActionButton) {
                floatingActionButton.setTranslationX(BottomAppBar.this.d(i));
                floatingActionButton.a(new FloatingActionButton.a() { // from class: com.google.android.material.bottomappbar.BottomAppBar.5.1
                    @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
                    public void b(FloatingActionButton floatingActionButton2) {
                        BottomAppBar.this.n();
                    }
                });
            }
        });
    }

    private void b(int i, List<Animator> list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(o(), "translationX", d(i));
        objectAnimatorOfFloat.setDuration(300L);
        list.add(objectAnimatorOfFloat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, boolean z) {
        if (v.z(this)) {
            Animator animator = this.k;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (!q()) {
                i = 0;
                z = false;
            }
            a(i, z, arrayList);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.k = animatorSet;
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.6
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    BottomAppBar.this.m();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    BottomAppBar.this.n();
                    BottomAppBar.this.k = null;
                }
            });
            this.k.start();
        }
    }

    private void a(final int i, final boolean z, List<Animator> list) {
        final ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        Animator animatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        if (Math.abs(actionMenuView.getTranslationX() - a(actionMenuView, i, z)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(animatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.7

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public boolean f8333a;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    this.f8333a = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (this.f8333a) {
                        return;
                    }
                    BottomAppBar.this.b(actionMenuView, i, z);
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(150L);
            animatorSet.playSequentially(objectAnimatorOfFloat, animatorOfFloat);
            list.add(animatorSet);
        }
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float d(int i) {
        boolean zA = l.a(this);
        if (i == 1) {
            return ((getMeasuredWidth() / 2) - (this.h + (zA ? this.x : this.w))) * (zA ? -1 : 1);
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return d(this.l);
    }

    private ActionMenuView getActionMenuView() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(ActionMenuView actionMenuView, int i, boolean z) {
        actionMenuView.setTranslationX(a(actionMenuView, i, z));
    }

    protected int a(ActionMenuView actionMenuView, int i, boolean z) {
        if (i != 1 || !z) {
            return 0;
        }
        boolean zA = l.a(this);
        int measuredWidth = zA ? getMeasuredWidth() : 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if ((childAt.getLayoutParams() instanceof Toolbar.b) && (((Toolbar.b) childAt.getLayoutParams()).f218a & 8388615) == 8388611) {
                if (zA) {
                    measuredWidth = Math.min(measuredWidth, childAt.getLeft());
                } else {
                    measuredWidth = Math.max(measuredWidth, childAt.getRight());
                }
            }
        }
        return measuredWidth - ((zA ? actionMenuView.getRight() : actionMenuView.getLeft()) + (zA ? this.w : -this.x));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        Animator animator = this.k;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.j;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            r();
            s();
        }
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.material.bottomappbar.a getTopEdgeTreatment() {
        return (com.google.android.material.bottomappbar.a) this.i.M().k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        getTopEdgeTreatment().b(getFabTranslationX());
        View viewP = p();
        this.i.p((this.t && q()) ? 1.0f : 0.0f);
        if (viewP != null) {
            viewP.setTranslationY(getFabTranslationY());
            viewP.setTranslationX(getFabTranslationX());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            actionMenuView.setAlpha(1.0f);
            if (!q()) {
                b(actionMenuView, 0, false);
            } else {
                b(actionMenuView, this.l, this.t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FloatingActionButton floatingActionButton) {
        floatingActionButton.b(this.e);
        floatingActionButton.a(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BottomAppBar.this.e.onAnimationStart(animator);
                FloatingActionButton floatingActionButtonO = BottomAppBar.this.o();
                if (floatingActionButtonO != null) {
                    floatingActionButtonO.setTranslationX(BottomAppBar.this.getFabTranslationX());
                }
            }
        });
        floatingActionButton.a(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.x;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.a
    public Behavior getBehavior() {
        if (this.u == null) {
            this.u = new Behavior();
        }
        return this.u;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.a(this, this.i);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f8338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WeakReference<BottomAppBar> f8339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f8340c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final View.OnLayoutChangeListener f8341d;

        public Behavior() {
            this.f8341d = new View.OnLayoutChangeListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.Behavior.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f8339b.get();
                    if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                        view.removeOnLayoutChangeListener(this);
                        return;
                    }
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.b(Behavior.this.f8338a);
                    int iHeight = Behavior.this.f8338a.height();
                    bottomAppBar.b(iHeight);
                    CoordinatorLayout.e eVar = (CoordinatorLayout.e) view.getLayoutParams();
                    if (Behavior.this.f8340c == 0) {
                        eVar.bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(a.d.y) - ((floatingActionButton.getMeasuredHeight() - iHeight) / 2));
                        eVar.leftMargin = bottomAppBar.getLeftInset();
                        eVar.rightMargin = bottomAppBar.getRightInset();
                        if (l.a(floatingActionButton)) {
                            eVar.leftMargin += bottomAppBar.h;
                        } else {
                            eVar.rightMargin += bottomAppBar.h;
                        }
                    }
                }
            };
            this.f8338a = new Rect();
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8341d = new View.OnLayoutChangeListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.Behavior.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f8339b.get();
                    if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                        view.removeOnLayoutChangeListener(this);
                        return;
                    }
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.b(Behavior.this.f8338a);
                    int iHeight = Behavior.this.f8338a.height();
                    bottomAppBar.b(iHeight);
                    CoordinatorLayout.e eVar = (CoordinatorLayout.e) view.getLayoutParams();
                    if (Behavior.this.f8340c == 0) {
                        eVar.bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(a.d.y) - ((floatingActionButton.getMeasuredHeight() - iHeight) / 2));
                        eVar.leftMargin = bottomAppBar.getLeftInset();
                        eVar.rightMargin = bottomAppBar.getRightInset();
                        if (l.a(floatingActionButton)) {
                            eVar.leftMargin += bottomAppBar.h;
                        } else {
                            eVar.rightMargin += bottomAppBar.h;
                        }
                    }
                }
            };
            this.f8338a = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public boolean a(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i) {
            this.f8339b = new WeakReference<>(bottomAppBar);
            View viewP = bottomAppBar.p();
            if (viewP != null && !v.z(viewP)) {
                CoordinatorLayout.e eVar = (CoordinatorLayout.e) viewP.getLayoutParams();
                eVar.f1829d = 49;
                this.f8340c = eVar.bottomMargin;
                if (viewP instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewP;
                    floatingActionButton.addOnLayoutChangeListener(this.f8341d);
                    bottomAppBar.a(floatingActionButton);
                }
                bottomAppBar.s();
            }
            coordinatorLayout.b(bottomAppBar, i);
            return super.a(coordinatorLayout, bottomAppBar, i);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public boolean a(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.a(coordinatorLayout, bottomAppBar, view, view2, i, i2);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f8343a = this.l;
        bVar.f8344b = this.t;
        return bVar;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.a());
        this.l = bVar.f8343a;
        this.t = bVar.f8344b;
    }

    static class b extends androidx.e.a.a {
        public static final Parcelable.Creator<b> CREATOR = new Parcelable.ClassLoaderCreator<b>() { // from class: com.google.android.material.bottomappbar.BottomAppBar.b.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i) {
                return new b[i];
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f8344b;

        public b(Parcelable parcelable) {
            super(parcelable);
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8343a = parcel.readInt();
            this.f8344b = parcel.readInt() != 0;
        }

        @Override // androidx.e.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f8343a);
            parcel.writeInt(this.f8344b ? 1 : 0);
        }
    }
}
