package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.g.ad;
import androidx.core.g.r;
import androidx.core.g.v;
import com.google.android.material.a;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.k;
import com.google.android.material.internal.l;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Handler f8730a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f8731d;
    private static final int[] e;
    private static final String f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final e f8732b;
    private final ViewGroup g;
    private final Context h;
    private final com.google.android.material.snackbar.a i;
    private int j;
    private boolean k;
    private View l;
    private Rect n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private List<a<B>> t;
    private Behavior u;
    private final AccessibilityManager v;
    private final Runnable m = new Runnable() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.10
        @Override // java.lang.Runnable
        public void run() {
            int iT;
            if (BaseTransientBottomBar.this.f8732b == null || BaseTransientBottomBar.this.h == null || (iT = (BaseTransientBottomBar.this.t() - BaseTransientBottomBar.this.s()) + ((int) BaseTransientBottomBar.this.f8732b.getTranslationY())) >= BaseTransientBottomBar.this.r) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f8732b.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.f, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.r - iT;
            BaseTransientBottomBar.this.f8732b.requestLayout();
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b.a f8733c = new b.a() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.13
        @Override // com.google.android.material.snackbar.b.a
        public void a() {
            BaseTransientBottomBar.f8730a.sendMessage(BaseTransientBottomBar.f8730a.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.b.a
        public void a(int i) {
            BaseTransientBottomBar.f8730a.sendMessage(BaseTransientBottomBar.f8730a.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        }
    };

    public static abstract class a<B> {
        public void a(B b2) {
        }

        public void a(B b2, int i) {
        }
    }

    protected interface c {
        void a(View view);

        void b(View view);
    }

    protected interface d {
        void a(View view, int i, int i2, int i3, int i4);
    }

    static {
        f8731d = Build.VERSION.SDK_INT >= 16 && Build.VERSION.SDK_INT <= 19;
        e = new int[]{a.b.z};
        f = BaseTransientBottomBar.class.getSimpleName();
        f8730a = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    ((BaseTransientBottomBar) message.obj).i();
                    return true;
                }
                if (i != 1) {
                    return false;
                }
                ((BaseTransientBottomBar) message.obj).c(message.arg1);
                return true;
            }
        });
    }

    protected BaseTransientBottomBar(ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.g = viewGroup;
        this.i = aVar;
        Context context = viewGroup.getContext();
        this.h = context;
        k.a(context);
        e eVar = (e) LayoutInflater.from(context).inflate(a(), viewGroup, false);
        this.f8732b = eVar;
        if (view instanceof SnackbarContentLayout) {
            ((SnackbarContentLayout) view).a(eVar.getActionTextColorAlpha());
        }
        eVar.addView(view);
        ViewGroup.LayoutParams layoutParams = eVar.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            this.n = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        v.d(eVar, 1);
        v.b((View) eVar, 1);
        v.b((View) eVar, true);
        v.a(eVar, new r() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.11
            @Override // androidx.core.g.r
            public ad a(View view2, ad adVar) {
                BaseTransientBottomBar.this.o = adVar.d();
                BaseTransientBottomBar.this.p = adVar.a();
                BaseTransientBottomBar.this.q = adVar.c();
                BaseTransientBottomBar.this.o();
                return adVar;
            }
        });
        v.a(eVar, new androidx.core.g.a() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.12
            @Override // androidx.core.g.a
            public void a(View view2, androidx.core.g.a.c cVar) {
                super.a(view2, cVar);
                cVar.a(1048576);
                cVar.j(true);
            }

            @Override // androidx.core.g.a
            public boolean a(View view2, int i, Bundle bundle) {
                if (i == 1048576) {
                    BaseTransientBottomBar.this.f();
                    return true;
                }
                return super.a(view2, i, bundle);
            }
        });
        this.v = (AccessibilityManager) context.getSystemService("accessibility");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        Rect rect;
        ViewGroup.LayoutParams layoutParams = this.f8732b.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (rect = this.n) == null) {
            Log.w(f, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = rect.bottom + (this.l != null ? this.s : this.o);
        marginLayoutParams.leftMargin = this.n.left + this.p;
        marginLayoutParams.rightMargin = this.n.right + this.q;
        this.f8732b.requestLayout();
        if (Build.VERSION.SDK_INT < 29 || !p()) {
            return;
        }
        this.f8732b.removeCallbacks(this.m);
        this.f8732b.post(this.m);
    }

    private boolean p() {
        return this.r > 0 && !this.k && q();
    }

    private boolean q() {
        ViewGroup.LayoutParams layoutParams = this.f8732b.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.e) && (((CoordinatorLayout.e) layoutParams).b() instanceof SwipeDismissBehavior);
    }

    protected int a() {
        return b() ? a.h.p : a.h.f8221c;
    }

    protected boolean b() {
        TypedArray typedArrayObtainStyledAttributes = this.h.obtainStyledAttributes(e);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    public B a(int i) {
        this.j = i;
        return this;
    }

    public int c() {
        return this.j;
    }

    public View d() {
        return this.f8732b;
    }

    public void e() {
        com.google.android.material.snackbar.b.a().a(c(), this.f8733c);
    }

    public void f() {
        b(3);
    }

    protected void b(int i) {
        com.google.android.material.snackbar.b.a().a(this.f8733c, i);
    }

    public B a(a<B> aVar) {
        if (aVar == null) {
            return this;
        }
        if (this.t == null) {
            this.t = new ArrayList();
        }
        this.t.add(aVar);
        return this;
    }

    public boolean g() {
        return com.google.android.material.snackbar.b.a().e(this.f8733c);
    }

    protected SwipeDismissBehavior<? extends View> h() {
        return new Behavior();
    }

    final void i() {
        this.f8732b.setOnAttachStateChangeListener(new c() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.14
            @Override // com.google.android.material.snackbar.BaseTransientBottomBar.c
            public void a(View view) {
                WindowInsets rootWindowInsets;
                if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = BaseTransientBottomBar.this.f8732b.getRootWindowInsets()) == null) {
                    return;
                }
                BaseTransientBottomBar.this.r = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
                BaseTransientBottomBar.this.o();
            }

            @Override // com.google.android.material.snackbar.BaseTransientBottomBar.c
            public void b(View view) {
                if (BaseTransientBottomBar.this.g()) {
                    BaseTransientBottomBar.f8730a.post(new Runnable() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.14.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BaseTransientBottomBar.this.d(3);
                        }
                    });
                }
            }
        });
        if (this.f8732b.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f8732b.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.e) {
                a((CoordinatorLayout.e) layoutParams);
            }
            this.s = u();
            o();
            this.f8732b.setVisibility(4);
            this.g.addView(this.f8732b);
        }
        if (v.z(this.f8732b)) {
            r();
        } else {
            this.f8732b.setOnLayoutChangeListener(new d() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.15
                @Override // com.google.android.material.snackbar.BaseTransientBottomBar.d
                public void a(View view, int i, int i2, int i3, int i4) {
                    BaseTransientBottomBar.this.f8732b.setOnLayoutChangeListener(null);
                    BaseTransientBottomBar.this.r();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        if (l()) {
            j();
        } else {
            this.f8732b.setVisibility(0);
            k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int s() {
        int[] iArr = new int[2];
        this.f8732b.getLocationOnScreen(iArr);
        return iArr[1] + this.f8732b.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int t() {
        WindowManager windowManager = (WindowManager) this.h.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    private void a(CoordinatorLayout.e eVar) {
        SwipeDismissBehavior<? extends View> swipeDismissBehaviorH = this.u;
        if (swipeDismissBehaviorH == null) {
            swipeDismissBehaviorH = h();
        }
        if (swipeDismissBehaviorH instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorH).a((BaseTransientBottomBar<?>) this);
        }
        swipeDismissBehaviorH.a(new SwipeDismissBehavior.a() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.16
            @Override // com.google.android.material.behavior.SwipeDismissBehavior.a
            public void a(View view) {
                view.setVisibility(8);
                BaseTransientBottomBar.this.b(0);
            }

            @Override // com.google.android.material.behavior.SwipeDismissBehavior.a
            public void a(int i) {
                if (i == 0) {
                    com.google.android.material.snackbar.b.a().d(BaseTransientBottomBar.this.f8733c);
                } else if (i == 1 || i == 2) {
                    com.google.android.material.snackbar.b.a().c(BaseTransientBottomBar.this.f8733c);
                }
            }
        });
        eVar.a(swipeDismissBehaviorH);
        if (this.l == null) {
            eVar.g = 80;
        }
    }

    private int u() {
        View view = this.l;
        if (view == null) {
            return 0;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[1];
        int[] iArr2 = new int[2];
        this.g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.g.getHeight()) - i;
    }

    void j() {
        this.f8732b.post(new Runnable() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.17
            @Override // java.lang.Runnable
            public void run() {
                if (BaseTransientBottomBar.this.f8732b == null) {
                    return;
                }
                BaseTransientBottomBar.this.f8732b.setVisibility(0);
                if (BaseTransientBottomBar.this.f8732b.getAnimationMode() == 1) {
                    BaseTransientBottomBar.this.v();
                } else {
                    BaseTransientBottomBar.this.w();
                }
            }
        });
    }

    private void e(int i) {
        if (this.f8732b.getAnimationMode() == 1) {
            f(i);
        } else {
            g(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        ValueAnimator valueAnimatorA = a(0.0f, 1.0f);
        ValueAnimator valueAnimatorB = b(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorA, valueAnimatorB);
        animatorSet.setDuration(150L);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.k();
            }
        });
        animatorSet.start();
    }

    private void f(final int i) {
        ValueAnimator valueAnimatorA = a(1.0f, 0.0f);
        valueAnimatorA.setDuration(75L);
        valueAnimatorA.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.d(i);
            }
        });
        valueAnimatorA.start();
    }

    private ValueAnimator a(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.a.a.f8236a);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseTransientBottomBar.this.f8732b.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        return valueAnimatorOfFloat;
    }

    private ValueAnimator b(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.a.a.f8239d);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BaseTransientBottomBar.this.f8732b.setScaleX(fFloatValue);
                BaseTransientBottomBar.this.f8732b.setScaleY(fFloatValue);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        int iX = x();
        if (f8731d) {
            v.e(this.f8732b, iX);
        } else {
            this.f8732b.setTranslationY(iX);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iX, 0);
        valueAnimator.setInterpolator(com.google.android.material.a.a.f8237b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BaseTransientBottomBar.this.i.a(70, 180);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.k();
            }
        });
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(iX) { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.7

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f8749a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f8751c;

            {
                this.f8749a = iX;
                this.f8751c = iX;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int iIntValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                if (BaseTransientBottomBar.f8731d) {
                    v.e(BaseTransientBottomBar.this.f8732b, iIntValue - this.f8751c);
                } else {
                    BaseTransientBottomBar.this.f8732b.setTranslationY(iIntValue);
                }
                this.f8751c = iIntValue;
            }
        });
        valueAnimator.start();
    }

    private void g(final int i) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, x());
        valueAnimator.setInterpolator(com.google.android.material.a.a.f8237b);
        valueAnimator.setDuration(250L);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BaseTransientBottomBar.this.i.b(0, 180);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.d(i);
            }
        });
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.9

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f8755b = 0;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int iIntValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                if (BaseTransientBottomBar.f8731d) {
                    v.e(BaseTransientBottomBar.this.f8732b, iIntValue - this.f8755b);
                } else {
                    BaseTransientBottomBar.this.f8732b.setTranslationY(iIntValue);
                }
                this.f8755b = iIntValue;
            }
        });
        valueAnimator.start();
    }

    private int x() {
        int height = this.f8732b.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f8732b.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    final void c(int i) {
        if (l() && this.f8732b.getVisibility() == 0) {
            e(i);
        } else {
            d(i);
        }
    }

    void k() {
        com.google.android.material.snackbar.b.a().b(this.f8733c);
        List<a<B>> list = this.t;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.t.get(size).a(this);
            }
        }
    }

    void d(int i) {
        com.google.android.material.snackbar.b.a().a(this.f8733c);
        List<a<B>> list = this.t;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.t.get(size).a(this, i);
            }
        }
        ViewParent parent = this.f8732b.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f8732b);
        }
    }

    boolean l() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.v.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    protected static class e extends FrameLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final View.OnTouchListener f8758a = new View.OnTouchListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.e.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        };

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f8759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f8760c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f8761d;
        private final float e;
        private final float f;
        private ColorStateList g;
        private PorterDuff.Mode h;

        protected e(Context context, AttributeSet attributeSet) {
            super(com.google.android.material.theme.a.a.a(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, a.l.dT);
            if (typedArrayObtainStyledAttributes.hasValue(a.l.ea)) {
                v.b(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(a.l.ea, 0));
            }
            this.f8761d = typedArrayObtainStyledAttributes.getInt(a.l.dW, 0);
            this.e = typedArrayObtainStyledAttributes.getFloat(a.l.dX, 1.0f);
            setBackgroundTintList(com.google.android.material.n.c.a(context2, typedArrayObtainStyledAttributes, a.l.dY));
            setBackgroundTintMode(l.a(typedArrayObtainStyledAttributes.getInt(a.l.dZ, -1), PorterDuff.Mode.SRC_IN));
            this.f = typedArrayObtainStyledAttributes.getFloat(a.l.dV, 1.0f);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f8758a);
            setFocusable(true);
            if (getBackground() == null) {
                v.a(this, a());
            }
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.g != null) {
                drawable = androidx.core.graphics.drawable.a.g(drawable.mutate());
                androidx.core.graphics.drawable.a.a(drawable, this.g);
                androidx.core.graphics.drawable.a.a(drawable, this.h);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.g = colorStateList;
            if (getBackground() != null) {
                Drawable drawableG = androidx.core.graphics.drawable.a.g(getBackground().mutate());
                androidx.core.graphics.drawable.a.a(drawableG, colorStateList);
                androidx.core.graphics.drawable.a.a(drawableG, this.h);
                if (drawableG != getBackground()) {
                    super.setBackgroundDrawable(drawableG);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.h = mode;
            if (getBackground() != null) {
                Drawable drawableG = androidx.core.graphics.drawable.a.g(getBackground().mutate());
                androidx.core.graphics.drawable.a.a(drawableG, mode);
                if (drawableG != getBackground()) {
                    super.setBackgroundDrawable(drawableG);
                }
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f8758a);
            super.setOnClickListener(onClickListener);
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            d dVar = this.f8759b;
            if (dVar != null) {
                dVar.a(this, i, i2, i3, i4);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            c cVar = this.f8760c;
            if (cVar != null) {
                cVar.a(this);
            }
            v.q(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            c cVar = this.f8760c;
            if (cVar != null) {
                cVar.b(this);
            }
        }

        void setOnLayoutChangeListener(d dVar) {
            this.f8759b = dVar;
        }

        void setOnAttachStateChangeListener(c cVar) {
            this.f8760c = cVar;
        }

        int getAnimationMode() {
            return this.f8761d;
        }

        void setAnimationMode(int i) {
            this.f8761d = i;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.e;
        }

        float getActionTextColorAlpha() {
            return this.f;
        }

        private Drawable a() {
            float dimension = getResources().getDimension(a.d.P);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(com.google.android.material.g.a.a(this, a.b.o, a.b.l, getBackgroundOverlayColorAlpha()));
            if (this.g != null) {
                Drawable drawableG = androidx.core.graphics.drawable.a.g(gradientDrawable);
                androidx.core.graphics.drawable.a.a(drawableG, this.g);
                return drawableG;
            }
            return androidx.core.graphics.drawable.a.g(gradientDrawable);
        }
    }

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f8756a = new b(this);

        /* JADX INFO: Access modifiers changed from: private */
        public void a(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f8756a.a(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean a(View view) {
            return this.f8756a.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public boolean a(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f8756a.a(coordinatorLayout, view, motionEvent);
            return super.a(coordinatorLayout, view, motionEvent);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b.a f8757a;

        public b(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.a(0.1f);
            swipeDismissBehavior.b(0.6f);
            swipeDismissBehavior.a(0);
        }

        public void a(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f8757a = baseTransientBottomBar.f8733c;
        }

        public boolean a(View view) {
            return view instanceof e;
        }

        public void a(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.a(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.b.a().c(this.f8757a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.b.a().d(this.f8757a);
            }
        }
    }
}
