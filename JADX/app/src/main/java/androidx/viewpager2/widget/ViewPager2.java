package androidx.viewpager2.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.g.a.c;
import androidx.core.g.a.f;
import androidx.core.g.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import androidx.viewpager2.a;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f3350a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f3351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f3352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    RecyclerView f3353d;
    androidx.viewpager2.widget.e e;
    a f;
    private final Rect g;
    private final Rect h;
    private androidx.viewpager2.widget.b i;
    private RecyclerView.c j;
    private LinearLayoutManager k;
    private int l;
    private Parcelable m;
    private l n;
    private androidx.viewpager2.widget.b o;
    private androidx.viewpager2.widget.c p;
    private androidx.viewpager2.widget.d q;
    private RecyclerView.f r;
    private boolean s;
    private boolean t;
    private int u;

    public static abstract class e {
        public void a(int i) {
        }

        public void a(int i, float f, int i2) {
        }

        public void b(int i) {
        }
    }

    public interface g {
        void a(View view, float f);
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = new Rect();
        this.h = new Rect();
        this.i = new androidx.viewpager2.widget.b(3);
        this.f3352c = false;
        this.j = new c() { // from class: androidx.viewpager2.widget.ViewPager2.1
            @Override // androidx.viewpager2.widget.ViewPager2.c, androidx.recyclerview.widget.RecyclerView.c
            public void a() {
                ViewPager2.this.f3352c = true;
                ViewPager2.this.e.a();
            }
        };
        this.l = -1;
        this.r = null;
        this.s = false;
        this.t = true;
        this.u = -1;
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        this.f = f3350a ? new f() : new b();
        i iVar = new i(context);
        this.f3353d = iVar;
        iVar.setId(v.a());
        this.f3353d.setDescendantFocusability(131072);
        d dVar = new d(context);
        this.k = dVar;
        this.f3353d.setLayoutManager(dVar);
        this.f3353d.setScrollingTouchSlop(1);
        b(context, attributeSet);
        this.f3353d.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f3353d.a(f());
        androidx.viewpager2.widget.e eVar = new androidx.viewpager2.widget.e(this);
        this.e = eVar;
        this.p = new androidx.viewpager2.widget.c(this, eVar, this.f3353d);
        h hVar = new h();
        this.n = hVar;
        hVar.a(this.f3353d);
        this.f3353d.a(this.e);
        androidx.viewpager2.widget.b bVar = new androidx.viewpager2.widget.b(3);
        this.o = bVar;
        this.e.a(bVar);
        e eVar2 = new e() { // from class: androidx.viewpager2.widget.ViewPager2.2
            @Override // androidx.viewpager2.widget.ViewPager2.e
            public void b(int i2) {
                if (ViewPager2.this.f3351b != i2) {
                    ViewPager2.this.f3351b = i2;
                    ViewPager2.this.f.e();
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.e
            public void a(int i2) {
                if (i2 == 0) {
                    ViewPager2.this.a();
                }
            }
        };
        e eVar3 = new e() { // from class: androidx.viewpager2.widget.ViewPager2.3
            @Override // androidx.viewpager2.widget.ViewPager2.e
            public void b(int i2) {
                ViewPager2.this.clearFocus();
                if (ViewPager2.this.hasFocus()) {
                    ViewPager2.this.f3353d.requestFocus(2);
                }
            }
        };
        this.o.a(eVar2);
        this.o.a(eVar3);
        this.f.a(this.o, this.f3353d);
        this.o.a(this.i);
        androidx.viewpager2.widget.d dVar2 = new androidx.viewpager2.widget.d(this.k);
        this.q = dVar2;
        this.o.a(dVar2);
        RecyclerView recyclerView = this.f3353d;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    private RecyclerView.k f() {
        return new RecyclerView.k() { // from class: androidx.viewpager2.widget.ViewPager2.4
            @Override // androidx.recyclerview.widget.RecyclerView.k
            public void b(View view) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.k
            public void a(View view) {
                RecyclerView.j jVar = (RecyclerView.j) view.getLayoutParams();
                if (jVar.width != -1 || jVar.height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (this.f.a()) {
            return this.f.b();
        }
        return super.getAccessibilityClassName();
    }

    private void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.C0081a.g);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, a.C0081a.g, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(a.C0081a.h, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        j jVar = new j(super.onSaveInstanceState());
        jVar.f3368a = this.f3353d.getId();
        int i2 = this.l;
        if (i2 == -1) {
            i2 = this.f3351b;
        }
        jVar.f3369b = i2;
        Parcelable parcelable = this.m;
        if (parcelable != null) {
            jVar.f3370c = parcelable;
        } else {
            Object adapter = this.f3353d.getAdapter();
            if (adapter instanceof androidx.viewpager2.adapter.c) {
                jVar.f3370c = ((androidx.viewpager2.adapter.c) adapter).c();
            }
        }
        return jVar;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof j)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        j jVar = (j) parcelable;
        super.onRestoreInstanceState(jVar.getSuperState());
        this.l = jVar.f3369b;
        this.m = jVar.f3370c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void g() {
        RecyclerView.a adapter;
        if (this.l == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.m;
        if (parcelable != null) {
            if (adapter instanceof androidx.viewpager2.adapter.c) {
                ((androidx.viewpager2.adapter.c) adapter).a(parcelable);
            }
            this.m = null;
        }
        int iMax = Math.max(0, Math.min(this.l, adapter.getItemCount() - 1));
        this.f3351b = iMax;
        this.l = -1;
        this.f3353d.a(iMax);
        this.f.c();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof j) {
            int i2 = ((j) parcelable).f3368a;
            sparseArray.put(this.f3353d.getId(), sparseArray.get(i2));
            sparseArray.remove(i2);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        g();
    }

    static class j extends View.BaseSavedState {
        public static final Parcelable.Creator<j> CREATOR = new Parcelable.ClassLoaderCreator<j>() { // from class: androidx.viewpager2.widget.ViewPager2.j.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public j createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new j(parcel, classLoader) : new j(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public j createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public j[] newArray(int i) {
                return new j[i];
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Parcelable f3370c;

        j(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            a(parcel, classLoader);
        }

        j(Parcel parcel) {
            super(parcel);
            a(parcel, null);
        }

        j(Parcelable parcelable) {
            super(parcelable);
        }

        private void a(Parcel parcel, ClassLoader classLoader) {
            this.f3368a = parcel.readInt();
            this.f3369b = parcel.readInt();
            this.f3370c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f3368a);
            parcel.writeInt(this.f3369b);
            parcel.writeParcelable(this.f3370c, i);
        }
    }

    public void setAdapter(RecyclerView.a aVar) {
        RecyclerView.a adapter = this.f3353d.getAdapter();
        this.f.b((RecyclerView.a<?>) adapter);
        b((RecyclerView.a<?>) adapter);
        this.f3353d.setAdapter(aVar);
        this.f3351b = 0;
        g();
        this.f.a((RecyclerView.a<?>) aVar);
        a((RecyclerView.a<?>) aVar);
    }

    private void a(RecyclerView.a<?> aVar) {
        if (aVar != null) {
            aVar.registerAdapterDataObserver(this.j);
        }
    }

    private void b(RecyclerView.a<?> aVar) {
        if (aVar != null) {
            aVar.unregisterAdapterDataObserver(this.j);
        }
    }

    public RecyclerView.a getAdapter() {
        return this.f3353d.getAdapter();
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(getClass().getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        measureChild(this.f3353d, i2, i3);
        int measuredWidth = this.f3353d.getMeasuredWidth();
        int measuredHeight = this.f3353d.getMeasuredHeight();
        int measuredState = this.f3353d.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i2, measuredState), resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i3, measuredState << 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = this.f3353d.getMeasuredWidth();
        int measuredHeight = this.f3353d.getMeasuredHeight();
        this.g.left = getPaddingLeft();
        this.g.right = (i4 - i2) - getPaddingRight();
        this.g.top = getPaddingTop();
        this.g.bottom = (i5 - i3) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.g, this.h);
        this.f3353d.layout(this.h.left, this.h.top, this.h.right, this.h.bottom);
        if (this.f3352c) {
            a();
        }
    }

    void a() {
        l lVar = this.n;
        if (lVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewA = lVar.a(this.k);
        if (viewA == null) {
            return;
        }
        int iD = this.k.d(viewA);
        if (iD != this.f3351b && getScrollState() == 0) {
            this.o.b(iD);
        }
        this.f3352c = false;
    }

    int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f3353d;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public void setOrientation(int i2) {
        this.k.b(i2);
        this.f.d();
    }

    public int getOrientation() {
        return this.k.h();
    }

    boolean b() {
        return this.k.v() == 1;
    }

    public void setCurrentItem(int i2) {
        a(i2, true);
    }

    public void a(int i2, boolean z) {
        if (c()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        b(i2, z);
    }

    void b(int i2, boolean z) {
        RecyclerView.a adapter = getAdapter();
        if (adapter == null) {
            if (this.l != -1) {
                this.l = Math.max(i2, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i2, 0), adapter.getItemCount() - 1);
        if (iMin == this.f3351b && this.e.c()) {
            return;
        }
        int i3 = this.f3351b;
        if (iMin == i3 && z) {
            return;
        }
        double dE = i3;
        this.f3351b = iMin;
        this.f.e();
        if (!this.e.c()) {
            dE = this.e.e();
        }
        this.e.a(iMin, z);
        if (!z) {
            this.f3353d.a(iMin);
            return;
        }
        double d2 = iMin;
        if (Math.abs(d2 - dE) > 3.0d) {
            this.f3353d.a(d2 > dE ? iMin - 3 : iMin + 3);
            RecyclerView recyclerView = this.f3353d;
            recyclerView.post(new k(iMin, recyclerView));
            return;
        }
        this.f3353d.c(iMin);
    }

    public int getCurrentItem() {
        return this.f3351b;
    }

    public int getScrollState() {
        return this.e.b();
    }

    public boolean c() {
        return this.p.a();
    }

    public void setUserInputEnabled(boolean z) {
        this.t = z;
        this.f.f();
    }

    public boolean d() {
        return this.t;
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1 && i2 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.u = i2;
        this.f3353d.requestLayout();
    }

    public int getOffscreenPageLimit() {
        return this.u;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i2) {
        return this.f3353d.canScrollHorizontally(i2);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i2) {
        return this.f3353d.canScrollVertically(i2);
    }

    public void a(e eVar) {
        this.i.a(eVar);
    }

    public void b(e eVar) {
        this.i.b(eVar);
    }

    public void setPageTransformer(g gVar) {
        if (gVar != null) {
            if (!this.s) {
                this.r = this.f3353d.getItemAnimator();
                this.s = true;
            }
            this.f3353d.setItemAnimator(null);
        } else if (this.s) {
            this.f3353d.setItemAnimator(this.r);
            this.r = null;
            this.s = false;
        }
        if (gVar == this.q.a()) {
            return;
        }
        this.q.a(gVar);
        e();
    }

    public void e() {
        if (this.q.a() == null) {
            return;
        }
        double dE = this.e.e();
        int i2 = (int) dE;
        float f2 = (float) (dE - ((double) i2));
        this.q.a(i2, f2, Math.round(getPageSize() * f2));
    }

    @Override // android.view.View
    public void setLayoutDirection(int i2) {
        super.setLayoutDirection(i2);
        this.f.g();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f.a(accessibilityNodeInfo);
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i2, Bundle bundle) {
        if (this.f.a(i2, bundle)) {
            return this.f.b(i2, bundle);
        }
        return super.performAccessibilityAction(i2, bundle);
    }

    private class i extends RecyclerView {
        i(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            if (ViewPager2.this.f.h()) {
                return ViewPager2.this.f.i();
            }
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f3351b);
            accessibilityEvent.setToIndex(ViewPager2.this.f3351b);
            ViewPager2.this.f.a(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.d() && super.onTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.d() && super.onInterceptTouchEvent(motionEvent);
        }
    }

    private class d extends LinearLayoutManager {
        @Override // androidx.recyclerview.widget.RecyclerView.i
        public boolean a(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            return false;
        }

        d(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public boolean a(RecyclerView.p pVar, RecyclerView.u uVar, int i, Bundle bundle) {
            if (ViewPager2.this.f.a(i)) {
                return ViewPager2.this.f.b(i);
            }
            return super.a(pVar, uVar, i, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a(RecyclerView.p pVar, RecyclerView.u uVar, androidx.core.g.a.c cVar) {
            super.a(pVar, uVar, cVar);
            ViewPager2.this.f.a(cVar);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void a(RecyclerView.u uVar, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.a(uVar, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }
    }

    private class h extends l {
        h() {
        }

        @Override // androidx.recyclerview.widget.l, androidx.recyclerview.widget.p
        public View a(RecyclerView.i iVar) {
            if (ViewPager2.this.c()) {
                return null;
            }
            return super.a(iVar);
        }
    }

    private static class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RecyclerView f3372b;

        k(int i, RecyclerView recyclerView) {
            this.f3371a = i;
            this.f3372b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3372b.c(this.f3371a);
        }
    }

    public int getItemDecorationCount() {
        return this.f3353d.getItemDecorationCount();
    }

    private abstract class a {
        void a(AccessibilityEvent accessibilityEvent) {
        }

        void a(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        void a(androidx.core.g.a.c cVar) {
        }

        void a(RecyclerView.a<?> aVar) {
        }

        void a(androidx.viewpager2.widget.b bVar, RecyclerView recyclerView) {
        }

        boolean a() {
            return false;
        }

        boolean a(int i) {
            return false;
        }

        boolean a(int i, Bundle bundle) {
            return false;
        }

        void b(RecyclerView.a<?> aVar) {
        }

        void c() {
        }

        void d() {
        }

        void e() {
        }

        void f() {
        }

        void g() {
        }

        boolean h() {
            return false;
        }

        private a() {
        }

        String b() {
            throw new IllegalStateException("Not implemented.");
        }

        boolean b(int i, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        boolean b(int i) {
            throw new IllegalStateException("Not implemented.");
        }

        CharSequence i() {
            throw new IllegalStateException("Not implemented.");
        }
    }

    class b extends a {
        @Override // androidx.viewpager2.widget.ViewPager2.a
        public boolean h() {
            return true;
        }

        b() {
            super();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public boolean a(int i) {
            return (i == 8192 || i == 4096) && !ViewPager2.this.d();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public boolean b(int i) {
            if (a(i)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public void a(androidx.core.g.a.c cVar) {
            if (ViewPager2.this.d()) {
                return;
            }
            cVar.b(c.a.n);
            cVar.b(c.a.m);
            cVar.i(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public CharSequence i() {
            if (h()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    class f extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.core.g.a.f f3362c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.core.g.a.f f3363d;
        private RecyclerView.c e;

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public boolean a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public boolean a(int i, Bundle bundle) {
            return i == 8192 || i == 4096;
        }

        f() {
            super();
            this.f3362c = new androidx.core.g.a.f() { // from class: androidx.viewpager2.widget.ViewPager2.f.1
                @Override // androidx.core.g.a.f
                public boolean a(View view, f.a aVar) {
                    f.this.c(((ViewPager2) view).getCurrentItem() + 1);
                    return true;
                }
            };
            this.f3363d = new androidx.core.g.a.f() { // from class: androidx.viewpager2.widget.ViewPager2.f.2
                @Override // androidx.core.g.a.f
                public boolean a(View view, f.a aVar) {
                    f.this.c(((ViewPager2) view).getCurrentItem() - 1);
                    return true;
                }
            };
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public void a(androidx.viewpager2.widget.b bVar, RecyclerView recyclerView) {
            v.b((View) recyclerView, 2);
            this.e = new c() { // from class: androidx.viewpager2.widget.ViewPager2.f.3
                @Override // androidx.viewpager2.widget.ViewPager2.c, androidx.recyclerview.widget.RecyclerView.c
                public void a() {
                    f.this.j();
                }
            };
            if (v.f(ViewPager2.this) == 0) {
                v.b((View) ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public String b() {
            if (a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public void c() {
            j();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public void a(RecyclerView.a<?> aVar) {
            j();
            if (aVar != null) {
                aVar.registerAdapterDataObserver(this.e);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public void b(RecyclerView.a<?> aVar) {
            if (aVar != null) {
                aVar.unregisterAdapterDataObserver(this.e);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public void d() {
            j();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public void e() {
            j();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public void f() {
            j();
            if (Build.VERSION.SDK_INT < 21) {
                ViewPager2.this.sendAccessibilityEvent(RecyclerView.f.FLAG_MOVED);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public void g() {
            j();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public void a(AccessibilityNodeInfo accessibilityNodeInfo) {
            b(accessibilityNodeInfo);
            if (Build.VERSION.SDK_INT >= 16) {
                c(accessibilityNodeInfo);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public boolean b(int i, Bundle bundle) {
            int currentItem;
            if (!a(i, bundle)) {
                throw new IllegalStateException();
            }
            if (i == 8192) {
                currentItem = ViewPager2.this.getCurrentItem() - 1;
            } else {
                currentItem = ViewPager2.this.getCurrentItem() + 1;
            }
            c(currentItem);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.a
        public void a(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(b());
        }

        void c(int i) {
            if (ViewPager2.this.d()) {
                ViewPager2.this.b(i, true);
            }
        }

        void j() {
            int itemCount;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i = R.id.accessibilityActionPageLeft;
            v.c(viewPager2, R.id.accessibilityActionPageLeft);
            v.c(viewPager2, R.id.accessibilityActionPageRight);
            v.c(viewPager2, R.id.accessibilityActionPageUp);
            v.c(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.getAdapter() == null || (itemCount = ViewPager2.this.getAdapter().getItemCount()) == 0 || !ViewPager2.this.d()) {
                return;
            }
            if (ViewPager2.this.getOrientation() == 0) {
                boolean zB = ViewPager2.this.b();
                int i2 = zB ? R.id.accessibilityActionPageLeft : R.id.accessibilityActionPageRight;
                if (zB) {
                    i = R.id.accessibilityActionPageRight;
                }
                if (ViewPager2.this.f3351b < itemCount - 1) {
                    v.a(viewPager2, new c.a(i2, null), null, this.f3362c);
                }
                if (ViewPager2.this.f3351b > 0) {
                    v.a(viewPager2, new c.a(i, null), null, this.f3363d);
                    return;
                }
                return;
            }
            if (ViewPager2.this.f3351b < itemCount - 1) {
                v.a(viewPager2, new c.a(R.id.accessibilityActionPageDown, null), null, this.f3362c);
            }
            if (ViewPager2.this.f3351b > 0) {
                v.a(viewPager2, new c.a(R.id.accessibilityActionPageUp, null), null, this.f3363d);
            }
        }

        private void b(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            int itemCount2;
            if (ViewPager2.this.getAdapter() == null) {
                itemCount = 0;
            } else if (ViewPager2.this.getOrientation() == 1) {
                itemCount = ViewPager2.this.getAdapter().getItemCount();
            } else {
                itemCount2 = ViewPager2.this.getAdapter().getItemCount();
                itemCount = 0;
                androidx.core.g.a.c.a(accessibilityNodeInfo).a(c.b.a(itemCount, itemCount2, false, 0));
            }
            itemCount2 = 0;
            androidx.core.g.a.c.a(accessibilityNodeInfo).a(c.b.a(itemCount, itemCount2, false, 0));
        }

        private void c(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            RecyclerView.a adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (itemCount = adapter.getItemCount()) == 0 || !ViewPager2.this.d()) {
                return;
            }
            if (ViewPager2.this.f3351b > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (ViewPager2.this.f3351b < itemCount - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }
    }

    private static abstract class c extends RecyclerView.c {
        @Override // androidx.recyclerview.widget.RecyclerView.c
        public abstract void a();

        private c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public final void a(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public final void a(int i, int i2, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public final void b(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public final void c(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public final void a(int i, int i2, int i3) {
            a();
        }
    }
}
