package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.a;
import androidx.appcompat.widget.au;
import androidx.core.f.e;
import androidx.core.g.a.c;
import androidx.core.g.t;
import androidx.core.g.v;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.a;
import com.google.android.material.internal.k;
import com.google.android.material.internal.l;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ViewPager.a
public class TabLayout extends HorizontalScrollView {
    private static final int x = a.k.j;
    private static final e.a<f> y = new e.c(16);
    private f A;
    private final RectF B;
    private final int C;
    private final int D;
    private final int E;
    private int F;
    private b G;
    private final ArrayList<b> H;
    private b I;
    private ValueAnimator J;
    private androidx.viewpager.widget.a K;
    private DataSetObserver L;
    private g M;
    private a N;
    private boolean O;
    private final e.a<h> P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f8779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8782d;
    int e;
    int f;
    ColorStateList g;
    ColorStateList h;
    ColorStateList i;
    Drawable j;
    PorterDuff.Mode k;
    float l;
    float m;
    final int n;
    int o;
    int p;
    int q;
    int r;
    int s;
    boolean t;
    boolean u;
    boolean v;
    ViewPager w;
    private final ArrayList<f> z;

    @Deprecated
    public interface b<T extends f> {
        void a(T t);

        void b(T t);

        void c(T t);
    }

    public interface c extends b<f> {
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.H);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(Context context, AttributeSet attributeSet, int i2) {
        int i3 = x;
        super(com.google.android.material.theme.a.a.a(context, attributeSet, i2, i3), attributeSet, i2);
        this.z = new ArrayList<>();
        this.B = new RectF();
        this.o = Reader.READ_DONE;
        this.H = new ArrayList<>();
        this.P = new e.b(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        e eVar = new e(context2);
        this.f8779a = eVar;
        super.addView(eVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayA = k.a(context2, attributeSet, a.l.ej, i2, i3, a.l.eG);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            com.google.android.material.q.g gVar = new com.google.android.material.q.g();
            gVar.g(ColorStateList.valueOf(colorDrawable.getColor()));
            gVar.a(context2);
            gVar.r(v.n(this));
            v.a(this, gVar);
        }
        eVar.b(typedArrayA.getDimensionPixelSize(a.l.eu, -1));
        eVar.a(typedArrayA.getColor(a.l.er, 0));
        setSelectedTabIndicator(com.google.android.material.n.c.b(context2, typedArrayA, a.l.ep));
        setSelectedTabIndicatorGravity(typedArrayA.getInt(a.l.et, 0));
        setTabIndicatorFullWidth(typedArrayA.getBoolean(a.l.es, true));
        int dimensionPixelSize = typedArrayA.getDimensionPixelSize(a.l.ez, 0);
        this.e = dimensionPixelSize;
        this.f8782d = dimensionPixelSize;
        this.f8781c = dimensionPixelSize;
        this.f8780b = dimensionPixelSize;
        this.f8780b = typedArrayA.getDimensionPixelSize(a.l.eC, this.f8780b);
        this.f8781c = typedArrayA.getDimensionPixelSize(a.l.eD, this.f8781c);
        this.f8782d = typedArrayA.getDimensionPixelSize(a.l.eB, this.f8782d);
        this.e = typedArrayA.getDimensionPixelSize(a.l.eA, this.e);
        int resourceId = typedArrayA.getResourceId(a.l.eG, a.k.f8229b);
        this.f = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, a.j.cX);
        try {
            this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.j.cY, 0);
            this.g = com.google.android.material.n.c.a(context2, typedArrayObtainStyledAttributes, a.j.db);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayA.hasValue(a.l.eH)) {
                this.g = com.google.android.material.n.c.a(context2, typedArrayA, a.l.eH);
            }
            if (typedArrayA.hasValue(a.l.eF)) {
                this.g = a(this.g.getDefaultColor(), typedArrayA.getColor(a.l.eF, 0));
            }
            this.h = com.google.android.material.n.c.a(context2, typedArrayA, a.l.en);
            this.k = l.a(typedArrayA.getInt(a.l.eo, -1), (PorterDuff.Mode) null);
            this.i = com.google.android.material.n.c.a(context2, typedArrayA, a.l.eE);
            this.q = typedArrayA.getInt(a.l.eq, 300);
            this.C = typedArrayA.getDimensionPixelSize(a.l.ex, -1);
            this.D = typedArrayA.getDimensionPixelSize(a.l.ew, -1);
            this.n = typedArrayA.getResourceId(a.l.ek, 0);
            this.F = typedArrayA.getDimensionPixelSize(a.l.el, 0);
            this.s = typedArrayA.getInt(a.l.ey, 1);
            this.p = typedArrayA.getInt(a.l.em, 0);
            this.t = typedArrayA.getBoolean(a.l.ev, false);
            this.v = typedArrayA.getBoolean(a.l.eI, false);
            typedArrayA.recycle();
            Resources resources = getResources();
            this.m = resources.getDimensionPixelSize(a.d.q);
            this.E = resources.getDimensionPixelSize(a.d.p);
            h();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void setSelectedTabIndicatorColor(int i2) {
        this.f8779a.a(i2);
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i2) {
        this.f8779a.b(i2);
    }

    public void a(int i2, float f2, boolean z) {
        a(i2, f2, z, true);
    }

    public void a(int i2, float f2, boolean z, boolean z2) {
        int iRound = Math.round(i2 + f2);
        if (iRound < 0 || iRound >= this.f8779a.getChildCount()) {
            return;
        }
        if (z2) {
            this.f8779a.a(i2, f2);
        }
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.J.cancel();
        }
        scrollTo(a(i2, f2), 0);
        if (z) {
            setSelectedTabView(iRound);
        }
    }

    public void a(f fVar) {
        a(fVar, this.z.isEmpty());
    }

    public void a(f fVar, boolean z) {
        a(fVar, this.z.size(), z);
    }

    public void a(f fVar, int i2, boolean z) {
        if (fVar.f8796a != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        a(fVar, i2);
        e(fVar);
        if (z) {
            fVar.f();
        }
    }

    private void a(com.google.android.material.tabs.a aVar) {
        f fVarA = a();
        if (aVar.f8810a != null) {
            fVarA.a(aVar.f8810a);
        }
        if (aVar.f8811b != null) {
            fVarA.a(aVar.f8811b);
        }
        if (aVar.f8812c != 0) {
            fVarA.a(aVar.f8812c);
        }
        if (!TextUtils.isEmpty(aVar.getContentDescription())) {
            fVarA.b(aVar.getContentDescription());
        }
        a(fVarA);
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        setOnTabSelectedListener((b) cVar);
    }

    @Deprecated
    public void setOnTabSelectedListener(b bVar) {
        b bVar2 = this.G;
        if (bVar2 != null) {
            b(bVar2);
        }
        this.G = bVar;
        if (bVar != null) {
            a(bVar);
        }
    }

    public void a(c cVar) {
        a((b) cVar);
    }

    @Deprecated
    public void a(b bVar) {
        if (this.H.contains(bVar)) {
            return;
        }
        this.H.add(bVar);
    }

    @Deprecated
    public void b(b bVar) {
        this.H.remove(bVar);
    }

    public f a() {
        f fVarB = b();
        fVarB.f8796a = this;
        fVarB.f8797b = d(fVarB);
        return fVarB;
    }

    protected f b() {
        f fVarA = y.a();
        return fVarA == null ? new f() : fVarA;
    }

    protected boolean b(f fVar) {
        return y.a(fVar);
    }

    public int getTabCount() {
        return this.z.size();
    }

    public f a(int i2) {
        if (i2 < 0 || i2 >= getTabCount()) {
            return null;
        }
        return this.z.get(i2);
    }

    public int getSelectedTabPosition() {
        f fVar = this.A;
        if (fVar != null) {
            return fVar.c();
        }
        return -1;
    }

    public void c() {
        for (int childCount = this.f8779a.getChildCount() - 1; childCount >= 0; childCount--) {
            b(childCount);
        }
        Iterator<f> it = this.z.iterator();
        while (it.hasNext()) {
            f next = it.next();
            it.remove();
            next.i();
            b(next);
        }
        this.A = null;
    }

    public void setTabMode(int i2) {
        if (i2 != this.s) {
            this.s = i2;
            h();
        }
    }

    public int getTabMode() {
        return this.s;
    }

    public void setTabGravity(int i2) {
        if (this.p != i2) {
            this.p = i2;
            h();
        }
    }

    public int getTabGravity() {
        return this.p;
    }

    public void setSelectedTabIndicatorGravity(int i2) {
        if (this.r != i2) {
            this.r = i2;
            v.e(this.f8779a);
        }
    }

    public int getTabIndicatorGravity() {
        return this.r;
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.u = z;
        v.e(this.f8779a);
    }

    public void setInlineLabel(boolean z) {
        if (this.t != z) {
            this.t = z;
            for (int i2 = 0; i2 < this.f8779a.getChildCount(); i2++) {
                View childAt = this.f8779a.getChildAt(i2);
                if (childAt instanceof h) {
                    ((h) childAt).c();
                }
            }
            h();
        }
    }

    public void setInlineLabelResource(int i2) {
        setInlineLabel(getResources().getBoolean(i2));
    }

    public void setUnboundedRipple(boolean z) {
        if (this.v != z) {
            this.v = z;
            for (int i2 = 0; i2 < this.f8779a.getChildCount(); i2++) {
                View childAt = this.f8779a.getChildAt(i2);
                if (childAt instanceof h) {
                    ((h) childAt).a(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i2) {
        setUnboundedRipple(getResources().getBoolean(i2));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.g != colorStateList) {
            this.g = colorStateList;
            e();
        }
    }

    public ColorStateList getTabTextColors() {
        return this.g;
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.h != colorStateList) {
            this.h = colorStateList;
            e();
        }
    }

    public void setTabIconTintResource(int i2) {
        setTabIconTint(androidx.appcompat.a.a.a.a(getContext(), i2));
    }

    public ColorStateList getTabIconTint() {
        return this.h;
    }

    public ColorStateList getTabRippleColor() {
        return this.i;
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.i != colorStateList) {
            this.i = colorStateList;
            for (int i2 = 0; i2 < this.f8779a.getChildCount(); i2++) {
                View childAt = this.f8779a.getChildAt(i2);
                if (childAt instanceof h) {
                    ((h) childAt).a(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i2) {
        setTabRippleColor(androidx.appcompat.a.a.a.a(getContext(), i2));
    }

    public Drawable getTabSelectedIndicator() {
        return this.j;
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.j != drawable) {
            this.j = drawable;
            v.e(this.f8779a);
        }
    }

    public void setSelectedTabIndicator(int i2) {
        if (i2 != 0) {
            setSelectedTabIndicator(androidx.appcompat.a.a.a.b(getContext(), i2));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    public void setupWithViewPager(ViewPager viewPager) {
        a(viewPager, true);
    }

    public void a(ViewPager viewPager, boolean z) {
        a(viewPager, z, false);
    }

    private void a(ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.w;
        if (viewPager2 != null) {
            g gVar = this.M;
            if (gVar != null) {
                viewPager2.b(gVar);
            }
            a aVar = this.N;
            if (aVar != null) {
                this.w.b(aVar);
            }
        }
        b bVar = this.I;
        if (bVar != null) {
            b(bVar);
            this.I = null;
        }
        if (viewPager != null) {
            this.w = viewPager;
            if (this.M == null) {
                this.M = new g(this);
            }
            this.M.a();
            viewPager.a(this.M);
            i iVar = new i(viewPager);
            this.I = iVar;
            a((b) iVar);
            androidx.viewpager.widget.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                a(adapter, z);
            }
            if (this.N == null) {
                this.N = new a();
            }
            this.N.a(z);
            viewPager.a(this.N);
            a(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.w = null;
            a((androidx.viewpager.widget.a) null, false);
        }
        this.O = z2;
    }

    @Deprecated
    public void setTabsFromPagerAdapter(androidx.viewpager.widget.a aVar) {
        a(aVar, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.google.android.material.q.h.a(this);
        if (this.w == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                a((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.O) {
            setupWithViewPager(null);
            this.O = false;
        }
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f8779a.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    void a(androidx.viewpager.widget.a aVar, boolean z) {
        DataSetObserver dataSetObserver;
        androidx.viewpager.widget.a aVar2 = this.K;
        if (aVar2 != null && (dataSetObserver = this.L) != null) {
            aVar2.b(dataSetObserver);
        }
        this.K = aVar;
        if (z && aVar != null) {
            if (this.L == null) {
                this.L = new d();
            }
            aVar.a(this.L);
        }
        d();
    }

    void d() {
        int currentItem;
        c();
        androidx.viewpager.widget.a aVar = this.K;
        if (aVar != null) {
            int iB = aVar.b();
            for (int i2 = 0; i2 < iB; i2++) {
                a(a().a(this.K.b(i2)), false);
            }
            ViewPager viewPager = this.w;
            if (viewPager == null || iB <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            c(a(currentItem));
        }
    }

    private void e() {
        int size = this.z.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.z.get(i2).h();
        }
    }

    private h d(f fVar) {
        e.a<h> aVar = this.P;
        h hVarA = aVar != null ? aVar.a() : null;
        if (hVarA == null) {
            hVarA = new h(getContext());
        }
        hVarA.setTab(fVar);
        hVarA.setFocusable(true);
        hVarA.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(fVar.f)) {
            hVarA.setContentDescription(fVar.e);
        } else {
            hVarA.setContentDescription(fVar.f);
        }
        return hVarA;
    }

    private void a(f fVar, int i2) {
        fVar.b(i2);
        this.z.add(i2, fVar);
        int size = this.z.size();
        while (true) {
            i2++;
            if (i2 >= size) {
                return;
            } else {
                this.z.get(i2).b(i2);
            }
        }
    }

    private void e(f fVar) {
        h hVar = fVar.f8797b;
        hVar.setSelected(false);
        hVar.setActivated(false);
        this.f8779a.addView(hVar, fVar.c(), f());
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i2) {
        a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        a(view);
    }

    private void a(View view) {
        if (view instanceof com.google.android.material.tabs.a) {
            a((com.google.android.material.tabs.a) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    private LinearLayout.LayoutParams f() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        a(layoutParams);
        return layoutParams;
    }

    private void a(LinearLayout.LayoutParams layoutParams) {
        if (this.s == 1 && this.p == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        com.google.android.material.q.h.a(this, f2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        androidx.core.g.a.c.a(accessibilityNodeInfo).a(c.b.a(1, getTabCount(), false, 1));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i2 = 0; i2 < this.f8779a.getChildCount(); i2++) {
            View childAt = this.f8779a.getChildAt(i2);
            if (childAt instanceof h) {
                ((h) childAt).a(canvas);
            }
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = com.google.android.material.internal.l.a(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            r4 = 0
            r5 = 1
            if (r1 == r2) goto L2e
            if (r1 == 0) goto L1f
            goto L41
        L1f:
            int r8 = r6.getPaddingTop()
            int r0 = r0 + r8
            int r8 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            goto L41
        L2e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L41
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L41
            android.view.View r1 = r6.getChildAt(r4)
            r1.setMinimumHeight(r0)
        L41:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L5f
            int r1 = r6.D
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = com.google.android.material.internal.l.a(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.o = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto Lad
            android.view.View r7 = r6.getChildAt(r4)
            int r0 = r6.s
            if (r0 == 0) goto L82
            if (r0 == r5) goto L76
            r1 = 2
            if (r0 == r1) goto L82
            goto L8d
        L76:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto L8d
        L80:
            r4 = 1
            goto L8d
        L82:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto L8d
            goto L80
        L8d:
            if (r4 == 0) goto Lad
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r0 = r0 + r1
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            int r1 = r1.height
            int r8 = getChildMeasureSpec(r8, r0, r1)
            int r0 = r6.getMeasuredWidth()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            r7.measure(r0, r8)
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    private void b(int i2) {
        h hVar = (h) this.f8779a.getChildAt(i2);
        this.f8779a.removeViewAt(i2);
        if (hVar != null) {
            hVar.a();
            this.P.a(hVar);
        }
        requestLayout();
    }

    private void c(int i2) {
        if (i2 == -1) {
            return;
        }
        if (getWindowToken() == null || !v.z(this) || this.f8779a.a()) {
            a(i2, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iA = a(i2, 0.0f);
        if (scrollX != iA) {
            g();
            this.J.setIntValues(scrollX, iA);
            this.J.start();
        }
        this.f8779a.b(i2, this.q);
    }

    private void g() {
        if (this.J == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.J = valueAnimator;
            valueAnimator.setInterpolator(com.google.android.material.a.a.f8237b);
            this.J.setDuration(this.q);
            this.J.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.tabs.TabLayout.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    TabLayout.this.scrollTo(((Integer) valueAnimator2.getAnimatedValue()).intValue(), 0);
                }
            });
        }
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        g();
        this.J.addListener(animatorListener);
    }

    private void setSelectedTabView(int i2) {
        int childCount = this.f8779a.getChildCount();
        if (i2 < childCount) {
            int i3 = 0;
            while (i3 < childCount) {
                View childAt = this.f8779a.getChildAt(i3);
                boolean z = true;
                childAt.setSelected(i3 == i2);
                if (i3 != i2) {
                    z = false;
                }
                childAt.setActivated(z);
                i3++;
            }
        }
    }

    public void c(f fVar) {
        b(fVar, true);
    }

    public void b(f fVar, boolean z) {
        f fVar2 = this.A;
        if (fVar2 == fVar) {
            if (fVar2 != null) {
                h(fVar);
                c(fVar.c());
                return;
            }
            return;
        }
        int iC = fVar != null ? fVar.c() : -1;
        if (z) {
            if ((fVar2 == null || fVar2.c() == -1) && iC != -1) {
                a(iC, 0.0f, true);
            } else {
                c(iC);
            }
            if (iC != -1) {
                setSelectedTabView(iC);
            }
        }
        this.A = fVar;
        if (fVar2 != null) {
            g(fVar2);
        }
        if (fVar != null) {
            f(fVar);
        }
    }

    private void f(f fVar) {
        for (int size = this.H.size() - 1; size >= 0; size--) {
            this.H.get(size).a(fVar);
        }
    }

    private void g(f fVar) {
        for (int size = this.H.size() - 1; size >= 0; size--) {
            this.H.get(size).b(fVar);
        }
    }

    private void h(f fVar) {
        for (int size = this.H.size() - 1; size >= 0; size--) {
            this.H.get(size).c(fVar);
        }
    }

    private int a(int i2, float f2) {
        int i3 = this.s;
        if (i3 != 0 && i3 != 2) {
            return 0;
        }
        View childAt = this.f8779a.getChildAt(i2);
        int i4 = i2 + 1;
        View childAt2 = i4 < this.f8779a.getChildCount() ? this.f8779a.getChildAt(i4) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i5 = (int) ((width + width2) * 0.5f * f2);
        return v.g(this) == 0 ? left + i5 : left - i5;
    }

    private void h() {
        int i2 = this.s;
        v.a(this.f8779a, (i2 == 0 || i2 == 2) ? Math.max(0, this.F - this.f8780b) : 0, 0, 0, 0);
        int i3 = this.s;
        if (i3 == 0) {
            d(this.p);
        } else if (i3 == 1 || i3 == 2) {
            if (this.p == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f8779a.setGravity(1);
        }
        a(true);
    }

    private void d(int i2) {
        if (i2 == 0) {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        } else if (i2 == 1) {
            this.f8779a.setGravity(1);
            return;
        } else if (i2 != 2) {
            return;
        }
        this.f8779a.setGravity(8388611);
    }

    void a(boolean z) {
        for (int i2 = 0; i2 < this.f8779a.getChildCount(); i2++) {
            View childAt = this.f8779a.getChildAt(i2);
            childAt.setMinimumWidth(getTabMinWidth());
            a((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TabLayout f8796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h f8797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f8798c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Drawable f8799d;
        private CharSequence e;
        private CharSequence f;
        private View h;
        private int g = -1;
        private int i = 1;

        public View a() {
            return this.h;
        }

        public f a(View view) {
            this.h = view;
            h();
            return this;
        }

        public f a(int i) {
            return a(LayoutInflater.from(this.f8797b.getContext()).inflate(i, (ViewGroup) this.f8797b, false));
        }

        public Drawable b() {
            return this.f8799d;
        }

        public int c() {
            return this.g;
        }

        void b(int i) {
            this.g = i;
        }

        public CharSequence d() {
            return this.e;
        }

        public f a(Drawable drawable) {
            this.f8799d = drawable;
            if (this.f8796a.p == 1 || this.f8796a.s == 2) {
                this.f8796a.a(true);
            }
            h();
            if (com.google.android.material.b.b.f8308a && this.f8797b.i() && this.f8797b.f.isVisible()) {
                this.f8797b.invalidate();
            }
            return this;
        }

        public f a(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f) && !TextUtils.isEmpty(charSequence)) {
                this.f8797b.setContentDescription(charSequence);
            }
            this.e = charSequence;
            h();
            return this;
        }

        public int e() {
            return this.i;
        }

        public void f() {
            TabLayout tabLayout = this.f8796a;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.c(this);
        }

        public boolean g() {
            TabLayout tabLayout = this.f8796a;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.g;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public f b(CharSequence charSequence) {
            this.f = charSequence;
            h();
            return this;
        }

        void h() {
            h hVar = this.f8797b;
            if (hVar != null) {
                hVar.b();
            }
        }

        void i() {
            this.f8796a = null;
            this.f8797b = null;
            this.f8798c = null;
            this.f8799d = null;
            this.e = null;
            this.f = null;
            this.g = -1;
            this.h = null;
        }
    }

    public final class h extends LinearLayout {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f f8804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f8805c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ImageView f8806d;
        private View e;
        private com.google.android.material.b.a f;
        private View g;
        private TextView h;
        private ImageView i;
        private Drawable j;
        private int k;

        public h(Context context) {
            super(context);
            this.k = 2;
            a(context);
            v.a(this, TabLayout.this.f8780b, TabLayout.this.f8781c, TabLayout.this.f8782d, TabLayout.this.e);
            setGravity(17);
            setOrientation(!TabLayout.this.t ? 1 : 0);
            setClickable(true);
            v.a(this, t.a(getContext(), 1002));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Context context) {
            if (TabLayout.this.n != 0) {
                Drawable drawableB = androidx.appcompat.a.a.a.b(context, TabLayout.this.n);
                this.j = drawableB;
                if (drawableB != null && drawableB.isStateful()) {
                    this.j.setState(getDrawableState());
                }
            } else {
                this.j = null;
            }
            Drawable gradientDrawable = new GradientDrawable();
            ((GradientDrawable) gradientDrawable).setColor(0);
            if (TabLayout.this.i != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListA = com.google.android.material.o.b.a(TabLayout.this.i);
                if (Build.VERSION.SDK_INT >= 21) {
                    if (TabLayout.this.v) {
                        gradientDrawable = null;
                    }
                    gradientDrawable = new RippleDrawable(colorStateListA, gradientDrawable, TabLayout.this.v ? null : gradientDrawable2);
                } else {
                    Drawable drawableG = androidx.core.graphics.drawable.a.g(gradientDrawable2);
                    androidx.core.graphics.drawable.a.a(drawableG, colorStateListA);
                    gradientDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, drawableG});
                }
            }
            v.a(this, gradientDrawable);
            TabLayout.this.invalidate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Canvas canvas) {
            Drawable drawable = this.j;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.j.draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.j;
            boolean state = false;
            if (drawable != null && drawable.isStateful()) {
                state = false | this.j.setState(drawableState);
            }
            if (state) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f8804b == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.f8804b.f();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z && Build.VERSION.SDK_INT < 16) {
                sendAccessibilityEvent(4);
            }
            TextView textView = this.f8805c;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.f8806d;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.g;
            if (view != null) {
                view.setSelected(z);
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            com.google.android.material.b.a aVar = this.f;
            if (aVar != null && aVar.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.f.f()));
            }
            androidx.core.g.a.c cVarA = androidx.core.g.a.c.a(accessibilityNodeInfo);
            cVarA.b(c.C0046c.a(0, 1, this.f8804b.c(), 1, false, isSelected()));
            if (isSelected()) {
                cVarA.g(false);
                cVarA.b(c.a.e);
            }
            cVarA.i("Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(TabLayout.this.o, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.f8805c != null) {
                float f = TabLayout.this.l;
                int i3 = this.k;
                ImageView imageView = this.f8806d;
                boolean z = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f8805c;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = TabLayout.this.m;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.f8805c.getTextSize();
                int lineCount = this.f8805c.getLineCount();
                int iA = androidx.core.widget.i.a(this.f8805c);
                if (f != textSize || (iA >= 0 && i3 != iA)) {
                    if (TabLayout.this.s == 1 && f > textSize && lineCount == 1 && ((layout = this.f8805c.getLayout()) == null || a(layout, 0, f) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        z = false;
                    }
                    if (z) {
                        this.f8805c.setTextSize(0, f);
                        this.f8805c.setMaxLines(i3);
                        super.onMeasure(i, i2);
                    }
                }
            }
        }

        void setTab(f fVar) {
            if (fVar != this.f8804b) {
                this.f8804b = fVar;
                b();
            }
        }

        void a() {
            setTab(null);
            setSelected(false);
        }

        final void b() {
            f fVar = this.f8804b;
            Drawable drawableMutate = null;
            View viewA = fVar != null ? fVar.a() : null;
            if (viewA != null) {
                ViewParent parent = viewA.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewA);
                    }
                    addView(viewA);
                }
                this.g = viewA;
                TextView textView = this.f8805c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f8806d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f8806d.setImageDrawable(null);
                }
                TextView textView2 = (TextView) viewA.findViewById(R.id.text1);
                this.h = textView2;
                if (textView2 != null) {
                    this.k = androidx.core.widget.i.a(textView2);
                }
                this.i = (ImageView) viewA.findViewById(R.id.icon);
            } else {
                View view = this.g;
                if (view != null) {
                    removeView(view);
                    this.g = null;
                }
                this.h = null;
                this.i = null;
            }
            if (this.g == null) {
                if (this.f8806d == null) {
                    d();
                }
                if (fVar != null && fVar.b() != null) {
                    drawableMutate = androidx.core.graphics.drawable.a.g(fVar.b()).mutate();
                }
                if (drawableMutate != null) {
                    androidx.core.graphics.drawable.a.a(drawableMutate, TabLayout.this.h);
                    if (TabLayout.this.k != null) {
                        androidx.core.graphics.drawable.a.a(drawableMutate, TabLayout.this.k);
                    }
                }
                if (this.f8805c == null) {
                    e();
                    this.k = androidx.core.widget.i.a(this.f8805c);
                }
                androidx.core.widget.i.a(this.f8805c, TabLayout.this.f);
                if (TabLayout.this.g != null) {
                    this.f8805c.setTextColor(TabLayout.this.g);
                }
                a(this.f8805c, this.f8806d);
                g();
                a(this.f8806d);
                a(this.f8805c);
            } else {
                TextView textView3 = this.h;
                if (textView3 != null || this.i != null) {
                    a(textView3, this.i);
                }
            }
            if (fVar != null && !TextUtils.isEmpty(fVar.f)) {
                setContentDescription(fVar.f);
            }
            setSelected(fVar != null && fVar.g());
        }

        private void d() {
            ViewGroup viewGroup;
            if (com.google.android.material.b.b.f8308a) {
                FrameLayout frameLayoutF = f();
                addView(frameLayoutF, 0);
                viewGroup = frameLayoutF;
            } else {
                viewGroup = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(a.h.e, viewGroup, false);
            this.f8806d = imageView;
            viewGroup.addView(imageView, 0);
        }

        private void e() {
            ViewGroup viewGroup;
            if (com.google.android.material.b.b.f8308a) {
                FrameLayout frameLayoutF = f();
                addView(frameLayoutF);
                viewGroup = frameLayoutF;
            } else {
                viewGroup = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(a.h.f, viewGroup, false);
            this.f8805c = textView;
            viewGroup.addView(textView);
        }

        private FrameLayout f() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        private com.google.android.material.b.a getOrCreateBadge() {
            if (this.f == null) {
                this.f = com.google.android.material.b.a.a(getContext());
            }
            g();
            com.google.android.material.b.a aVar = this.f;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        private com.google.android.material.b.a getBadge() {
            return this.f;
        }

        private void a(final View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.material.tabs.TabLayout.h.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    if (view.getVisibility() == 0) {
                        h.this.c(view);
                    }
                }
            });
        }

        private void g() {
            f fVar;
            f fVar2;
            if (i()) {
                if (this.g != null) {
                    h();
                    return;
                }
                if (this.f8806d != null && (fVar2 = this.f8804b) != null && fVar2.b() != null) {
                    View view = this.e;
                    ImageView imageView = this.f8806d;
                    if (view != imageView) {
                        h();
                        b(this.f8806d);
                        return;
                    } else {
                        c(imageView);
                        return;
                    }
                }
                if (this.f8805c != null && (fVar = this.f8804b) != null && fVar.e() == 1) {
                    View view2 = this.e;
                    TextView textView = this.f8805c;
                    if (view2 != textView) {
                        h();
                        b(this.f8805c);
                        return;
                    } else {
                        c(textView);
                        return;
                    }
                }
                h();
            }
        }

        private void b(View view) {
            if (i() && view != null) {
                a(false);
                com.google.android.material.b.b.a(this.f, view, d(view));
                this.e = view;
            }
        }

        private void h() {
            if (i()) {
                a(true);
                View view = this.e;
                if (view != null) {
                    com.google.android.material.b.b.b(this.f, view, d(view));
                    this.e = null;
                }
            }
        }

        private void a(boolean z) {
            setClipChildren(z);
            setClipToPadding(z);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z);
                viewGroup.setClipToPadding(z);
            }
        }

        final void c() {
            setOrientation(!TabLayout.this.t ? 1 : 0);
            TextView textView = this.h;
            if (textView != null || this.i != null) {
                a(textView, this.i);
            } else {
                a(this.f8805c, this.f8806d);
            }
        }

        private void a(TextView textView, ImageView imageView) {
            f fVar = this.f8804b;
            Drawable drawableMutate = (fVar == null || fVar.b() == null) ? null : androidx.core.graphics.drawable.a.g(this.f8804b.b()).mutate();
            f fVar2 = this.f8804b;
            CharSequence charSequenceD = fVar2 != null ? fVar2.d() : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(charSequenceD);
            if (textView != null) {
                if (z) {
                    textView.setText(charSequenceD);
                    if (this.f8804b.i == 1) {
                        textView.setVisibility(0);
                    } else {
                        textView.setVisibility(8);
                    }
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iA = (z && imageView.getVisibility() == 0) ? (int) l.a(getContext(), 8) : 0;
                if (TabLayout.this.t) {
                    if (iA != androidx.core.g.g.b(marginLayoutParams)) {
                        androidx.core.g.g.b(marginLayoutParams, iA);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iA != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iA;
                    androidx.core.g.g.b(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            f fVar3 = this.f8804b;
            au.a(this, z ? null : fVar3 != null ? fVar3.f : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(View view) {
            if (i() && view == this.e) {
                com.google.android.material.b.b.c(this.f, view, d(view));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean i() {
            return this.f != null;
        }

        private FrameLayout d(View view) {
            if ((view == this.f8806d || view == this.f8805c) && com.google.android.material.b.b.f8308a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getContentWidth() {
            View[] viewArr = {this.f8805c, this.f8806d, this.g};
            int iMax = 0;
            int iMin = 0;
            boolean z = false;
            for (int i = 0; i < 3; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z ? Math.max(iMax, view.getRight()) : view.getRight();
                    z = true;
                }
            }
            return iMax - iMin;
        }

        public f getTab() {
            return this.f8804b;
        }

        private float a(Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }
    }

    class e extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f8788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8790d;
        ValueAnimator e;
        private int g;
        private final Paint h;
        private final GradientDrawable i;
        private int j;
        private int k;
        private int l;

        e(Context context) {
            super(context);
            this.f8787a = -1;
            this.j = -1;
            this.f8789c = -1;
            this.f8790d = -1;
            this.k = -1;
            this.l = -1;
            setWillNotDraw(false);
            this.h = new Paint();
            this.i = new GradientDrawable();
        }

        void a(int i) {
            if (this.h.getColor() != i) {
                this.h.setColor(i);
                v.e(this);
            }
        }

        void b(int i) {
            if (this.g != i) {
                this.g = i;
                v.e(this);
            }
        }

        boolean a() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (getChildAt(i).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        void a(int i, float f) {
            ValueAnimator valueAnimator = this.e;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.e.cancel();
            }
            this.f8787a = i;
            this.f8788b = f;
            b();
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
            if (Build.VERSION.SDK_INT >= 23 || this.j == i) {
                return;
            }
            requestLayout();
            this.j = i;
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) != 1073741824) {
                return;
            }
            boolean z = true;
            if (TabLayout.this.p == 1 || TabLayout.this.s == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) l.a(getContext(), 16)) * 2)) {
                    boolean z2 = false;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i4).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z2 = true;
                        }
                    }
                    z = z2;
                } else {
                    TabLayout.this.p = 0;
                    TabLayout.this.a(false);
                }
                if (z) {
                    super.onMeasure(i, i2);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.e;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                a(false, this.f8787a, -1);
            } else {
                b();
            }
        }

        private void b() {
            int left;
            int right;
            View childAt = getChildAt(this.f8787a);
            if (childAt == null || childAt.getWidth() <= 0) {
                left = -1;
                right = -1;
            } else {
                left = childAt.getLeft();
                right = childAt.getRight();
                if (!TabLayout.this.u && (childAt instanceof h)) {
                    a((h) childAt, TabLayout.this.B);
                    left = (int) TabLayout.this.B.left;
                    right = (int) TabLayout.this.B.right;
                }
                if (this.f8788b > 0.0f && this.f8787a < getChildCount() - 1) {
                    View childAt2 = getChildAt(this.f8787a + 1);
                    int left2 = childAt2.getLeft();
                    int right2 = childAt2.getRight();
                    if (!TabLayout.this.u && (childAt2 instanceof h)) {
                        a((h) childAt2, TabLayout.this.B);
                        left2 = (int) TabLayout.this.B.left;
                        right2 = (int) TabLayout.this.B.right;
                    }
                    float f = this.f8788b;
                    left = (int) ((left2 * f) + ((1.0f - f) * left));
                    right = (int) ((right2 * f) + ((1.0f - f) * right));
                }
            }
            a(left, right);
        }

        void a(int i, int i2) {
            if (i == this.f8789c && i2 == this.f8790d) {
                return;
            }
            this.f8789c = i;
            this.f8790d = i2;
            v.e(this);
        }

        void b(int i, int i2) {
            ValueAnimator valueAnimator = this.e;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.e.cancel();
            }
            a(true, i, i2);
        }

        private void a(boolean z, final int i, int i2) {
            View childAt = getChildAt(i);
            if (childAt == null) {
                b();
                return;
            }
            final int left = childAt.getLeft();
            final int right = childAt.getRight();
            if (!TabLayout.this.u && (childAt instanceof h)) {
                a((h) childAt, TabLayout.this.B);
                left = (int) TabLayout.this.B.left;
                right = (int) TabLayout.this.B.right;
            }
            int i3 = this.f8789c;
            int i4 = this.f8790d;
            if (i3 == left && i4 == right) {
                return;
            }
            if (z) {
                this.k = i3;
                this.l = i4;
            }
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.tabs.TabLayout.e.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    e eVar = e.this;
                    eVar.a(com.google.android.material.a.a.a(eVar.k, left, animatedFraction), com.google.android.material.a.a.a(e.this.l, right, animatedFraction));
                }
            };
            if (z) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.e = valueAnimator;
                valueAnimator.setInterpolator(com.google.android.material.a.a.f8237b);
                valueAnimator.setDuration(i2);
                valueAnimator.setFloatValues(0.0f, 1.0f);
                valueAnimator.addUpdateListener(animatorUpdateListener);
                valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.tabs.TabLayout.e.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        e.this.f8787a = i;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        e.this.f8787a = i;
                        e.this.f8788b = 0.0f;
                    }
                });
                valueAnimator.start();
                return;
            }
            this.e.removeAllUpdateListeners();
            this.e.addUpdateListener(animatorUpdateListener);
        }

        private void a(h hVar, RectF rectF) {
            int contentWidth = hVar.getContentWidth();
            int iA = (int) l.a(getContext(), 24);
            if (contentWidth < iA) {
                contentWidth = iA;
            }
            int left = (hVar.getLeft() + hVar.getRight()) / 2;
            int i = contentWidth / 2;
            rectF.set(left - i, 0.0f, left + i, 0.0f);
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int height = 0;
            int intrinsicHeight = TabLayout.this.j != null ? TabLayout.this.j.getIntrinsicHeight() : 0;
            int i = this.g;
            if (i >= 0) {
                intrinsicHeight = i;
            }
            int i2 = TabLayout.this.r;
            if (i2 == 0) {
                height = getHeight() - intrinsicHeight;
                intrinsicHeight = getHeight();
            } else if (i2 == 1) {
                height = (getHeight() - intrinsicHeight) / 2;
                intrinsicHeight = (getHeight() + intrinsicHeight) / 2;
            } else if (i2 != 2) {
                intrinsicHeight = i2 != 3 ? 0 : getHeight();
            }
            int i3 = this.f8789c;
            if (i3 >= 0 && this.f8790d > i3) {
                Drawable drawableMutate = androidx.core.graphics.drawable.a.g(TabLayout.this.j != null ? TabLayout.this.j : this.i).mutate();
                drawableMutate.setBounds(this.f8789c, height, this.f8790d, intrinsicHeight);
                if (this.h != null) {
                    if (Build.VERSION.SDK_INT == 21) {
                        drawableMutate.setColorFilter(this.h.getColor(), PorterDuff.Mode.SRC_IN);
                    } else {
                        androidx.core.graphics.drawable.a.a(drawableMutate, this.h.getColor());
                    }
                }
                drawableMutate.draw(canvas);
            }
            super.draw(canvas);
        }
    }

    private static ColorStateList a(int i2, int i3) {
        return new ColorStateList(new int[][]{SELECTED_STATE_SET, EMPTY_STATE_SET}, new int[]{i3, i2});
    }

    private int getDefaultHeight() {
        int size = this.z.size();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                f fVar = this.z.get(i2);
                if (fVar != null && fVar.b() != null && !TextUtils.isEmpty(fVar.d())) {
                    z = true;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        return (!z || this.t) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i2 = this.C;
        if (i2 != -1) {
            return i2;
        }
        int i3 = this.s;
        if (i3 == 0 || i3 == 2) {
            return this.E;
        }
        return 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    int getTabMaxWidth() {
        return this.o;
    }

    public static class g implements ViewPager.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<TabLayout> f8800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f8802c;

        public g(TabLayout tabLayout) {
            this.f8800a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.f
        public void b(int i) {
            this.f8801b = this.f8802c;
            this.f8802c = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.f
        public void a(int i, float f, int i2) {
            TabLayout tabLayout = this.f8800a.get();
            if (tabLayout != null) {
                int i3 = this.f8802c;
                tabLayout.a(i, f, i3 != 2 || this.f8801b == 1, (i3 == 2 && this.f8801b == 0) ? false : true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.f
        public void a(int i) {
            TabLayout tabLayout = this.f8800a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i || i >= tabLayout.getTabCount()) {
                return;
            }
            int i2 = this.f8802c;
            tabLayout.b(tabLayout.a(i), i2 == 0 || (i2 == 2 && this.f8801b == 0));
        }

        void a() {
            this.f8802c = 0;
            this.f8801b = 0;
        }
    }

    public static class i implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewPager f8809a;

        @Override // com.google.android.material.tabs.TabLayout.b
        public void b(f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.b
        public void c(f fVar) {
        }

        public i(ViewPager viewPager) {
            this.f8809a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.b
        public void a(f fVar) {
            this.f8809a.setCurrentItem(fVar.c());
        }
    }

    private class d extends DataSetObserver {
        d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.d();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.d();
        }
    }

    private class a implements ViewPager.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f8785b;

        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.e
        public void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
            if (TabLayout.this.w == viewPager) {
                TabLayout.this.a(aVar2, this.f8785b);
            }
        }

        void a(boolean z) {
            this.f8785b = z;
        }
    }
}
