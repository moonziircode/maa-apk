package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.g.a.c;
import androidx.recyclerview.a;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.b;
import androidx.recyclerview.widget.f;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.r;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements androidx.core.g.k, androidx.core.g.l {
    static final Interpolator K;
    private static final int[] L = {R.attr.nestedScrollingEnabled};
    private static final boolean M;
    private static final boolean N;
    private static final Class<?>[] O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final boolean f3067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final boolean f3068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final boolean f3069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f3070d;
    final w A;
    androidx.recyclerview.widget.f B;
    f.a C;
    final u D;
    boolean E;
    boolean F;
    boolean G;
    androidx.recyclerview.widget.m H;
    final int[] I;
    final List<x> J;
    private final r P;
    private s Q;
    private final Rect R;
    private final ArrayList<m> S;
    private m T;
    private int U;
    private boolean V;
    private int W;
    private d aA;
    private final int[] aB;
    private androidx.core.g.m aC;
    private final int[] aD;
    private final int[] aE;
    private Runnable aF;
    private final r.b aG;
    private final AccessibilityManager aa;
    private List<k> ab;
    private int ac;
    private int ad;
    private e ae;
    private EdgeEffect af;
    private EdgeEffect ag;
    private EdgeEffect ah;
    private EdgeEffect ai;
    private int aj;
    private int ak;
    private VelocityTracker al;
    private int am;
    private int an;
    private int ao;
    private int ap;
    private int aq;
    private l ar;
    private final int as;
    private final int at;
    private float au;
    private float av;
    private boolean aw;
    private n ax;
    private List<n> ay;
    private f.b az;
    final p e;
    androidx.recyclerview.widget.a f;
    androidx.recyclerview.widget.b g;
    final androidx.recyclerview.widget.r h;
    boolean i;
    final Runnable j;
    final Rect k;
    final RectF l;
    a m;
    i n;
    q o;
    final ArrayList<h> p;
    boolean q;
    boolean r;
    boolean s;
    boolean t;
    boolean u;
    boolean v;
    boolean w;
    boolean x;
    boolean y;
    f z;

    public interface d {
        int a(int i, int i2);
    }

    public interface k {
        void a(View view);

        void b(View view);
    }

    public static abstract class l {
        public abstract boolean a(int i, int i2);
    }

    public interface m {
        void a(boolean z);

        boolean a(RecyclerView recyclerView, MotionEvent motionEvent);

        void b(RecyclerView recyclerView, MotionEvent motionEvent);
    }

    public static abstract class n {
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        }
    }

    public interface q {
        void a(x xVar);
    }

    public static abstract class v {
        public abstract View a(p pVar, int i, int i2);
    }

    public void g(int i2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public void h(int i2, int i3) {
    }

    public void h(View view) {
    }

    public void i(View view) {
    }

    static {
        f3067a = Build.VERSION.SDK_INT == 18 || Build.VERSION.SDK_INT == 19 || Build.VERSION.SDK_INT == 20;
        f3068b = Build.VERSION.SDK_INT >= 23;
        f3069c = Build.VERSION.SDK_INT >= 16;
        f3070d = Build.VERSION.SDK_INT >= 21;
        M = Build.VERSION.SDK_INT <= 15;
        N = Build.VERSION.SDK_INT <= 15;
        O = new Class[]{Context.class, AttributeSet.class, Integer.TYPE, Integer.TYPE};
        K = new Interpolator() { // from class: androidx.recyclerview.widget.RecyclerView.3
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f2) {
                float f3 = f2 - 1.0f;
                return (f3 * f3 * f3 * f3 * f3) + 1.0f;
            }
        };
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.C0075a.f3030a);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.P = new r();
        this.e = new p();
        this.h = new androidx.recyclerview.widget.r();
        this.j = new Runnable() { // from class: androidx.recyclerview.widget.RecyclerView.1
            @Override // java.lang.Runnable
            public void run() {
                if (!RecyclerView.this.t || RecyclerView.this.isLayoutRequested()) {
                    return;
                }
                if (!RecyclerView.this.q) {
                    RecyclerView.this.requestLayout();
                } else if (RecyclerView.this.v) {
                    RecyclerView.this.u = true;
                } else {
                    RecyclerView.this.d();
                }
            }
        };
        this.k = new Rect();
        this.R = new Rect();
        this.l = new RectF();
        this.p = new ArrayList<>();
        this.S = new ArrayList<>();
        this.U = 0;
        this.x = false;
        this.y = false;
        this.ac = 0;
        this.ad = 0;
        this.ae = new e();
        this.z = new androidx.recyclerview.widget.c();
        this.aj = 0;
        this.ak = -1;
        this.au = Float.MIN_VALUE;
        this.av = Float.MIN_VALUE;
        boolean z = true;
        this.aw = true;
        this.A = new w();
        this.C = f3070d ? new f.a() : null;
        this.D = new u();
        this.E = false;
        this.F = false;
        this.az = new g();
        this.G = false;
        this.aB = new int[2];
        this.aD = new int[2];
        this.aE = new int[2];
        this.I = new int[2];
        this.J = new ArrayList();
        this.aF = new Runnable() { // from class: androidx.recyclerview.widget.RecyclerView.2
            @Override // java.lang.Runnable
            public void run() {
                if (RecyclerView.this.z != null) {
                    RecyclerView.this.z.runPendingAnimations();
                }
                RecyclerView.this.G = false;
            }
        };
        this.aG = new r.b() { // from class: androidx.recyclerview.widget.RecyclerView.4
            @Override // androidx.recyclerview.widget.r.b
            public void a(x xVar, f.c cVar, f.c cVar2) {
                RecyclerView.this.e.c(xVar);
                RecyclerView.this.b(xVar, cVar, cVar2);
            }

            @Override // androidx.recyclerview.widget.r.b
            public void b(x xVar, f.c cVar, f.c cVar2) {
                RecyclerView.this.a(xVar, cVar, cVar2);
            }

            @Override // androidx.recyclerview.widget.r.b
            public void c(x xVar, f.c cVar, f.c cVar2) {
                xVar.setIsRecyclable(false);
                if (RecyclerView.this.x) {
                    if (RecyclerView.this.z.animateChange(xVar, xVar, cVar, cVar2)) {
                        RecyclerView.this.p();
                    }
                } else if (RecyclerView.this.z.animatePersistence(xVar, cVar, cVar2)) {
                    RecyclerView.this.p();
                }
            }

            @Override // androidx.recyclerview.widget.r.b
            public void a(x xVar) {
                RecyclerView.this.n.a(xVar.itemView, RecyclerView.this.e);
            }
        };
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.aq = viewConfiguration.getScaledTouchSlop();
        this.au = androidx.core.g.w.a(viewConfiguration, context);
        this.av = androidx.core.g.w.b(viewConfiguration, context);
        this.as = viewConfiguration.getScaledMinimumFlingVelocity();
        this.at = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.z.setListener(this.az);
        b();
        z();
        y();
        if (androidx.core.g.v.f(this) == 0) {
            androidx.core.g.v.b((View) this, 1);
        }
        this.aa = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.m(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.c.f, i2, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, a.c.f, attributeSet, typedArrayObtainStyledAttributes, i2, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(a.c.o);
        if (typedArrayObtainStyledAttributes.getInt(a.c.i, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.i = typedArrayObtainStyledAttributes.getBoolean(a.c.h, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(a.c.j, false);
        this.s = z2;
        if (z2) {
            a((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(a.c.m), typedArrayObtainStyledAttributes.getDrawable(a.c.n), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(a.c.k), typedArrayObtainStyledAttributes.getDrawable(a.c.l));
        }
        typedArrayObtainStyledAttributes.recycle();
        a(context, string, attributeSet, i2, 0);
        if (Build.VERSION.SDK_INT >= 21) {
            int[] iArr = L;
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i2, 0);
            if (Build.VERSION.SDK_INT >= 29) {
                saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i2, 0);
            }
            z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
            typedArrayObtainStyledAttributes2.recycle();
        }
        setNestedScrollingEnabled(z);
    }

    String a() {
        return " " + super.toString() + ", adapter:" + this.m + ", layout:" + this.n + ", context:" + getContext();
    }

    private void y() {
        if (androidx.core.g.v.a(this) == 0) {
            androidx.core.g.v.a((View) this, 8);
        }
    }

    public androidx.recyclerview.widget.m getCompatAccessibilityDelegate() {
        return this.H;
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.m mVar) {
        this.H = mVar;
        androidx.core.g.v.a(this, mVar);
    }

    private void a(Context context, String str, AttributeSet attributeSet, int i2, int i3) {
        ClassLoader classLoader;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strA = a(context, strTrim);
            try {
                if (isInEditMode()) {
                    classLoader = getClass().getClassLoader();
                } else {
                    classLoader = context.getClassLoader();
                }
                Class<? extends U> clsAsSubclass = Class.forName(strA, false, classLoader).asSubclass(i.class);
                Object[] objArr = null;
                try {
                    constructor = clsAsSubclass.getConstructor(O);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i2), Integer.valueOf(i3)};
                } catch (NoSuchMethodException e2) {
                    try {
                        constructor = clsAsSubclass.getConstructor(new Class[0]);
                    } catch (NoSuchMethodException e3) {
                        e3.initCause(e2);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strA, e3);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((i) constructor.newInstance(objArr));
            } catch (ClassCastException e4) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strA, e4);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strA, e5);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strA, e6);
            } catch (InstantiationException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strA, e7);
            } catch (InvocationTargetException e8) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strA, e8);
            }
        }
    }

    private String a(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private void z() {
        this.g = new androidx.recyclerview.widget.b(new b.InterfaceC0077b() { // from class: androidx.recyclerview.widget.RecyclerView.5
            @Override // androidx.recyclerview.widget.b.InterfaceC0077b
            public int a() {
                return RecyclerView.this.getChildCount();
            }

            @Override // androidx.recyclerview.widget.b.InterfaceC0077b
            public void a(View view, int i2) {
                RecyclerView.this.addView(view, i2);
                RecyclerView.this.m(view);
            }

            @Override // androidx.recyclerview.widget.b.InterfaceC0077b
            public int a(View view) {
                return RecyclerView.this.indexOfChild(view);
            }

            @Override // androidx.recyclerview.widget.b.InterfaceC0077b
            public void a(int i2) {
                View childAt = RecyclerView.this.getChildAt(i2);
                if (childAt != null) {
                    RecyclerView.this.l(childAt);
                    childAt.clearAnimation();
                }
                RecyclerView.this.removeViewAt(i2);
            }

            @Override // androidx.recyclerview.widget.b.InterfaceC0077b
            public View b(int i2) {
                return RecyclerView.this.getChildAt(i2);
            }

            @Override // androidx.recyclerview.widget.b.InterfaceC0077b
            public void b() {
                int iA = a();
                for (int i2 = 0; i2 < iA; i2++) {
                    View viewB = b(i2);
                    RecyclerView.this.l(viewB);
                    viewB.clearAnimation();
                }
                RecyclerView.this.removeAllViews();
            }

            @Override // androidx.recyclerview.widget.b.InterfaceC0077b
            public x b(View view) {
                return RecyclerView.e(view);
            }

            @Override // androidx.recyclerview.widget.b.InterfaceC0077b
            public void a(View view, int i2, ViewGroup.LayoutParams layoutParams) {
                x xVarE = RecyclerView.e(view);
                if (xVarE != null) {
                    if (!xVarE.isTmpDetached() && !xVarE.shouldIgnore()) {
                        throw new IllegalArgumentException("Called attach on a child which is not detached: " + xVarE + RecyclerView.this.a());
                    }
                    xVarE.clearTmpDetachFlag();
                }
                RecyclerView.this.attachViewToParent(view, i2, layoutParams);
            }

            @Override // androidx.recyclerview.widget.b.InterfaceC0077b
            public void c(int i2) {
                x xVarE;
                View viewB = b(i2);
                if (viewB != null && (xVarE = RecyclerView.e(viewB)) != null) {
                    if (xVarE.isTmpDetached() && !xVarE.shouldIgnore()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + xVarE + RecyclerView.this.a());
                    }
                    xVarE.addFlags(256);
                }
                RecyclerView.this.detachViewFromParent(i2);
            }

            @Override // androidx.recyclerview.widget.b.InterfaceC0077b
            public void c(View view) {
                x xVarE = RecyclerView.e(view);
                if (xVarE != null) {
                    xVarE.onEnteredHiddenState(RecyclerView.this);
                }
            }

            @Override // androidx.recyclerview.widget.b.InterfaceC0077b
            public void d(View view) {
                x xVarE = RecyclerView.e(view);
                if (xVarE != null) {
                    xVarE.onLeftHiddenState(RecyclerView.this);
                }
            }
        });
    }

    void b() {
        this.f = new androidx.recyclerview.widget.a(new a.InterfaceC0076a() { // from class: androidx.recyclerview.widget.RecyclerView.6
            @Override // androidx.recyclerview.widget.a.InterfaceC0076a
            public x a(int i2) {
                x xVarA = RecyclerView.this.a(i2, true);
                if (xVarA == null || RecyclerView.this.g.c(xVarA.itemView)) {
                    return null;
                }
                return xVarA;
            }

            @Override // androidx.recyclerview.widget.a.InterfaceC0076a
            public void a(int i2, int i3) {
                RecyclerView.this.a(i2, i3, true);
                RecyclerView.this.E = true;
                RecyclerView.this.D.f3115c += i3;
            }

            @Override // androidx.recyclerview.widget.a.InterfaceC0076a
            public void b(int i2, int i3) {
                RecyclerView.this.a(i2, i3, false);
                RecyclerView.this.E = true;
            }

            @Override // androidx.recyclerview.widget.a.InterfaceC0076a
            public void a(int i2, int i3, Object obj) {
                RecyclerView.this.a(i2, i3, obj);
                RecyclerView.this.F = true;
            }

            @Override // androidx.recyclerview.widget.a.InterfaceC0076a
            public void a(a.b bVar) {
                c(bVar);
            }

            void c(a.b bVar) {
                int i2 = bVar.f3150a;
                if (i2 == 1) {
                    RecyclerView.this.n.a(RecyclerView.this, bVar.f3151b, bVar.f3153d);
                    return;
                }
                if (i2 == 2) {
                    RecyclerView.this.n.b(RecyclerView.this, bVar.f3151b, bVar.f3153d);
                } else if (i2 == 4) {
                    RecyclerView.this.n.a(RecyclerView.this, bVar.f3151b, bVar.f3153d, bVar.f3152c);
                } else {
                    if (i2 != 8) {
                        return;
                    }
                    RecyclerView.this.n.a(RecyclerView.this, bVar.f3151b, bVar.f3153d, 1);
                }
            }

            @Override // androidx.recyclerview.widget.a.InterfaceC0076a
            public void b(a.b bVar) {
                c(bVar);
            }

            @Override // androidx.recyclerview.widget.a.InterfaceC0076a
            public void c(int i2, int i3) {
                RecyclerView.this.g(i2, i3);
                RecyclerView.this.E = true;
            }

            @Override // androidx.recyclerview.widget.a.InterfaceC0076a
            public void d(int i2, int i3) {
                RecyclerView.this.f(i2, i3);
                RecyclerView.this.E = true;
            }
        });
    }

    public void setHasFixedSize(boolean z) {
        this.r = z;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.i) {
            k();
        }
        this.i = z;
        super.setClipToPadding(z);
        if (this.t) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.i;
    }

    public void setScrollingTouchSlop(int i2) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i2 != 0) {
            if (i2 != 1) {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i2 + "; using default value");
            } else {
                this.aq = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
        }
        this.aq = viewConfiguration.getScaledTouchSlop();
    }

    public void setAdapter(a aVar) {
        setLayoutFrozen(false);
        a(aVar, false, true);
        c(false);
        requestLayout();
    }

    void c() {
        f fVar = this.z;
        if (fVar != null) {
            fVar.endAnimations();
        }
        i iVar = this.n;
        if (iVar != null) {
            iVar.c(this.e);
            this.n.b(this.e);
        }
        this.e.a();
    }

    private void a(a aVar, boolean z, boolean z2) {
        a aVar2 = this.m;
        if (aVar2 != null) {
            aVar2.unregisterAdapterDataObserver(this.P);
            this.m.onDetachedFromRecyclerView(this);
        }
        if (!z || z2) {
            c();
        }
        this.f.a();
        a aVar3 = this.m;
        this.m = aVar;
        if (aVar != null) {
            aVar.registerAdapterDataObserver(this.P);
            aVar.onAttachedToRecyclerView(this);
        }
        i iVar = this.n;
        if (iVar != null) {
            iVar.a(aVar3, this.m);
        }
        this.e.a(aVar3, this.m, z);
        this.D.f = true;
    }

    public a getAdapter() {
        return this.m;
    }

    public void setRecyclerListener(q qVar) {
        this.o = qVar;
    }

    @Override // android.view.View
    public int getBaseline() {
        i iVar = this.n;
        if (iVar != null) {
            return iVar.x();
        }
        return super.getBaseline();
    }

    public void a(k kVar) {
        if (this.ab == null) {
            this.ab = new ArrayList();
        }
        this.ab.add(kVar);
    }

    public void setLayoutManager(i iVar) {
        if (iVar == this.n) {
            return;
        }
        f();
        if (this.n != null) {
            f fVar = this.z;
            if (fVar != null) {
                fVar.endAnimations();
            }
            this.n.c(this.e);
            this.n.b(this.e);
            this.e.a();
            if (this.q) {
                this.n.b(this, this.e);
            }
            this.n.b((RecyclerView) null);
            this.n = null;
        } else {
            this.e.a();
        }
        this.g.a();
        this.n = iVar;
        if (iVar != null) {
            if (iVar.q != null) {
                throw new IllegalArgumentException("LayoutManager " + iVar + " is already attached to a RecyclerView:" + iVar.q.a());
            }
            this.n.b(this);
            if (this.q) {
                this.n.c(this);
            }
        }
        this.e.b();
        requestLayout();
    }

    public void setOnFlingListener(l lVar) {
        this.ar = lVar;
    }

    public l getOnFlingListener() {
        return this.ar;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        s sVar = new s(super.onSaveInstanceState());
        s sVar2 = this.Q;
        if (sVar2 != null) {
            sVar.a(sVar2);
        } else {
            i iVar = this.n;
            if (iVar != null) {
                sVar.f3104a = iVar.e();
            } else {
                sVar.f3104a = null;
            }
        }
        return sVar;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof s)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        s sVar = (s) parcelable;
        this.Q = sVar;
        super.onRestoreInstanceState(sVar.a());
        if (this.n == null || this.Q.f3104a == null) {
            return;
        }
        this.n.a(this.Q.f3104a);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    private void e(x xVar) {
        View view = xVar.itemView;
        boolean z = view.getParent() == this;
        this.e.c(b(view));
        if (xVar.isTmpDetached()) {
            this.g.a(view, -1, view.getLayoutParams(), true);
        } else if (!z) {
            this.g.a(view, true);
        } else {
            this.g.d(view);
        }
    }

    boolean a(View view) {
        e();
        boolean zF = this.g.f(view);
        if (zF) {
            x xVarE = e(view);
            this.e.c(xVarE);
            this.e.b(xVarE);
        }
        a(!zF);
        return zF;
    }

    public i getLayoutManager() {
        return this.n;
    }

    public o getRecycledViewPool() {
        return this.e.g();
    }

    public void setRecycledViewPool(o oVar) {
        this.e.a(oVar);
    }

    public void setViewCacheExtension(v vVar) {
        this.e.a(vVar);
    }

    public void setItemViewCacheSize(int i2) {
        this.e.a(i2);
    }

    public int getScrollState() {
        return this.aj;
    }

    void setScrollState(int i2) {
        if (i2 == this.aj) {
            return;
        }
        this.aj = i2;
        if (i2 != 2) {
            B();
        }
        h(i2);
    }

    public void a(h hVar, int i2) {
        i iVar = this.n;
        if (iVar != null) {
            iVar.a("Cannot add item decoration during a scroll  or layout");
        }
        if (this.p.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i2 < 0) {
            this.p.add(hVar);
        } else {
            this.p.add(i2, hVar);
        }
        r();
        requestLayout();
    }

    public void a(h hVar) {
        a(hVar, -1);
    }

    public int getItemDecorationCount() {
        return this.p.size();
    }

    public void b(h hVar) {
        i iVar = this.n;
        if (iVar != null) {
            iVar.a("Cannot remove item decoration during a scroll  or layout");
        }
        this.p.remove(hVar);
        if (this.p.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        r();
        requestLayout();
    }

    public void setChildDrawingOrderCallback(d dVar) {
        if (dVar == this.aA) {
            return;
        }
        this.aA = dVar;
        setChildrenDrawingOrderEnabled(dVar != null);
    }

    @Deprecated
    public void setOnScrollListener(n nVar) {
        this.ax = nVar;
    }

    public void a(n nVar) {
        if (this.ay == null) {
            this.ay = new ArrayList();
        }
        this.ay.add(nVar);
    }

    public void b(n nVar) {
        List<n> list = this.ay;
        if (list != null) {
            list.remove(nVar);
        }
    }

    public void a(int i2) {
        if (this.v) {
            return;
        }
        f();
        i iVar = this.n;
        if (iVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            iVar.e(i2);
            awakenScrollBars();
        }
    }

    void b(int i2) {
        if (this.n == null) {
            return;
        }
        setScrollState(2);
        this.n.e(i2);
        awakenScrollBars();
    }

    public void c(int i2) {
        if (this.v) {
            return;
        }
        i iVar = this.n;
        if (iVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            iVar.a(this, this.D, i2);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View
    public void scrollBy(int i2, int i3) {
        i iVar = this.n;
        if (iVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.v) {
            return;
        }
        boolean zF = iVar.f();
        boolean zG = this.n.g();
        if (zF || zG) {
            if (!zF) {
                i2 = 0;
            }
            if (!zG) {
                i3 = 0;
            }
            a(i2, i3, (MotionEvent) null);
        }
    }

    void a(int i2, int i3, int[] iArr) {
        e();
        l();
        androidx.core.c.j.a("RV Scroll");
        a(this.D);
        int iA = i2 != 0 ? this.n.a(i2, this.e, this.D) : 0;
        int iB = i3 != 0 ? this.n.b(i3, this.e, this.D) : 0;
        androidx.core.c.j.a();
        w();
        m();
        a(false);
        if (iArr != null) {
            iArr[0] = iA;
            iArr[1] = iB;
        }
    }

    void d() {
        if (!this.t || this.x) {
            androidx.core.c.j.a("RV FullInvalidate");
            q();
            androidx.core.c.j.a();
            return;
        }
        if (this.f.d()) {
            if (this.f.a(4) && !this.f.a(11)) {
                androidx.core.c.j.a("RV PartialInvalidate");
                e();
                l();
                this.f.b();
                if (!this.u) {
                    if (A()) {
                        q();
                    } else {
                        this.f.c();
                    }
                }
                a(true);
                m();
                androidx.core.c.j.a();
                return;
            }
            if (this.f.d()) {
                androidx.core.c.j.a("RV FullInvalidate");
                q();
                androidx.core.c.j.a();
            }
        }
    }

    private boolean A() {
        int iB = this.g.b();
        for (int i2 = 0; i2 < iB; i2++) {
            x xVarE = e(this.g.b(i2));
            if (xVarE != null && !xVarE.shouldIgnore() && xVarE.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    boolean a(int i2, int i3, MotionEvent motionEvent) {
        int i4;
        int i5;
        int i6;
        int i7;
        d();
        if (this.m != null) {
            int[] iArr = this.I;
            iArr[0] = 0;
            iArr[1] = 0;
            a(i2, i3, iArr);
            int[] iArr2 = this.I;
            int i8 = iArr2[0];
            int i9 = iArr2[1];
            i4 = i9;
            i5 = i8;
            i6 = i2 - i8;
            i7 = i3 - i9;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.p.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.I;
        iArr3[0] = 0;
        iArr3[1] = 0;
        a(i5, i4, i6, i7, this.aD, 0, iArr3);
        int[] iArr4 = this.I;
        int i10 = i6 - iArr4[0];
        int i11 = i7 - iArr4[1];
        boolean z = (iArr4[0] == 0 && iArr4[1] == 0) ? false : true;
        int i12 = this.ao;
        int[] iArr5 = this.aD;
        this.ao = i12 - iArr5[0];
        this.ap -= iArr5[1];
        int[] iArr6 = this.aE;
        iArr6[0] = iArr6[0] + iArr5[0];
        iArr6[1] = iArr6[1] + iArr5[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !androidx.core.g.i.a(motionEvent, 8194)) {
                a(motionEvent.getX(), i10, motionEvent.getY(), i11);
            }
            c(i2, i3);
        }
        if (i5 != 0 || i4 != 0) {
            i(i5, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z && i5 == 0 && i4 == 0) ? false : true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        i iVar = this.n;
        if (iVar != null && iVar.f()) {
            return this.n.d(this.D);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        i iVar = this.n;
        if (iVar != null && iVar.f()) {
            return this.n.g(this.D);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        i iVar = this.n;
        if (iVar != null && iVar.f()) {
            return this.n.b(this.D);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        i iVar = this.n;
        if (iVar != null && iVar.g()) {
            return this.n.e(this.D);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        i iVar = this.n;
        if (iVar != null && iVar.g()) {
            return this.n.h(this.D);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        i iVar = this.n;
        if (iVar != null && iVar.g()) {
            return this.n.c(this.D);
        }
        return 0;
    }

    void e() {
        int i2 = this.U + 1;
        this.U = i2;
        if (i2 != 1 || this.v) {
            return;
        }
        this.u = false;
    }

    void a(boolean z) {
        if (this.U < 1) {
            this.U = 1;
        }
        if (!z && !this.v) {
            this.u = false;
        }
        if (this.U == 1) {
            if (z && this.u && !this.v && this.n != null && this.m != null) {
                q();
            }
            if (!this.v) {
                this.u = false;
            }
        }
        this.U--;
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.v) {
            a("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.v = false;
                if (this.u && this.n != null && this.m != null) {
                    requestLayout();
                }
                this.u = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.v = true;
            this.V = true;
            f();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.v;
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT < 18) {
            if (layoutTransition == null) {
                suppressLayout(false);
                return;
            } else if (layoutTransition.getAnimator(0) == null && layoutTransition.getAnimator(1) == null && layoutTransition.getAnimator(2) == null && layoutTransition.getAnimator(3) == null && layoutTransition.getAnimator(4) == null) {
                suppressLayout(true);
                return;
            }
        }
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    public void a(int i2, int i3) {
        a(i2, i3, (Interpolator) null);
    }

    public void a(int i2, int i3, Interpolator interpolator) {
        a(i2, i3, interpolator, Integer.MIN_VALUE);
    }

    public void a(int i2, int i3, Interpolator interpolator, int i4) {
        a(i2, i3, interpolator, i4, false);
    }

    void a(int i2, int i3, Interpolator interpolator, int i4, boolean z) {
        i iVar = this.n;
        if (iVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.v) {
            return;
        }
        if (!iVar.f()) {
            i2 = 0;
        }
        if (!this.n.g()) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        if (i4 == Integer.MIN_VALUE || i4 > 0) {
            if (z) {
                int i5 = i2 != 0 ? 1 : 0;
                if (i3 != 0) {
                    i5 |= 2;
                }
                j(i5, 1);
            }
            this.A.a(i2, i3, i4, interpolator);
            return;
        }
        scrollBy(i2, i3);
    }

    public boolean b(int i2, int i3) {
        i iVar = this.n;
        if (iVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.v) {
            return false;
        }
        boolean zF = iVar.f();
        boolean zG = this.n.g();
        if (!zF || Math.abs(i2) < this.as) {
            i2 = 0;
        }
        if (!zG || Math.abs(i3) < this.as) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return false;
        }
        float f2 = i2;
        float f3 = i3;
        if (!dispatchNestedPreFling(f2, f3)) {
            boolean z = zF || zG;
            dispatchNestedFling(f2, f3, z);
            l lVar = this.ar;
            if (lVar != null && lVar.a(i2, i3)) {
                return true;
            }
            if (z) {
                int i4 = zF ? 1 : 0;
                if (zG) {
                    i4 |= 2;
                }
                j(i4, 1);
                int i5 = this.at;
                int iMax = Math.max(-i5, Math.min(i2, i5));
                int i6 = this.at;
                this.A.a(iMax, Math.max(-i6, Math.min(i3, i6)));
                return true;
            }
        }
        return false;
    }

    public void f() {
        setScrollState(0);
        B();
    }

    private void B() {
        this.A.b();
        i iVar = this.n;
        if (iVar != null) {
            iVar.O();
        }
    }

    public int getMinFlingVelocity() {
        return this.as;
    }

    public int getMaxFlingVelocity() {
        return this.at;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1
            r2 = 0
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 >= 0) goto L21
            r6.g()
            android.widget.EdgeEffect r3 = r6.af
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r0 - r9
            androidx.core.widget.d.a(r3, r4, r9)
        L1f:
            r9 = 1
            goto L3c
        L21:
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L3b
            r6.h()
            android.widget.EdgeEffect r3 = r6.ah
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            androidx.core.widget.d.a(r3, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 >= 0) goto L56
            r6.i()
            android.widget.EdgeEffect r9 = r6.ag
            float r0 = -r10
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            int r3 = r6.getWidth()
            float r3 = (float) r3
            float r7 = r7 / r3
            androidx.core.widget.d.a(r9, r0, r7)
            goto L72
        L56:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 <= 0) goto L71
            r6.j()
            android.widget.EdgeEffect r9 = r6.ai
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r3 = r10 / r3
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r0 = r0 - r7
            androidx.core.widget.d.a(r9, r3, r0)
            goto L72
        L71:
            r1 = r9
        L72:
            if (r1 != 0) goto L7c
            int r7 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r7 != 0) goto L7c
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 == 0) goto L7f
        L7c:
            androidx.core.g.v.e(r6)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.a(float, float, float, float):void");
    }

    private void C() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.af;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.af.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.ag;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.ag.isFinished();
        }
        EdgeEffect edgeEffect3 = this.ah;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.ah.isFinished();
        }
        EdgeEffect edgeEffect4 = this.ai;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.ai.isFinished();
        }
        if (zIsFinished) {
            androidx.core.g.v.e(this);
        }
    }

    void c(int i2, int i3) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.af;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            zIsFinished = false;
        } else {
            this.af.onRelease();
            zIsFinished = this.af.isFinished();
        }
        EdgeEffect edgeEffect2 = this.ah;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.ah.onRelease();
            zIsFinished |= this.ah.isFinished();
        }
        EdgeEffect edgeEffect3 = this.ag;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.ag.onRelease();
            zIsFinished |= this.ag.isFinished();
        }
        EdgeEffect edgeEffect4 = this.ai;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.ai.onRelease();
            zIsFinished |= this.ai.isFinished();
        }
        if (zIsFinished) {
            androidx.core.g.v.e(this);
        }
    }

    void d(int i2, int i3) {
        if (i2 < 0) {
            g();
            if (this.af.isFinished()) {
                this.af.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            h();
            if (this.ah.isFinished()) {
                this.ah.onAbsorb(i2);
            }
        }
        if (i3 < 0) {
            i();
            if (this.ag.isFinished()) {
                this.ag.onAbsorb(-i3);
            }
        } else if (i3 > 0) {
            j();
            if (this.ai.isFinished()) {
                this.ai.onAbsorb(i3);
            }
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        androidx.core.g.v.e(this);
    }

    void g() {
        if (this.af != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.ae.a(this, 0);
        this.af = edgeEffectA;
        if (this.i) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void h() {
        if (this.ah != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.ae.a(this, 2);
        this.ah = edgeEffectA;
        if (this.i) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void i() {
        if (this.ag != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.ae.a(this, 1);
        this.ag = edgeEffectA;
        if (this.i) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void j() {
        if (this.ai != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.ae.a(this, 3);
        this.ai = edgeEffectA;
        if (this.i) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void k() {
        this.ai = null;
        this.ag = null;
        this.ah = null;
        this.af = null;
    }

    public void setEdgeEffectFactory(e eVar) {
        androidx.core.f.f.a(eVar);
        this.ae = eVar;
        k();
    }

    public e getEdgeEffectFactory() {
        return this.ae;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i2) {
        View viewA;
        boolean z;
        View viewD = this.n.d(view, i2);
        if (viewD != null) {
            return viewD;
        }
        boolean z2 = (this.m == null || this.n == null || o() || this.v) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z2 && (i2 == 2 || i2 == 1)) {
            if (this.n.g()) {
                int i3 = i2 == 2 ? 130 : 33;
                z = focusFinder.findNextFocus(this, view, i3) == null;
                if (M) {
                    i2 = i3;
                }
            } else {
                z = false;
            }
            if (!z && this.n.f()) {
                int i4 = (this.n.v() == 1) ^ (i2 == 2) ? 66 : 17;
                boolean z3 = focusFinder.findNextFocus(this, view, i4) == null;
                if (M) {
                    i2 = i4;
                }
                z = z3;
            }
            if (z) {
                d();
                if (c(view) == null) {
                    return null;
                }
                e();
                this.n.a(view, i2, this.e, this.D);
                a(false);
            }
            viewA = focusFinder.findNextFocus(this, view, i2);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i2);
            if (viewFindNextFocus == null && z2) {
                d();
                if (c(view) == null) {
                    return null;
                }
                e();
                viewA = this.n.a(view, i2, this.e, this.D);
                a(false);
            } else {
                viewA = viewFindNextFocus;
            }
        }
        if (viewA == null || viewA.hasFocusable()) {
            return a(view, viewA, i2) ? viewA : super.focusSearch(view, i2);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i2);
        }
        a(viewA, (View) null);
        return view;
    }

    private boolean a(View view, View view2, int i2) {
        int i3;
        if (view2 == null || view2 == this || c(view2) == null) {
            return false;
        }
        if (view == null || c(view) == null) {
            return true;
        }
        this.k.set(0, 0, view.getWidth(), view.getHeight());
        this.R.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.k);
        offsetDescendantRectToMyCoords(view2, this.R);
        byte b2 = -1;
        int i4 = this.n.v() == 1 ? -1 : 1;
        if ((this.k.left < this.R.left || this.k.right <= this.R.left) && this.k.right < this.R.right) {
            i3 = 1;
        } else {
            i3 = ((this.k.right > this.R.right || this.k.left >= this.R.right) && this.k.left > this.R.left) ? -1 : 0;
        }
        if ((this.k.top < this.R.top || this.k.bottom <= this.R.top) && this.k.bottom < this.R.bottom) {
            b2 = 1;
        } else if ((this.k.bottom <= this.R.bottom && this.k.top < this.R.bottom) || this.k.top <= this.R.top) {
            b2 = 0;
        }
        if (i2 == 1) {
            return b2 < 0 || (b2 == 0 && i3 * i4 <= 0);
        }
        if (i2 == 2) {
            return b2 > 0 || (b2 == 0 && i3 * i4 >= 0);
        }
        if (i2 == 17) {
            return i3 < 0;
        }
        if (i2 == 33) {
            return b2 < 0;
        }
        if (i2 == 66) {
            return i3 > 0;
        }
        if (i2 == 130) {
            return b2 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i2 + a());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.n.a(this, this.D, view, view2) && view2 != null) {
            a(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    private void a(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.k.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof j) {
            j jVar = (j) layoutParams;
            if (!jVar.e) {
                Rect rect = jVar.f3092d;
                this.k.left -= rect.left;
                this.k.right += rect.right;
                this.k.top -= rect.top;
                this.k.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.k);
            offsetRectIntoDescendantCoords(view, this.k);
        }
        this.n.a(this, view, this.k, !this.t, view2 == null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.n.a(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        i iVar = this.n;
        if (iVar == null || !iVar.a(this, arrayList, i2, i3)) {
            super.addFocusables(arrayList, i2, i3);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (o()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ac = 0;
        this.q = true;
        this.t = this.t && !isLayoutRequested();
        i iVar = this.n;
        if (iVar != null) {
            iVar.c(this);
        }
        this.G = false;
        if (f3070d) {
            androidx.recyclerview.widget.f fVar = androidx.recyclerview.widget.f.f3206a.get();
            this.B = fVar;
            if (fVar == null) {
                this.B = new androidx.recyclerview.widget.f();
                Display displayE = androidx.core.g.v.E(this);
                float f2 = 60.0f;
                if (!isInEditMode() && displayE != null) {
                    float refreshRate = displayE.getRefreshRate();
                    if (refreshRate >= 30.0f) {
                        f2 = refreshRate;
                    }
                }
                this.B.f3209d = (long) (1.0E9f / f2);
                androidx.recyclerview.widget.f.f3206a.set(this.B);
            }
            this.B.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.f fVar;
        super.onDetachedFromWindow();
        f fVar2 = this.z;
        if (fVar2 != null) {
            fVar2.endAnimations();
        }
        f();
        this.q = false;
        i iVar = this.n;
        if (iVar != null) {
            iVar.b(this, this.e);
        }
        this.J.clear();
        removeCallbacks(this.aF);
        this.h.b();
        if (!f3070d || (fVar = this.B) == null) {
            return;
        }
        fVar.b(this);
        this.B = null;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.q;
    }

    void a(String str) {
        if (o()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + a());
            }
            throw new IllegalStateException(str);
        }
        if (this.ad > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(BuildConfig.FLAVOR + a()));
        }
    }

    public void a(m mVar) {
        this.S.add(mVar);
    }

    public void b(m mVar) {
        this.S.remove(mVar);
        if (this.T == mVar) {
            this.T = null;
        }
    }

    private boolean a(MotionEvent motionEvent) {
        m mVar = this.T;
        if (mVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return b(motionEvent);
        }
        mVar.b(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.T = null;
        }
        return true;
    }

    private boolean b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.S.size();
        for (int i2 = 0; i2 < size; i2++) {
            m mVar = this.S.get(i2);
            if (mVar.a(this, motionEvent) && action != 3) {
                this.T = mVar;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.v) {
            return false;
        }
        this.T = null;
        if (b(motionEvent)) {
            E();
            return true;
        }
        i iVar = this.n;
        if (iVar == null) {
            return false;
        }
        boolean zF = iVar.f();
        boolean zG = this.n.g();
        if (this.al == null) {
            this.al = VelocityTracker.obtain();
        }
        this.al.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.V) {
                this.V = false;
            }
            this.ak = motionEvent.getPointerId(0);
            int x2 = (int) (motionEvent.getX() + 0.5f);
            this.ao = x2;
            this.am = x2;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.ap = y;
            this.an = y;
            if (this.aj == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                i(1);
            }
            int[] iArr = this.aE;
            iArr[1] = 0;
            iArr[0] = 0;
            int i2 = zF;
            if (zG) {
                i2 = (zF ? 1 : 0) | 2;
            }
            j(i2, 0);
        } else if (actionMasked == 1) {
            this.al.clear();
            i(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.ak);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.ak + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.aj != 1) {
                int i3 = x3 - this.am;
                int i4 = y2 - this.an;
                if (!zF || Math.abs(i3) <= this.aq) {
                    z = false;
                } else {
                    this.ao = x3;
                    z = true;
                }
                if (zG && Math.abs(i4) > this.aq) {
                    this.ap = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            E();
        } else if (actionMasked == 5) {
            this.ak = motionEvent.getPointerId(actionIndex);
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.ao = x4;
            this.am = x4;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.ap = y3;
            this.an = y3;
        } else if (actionMasked == 6) {
            c(motionEvent);
        }
        return this.aj == 1;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.S.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.S.get(i2).a(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00df A[PHI: r0
      0x00df: PHI (r0v36 int) = (r0v26 int), (r0v40 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    private void D() {
        VelocityTracker velocityTracker = this.al;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        i(0);
        C();
    }

    private void E() {
        D();
        setScrollState(0);
    }

    private void c(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.ak) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.ak = motionEvent.getPointerId(i2);
            int x2 = (int) (motionEvent.getX(i2) + 0.5f);
            this.ao = x2;
            this.am = x2;
            int y = (int) (motionEvent.getY(i2) + 0.5f);
            this.ap = y;
            this.an = y;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$i r0 = r5.n
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.v
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L77
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3c
            androidx.recyclerview.widget.RecyclerView$i r0 = r5.n
            boolean r0 = r0.g()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = 0
        L2d:
            androidx.recyclerview.widget.RecyclerView$i r3 = r5.n
            boolean r3 = r3.f()
            if (r3 == 0) goto L61
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L62
        L3c:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L60
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$i r3 = r5.n
            boolean r3 = r3.g()
            if (r3 == 0) goto L55
            float r0 = -r0
            goto L61
        L55:
            androidx.recyclerview.widget.RecyclerView$i r3 = r5.n
            boolean r3 = r3.f()
            if (r3 == 0) goto L60
            r3 = r0
            r0 = 0
            goto L62
        L60:
            r0 = 0
        L61:
            r3 = 0
        L62:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6a
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L77
        L6a:
            float r2 = r5.au
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.av
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.a(r2, r0, r6)
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        i iVar = this.n;
        if (iVar == null) {
            e(i2, i3);
            return;
        }
        boolean z = false;
        if (iVar.d()) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.n.a(this.e, this.D, i2, i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            if (z || this.m == null) {
                return;
            }
            if (this.D.f3116d == 1) {
                M();
            }
            this.n.d(i2, i3);
            this.D.i = true;
            N();
            this.n.e(i2, i3);
            if (this.n.n()) {
                this.n.d(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.D.i = true;
                N();
                this.n.e(i2, i3);
                return;
            }
            return;
        }
        if (this.r) {
            this.n.a(this.e, this.D, i2, i3);
            return;
        }
        if (this.w) {
            e();
            l();
            H();
            m();
            if (this.D.k) {
                this.D.g = true;
            } else {
                this.f.e();
                this.D.g = false;
            }
            this.w = false;
            a(false);
        } else if (this.D.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        a aVar = this.m;
        if (aVar != null) {
            this.D.e = aVar.getItemCount();
        } else {
            this.D.e = 0;
        }
        e();
        this.n.a(this.e, this.D, i2, i3);
        a(false);
        this.D.g = false;
    }

    void e(int i2, int i3) {
        setMeasuredDimension(i.a(i2, getPaddingLeft() + getPaddingRight(), androidx.core.g.v.k(this)), i.a(i3, getPaddingTop() + getPaddingBottom(), androidx.core.g.v.l(this)));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        k();
    }

    public void setItemAnimator(f fVar) {
        f fVar2 = this.z;
        if (fVar2 != null) {
            fVar2.endAnimations();
            this.z.setListener(null);
        }
        this.z = fVar;
        if (fVar != null) {
            fVar.setListener(this.az);
        }
    }

    void l() {
        this.ac++;
    }

    void m() {
        b(true);
    }

    void b(boolean z) {
        int i2 = this.ac - 1;
        this.ac = i2;
        if (i2 < 1) {
            this.ac = 0;
            if (z) {
                F();
                x();
            }
        }
    }

    boolean n() {
        AccessibilityManager accessibilityManager = this.aa;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    private void F() {
        int i2 = this.W;
        this.W = 0;
        if (i2 == 0 || !n()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(f.FLAG_MOVED);
        androidx.core.g.a.b.a(accessibilityEventObtain, i2);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    public boolean o() {
        return this.ac > 0;
    }

    boolean a(AccessibilityEvent accessibilityEvent) {
        if (!o()) {
            return false;
        }
        int iA = accessibilityEvent != null ? androidx.core.g.a.b.a(accessibilityEvent) : 0;
        this.W |= iA != 0 ? iA : 0;
        return true;
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (a(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    public f getItemAnimator() {
        return this.z;
    }

    void p() {
        if (this.G || !this.q) {
            return;
        }
        androidx.core.g.v.a(this, this.aF);
        this.G = true;
    }

    private boolean G() {
        return this.z != null && this.n.g_();
    }

    private void H() {
        if (this.x) {
            this.f.a();
            if (this.y) {
                this.n.a(this);
            }
        }
        if (G()) {
            this.f.b();
        } else {
            this.f.e();
        }
        boolean z = false;
        boolean z2 = this.E || this.F;
        this.D.j = this.t && this.z != null && (this.x || z2 || this.n.u) && (!this.x || this.m.hasStableIds());
        u uVar = this.D;
        if (uVar.j && z2 && !this.x && G()) {
            z = true;
        }
        uVar.k = z;
    }

    void q() {
        if (this.m == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.n == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.D.i = false;
        if (this.D.f3116d == 1) {
            M();
            this.n.f(this);
            N();
        } else if (this.f.f() || this.n.B() != getWidth() || this.n.C() != getHeight()) {
            this.n.f(this);
            N();
        } else {
            this.n.f(this);
        }
        O();
    }

    private void I() {
        int adapterPosition;
        View focusedChild = (this.aw && hasFocus() && this.m != null) ? getFocusedChild() : null;
        x xVarD = focusedChild != null ? d(focusedChild) : null;
        if (xVarD == null) {
            J();
            return;
        }
        this.D.m = this.m.hasStableIds() ? xVarD.getItemId() : -1L;
        u uVar = this.D;
        if (this.x) {
            adapterPosition = -1;
        } else {
            adapterPosition = xVarD.isRemoved() ? xVarD.mOldPosition : xVarD.getAdapterPosition();
        }
        uVar.l = adapterPosition;
        this.D.n = n(xVarD.itemView);
    }

    private void J() {
        this.D.m = -1L;
        this.D.l = -1;
        this.D.n = -1;
    }

    private View K() {
        x xVarD;
        int i2 = this.D.l != -1 ? this.D.l : 0;
        int iE = this.D.e();
        for (int i3 = i2; i3 < iE; i3++) {
            x xVarD2 = d(i3);
            if (xVarD2 == null) {
                break;
            }
            if (xVarD2.itemView.hasFocusable()) {
                return xVarD2.itemView;
            }
        }
        int iMin = Math.min(iE, i2);
        do {
            iMin--;
            if (iMin < 0 || (xVarD = d(iMin)) == null) {
                return null;
            }
        } while (!xVarD.itemView.hasFocusable());
        return xVarD.itemView;
    }

    private void L() {
        View viewFindViewById;
        if (!this.aw || this.m == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (N && (focusedChild.getParent() == null || !focusedChild.hasFocus())) {
                if (this.g.b() == 0) {
                    requestFocus();
                    return;
                }
            } else if (!this.g.c(focusedChild)) {
                return;
            }
        }
        View viewK = null;
        x xVarA = (this.D.m == -1 || !this.m.hasStableIds()) ? null : a(this.D.m);
        if (xVarA == null || this.g.c(xVarA.itemView) || !xVarA.itemView.hasFocusable()) {
            if (this.g.b() > 0) {
                viewK = K();
            }
        } else {
            viewK = xVarA.itemView;
        }
        if (viewK != null) {
            if (this.D.n != -1 && (viewFindViewById = viewK.findViewById(this.D.n)) != null && viewFindViewById.isFocusable()) {
                viewK = viewFindViewById;
            }
            viewK.requestFocus();
        }
    }

    private int n(View view) {
        int id2 = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id2 = view.getId();
            }
        }
        return id2;
    }

    final void a(u uVar) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.A.f3117a;
            uVar.o = overScroller.getFinalX() - overScroller.getCurrX();
            uVar.p = overScroller.getFinalY() - overScroller.getCurrY();
        } else {
            uVar.o = 0;
            uVar.p = 0;
        }
    }

    private void M() {
        this.D.a(1);
        a(this.D);
        this.D.i = false;
        e();
        this.h.a();
        l();
        H();
        I();
        u uVar = this.D;
        uVar.h = uVar.j && this.F;
        this.F = false;
        this.E = false;
        u uVar2 = this.D;
        uVar2.g = uVar2.k;
        this.D.e = this.m.getItemCount();
        a(this.aB);
        if (this.D.j) {
            int iB = this.g.b();
            for (int i2 = 0; i2 < iB; i2++) {
                x xVarE = e(this.g.b(i2));
                if (!xVarE.shouldIgnore() && (!xVarE.isInvalid() || this.m.hasStableIds())) {
                    this.h.a(xVarE, this.z.recordPreLayoutInformation(this.D, xVarE, f.buildAdapterChangeFlagsForAnimations(xVarE), xVarE.getUnmodifiedPayloads()));
                    if (this.D.h && xVarE.isUpdated() && !xVarE.isRemoved() && !xVarE.shouldIgnore() && !xVarE.isInvalid()) {
                        this.h.a(a(xVarE), xVarE);
                    }
                }
            }
        }
        if (this.D.k) {
            s();
            boolean z = this.D.f;
            this.D.f = false;
            this.n.c(this.e, this.D);
            this.D.f = z;
            for (int i3 = 0; i3 < this.g.b(); i3++) {
                x xVarE2 = e(this.g.b(i3));
                if (!xVarE2.shouldIgnore() && !this.h.d(xVarE2)) {
                    int iBuildAdapterChangeFlagsForAnimations = f.buildAdapterChangeFlagsForAnimations(xVarE2);
                    boolean zHasAnyOfTheFlags = xVarE2.hasAnyOfTheFlags(8192);
                    if (!zHasAnyOfTheFlags) {
                        iBuildAdapterChangeFlagsForAnimations |= 4096;
                    }
                    f.c cVarRecordPreLayoutInformation = this.z.recordPreLayoutInformation(this.D, xVarE2, iBuildAdapterChangeFlagsForAnimations, xVarE2.getUnmodifiedPayloads());
                    if (zHasAnyOfTheFlags) {
                        a(xVarE2, cVarRecordPreLayoutInformation);
                    } else {
                        this.h.b(xVarE2, cVarRecordPreLayoutInformation);
                    }
                }
            }
            t();
        } else {
            t();
        }
        m();
        a(false);
        this.D.f3116d = 2;
    }

    private void N() {
        e();
        l();
        this.D.a(6);
        this.f.e();
        this.D.e = this.m.getItemCount();
        this.D.f3115c = 0;
        this.D.g = false;
        this.n.c(this.e, this.D);
        this.D.f = false;
        this.Q = null;
        u uVar = this.D;
        uVar.j = uVar.j && this.z != null;
        this.D.f3116d = 4;
        m();
        a(false);
    }

    private void O() {
        this.D.a(4);
        e();
        l();
        this.D.f3116d = 1;
        if (this.D.j) {
            for (int iB = this.g.b() - 1; iB >= 0; iB--) {
                x xVarE = e(this.g.b(iB));
                if (!xVarE.shouldIgnore()) {
                    long jA = a(xVarE);
                    f.c cVarRecordPostLayoutInformation = this.z.recordPostLayoutInformation(this.D, xVarE);
                    x xVarA = this.h.a(jA);
                    if (xVarA != null && !xVarA.shouldIgnore()) {
                        boolean zA = this.h.a(xVarA);
                        boolean zA2 = this.h.a(xVarE);
                        if (zA && xVarA == xVarE) {
                            this.h.c(xVarE, cVarRecordPostLayoutInformation);
                        } else {
                            f.c cVarB = this.h.b(xVarA);
                            this.h.c(xVarE, cVarRecordPostLayoutInformation);
                            f.c cVarC = this.h.c(xVarE);
                            if (cVarB == null) {
                                a(jA, xVarE, xVarA);
                            } else {
                                a(xVarA, xVarE, cVarB, cVarC, zA, zA2);
                            }
                        }
                    } else {
                        this.h.c(xVarE, cVarRecordPostLayoutInformation);
                    }
                }
            }
            this.h.a(this.aG);
        }
        this.n.b(this.e);
        u uVar = this.D;
        uVar.f3114b = uVar.e;
        this.x = false;
        this.y = false;
        this.D.j = false;
        this.D.k = false;
        this.n.u = false;
        if (this.e.f3100b != null) {
            this.e.f3100b.clear();
        }
        if (this.n.y) {
            this.n.x = 0;
            this.n.y = false;
            this.e.b();
        }
        this.n.a(this.D);
        m();
        a(false);
        this.h.a();
        int[] iArr = this.aB;
        if (k(iArr[0], iArr[1])) {
            i(0, 0);
        }
        L();
        J();
    }

    private void a(long j2, x xVar, x xVar2) {
        int iB = this.g.b();
        for (int i2 = 0; i2 < iB; i2++) {
            x xVarE = e(this.g.b(i2));
            if (xVarE != xVar && a(xVarE) == j2) {
                a aVar = this.m;
                if (aVar != null && aVar.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + xVarE + " \n View Holder 2:" + xVar + a());
                }
                throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + xVarE + " \n View Holder 2:" + xVar + a());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + xVar2 + " cannot be found but it is necessary for " + xVar + a());
    }

    void a(x xVar, f.c cVar) {
        xVar.setFlags(0, 8192);
        if (this.D.h && xVar.isUpdated() && !xVar.isRemoved() && !xVar.shouldIgnore()) {
            this.h.a(a(xVar), xVar);
        }
        this.h.a(xVar, cVar);
    }

    private void a(int[] iArr) {
        int iB = this.g.b();
        if (iB == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Reader.READ_DONE;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < iB; i4++) {
            x xVarE = e(this.g.b(i4));
            if (!xVarE.shouldIgnore()) {
                int layoutPosition = xVarE.getLayoutPosition();
                if (layoutPosition < i2) {
                    i2 = layoutPosition;
                }
                if (layoutPosition > i3) {
                    i3 = layoutPosition;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    private boolean k(int i2, int i3) {
        a(this.aB);
        int[] iArr = this.aB;
        return (iArr[0] == i2 && iArr[1] == i3) ? false : true;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z) {
        x xVarE = e(view);
        if (xVarE != null) {
            if (xVarE.isTmpDetached()) {
                xVarE.clearTmpDetachFlag();
            } else if (!xVarE.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + xVarE + a());
            }
        }
        view.clearAnimation();
        l(view);
        super.removeDetachedView(view, z);
    }

    long a(x xVar) {
        return this.m.hasStableIds() ? xVar.getItemId() : xVar.mPosition;
    }

    void a(x xVar, f.c cVar, f.c cVar2) {
        xVar.setIsRecyclable(false);
        if (this.z.animateAppearance(xVar, cVar, cVar2)) {
            p();
        }
    }

    void b(x xVar, f.c cVar, f.c cVar2) {
        e(xVar);
        xVar.setIsRecyclable(false);
        if (this.z.animateDisappearance(xVar, cVar, cVar2)) {
            p();
        }
    }

    private void a(x xVar, x xVar2, f.c cVar, f.c cVar2, boolean z, boolean z2) {
        xVar.setIsRecyclable(false);
        if (z) {
            e(xVar);
        }
        if (xVar != xVar2) {
            if (z2) {
                e(xVar2);
            }
            xVar.mShadowedHolder = xVar2;
            e(xVar);
            this.e.c(xVar);
            xVar2.setIsRecyclable(false);
            xVar2.mShadowingHolder = xVar;
        }
        if (this.z.animateChange(xVar, xVar2, cVar, cVar2)) {
            p();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        androidx.core.c.j.a("RV OnLayout");
        q();
        androidx.core.c.j.a();
        this.t = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.U == 0 && !this.v) {
            super.requestLayout();
        } else {
            this.u = true;
        }
    }

    void r() {
        int iC = this.g.c();
        for (int i2 = 0; i2 < iC; i2++) {
            ((j) this.g.d(i2).getLayoutParams()).e = true;
        }
        this.e.j();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        int size = this.p.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            this.p.get(i2).b(canvas, this, this.D);
        }
        EdgeEffect edgeEffect = this.af;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.i ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.af;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.ag;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.i) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.ag;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.ah;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.i ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.ah;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.ai;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.i) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.ai;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.z == null || this.p.size() <= 0 || !this.z.isRunning()) ? z : true) {
            androidx.core.g.v.e(this);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.p.get(i2).a(canvas, this, this.D);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof j) && this.n.a((j) layoutParams);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        i iVar = this.n;
        if (iVar == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + a());
        }
        return iVar.a();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        i iVar = this.n;
        if (iVar == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + a());
        }
        return iVar.a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        i iVar = this.n;
        if (iVar == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + a());
        }
        return iVar.a(layoutParams);
    }

    void s() {
        int iC = this.g.c();
        for (int i2 = 0; i2 < iC; i2++) {
            x xVarE = e(this.g.d(i2));
            if (!xVarE.shouldIgnore()) {
                xVarE.saveOldPosition();
            }
        }
    }

    void t() {
        int iC = this.g.c();
        for (int i2 = 0; i2 < iC; i2++) {
            x xVarE = e(this.g.d(i2));
            if (!xVarE.shouldIgnore()) {
                xVarE.clearOldPosition();
            }
        }
        this.e.i();
    }

    void f(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int iC = this.g.c();
        if (i2 < i3) {
            i6 = -1;
            i5 = i2;
            i4 = i3;
        } else {
            i4 = i2;
            i5 = i3;
            i6 = 1;
        }
        for (int i7 = 0; i7 < iC; i7++) {
            x xVarE = e(this.g.d(i7));
            if (xVarE != null && xVarE.mPosition >= i5 && xVarE.mPosition <= i4) {
                if (xVarE.mPosition == i2) {
                    xVarE.offsetPosition(i3 - i2, false);
                } else {
                    xVarE.offsetPosition(i6, false);
                }
                this.D.f = true;
            }
        }
        this.e.a(i2, i3);
        requestLayout();
    }

    void g(int i2, int i3) {
        int iC = this.g.c();
        for (int i4 = 0; i4 < iC; i4++) {
            x xVarE = e(this.g.d(i4));
            if (xVarE != null && !xVarE.shouldIgnore() && xVarE.mPosition >= i2) {
                xVarE.offsetPosition(i3, false);
                this.D.f = true;
            }
        }
        this.e.b(i2, i3);
        requestLayout();
    }

    void a(int i2, int i3, boolean z) {
        int i4 = i2 + i3;
        int iC = this.g.c();
        for (int i5 = 0; i5 < iC; i5++) {
            x xVarE = e(this.g.d(i5));
            if (xVarE != null && !xVarE.shouldIgnore()) {
                if (xVarE.mPosition >= i4) {
                    xVarE.offsetPosition(-i3, z);
                    this.D.f = true;
                } else if (xVarE.mPosition >= i2) {
                    xVarE.flagRemovedAndOffsetPosition(i2 - 1, -i3, z);
                    this.D.f = true;
                }
            }
        }
        this.e.a(i2, i3, z);
        requestLayout();
    }

    void a(int i2, int i3, Object obj) {
        int iC = this.g.c();
        int i4 = i2 + i3;
        for (int i5 = 0; i5 < iC; i5++) {
            View viewD = this.g.d(i5);
            x xVarE = e(viewD);
            if (xVarE != null && !xVarE.shouldIgnore() && xVarE.mPosition >= i2 && xVarE.mPosition < i4) {
                xVarE.addFlags(2);
                xVarE.addChangePayload(obj);
                ((j) viewD.getLayoutParams()).e = true;
            }
        }
        this.e.c(i2, i3);
    }

    boolean b(x xVar) {
        f fVar = this.z;
        return fVar == null || fVar.canReuseUpdatedViewHolder(xVar, xVar.getUnmodifiedPayloads());
    }

    void c(boolean z) {
        this.y = z | this.y;
        this.x = true;
        u();
    }

    void u() {
        int iC = this.g.c();
        for (int i2 = 0; i2 < iC; i2++) {
            x xVarE = e(this.g.d(i2));
            if (xVarE != null && !xVarE.shouldIgnore()) {
                xVarE.addFlags(6);
            }
        }
        r();
        this.e.h();
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.aw;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.aw = z;
    }

    public x b(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent != this) {
            throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
        }
        return e(view);
    }

    public View c(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public x d(View view) {
        View viewC = c(view);
        if (viewC == null) {
            return null;
        }
        return b(viewC);
    }

    static x e(View view) {
        if (view == null) {
            return null;
        }
        return ((j) view.getLayoutParams()).f3091c;
    }

    public int f(View view) {
        x xVarE = e(view);
        if (xVarE != null) {
            return xVarE.getAdapterPosition();
        }
        return -1;
    }

    public int g(View view) {
        x xVarE = e(view);
        if (xVarE != null) {
            return xVarE.getLayoutPosition();
        }
        return -1;
    }

    public x d(int i2) {
        x xVar = null;
        if (this.x) {
            return null;
        }
        int iC = this.g.c();
        for (int i3 = 0; i3 < iC; i3++) {
            x xVarE = e(this.g.d(i3));
            if (xVarE != null && !xVarE.isRemoved() && d(xVarE) == i2) {
                if (!this.g.c(xVarE.itemView)) {
                    return xVarE;
                }
                xVar = xVarE;
            }
        }
        return xVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.recyclerview.widget.RecyclerView.x a(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.b r0 = r5.g
            int r0 = r0.c()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            androidx.recyclerview.widget.b r3 = r5.g
            android.view.View r3 = r3.d(r2)
            androidx.recyclerview.widget.RecyclerView$x r3 = e(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.isRemoved()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.mPosition
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.getLayoutPosition()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            androidx.recyclerview.widget.b r1 = r5.g
            android.view.View r4 = r3.itemView
            boolean r1 = r1.c(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.a(int, boolean):androidx.recyclerview.widget.RecyclerView$x");
    }

    public x a(long j2) {
        a aVar = this.m;
        x xVar = null;
        if (aVar != null && aVar.hasStableIds()) {
            int iC = this.g.c();
            for (int i2 = 0; i2 < iC; i2++) {
                x xVarE = e(this.g.d(i2));
                if (xVarE != null && !xVarE.isRemoved() && xVarE.getItemId() == j2) {
                    if (!this.g.c(xVarE.itemView)) {
                        return xVarE;
                    }
                    xVar = xVarE;
                }
            }
        }
        return xVar;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public void e(int i2) {
        int iB = this.g.b();
        for (int i3 = 0; i3 < iB; i3++) {
            this.g.b(i3).offsetTopAndBottom(i2);
        }
    }

    public void f(int i2) {
        int iB = this.g.b();
        for (int i3 = 0; i3 < iB; i3++) {
            this.g.b(i3).offsetLeftAndRight(i2);
        }
    }

    public void a(View view, Rect rect) {
        b(view, rect);
    }

    static void b(View view, Rect rect) {
        j jVar = (j) view.getLayoutParams();
        Rect rect2 = jVar.f3092d;
        rect.set((view.getLeft() - rect2.left) - jVar.leftMargin, (view.getTop() - rect2.top) - jVar.topMargin, view.getRight() + rect2.right + jVar.rightMargin, view.getBottom() + rect2.bottom + jVar.bottomMargin);
    }

    Rect j(View view) {
        j jVar = (j) view.getLayoutParams();
        if (!jVar.e) {
            return jVar.f3092d;
        }
        if (this.D.a() && (jVar.j_() || jVar.h_())) {
            return jVar.f3092d;
        }
        Rect rect = jVar.f3092d;
        rect.set(0, 0, 0, 0);
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.k.set(0, 0, 0, 0);
            this.p.get(i2).a(this.k, view, this, this.D);
            rect.left += this.k.left;
            rect.top += this.k.top;
            rect.right += this.k.right;
            rect.bottom += this.k.bottom;
        }
        jVar.e = false;
        return rect;
    }

    void i(int i2, int i3) {
        this.ad++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i2, scrollY - i3);
        h(i2, i3);
        n nVar = this.ax;
        if (nVar != null) {
            nVar.onScrolled(this, i2, i3);
        }
        List<n> list = this.ay;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.ay.get(size).onScrolled(this, i2, i3);
            }
        }
        this.ad--;
    }

    void h(int i2) {
        i iVar = this.n;
        if (iVar != null) {
            iVar.l(i2);
        }
        g(i2);
        n nVar = this.ax;
        if (nVar != null) {
            nVar.onScrollStateChanged(this, i2);
        }
        List<n> list = this.ay;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.ay.get(size).onScrollStateChanged(this, i2);
            }
        }
    }

    public boolean v() {
        return !this.t || this.x || this.f.d();
    }

    class w implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        OverScroller f3117a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3120d;
        private int e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Interpolator f3118b = RecyclerView.K;
        private boolean f = false;
        private boolean g = false;

        w() {
            this.f3117a = new OverScroller(RecyclerView.this.getContext(), RecyclerView.K);
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            if (RecyclerView.this.n == null) {
                b();
                return;
            }
            this.g = false;
            this.f = true;
            RecyclerView.this.d();
            OverScroller overScroller = this.f3117a;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i3 = currX - this.f3120d;
                int i4 = currY - this.e;
                this.f3120d = currX;
                this.e = currY;
                RecyclerView.this.I[0] = 0;
                RecyclerView.this.I[1] = 0;
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.a(i3, i4, recyclerView.I, (int[]) null, 1)) {
                    i3 -= RecyclerView.this.I[0];
                    i4 -= RecyclerView.this.I[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.c(i3, i4);
                }
                if (RecyclerView.this.m != null) {
                    RecyclerView.this.I[0] = 0;
                    RecyclerView.this.I[1] = 0;
                    RecyclerView recyclerView2 = RecyclerView.this;
                    recyclerView2.a(i3, i4, recyclerView2.I);
                    i = RecyclerView.this.I[0];
                    i2 = RecyclerView.this.I[1];
                    i3 -= i;
                    i4 -= i2;
                    t tVar = RecyclerView.this.n.t;
                    if (tVar != null && !tVar.g() && tVar.h()) {
                        int iE = RecyclerView.this.D.e();
                        if (iE == 0) {
                            tVar.f();
                        } else if (tVar.i() >= iE) {
                            tVar.c(iE - 1);
                            tVar.a(i, i2);
                        } else {
                            tVar.a(i, i2);
                        }
                    }
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (!RecyclerView.this.p.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView.this.I[0] = 0;
                RecyclerView.this.I[1] = 0;
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.a(i, i2, i3, i4, null, 1, recyclerView3.I);
                int i5 = i3 - RecyclerView.this.I[0];
                int i6 = i4 - RecyclerView.this.I[1];
                if (i != 0 || i2 != 0) {
                    RecyclerView.this.i(i, i2);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i5 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i6 != 0));
                t tVar2 = RecyclerView.this.n.t;
                if (!(tVar2 != null && tVar2.g()) && z) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i7 = i5 < 0 ? -currVelocity : i5 > 0 ? currVelocity : 0;
                        if (i6 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i6 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.d(i7, currVelocity);
                    }
                    if (RecyclerView.f3070d) {
                        RecyclerView.this.C.a();
                    }
                } else {
                    a();
                    if (RecyclerView.this.B != null) {
                        RecyclerView.this.B.a(RecyclerView.this, i, i2);
                    }
                }
            }
            t tVar3 = RecyclerView.this.n.t;
            if (tVar3 != null && tVar3.g()) {
                tVar3.a(0, 0);
            }
            this.f = false;
            if (this.g) {
                c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.i(1);
            }
        }

        void a() {
            if (this.f) {
                this.g = true;
            } else {
                c();
            }
        }

        private void c() {
            RecyclerView.this.removeCallbacks(this);
            androidx.core.g.v.a(RecyclerView.this, this);
        }

        public void a(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.e = 0;
            this.f3120d = 0;
            if (this.f3118b != RecyclerView.K) {
                this.f3118b = RecyclerView.K;
                this.f3117a = new OverScroller(RecyclerView.this.getContext(), RecyclerView.K);
            }
            this.f3117a.fling(0, 0, i, i2, Integer.MIN_VALUE, Reader.READ_DONE, Integer.MIN_VALUE, Reader.READ_DONE);
            a();
        }

        public void a(int i, int i2, int i3, Interpolator interpolator) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = a(i, i2, 0, 0);
            }
            int i4 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.K;
            }
            if (this.f3118b != interpolator) {
                this.f3118b = interpolator;
                this.f3117a = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.e = 0;
            this.f3120d = 0;
            RecyclerView.this.setScrollState(2);
            this.f3117a.startScroll(0, 0, i, i2, i4);
            if (Build.VERSION.SDK_INT < 23) {
                this.f3117a.computeScrollOffset();
            }
            a();
        }

        private float a(float f) {
            return (float) Math.sin((f - 0.5f) * 0.47123894f);
        }

        private int a(int i, int i2, int i3, int i4) {
            int iRound;
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt((i3 * i3) + (i4 * i4));
            int iSqrt2 = (int) Math.sqrt((i * i) + (i2 * i2));
            RecyclerView recyclerView = RecyclerView.this;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            int i5 = width / 2;
            float f = width;
            float f2 = i5;
            float fA = f2 + (a(Math.min(1.0f, (iSqrt2 * 1.0f) / f)) * f2);
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fA / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
            }
            return Math.min(iRound, 2000);
        }

        public void b() {
            RecyclerView.this.removeCallbacks(this);
            this.f3117a.abortAnimation();
        }
    }

    void w() {
        int iB = this.g.b();
        for (int i2 = 0; i2 < iB; i2++) {
            View viewB = this.g.b(i2);
            x xVarB = b(viewB);
            if (xVarB != null && xVarB.mShadowingHolder != null) {
                View view = xVarB.mShadowingHolder.itemView;
                int left = viewB.getLeft();
                int top = viewB.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    private class r extends c {
        r() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public void a() {
            RecyclerView.this.a((String) null);
            RecyclerView.this.D.f = true;
            RecyclerView.this.c(true);
            if (RecyclerView.this.f.d()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public void a(int i, int i2, Object obj) {
            RecyclerView.this.a((String) null);
            if (RecyclerView.this.f.a(i, i2, obj)) {
                b();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public void b(int i, int i2) {
            RecyclerView.this.a((String) null);
            if (RecyclerView.this.f.b(i, i2)) {
                b();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public void c(int i, int i2) {
            RecyclerView.this.a((String) null);
            if (RecyclerView.this.f.c(i, i2)) {
                b();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public void a(int i, int i2, int i3) {
            RecyclerView.this.a((String) null);
            if (RecyclerView.this.f.a(i, i2, i3)) {
                b();
            }
        }

        void b() {
            if (RecyclerView.f3069c && RecyclerView.this.r && RecyclerView.this.q) {
                RecyclerView recyclerView = RecyclerView.this;
                androidx.core.g.v.a(recyclerView, recyclerView.j);
            } else {
                RecyclerView.this.w = true;
                RecyclerView.this.requestLayout();
            }
        }
    }

    public static class e {
        protected EdgeEffect a(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SparseArray<a> f3093a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3094b = 0;

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ArrayList<x> f3095a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f3096b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f3097c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f3098d = 0;

            a() {
            }
        }

        public void a() {
            for (int i = 0; i < this.f3093a.size(); i++) {
                this.f3093a.valueAt(i).f3095a.clear();
            }
        }

        public x a(int i) {
            a aVar = this.f3093a.get(i);
            if (aVar == null || aVar.f3095a.isEmpty()) {
                return null;
            }
            ArrayList<x> arrayList = aVar.f3095a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).isAttachedToTransitionOverlay()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        public void a(x xVar) {
            int itemViewType = xVar.getItemViewType();
            ArrayList<x> arrayList = b(itemViewType).f3095a;
            if (this.f3093a.get(itemViewType).f3096b <= arrayList.size()) {
                return;
            }
            xVar.resetInternal();
            arrayList.add(xVar);
        }

        long a(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        void a(int i, long j) {
            a aVarB = b(i);
            aVarB.f3097c = a(aVarB.f3097c, j);
        }

        void b(int i, long j) {
            a aVarB = b(i);
            aVarB.f3098d = a(aVarB.f3098d, j);
        }

        boolean a(int i, long j, long j2) {
            long j3 = b(i).f3097c;
            return j3 == 0 || j + j3 < j2;
        }

        boolean b(int i, long j, long j2) {
            long j3 = b(i).f3098d;
            return j3 == 0 || j + j3 < j2;
        }

        void b() {
            this.f3094b++;
        }

        void c() {
            this.f3094b--;
        }

        void a(a aVar, a aVar2, boolean z) {
            if (aVar != null) {
                c();
            }
            if (!z && this.f3094b == 0) {
                a();
            }
            if (aVar2 != null) {
                b();
            }
        }

        private a b(int i) {
            a aVar = this.f3093a.get(i);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f3093a.put(i, aVar2);
            return aVar2;
        }
    }

    static RecyclerView k(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView recyclerViewK = k(viewGroup.getChildAt(i2));
            if (recyclerViewK != null) {
                return recyclerViewK;
            }
        }
        return null;
    }

    static void c(x xVar) {
        if (xVar.mNestedRecyclerView != null) {
            RecyclerView recyclerView = xVar.mNestedRecyclerView.get();
            while (recyclerView != null) {
                if (recyclerView == xVar.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            xVar.mNestedRecyclerView = null;
        }
    }

    long getNanoTime() {
        if (f3070d) {
            return System.nanoTime();
        }
        return 0L;
    }

    public final class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ArrayList<x> f3099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<x> f3100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<x> f3101c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f3102d;
        o e;
        private final List<x> g;
        private int h;
        private v i;

        public p() {
            ArrayList<x> arrayList = new ArrayList<>();
            this.f3099a = arrayList;
            this.f3100b = null;
            this.f3101c = new ArrayList<>();
            this.g = Collections.unmodifiableList(arrayList);
            this.h = 2;
            this.f3102d = 2;
        }

        public void a() {
            this.f3099a.clear();
            d();
        }

        public void a(int i) {
            this.h = i;
            b();
        }

        void b() {
            this.f3102d = this.h + (RecyclerView.this.n != null ? RecyclerView.this.n.x : 0);
            for (int size = this.f3101c.size() - 1; size >= 0 && this.f3101c.size() > this.f3102d; size--) {
                d(size);
            }
        }

        public List<x> c() {
            return this.g;
        }

        boolean a(x xVar) {
            if (xVar.isRemoved()) {
                return RecyclerView.this.D.a();
            }
            if (xVar.mPosition < 0 || xVar.mPosition >= RecyclerView.this.m.getItemCount()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + xVar + RecyclerView.this.a());
            }
            if (RecyclerView.this.D.a() || RecyclerView.this.m.getItemViewType(xVar.mPosition) == xVar.getItemViewType()) {
                return !RecyclerView.this.m.hasStableIds() || xVar.getItemId() == RecyclerView.this.m.getItemId(xVar.mPosition);
            }
            return false;
        }

        private boolean a(x xVar, int i, int i2, long j) {
            xVar.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = xVar.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != Long.MAX_VALUE && !this.e.b(itemViewType, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.m.bindViewHolder(xVar, i);
            this.e.b(xVar.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            e(xVar);
            if (!RecyclerView.this.D.a()) {
                return true;
            }
            xVar.mPreLayoutPosition = i2;
            return true;
        }

        public int b(int i) {
            if (i >= 0 && i < RecyclerView.this.D.e()) {
                return !RecyclerView.this.D.a() ? i : RecyclerView.this.f.b(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.D.e() + RecyclerView.this.a());
        }

        public View c(int i) {
            return a(i, false);
        }

        View a(int i, boolean z) {
            return a(i, z, Long.MAX_VALUE).itemView;
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x0210  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x022c A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:108:0x022f  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0183 A[PHI: r1 r4
          0x0183: PHI (r1v12 androidx.recyclerview.widget.RecyclerView$x) = (r1v11 androidx.recyclerview.widget.RecyclerView$x), (r1v31 androidx.recyclerview.widget.RecyclerView$x) binds: [B:28:0x005d, B:59:0x0102] A[DONT_GENERATE, DONT_INLINE]
          0x0183: PHI (r4v3 boolean) = (r4v2 boolean), (r4v7 boolean) binds: [B:28:0x005d, B:59:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:82:0x01a4  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01d2  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x0202  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        androidx.recyclerview.widget.RecyclerView.x a(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instruction units count: 619
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.p.a(int, boolean, long):androidx.recyclerview.widget.RecyclerView$x");
        }

        private void e(x xVar) {
            if (RecyclerView.this.n()) {
                View view = xVar.itemView;
                if (androidx.core.g.v.f(view) == 0) {
                    androidx.core.g.v.b(view, 1);
                }
                if (RecyclerView.this.H == null) {
                    return;
                }
                androidx.core.g.a aVarC = RecyclerView.this.H.c();
                if (aVarC instanceof m.a) {
                    ((m.a) aVarC).c(view);
                }
                androidx.core.g.v.a(view, aVarC);
            }
        }

        private void f(x xVar) {
            if (xVar.itemView instanceof ViewGroup) {
                a((ViewGroup) xVar.itemView, false);
            }
        }

        private void a(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    a((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        public void a(View view) {
            x xVarE = RecyclerView.e(view);
            if (xVarE.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (xVarE.isScrap()) {
                xVarE.unScrap();
            } else if (xVarE.wasReturnedFromScrap()) {
                xVarE.clearReturnedFromScrapFlag();
            }
            b(xVarE);
            if (RecyclerView.this.z == null || xVarE.isRecyclable()) {
                return;
            }
            RecyclerView.this.z.endAnimation(xVarE);
        }

        void d() {
            for (int size = this.f3101c.size() - 1; size >= 0; size--) {
                d(size);
            }
            this.f3101c.clear();
            if (RecyclerView.f3070d) {
                RecyclerView.this.C.a();
            }
        }

        void d(int i) {
            a(this.f3101c.get(i), true);
            this.f3101c.remove(i);
        }

        void b(x xVar) {
            boolean z;
            boolean z2 = true;
            if (xVar.isScrap() || xVar.itemView.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(xVar.isScrap());
                sb.append(" isAttached:");
                sb.append(xVar.itemView.getParent() != null);
                sb.append(RecyclerView.this.a());
                throw new IllegalArgumentException(sb.toString());
            }
            if (xVar.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + xVar + RecyclerView.this.a());
            }
            if (xVar.shouldIgnore()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.a());
            }
            boolean zDoesTransientStatePreventRecycling = xVar.doesTransientStatePreventRecycling();
            if ((RecyclerView.this.m != null && zDoesTransientStatePreventRecycling && RecyclerView.this.m.onFailedToRecycleView(xVar)) || xVar.isRecyclable()) {
                if (this.f3102d <= 0 || xVar.hasAnyOfTheFlags(526)) {
                    z = false;
                } else {
                    int size = this.f3101c.size();
                    if (size >= this.f3102d && size > 0) {
                        d(0);
                        size--;
                    }
                    if (RecyclerView.f3070d && size > 0 && !RecyclerView.this.C.a(xVar.mPosition)) {
                        int i = size - 1;
                        while (i >= 0) {
                            if (!RecyclerView.this.C.a(this.f3101c.get(i).mPosition)) {
                                break;
                            } else {
                                i--;
                            }
                        }
                        size = i + 1;
                    }
                    this.f3101c.add(size, xVar);
                    z = true;
                }
                if (z) {
                    z = z;
                    z2 = false;
                } else {
                    a(xVar, true);
                    z = z;
                }
            } else {
                z2 = false;
            }
            RecyclerView.this.h.g(xVar);
            if (z || z2 || !zDoesTransientStatePreventRecycling) {
                return;
            }
            xVar.mOwnerRecyclerView = null;
        }

        void a(x xVar, boolean z) {
            RecyclerView.c(xVar);
            View view = xVar.itemView;
            if (RecyclerView.this.H != null) {
                androidx.core.g.a aVarC = RecyclerView.this.H.c();
                androidx.core.g.v.a(view, aVarC instanceof m.a ? ((m.a) aVarC).d(view) : null);
            }
            if (z) {
                d(xVar);
            }
            xVar.mOwnerRecyclerView = null;
            g().a(xVar);
        }

        void b(View view) {
            x xVarE = RecyclerView.e(view);
            xVarE.mScrapContainer = null;
            xVarE.mInChangeScrap = false;
            xVarE.clearReturnedFromScrapFlag();
            b(xVarE);
        }

        void c(View view) {
            x xVarE = RecyclerView.e(view);
            if (xVarE.hasAnyOfTheFlags(12) || !xVarE.isUpdated() || RecyclerView.this.b(xVarE)) {
                if (xVarE.isInvalid() && !xVarE.isRemoved() && !RecyclerView.this.m.hasStableIds()) {
                    throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.a());
                }
                xVarE.setScrapContainer(this, false);
                this.f3099a.add(xVarE);
                return;
            }
            if (this.f3100b == null) {
                this.f3100b = new ArrayList<>();
            }
            xVarE.setScrapContainer(this, true);
            this.f3100b.add(xVarE);
        }

        void c(x xVar) {
            if (xVar.mInChangeScrap) {
                this.f3100b.remove(xVar);
            } else {
                this.f3099a.remove(xVar);
            }
            xVar.mScrapContainer = null;
            xVar.mInChangeScrap = false;
            xVar.clearReturnedFromScrapFlag();
        }

        int e() {
            return this.f3099a.size();
        }

        View e(int i) {
            return this.f3099a.get(i).itemView;
        }

        void f() {
            this.f3099a.clear();
            ArrayList<x> arrayList = this.f3100b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        x f(int i) {
            int size;
            int iB;
            ArrayList<x> arrayList = this.f3100b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    x xVar = this.f3100b.get(i2);
                    if (!xVar.wasReturnedFromScrap() && xVar.getLayoutPosition() == i) {
                        xVar.addFlags(32);
                        return xVar;
                    }
                }
                if (RecyclerView.this.m.hasStableIds() && (iB = RecyclerView.this.f.b(i)) > 0 && iB < RecyclerView.this.m.getItemCount()) {
                    long itemId = RecyclerView.this.m.getItemId(iB);
                    for (int i3 = 0; i3 < size; i3++) {
                        x xVar2 = this.f3100b.get(i3);
                        if (!xVar2.wasReturnedFromScrap() && xVar2.getItemId() == itemId) {
                            xVar2.addFlags(32);
                            return xVar2;
                        }
                    }
                }
            }
            return null;
        }

        x b(int i, boolean z) {
            View viewC;
            int size = this.f3099a.size();
            for (int i2 = 0; i2 < size; i2++) {
                x xVar = this.f3099a.get(i2);
                if (!xVar.wasReturnedFromScrap() && xVar.getLayoutPosition() == i && !xVar.isInvalid() && (RecyclerView.this.D.g || !xVar.isRemoved())) {
                    xVar.addFlags(32);
                    return xVar;
                }
            }
            if (!z && (viewC = RecyclerView.this.g.c(i)) != null) {
                x xVarE = RecyclerView.e(viewC);
                RecyclerView.this.g.e(viewC);
                int iB = RecyclerView.this.g.b(viewC);
                if (iB == -1) {
                    throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + xVarE + RecyclerView.this.a());
                }
                RecyclerView.this.g.e(iB);
                c(viewC);
                xVarE.addFlags(8224);
                return xVarE;
            }
            int size2 = this.f3101c.size();
            for (int i3 = 0; i3 < size2; i3++) {
                x xVar2 = this.f3101c.get(i3);
                if (!xVar2.isInvalid() && xVar2.getLayoutPosition() == i && !xVar2.isAttachedToTransitionOverlay()) {
                    if (!z) {
                        this.f3101c.remove(i3);
                    }
                    return xVar2;
                }
            }
            return null;
        }

        x a(long j, int i, boolean z) {
            for (int size = this.f3099a.size() - 1; size >= 0; size--) {
                x xVar = this.f3099a.get(size);
                if (xVar.getItemId() == j && !xVar.wasReturnedFromScrap()) {
                    if (i == xVar.getItemViewType()) {
                        xVar.addFlags(32);
                        if (xVar.isRemoved() && !RecyclerView.this.D.a()) {
                            xVar.setFlags(2, 14);
                        }
                        return xVar;
                    }
                    if (!z) {
                        this.f3099a.remove(size);
                        RecyclerView.this.removeDetachedView(xVar.itemView, false);
                        b(xVar.itemView);
                    }
                }
            }
            int size2 = this.f3101c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                x xVar2 = this.f3101c.get(size2);
                if (xVar2.getItemId() == j && !xVar2.isAttachedToTransitionOverlay()) {
                    if (i == xVar2.getItemViewType()) {
                        if (!z) {
                            this.f3101c.remove(size2);
                        }
                        return xVar2;
                    }
                    if (!z) {
                        d(size2);
                        return null;
                    }
                }
            }
        }

        void d(x xVar) {
            if (RecyclerView.this.o != null) {
                RecyclerView.this.o.a(xVar);
            }
            if (RecyclerView.this.m != null) {
                RecyclerView.this.m.onViewRecycled(xVar);
            }
            if (RecyclerView.this.D != null) {
                RecyclerView.this.h.g(xVar);
            }
        }

        void a(a aVar, a aVar2, boolean z) {
            a();
            g().a(aVar, aVar2, z);
        }

        void a(int i, int i2) {
            int i3;
            int i4;
            int i5;
            if (i < i2) {
                i3 = -1;
                i5 = i;
                i4 = i2;
            } else {
                i3 = 1;
                i4 = i;
                i5 = i2;
            }
            int size = this.f3101c.size();
            for (int i6 = 0; i6 < size; i6++) {
                x xVar = this.f3101c.get(i6);
                if (xVar != null && xVar.mPosition >= i5 && xVar.mPosition <= i4) {
                    if (xVar.mPosition == i) {
                        xVar.offsetPosition(i2 - i, false);
                    } else {
                        xVar.offsetPosition(i3, false);
                    }
                }
            }
        }

        void b(int i, int i2) {
            int size = this.f3101c.size();
            for (int i3 = 0; i3 < size; i3++) {
                x xVar = this.f3101c.get(i3);
                if (xVar != null && xVar.mPosition >= i) {
                    xVar.offsetPosition(i2, true);
                }
            }
        }

        void a(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.f3101c.size() - 1; size >= 0; size--) {
                x xVar = this.f3101c.get(size);
                if (xVar != null) {
                    if (xVar.mPosition >= i3) {
                        xVar.offsetPosition(-i2, z);
                    } else if (xVar.mPosition >= i) {
                        xVar.addFlags(8);
                        d(size);
                    }
                }
            }
        }

        void a(v vVar) {
            this.i = vVar;
        }

        void a(o oVar) {
            o oVar2 = this.e;
            if (oVar2 != null) {
                oVar2.c();
            }
            this.e = oVar;
            if (oVar == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.e.b();
        }

        o g() {
            if (this.e == null) {
                this.e = new o();
            }
            return this.e;
        }

        void c(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.f3101c.size() - 1; size >= 0; size--) {
                x xVar = this.f3101c.get(size);
                if (xVar != null && (i3 = xVar.mPosition) >= i && i3 < i4) {
                    xVar.addFlags(2);
                    d(size);
                }
            }
        }

        void h() {
            int size = this.f3101c.size();
            for (int i = 0; i < size; i++) {
                x xVar = this.f3101c.get(i);
                if (xVar != null) {
                    xVar.addFlags(6);
                    xVar.addChangePayload(null);
                }
            }
            if (RecyclerView.this.m == null || !RecyclerView.this.m.hasStableIds()) {
                d();
            }
        }

        void i() {
            int size = this.f3101c.size();
            for (int i = 0; i < size; i++) {
                this.f3101c.get(i).clearOldPosition();
            }
            int size2 = this.f3099a.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f3099a.get(i2).clearOldPosition();
            }
            ArrayList<x> arrayList = this.f3100b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.f3100b.get(i3).clearOldPosition();
                }
            }
        }

        void j() {
            int size = this.f3101c.size();
            for (int i = 0; i < size; i++) {
                j jVar = (j) this.f3101c.get(i).itemView.getLayoutParams();
                if (jVar != null) {
                    jVar.e = true;
                }
            }
        }
    }

    public static abstract class a<VH extends x> {
        private final b mObservable = new b();
        private boolean mHasStableIds = false;

        public abstract int getItemCount();

        public long getItemId(int i) {
            return -1L;
        }

        public int getItemViewType(int i) {
            return 0;
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(VH vh, int i);

        public abstract VH onCreateViewHolder(ViewGroup viewGroup, int i);

        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        }

        public boolean onFailedToRecycleView(VH vh) {
            return false;
        }

        public void onViewAttachedToWindow(VH vh) {
        }

        public void onViewDetachedFromWindow(VH vh) {
        }

        public void onViewRecycled(VH vh) {
        }

        public void onBindViewHolder(VH vh, int i, List<Object> list) {
            onBindViewHolder(vh, i);
        }

        public final VH createViewHolder(ViewGroup viewGroup, int i) {
            try {
                androidx.core.c.j.a("RV CreateView");
                VH vh = (VH) onCreateViewHolder(viewGroup, i);
                if (vh.itemView.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh.mItemViewType = i;
                return vh;
            } finally {
                androidx.core.c.j.a();
            }
        }

        public final void bindViewHolder(VH vh, int i) {
            vh.mPosition = i;
            if (hasStableIds()) {
                vh.mItemId = getItemId(i);
            }
            vh.setFlags(1, 519);
            androidx.core.c.j.a("RV OnBindView");
            onBindViewHolder(vh, i, vh.getUnmodifiedPayloads());
            vh.clearPayload();
            ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
            if (layoutParams instanceof j) {
                ((j) layoutParams).e = true;
            }
            androidx.core.c.j.a();
        }

        public void setHasStableIds(boolean z) {
            if (hasObservers()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.mHasStableIds = z;
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final boolean hasObservers() {
            return this.mObservable.a();
        }

        public void registerAdapterDataObserver(c cVar) {
            this.mObservable.registerObserver(cVar);
        }

        public void unregisterAdapterDataObserver(c cVar) {
            this.mObservable.unregisterObserver(cVar);
        }

        public final void notifyDataSetChanged() {
            this.mObservable.b();
        }

        public final void notifyItemChanged(int i) {
            this.mObservable.a(i, 1);
        }

        public final void notifyItemChanged(int i, Object obj) {
            this.mObservable.a(i, 1, obj);
        }

        public final void notifyItemRangeChanged(int i, int i2) {
            this.mObservable.a(i, i2);
        }

        public final void notifyItemRangeChanged(int i, int i2, Object obj) {
            this.mObservable.a(i, i2, obj);
        }

        public final void notifyItemInserted(int i) {
            this.mObservable.b(i, 1);
        }

        public final void notifyItemMoved(int i, int i2) {
            this.mObservable.d(i, i2);
        }

        public final void notifyItemRangeInserted(int i, int i2) {
            this.mObservable.b(i, i2);
        }

        public final void notifyItemRemoved(int i) {
            this.mObservable.c(i, 1);
        }

        public final void notifyItemRangeRemoved(int i, int i2) {
            this.mObservable.c(i, i2);
        }
    }

    void l(View view) {
        x xVarE = e(view);
        i(view);
        a aVar = this.m;
        if (aVar != null && xVarE != null) {
            aVar.onViewDetachedFromWindow(xVarE);
        }
        List<k> list = this.ab;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.ab.get(size).b(view);
            }
        }
    }

    void m(View view) {
        x xVarE = e(view);
        h(view);
        a aVar = this.m;
        if (aVar != null && xVarE != null) {
            aVar.onViewAttachedToWindow(xVarE);
        }
        List<k> list = this.ab;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.ab.get(size).a(view);
            }
        }
    }

    public static abstract class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q.b f3081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q.b f3082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f3083c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f3084d;
        private int e;
        private int f;
        private int g;
        private int h;
        androidx.recyclerview.widget.b p;
        RecyclerView q;
        androidx.recyclerview.widget.q r;
        androidx.recyclerview.widget.q s;
        t t;
        boolean u;
        boolean v;
        boolean w;
        int x;
        boolean y;

        public interface a {
            void b(int i, int i2);
        }

        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f3087a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f3088b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f3089c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f3090d;
        }

        public int a(int i, p pVar, u uVar) {
            return 0;
        }

        public View a(View view, int i, p pVar, u uVar) {
            return null;
        }

        public abstract j a();

        public void a(int i, int i2, u uVar, a aVar) {
        }

        public void a(int i, a aVar) {
        }

        public void a(Parcelable parcelable) {
        }

        public void a(a aVar, a aVar2) {
        }

        public void a(u uVar) {
        }

        public void a(RecyclerView recyclerView) {
        }

        public void a(RecyclerView recyclerView, int i, int i2) {
        }

        public void a(RecyclerView recyclerView, int i, int i2, int i3) {
        }

        public boolean a(j jVar) {
            return jVar != null;
        }

        public boolean a(p pVar, u uVar, View view, int i, Bundle bundle) {
            return false;
        }

        public boolean a(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        public int b(int i, p pVar, u uVar) {
            return 0;
        }

        public int b(u uVar) {
            return 0;
        }

        public void b(RecyclerView recyclerView, int i, int i2) {
        }

        public int c(u uVar) {
            return 0;
        }

        public void c(RecyclerView recyclerView, int i, int i2) {
        }

        public int d(p pVar, u uVar) {
            return 0;
        }

        public int d(u uVar) {
            return 0;
        }

        public View d(View view, int i) {
            return null;
        }

        public void d(RecyclerView recyclerView) {
        }

        public int e(u uVar) {
            return 0;
        }

        public Parcelable e() {
            return null;
        }

        public void e(int i) {
        }

        @Deprecated
        public void e(RecyclerView recyclerView) {
        }

        public boolean e(p pVar, u uVar) {
            return false;
        }

        public boolean f() {
            return false;
        }

        public int g(u uVar) {
            return 0;
        }

        public boolean g() {
            return false;
        }

        public boolean g_() {
            return false;
        }

        public int h(u uVar) {
            return 0;
        }

        public void l(int i) {
        }

        boolean n() {
            return false;
        }

        public int x() {
            return -1;
        }

        public i() {
            q.b bVar = new q.b() { // from class: androidx.recyclerview.widget.RecyclerView.i.1
                @Override // androidx.recyclerview.widget.q.b
                public View a(int i) {
                    return i.this.i(i);
                }

                @Override // androidx.recyclerview.widget.q.b
                public int a() {
                    return i.this.D();
                }

                @Override // androidx.recyclerview.widget.q.b
                public int b() {
                    return i.this.B() - i.this.F();
                }

                @Override // androidx.recyclerview.widget.q.b
                public int a(View view) {
                    return i.this.h(view) - ((j) view.getLayoutParams()).leftMargin;
                }

                @Override // androidx.recyclerview.widget.q.b
                public int b(View view) {
                    return i.this.j(view) + ((j) view.getLayoutParams()).rightMargin;
                }
            };
            this.f3081a = bVar;
            q.b bVar2 = new q.b() { // from class: androidx.recyclerview.widget.RecyclerView.i.2
                @Override // androidx.recyclerview.widget.q.b
                public View a(int i) {
                    return i.this.i(i);
                }

                @Override // androidx.recyclerview.widget.q.b
                public int a() {
                    return i.this.E();
                }

                @Override // androidx.recyclerview.widget.q.b
                public int b() {
                    return i.this.C() - i.this.G();
                }

                @Override // androidx.recyclerview.widget.q.b
                public int a(View view) {
                    return i.this.i(view) - ((j) view.getLayoutParams()).topMargin;
                }

                @Override // androidx.recyclerview.widget.q.b
                public int b(View view) {
                    return i.this.k(view) + ((j) view.getLayoutParams()).bottomMargin;
                }
            };
            this.f3082b = bVar2;
            this.r = new androidx.recyclerview.widget.q(bVar);
            this.s = new androidx.recyclerview.widget.q(bVar2);
            this.u = false;
            this.v = false;
            this.w = false;
            this.f3083c = true;
            this.f3084d = true;
        }

        void b(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.q = null;
                this.p = null;
                this.g = 0;
                this.h = 0;
            } else {
                this.q = recyclerView;
                this.p = recyclerView.g;
                this.g = recyclerView.getWidth();
                this.h = recyclerView.getHeight();
            }
            this.e = 1073741824;
            this.f = 1073741824;
        }

        void d(int i, int i2) {
            this.g = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.e = mode;
            if (mode == 0 && !RecyclerView.f3068b) {
                this.g = 0;
            }
            this.h = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.f = mode2;
            if (mode2 != 0 || RecyclerView.f3068b) {
                return;
            }
            this.h = 0;
        }

        void e(int i, int i2) {
            int iY = y();
            if (iY == 0) {
                this.q.e(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = Reader.READ_DONE;
            int i6 = Reader.READ_DONE;
            for (int i7 = 0; i7 < iY; i7++) {
                View viewI = i(i7);
                Rect rect = this.q.k;
                a(viewI, rect);
                if (rect.left < i5) {
                    i5 = rect.left;
                }
                if (rect.right > i3) {
                    i3 = rect.right;
                }
                if (rect.top < i6) {
                    i6 = rect.top;
                }
                if (rect.bottom > i4) {
                    i4 = rect.bottom;
                }
            }
            this.q.k.set(i5, i6, i3, i4);
            a(this.q.k, i, i2);
        }

        public void a(Rect rect, int i, int i2) {
            g(a(i, rect.width() + D() + F(), M()), a(i2, rect.height() + E() + G(), N()));
        }

        public void q() {
            RecyclerView recyclerView = this.q;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public static int a(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        public void a(String str) {
            RecyclerView recyclerView = this.q;
            if (recyclerView != null) {
                recyclerView.a(str);
            }
        }

        public boolean d() {
            return this.w;
        }

        public final boolean r() {
            return this.f3084d;
        }

        void c(RecyclerView recyclerView) {
            this.v = true;
            d(recyclerView);
        }

        void b(RecyclerView recyclerView, p pVar) {
            this.v = false;
            a(recyclerView, pVar);
        }

        public boolean s() {
            return this.v;
        }

        public boolean a(Runnable runnable) {
            RecyclerView recyclerView = this.q;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void a(RecyclerView recyclerView, p pVar) {
            e(recyclerView);
        }

        public boolean t() {
            RecyclerView recyclerView = this.q;
            return recyclerView != null && recyclerView.i;
        }

        public void c(p pVar, u uVar) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public j a(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof j) {
                return new j((j) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new j((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new j(layoutParams);
        }

        public j a(Context context, AttributeSet attributeSet) {
            return new j(context, attributeSet);
        }

        public void a(RecyclerView recyclerView, u uVar, int i) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public void a(t tVar) {
            t tVar2 = this.t;
            if (tVar2 != null && tVar != tVar2 && tVar2.h()) {
                this.t.f();
            }
            this.t = tVar;
            tVar.a(this.q, this);
        }

        public boolean u() {
            t tVar = this.t;
            return tVar != null && tVar.h();
        }

        public int v() {
            return androidx.core.g.v.g(this.q);
        }

        public void a(View view) {
            a(view, -1);
        }

        public void a(View view, int i) {
            a(view, i, true);
        }

        public void b(View view) {
            b(view, -1);
        }

        public void b(View view, int i) {
            a(view, i, false);
        }

        private void a(View view, int i, boolean z) {
            x xVarE = RecyclerView.e(view);
            if (z || xVarE.isRemoved()) {
                this.q.h.e(xVarE);
            } else {
                this.q.h.f(xVarE);
            }
            j jVar = (j) view.getLayoutParams();
            if (xVarE.wasReturnedFromScrap() || xVarE.isScrap()) {
                if (xVarE.isScrap()) {
                    xVarE.unScrap();
                } else {
                    xVarE.clearReturnedFromScrapFlag();
                }
                this.p.a(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.q) {
                int iB = this.p.b(view);
                if (i == -1) {
                    i = this.p.b();
                }
                if (iB == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.q.indexOfChild(view) + this.q.a());
                }
                if (iB != i) {
                    this.q.n.f(iB, i);
                }
            } else {
                this.p.a(view, i, false);
                jVar.e = true;
                t tVar = this.t;
                if (tVar != null && tVar.h()) {
                    this.t.b(view);
                }
            }
            if (jVar.f) {
                xVarE.itemView.invalidate();
                jVar.f = false;
            }
        }

        public void c(View view) {
            this.p.a(view);
        }

        public void g(int i) {
            if (i(i) != null) {
                this.p.a(i);
            }
        }

        public void w() {
            for (int iY = y() - 1; iY >= 0; iY--) {
                this.p.a(iY);
            }
        }

        public int d(View view) {
            return ((j) view.getLayoutParams()).k_();
        }

        public View e(View view) {
            View viewC;
            RecyclerView recyclerView = this.q;
            if (recyclerView == null || (viewC = recyclerView.c(view)) == null || this.p.c(viewC)) {
                return null;
            }
            return viewC;
        }

        public View c(int i) {
            int iY = y();
            for (int i2 = 0; i2 < iY; i2++) {
                View viewI = i(i2);
                x xVarE = RecyclerView.e(viewI);
                if (xVarE != null && xVarE.getLayoutPosition() == i && !xVarE.shouldIgnore() && (this.q.D.a() || !xVarE.isRemoved())) {
                    return viewI;
                }
            }
            return null;
        }

        public void h(int i) {
            a(i, i(i));
        }

        private void a(int i, View view) {
            this.p.e(i);
        }

        public void a(View view, int i, j jVar) {
            x xVarE = RecyclerView.e(view);
            if (xVarE.isRemoved()) {
                this.q.h.e(xVarE);
            } else {
                this.q.h.f(xVarE);
            }
            this.p.a(view, i, jVar, xVarE.isRemoved());
        }

        public void c(View view, int i) {
            a(view, i, (j) view.getLayoutParams());
        }

        public void f(int i, int i2) {
            View viewI = i(i);
            if (viewI == null) {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.q.toString());
            }
            h(i);
            c(viewI, i2);
        }

        public void a(View view, p pVar) {
            c(view);
            pVar.a(view);
        }

        public void a(int i, p pVar) {
            View viewI = i(i);
            g(i);
            pVar.a(viewI);
        }

        public int y() {
            androidx.recyclerview.widget.b bVar = this.p;
            if (bVar != null) {
                return bVar.b();
            }
            return 0;
        }

        public View i(int i) {
            androidx.recyclerview.widget.b bVar = this.p;
            if (bVar != null) {
                return bVar.b(i);
            }
            return null;
        }

        public int z() {
            return this.e;
        }

        public int A() {
            return this.f;
        }

        public int B() {
            return this.g;
        }

        public int C() {
            return this.h;
        }

        public int D() {
            RecyclerView recyclerView = this.q;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int E() {
            RecyclerView recyclerView = this.q;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int F() {
            RecyclerView recyclerView = this.q;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int G() {
            RecyclerView recyclerView = this.q;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int H() {
            RecyclerView recyclerView = this.q;
            if (recyclerView != null) {
                return androidx.core.g.v.i(recyclerView);
            }
            return 0;
        }

        public int I() {
            RecyclerView recyclerView = this.q;
            if (recyclerView != null) {
                return androidx.core.g.v.j(recyclerView);
            }
            return 0;
        }

        public View J() {
            View focusedChild;
            RecyclerView recyclerView = this.q;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.p.c(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int K() {
            RecyclerView recyclerView = this.q;
            a adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        public void j(int i) {
            RecyclerView recyclerView = this.q;
            if (recyclerView != null) {
                recyclerView.f(i);
            }
        }

        public void k(int i) {
            RecyclerView recyclerView = this.q;
            if (recyclerView != null) {
                recyclerView.e(i);
            }
        }

        public void a(p pVar) {
            for (int iY = y() - 1; iY >= 0; iY--) {
                a(pVar, iY, i(iY));
            }
        }

        private void a(p pVar, int i, View view) {
            x xVarE = RecyclerView.e(view);
            if (xVarE.shouldIgnore()) {
                return;
            }
            if (xVarE.isInvalid() && !xVarE.isRemoved() && !this.q.m.hasStableIds()) {
                g(i);
                pVar.b(xVarE);
            } else {
                h(i);
                pVar.c(view);
                this.q.h.h(xVarE);
            }
        }

        void b(p pVar) {
            int iE = pVar.e();
            for (int i = iE - 1; i >= 0; i--) {
                View viewE = pVar.e(i);
                x xVarE = RecyclerView.e(viewE);
                if (!xVarE.shouldIgnore()) {
                    xVarE.setIsRecyclable(false);
                    if (xVarE.isTmpDetached()) {
                        this.q.removeDetachedView(viewE, false);
                    }
                    if (this.q.z != null) {
                        this.q.z.endAnimation(xVarE);
                    }
                    xVarE.setIsRecyclable(true);
                    pVar.b(viewE);
                }
            }
            pVar.f();
            if (iE > 0) {
                this.q.invalidate();
            }
        }

        boolean a(View view, int i, int i2, j jVar) {
            return (this.f3083c && b(view.getMeasuredWidth(), i, jVar.width) && b(view.getMeasuredHeight(), i2, jVar.height)) ? false : true;
        }

        boolean b(View view, int i, int i2, j jVar) {
            return (!view.isLayoutRequested() && this.f3083c && b(view.getWidth(), i, jVar.width) && b(view.getHeight(), i2, jVar.height)) ? false : true;
        }

        public boolean L() {
            return this.f3083c;
        }

        private static boolean b(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        public void a_(View view, int i, int i2) {
            j jVar = (j) view.getLayoutParams();
            Rect rectJ = this.q.j(view);
            int i3 = i + rectJ.left + rectJ.right;
            int i4 = i2 + rectJ.top + rectJ.bottom;
            int iA = a(B(), z(), D() + F() + jVar.leftMargin + jVar.rightMargin + i3, jVar.width, f());
            int iA2 = a(C(), A(), E() + G() + jVar.topMargin + jVar.bottomMargin + i4, jVar.height, g());
            if (b(view, iA, iA2, jVar)) {
                view.measure(iA, iA2);
            }
        }

        public static int a(int i, int i2, int i3, int i4, boolean z) {
            int iMax = Math.max(0, i - i3);
            if (z) {
                if (i4 < 0) {
                    if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                        i2 = 0;
                        i4 = 0;
                    } else {
                        i4 = iMax;
                    }
                }
                i2 = 1073741824;
            } else {
                if (i4 < 0) {
                    if (i4 != -1) {
                        if (i4 == -2) {
                            i2 = (i2 == Integer.MIN_VALUE || i2 == 1073741824) ? Integer.MIN_VALUE : 0;
                        }
                        i2 = 0;
                        i4 = 0;
                    }
                    i4 = iMax;
                }
                i2 = 1073741824;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        public int f(View view) {
            Rect rect = ((j) view.getLayoutParams()).f3092d;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int g(View view) {
            Rect rect = ((j) view.getLayoutParams()).f3092d;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void a(View view, int i, int i2, int i3, int i4) {
            j jVar = (j) view.getLayoutParams();
            Rect rect = jVar.f3092d;
            view.layout(i + rect.left + jVar.leftMargin, i2 + rect.top + jVar.topMargin, (i3 - rect.right) - jVar.rightMargin, (i4 - rect.bottom) - jVar.bottomMargin);
        }

        public void a(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((j) view.getLayoutParams()).f3092d;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.q != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.q.l;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void a(View view, Rect rect) {
            RecyclerView.b(view, rect);
        }

        public int h(View view) {
            return view.getLeft() - n(view);
        }

        public int i(View view) {
            return view.getTop() - l(view);
        }

        public int j(View view) {
            return view.getRight() + o(view);
        }

        public int k(View view) {
            return view.getBottom() + m(view);
        }

        public void b(View view, Rect rect) {
            RecyclerView recyclerView = this.q;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.j(view));
            }
        }

        public int l(View view) {
            return ((j) view.getLayoutParams()).f3092d.top;
        }

        public int m(View view) {
            return ((j) view.getLayoutParams()).f3092d.bottom;
        }

        public int n(View view) {
            return ((j) view.getLayoutParams()).f3092d.left;
        }

        public int o(View view) {
            return ((j) view.getLayoutParams()).f3092d.right;
        }

        private int[] c(View view, Rect rect) {
            int[] iArr = new int[2];
            int iD = D();
            int iE = E();
            int iB = B() - F();
            int iC = C() - G();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i = left - iD;
            int iMin = Math.min(0, i);
            int i2 = top - iE;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - iB;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - iC);
            if (v() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            iArr[0] = iMax;
            iArr[1] = iMin2;
            return iArr;
        }

        public boolean a(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return a(recyclerView, view, rect, z, false);
        }

        public boolean a(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] iArrC = c(view, rect);
            int i = iArrC[0];
            int i2 = iArrC[1];
            if ((z2 && !d(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.a(i, i2);
            }
            return true;
        }

        public boolean a(View view, boolean z, boolean z2) {
            boolean z3 = this.r.a(view, 24579) && this.s.a(view, 24579);
            return z ? z3 : !z3;
        }

        private boolean d(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iD = D();
            int iE = E();
            int iB = B() - F();
            int iC = C() - G();
            Rect rect = this.q.k;
            a(focusedChild, rect);
            return rect.left - i < iB && rect.right - i > iD && rect.top - i2 < iC && rect.bottom - i2 > iE;
        }

        @Deprecated
        public boolean a(RecyclerView recyclerView, View view, View view2) {
            return u() || recyclerView.o();
        }

        public boolean a(RecyclerView recyclerView, u uVar, View view, View view2) {
            return a(recyclerView, view, view2);
        }

        public void a(RecyclerView recyclerView, int i, int i2, Object obj) {
            c(recyclerView, i, i2);
        }

        public void a(p pVar, u uVar, int i, int i2) {
            this.q.e(i, i2);
        }

        public void g(int i, int i2) {
            this.q.setMeasuredDimension(i, i2);
        }

        public int M() {
            return androidx.core.g.v.k(this.q);
        }

        public int N() {
            return androidx.core.g.v.l(this.q);
        }

        void O() {
            t tVar = this.t;
            if (tVar != null) {
                tVar.f();
            }
        }

        void b(t tVar) {
            if (this.t == tVar) {
                this.t = null;
            }
        }

        public void c(p pVar) {
            for (int iY = y() - 1; iY >= 0; iY--) {
                if (!RecyclerView.e(i(iY)).shouldIgnore()) {
                    a(iY, pVar);
                }
            }
        }

        void a(androidx.core.g.a.c cVar) {
            a(this.q.e, this.q.D, cVar);
        }

        public void a(p pVar, u uVar, androidx.core.g.a.c cVar) {
            if (this.q.canScrollVertically(-1) || this.q.canScrollHorizontally(-1)) {
                cVar.a(8192);
                cVar.i(true);
            }
            if (this.q.canScrollVertically(1) || this.q.canScrollHorizontally(1)) {
                cVar.a(4096);
                cVar.i(true);
            }
            cVar.a(c.b.a(a(pVar, uVar), b(pVar, uVar), e(pVar, uVar), d(pVar, uVar)));
        }

        public void a(AccessibilityEvent accessibilityEvent) {
            a(this.q.e, this.q.D, accessibilityEvent);
        }

        public void a(p pVar, u uVar, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.q;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.q.canScrollVertically(-1) && !this.q.canScrollHorizontally(-1) && !this.q.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            if (this.q.m != null) {
                accessibilityEvent.setItemCount(this.q.m.getItemCount());
            }
        }

        void a(View view, androidx.core.g.a.c cVar) {
            x xVarE = RecyclerView.e(view);
            if (xVarE == null || xVarE.isRemoved() || this.p.c(xVarE.itemView)) {
                return;
            }
            a(this.q.e, this.q.D, view, cVar);
        }

        public void a(p pVar, u uVar, View view, androidx.core.g.a.c cVar) {
            cVar.b(c.C0046c.a(g() ? d(view) : 0, 1, f() ? d(view) : 0, 1, false, false));
        }

        public void P() {
            this.u = true;
        }

        public int a(p pVar, u uVar) {
            RecyclerView recyclerView = this.q;
            if (recyclerView == null || recyclerView.m == null || !g()) {
                return 1;
            }
            return this.q.m.getItemCount();
        }

        public int b(p pVar, u uVar) {
            RecyclerView recyclerView = this.q;
            if (recyclerView == null || recyclerView.m == null || !f()) {
                return 1;
            }
            return this.q.m.getItemCount();
        }

        boolean a(int i, Bundle bundle) {
            return a(this.q.e, this.q.D, i, bundle);
        }

        public boolean a(p pVar, u uVar, int i, Bundle bundle) {
            int iC;
            int iB;
            int i2;
            int i3;
            RecyclerView recyclerView = this.q;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                iC = recyclerView.canScrollVertically(1) ? (C() - E()) - G() : 0;
                if (this.q.canScrollHorizontally(1)) {
                    iB = (B() - D()) - F();
                    i2 = iC;
                    i3 = iB;
                }
                i2 = iC;
                i3 = 0;
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                iC = recyclerView.canScrollVertically(-1) ? -((C() - E()) - G()) : 0;
                if (this.q.canScrollHorizontally(-1)) {
                    iB = -((B() - D()) - F());
                    i2 = iC;
                    i3 = iB;
                }
                i2 = iC;
                i3 = 0;
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.q.a(i3, i2, (Interpolator) null, Integer.MIN_VALUE, true);
            return true;
        }

        boolean a(View view, int i, Bundle bundle) {
            return a(this.q.e, this.q.D, view, i, bundle);
        }

        public static b a(Context context, AttributeSet attributeSet, int i, int i2) {
            b bVar = new b();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.c.f, i, i2);
            bVar.f3087a = typedArrayObtainStyledAttributes.getInt(a.c.g, 1);
            bVar.f3088b = typedArrayObtainStyledAttributes.getInt(a.c.q, 1);
            bVar.f3089c = typedArrayObtainStyledAttributes.getBoolean(a.c.p, false);
            bVar.f3090d = typedArrayObtainStyledAttributes.getBoolean(a.c.r, false);
            typedArrayObtainStyledAttributes.recycle();
            return bVar;
        }

        void f(RecyclerView recyclerView) {
            d(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        boolean Q() {
            int iY = y();
            for (int i = 0; i < iY; i++) {
                ViewGroup.LayoutParams layoutParams = i(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }
    }

    public static abstract class h {
        @Deprecated
        public void a(Canvas canvas, RecyclerView recyclerView) {
        }

        @Deprecated
        public void b(Canvas canvas, RecyclerView recyclerView) {
        }

        public void a(Canvas canvas, RecyclerView recyclerView, u uVar) {
            a(canvas, recyclerView);
        }

        public void b(Canvas canvas, RecyclerView recyclerView, u uVar) {
            b(canvas, recyclerView);
        }

        @Deprecated
        public void a(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void a(Rect rect, View view, RecyclerView recyclerView, u uVar) {
            a(rect, ((j) view.getLayoutParams()).k_(), recyclerView);
        }
    }

    public static abstract class x {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.emptyList();
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
        public final View itemView;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        x mShadowedHolder = null;
        x mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        p mScrapContainer = null;
        boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;
        int mPendingAccessibilityState = -1;

        public x(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.itemView = view;
        }

        void flagRemovedAndOffsetPosition(int i, int i2, boolean z) {
            addFlags(8);
            offsetPosition(i2, z);
            this.mPosition = i;
        }

        void offsetPosition(int i, boolean z) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z) {
                this.mPreLayoutPosition += i;
            }
            this.mPosition += i;
            if (this.itemView.getLayoutParams() != null) {
                ((j) this.itemView.getLayoutParams()).e = true;
            }
        }

        void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        boolean shouldIgnore() {
            return (this.mFlags & FLAG_IGNORE) != 0;
        }

        @Deprecated
        public final int getPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public final int getLayoutPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public final int getAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.d(this);
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        boolean isScrap() {
            return this.mScrapContainer != null;
        }

        void unScrap() {
            this.mScrapContainer.c(this);
        }

        boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }

        void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        void stopIgnoring() {
            this.mFlags &= -129;
        }

        void setScrapContainer(p pVar, boolean z) {
            this.mScrapContainer = pVar;
            this.mInChangeScrap = z;
        }

        boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        boolean hasAnyOfTheFlags(int i) {
            return (i & this.mFlags) != 0;
        }

        boolean isTmpDetached() {
            return (this.mFlags & FLAG_TMP_DETACHED) != 0;
        }

        boolean isAttachedToTransitionOverlay() {
            return (this.itemView.getParent() == null || this.itemView.getParent() == this.mOwnerRecyclerView) ? false : true;
        }

        boolean isAdapterPositionUnknown() {
            return (this.mFlags & FLAG_ADAPTER_POSITION_UNKNOWN) != 0 || isInvalid();
        }

        void setFlags(int i, int i2) {
            this.mFlags = (i & i2) | (this.mFlags & (~i2));
        }

        void addFlags(int i) {
            this.mFlags = i | this.mFlags;
        }

        void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(FLAG_ADAPTER_FULLUPDATE);
            } else if ((FLAG_ADAPTER_FULLUPDATE & this.mFlags) == 0) {
                createPayloadsIfNeeded();
                this.mPayloads.add(obj);
            }
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
            }
        }

        void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & FLAG_ADAPTER_FULLUPDATE) == 0) {
                List<Object> list = this.mPayloads;
                if (list == null || list.size() == 0) {
                    return FULLUPDATE_PAYLOADS;
                }
                return this.mUnmodifiedPayloads;
            }
            return FULLUPDATE_PAYLOADS;
        }

        void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.c(this);
        }

        void onEnteredHiddenState(RecyclerView recyclerView) {
            int i = this.mPendingAccessibilityState;
            if (i != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = androidx.core.g.v.f(this.itemView);
            }
            recyclerView.a(this, 4);
        }

        void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.a(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb.append(" scrap ");
                sb.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            if (isInvalid()) {
                sb.append(" invalid");
            }
            if (!isBound()) {
                sb.append(" unbound");
            }
            if (needsUpdate()) {
                sb.append(" update");
            }
            if (isRemoved()) {
                sb.append(" removed");
            }
            if (shouldIgnore()) {
                sb.append(" ignored");
            }
            if (isTmpDetached()) {
                sb.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public final void setIsRecyclable(boolean z) {
            int i = this.mIsRecyclableCount;
            int i2 = z ? i - 1 : i + 1;
            this.mIsRecyclableCount = i2;
            if (i2 < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i2 == 1) {
                this.mFlags |= 16;
            } else if (z && i2 == 0) {
                this.mFlags &= -17;
            }
        }

        public final boolean isRecyclable() {
            return (this.mFlags & 16) == 0 && !androidx.core.g.v.d(this.itemView);
        }

        boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        boolean doesTransientStatePreventRecycling() {
            return (this.mFlags & 16) == 0 && androidx.core.g.v.d(this.itemView);
        }

        boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }
    }

    boolean a(x xVar, int i2) {
        if (o()) {
            xVar.mPendingAccessibilityState = i2;
            this.J.add(xVar);
            return false;
        }
        androidx.core.g.v.b(xVar.itemView, i2);
        return true;
    }

    void x() {
        int i2;
        for (int size = this.J.size() - 1; size >= 0; size--) {
            x xVar = this.J.get(size);
            if (xVar.itemView.getParent() == this && !xVar.shouldIgnore() && (i2 = xVar.mPendingAccessibilityState) != -1) {
                androidx.core.g.v.b(xVar.itemView, i2);
                xVar.mPendingAccessibilityState = -1;
            }
        }
        this.J.clear();
    }

    int d(x xVar) {
        if (xVar.hasAnyOfTheFlags(524) || !xVar.isBound()) {
            return -1;
        }
        return this.f.c(xVar.mPosition);
    }

    void a(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + a());
        }
        Resources resources = getContext().getResources();
        new androidx.recyclerview.widget.e(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(a.b.f3031a), resources.getDimensionPixelSize(a.b.f3033c), resources.getDimensionPixelOffset(a.b.f3032b));
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().a(z);
    }

    @Override // android.view.View, androidx.core.g.j
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().a();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().b(i2);
    }

    public boolean j(int i2, int i3) {
        return getScrollingChildHelper().a(i2, i3);
    }

    @Override // android.view.View, androidx.core.g.j
    public void stopNestedScroll() {
        getScrollingChildHelper().c();
    }

    public void i(int i2) {
        getScrollingChildHelper().c(i2);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().b();
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().a(i2, i3, i4, i5, iArr);
    }

    public final void a(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        getScrollingChildHelper().a(i2, i3, i4, i5, iArr, i6, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().a(i2, i3, iArr, iArr2);
    }

    public boolean a(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().a(i2, i3, iArr, iArr2, i4);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return getScrollingChildHelper().a(f2, f3, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().a(f2, f3);
    }

    public static class j extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        x f3091c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Rect f3092d;
        boolean e;
        boolean f;

        public j(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3092d = new Rect();
            this.e = true;
            this.f = false;
        }

        public j(int i, int i2) {
            super(i, i2);
            this.f3092d = new Rect();
            this.e = true;
            this.f = false;
        }

        public j(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3092d = new Rect();
            this.e = true;
            this.f = false;
        }

        public j(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3092d = new Rect();
            this.e = true;
            this.f = false;
        }

        public j(j jVar) {
            super((ViewGroup.LayoutParams) jVar);
            this.f3092d = new Rect();
            this.e = true;
            this.f = false;
        }

        public boolean h_() {
            return this.f3091c.isInvalid();
        }

        public boolean i_() {
            return this.f3091c.isRemoved();
        }

        public boolean j_() {
            return this.f3091c.isUpdated();
        }

        public int k_() {
            return this.f3091c.getLayoutPosition();
        }
    }

    public static abstract class c {
        public void a() {
        }

        public void a(int i, int i2) {
        }

        public void a(int i, int i2, int i3) {
        }

        public void b(int i, int i2) {
        }

        public void c(int i, int i2) {
        }

        public void a(int i, int i2, Object obj) {
            a(i, i2);
        }
    }

    public static abstract class t {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RecyclerView f3106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private i f3107c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f3108d;
        private boolean e;
        private View f;
        private boolean h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3105a = -1;
        private final a g = new a(0, 0);

        public interface b {
            PointF d(int i);
        }

        protected abstract void a();

        protected abstract void a(int i, int i2, u uVar, a aVar);

        protected abstract void a(View view, u uVar, a aVar);

        protected abstract void b();

        void a(RecyclerView recyclerView, i iVar) {
            recyclerView.A.b();
            if (this.h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f3106b = recyclerView;
            this.f3107c = iVar;
            if (this.f3105a == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.D.f3113a = this.f3105a;
            this.e = true;
            this.f3108d = true;
            this.f = e(i());
            a();
            this.f3106b.A.a();
            this.h = true;
        }

        public void c(int i) {
            this.f3105a = i;
        }

        public PointF d(int i) {
            Object objE = e();
            if (objE instanceof b) {
                return ((b) objE).d(i);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public i e() {
            return this.f3107c;
        }

        protected final void f() {
            if (this.e) {
                this.e = false;
                b();
                this.f3106b.D.f3113a = -1;
                this.f = null;
                this.f3105a = -1;
                this.f3108d = false;
                this.f3107c.b(this);
                this.f3107c = null;
                this.f3106b = null;
            }
        }

        public boolean g() {
            return this.f3108d;
        }

        public boolean h() {
            return this.e;
        }

        public int i() {
            return this.f3105a;
        }

        void a(int i, int i2) {
            PointF pointFD;
            RecyclerView recyclerView = this.f3106b;
            if (this.f3105a == -1 || recyclerView == null) {
                f();
            }
            if (this.f3108d && this.f == null && this.f3107c != null && (pointFD = d(this.f3105a)) != null && (pointFD.x != 0.0f || pointFD.y != 0.0f)) {
                recyclerView.a((int) Math.signum(pointFD.x), (int) Math.signum(pointFD.y), (int[]) null);
            }
            this.f3108d = false;
            View view = this.f;
            if (view != null) {
                if (a(view) == this.f3105a) {
                    a(this.f, recyclerView.D, this.g);
                    this.g.a(recyclerView);
                    f();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f = null;
                }
            }
            if (this.e) {
                a(i, i2, recyclerView.D, this.g);
                boolean zA = this.g.a();
                this.g.a(recyclerView);
                if (zA && this.e) {
                    this.f3108d = true;
                    recyclerView.A.a();
                }
            }
        }

        public int a(View view) {
            return this.f3106b.g(view);
        }

        public int j() {
            return this.f3106b.n.y();
        }

        public View e(int i) {
            return this.f3106b.n.c(i);
        }

        protected void b(View view) {
            if (a(view) == i()) {
                this.f = view;
            }
        }

        protected void a(PointF pointF) {
            float fSqrt = (float) Math.sqrt((pointF.x * pointF.x) + (pointF.y * pointF.y));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f3109a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f3110b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f3111c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f3112d;
            private Interpolator e;
            private boolean f;
            private int g;

            public a(int i, int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            public a(int i, int i2, int i3, Interpolator interpolator) {
                this.f3112d = -1;
                this.f = false;
                this.g = 0;
                this.f3109a = i;
                this.f3110b = i2;
                this.f3111c = i3;
                this.e = interpolator;
            }

            public void a(int i) {
                this.f3112d = i;
            }

            boolean a() {
                return this.f3112d >= 0;
            }

            void a(RecyclerView recyclerView) {
                int i = this.f3112d;
                if (i >= 0) {
                    this.f3112d = -1;
                    recyclerView.b(i);
                    this.f = false;
                } else {
                    if (this.f) {
                        b();
                        recyclerView.A.a(this.f3109a, this.f3110b, this.f3111c, this.e);
                        int i2 = this.g + 1;
                        this.g = i2;
                        if (i2 > 10) {
                            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                        }
                        this.f = false;
                        return;
                    }
                    this.g = 0;
                }
            }

            private void b() {
                if (this.e != null && this.f3111c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f3111c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            public void a(int i, int i2, int i3, Interpolator interpolator) {
                this.f3109a = i;
                this.f3110b = i2;
                this.f3111c = i3;
                this.e = interpolator;
                this.f = true;
            }
        }
    }

    static class b extends Observable<c> {
        b() {
        }

        public boolean a() {
            return !this.mObservers.isEmpty();
        }

        public void b() {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) this.mObservers.get(size)).a();
            }
        }

        public void a(int i, int i2) {
            a(i, i2, null);
        }

        public void a(int i, int i2, Object obj) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) this.mObservers.get(size)).a(i, i2, obj);
            }
        }

        public void b(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) this.mObservers.get(size)).b(i, i2);
            }
        }

        public void c(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) this.mObservers.get(size)).c(i, i2);
            }
        }

        public void d(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((c) this.mObservers.get(size)).a(i, i2, 1);
            }
        }
    }

    public static class s extends androidx.e.a.a {
        public static final Parcelable.Creator<s> CREATOR = new Parcelable.ClassLoaderCreator<s>() { // from class: androidx.recyclerview.widget.RecyclerView.s.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public s createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new s(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public s createFromParcel(Parcel parcel) {
                return new s(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public s[] newArray(int i) {
                return new s[i];
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Parcelable f3104a;

        s(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3104a = parcel.readParcelable(classLoader == null ? i.class.getClassLoader() : classLoader);
        }

        s(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.e.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.f3104a, 0);
        }

        void a(s sVar) {
            this.f3104a = sVar.f3104a;
        }
    }

    public static class u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3113a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3114b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3115c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f3116d = 1;
        int e = 0;
        boolean f = false;
        boolean g = false;
        boolean h = false;
        boolean i = false;
        boolean j = false;
        boolean k = false;
        int l;
        long m;
        int n;
        int o;
        int p;
        private SparseArray<Object> q;

        void a(int i) {
            if ((this.f3116d & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f3116d));
        }

        void a(a aVar) {
            this.f3116d = 1;
            this.e = aVar.getItemCount();
            this.g = false;
            this.h = false;
            this.i = false;
        }

        public boolean a() {
            return this.g;
        }

        public boolean b() {
            return this.k;
        }

        public int c() {
            return this.f3113a;
        }

        public boolean d() {
            return this.f3113a != -1;
        }

        public int e() {
            return this.g ? this.f3114b - this.f3115c : this.e;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f3113a + ", mData=" + this.q + ", mItemCount=" + this.e + ", mIsMeasuring=" + this.i + ", mPreviousLayoutItemCount=" + this.f3114b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f3115c + ", mStructureChanged=" + this.f + ", mInPreLayout=" + this.g + ", mRunSimpleAnimations=" + this.j + ", mRunPredictiveAnimations=" + this.k + '}';
        }
    }

    private class g implements f.b {
        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f.b
        public void a(x xVar) {
            xVar.setIsRecyclable(true);
            if (xVar.mShadowedHolder != null && xVar.mShadowingHolder == null) {
                xVar.mShadowedHolder = null;
            }
            xVar.mShadowingHolder = null;
            if (xVar.shouldBeKeptAsChild() || RecyclerView.this.a(xVar.itemView) || !xVar.isTmpDetached()) {
                return;
            }
            RecyclerView.this.removeDetachedView(xVar.itemView, false);
        }
    }

    public static abstract class f {
        public static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        public static final int FLAG_CHANGED = 2;
        public static final int FLAG_INVALIDATED = 4;
        public static final int FLAG_MOVED = 2048;
        public static final int FLAG_REMOVED = 8;
        private b mListener = null;
        private ArrayList<a> mFinishedListeners = new ArrayList<>();
        private long mAddDuration = 120;
        private long mRemoveDuration = 120;
        private long mMoveDuration = 250;
        private long mChangeDuration = 250;

        public interface a {
            void a();
        }

        interface b {
            void a(x xVar);
        }

        public abstract boolean animateAppearance(x xVar, c cVar, c cVar2);

        public abstract boolean animateChange(x xVar, x xVar2, c cVar, c cVar2);

        public abstract boolean animateDisappearance(x xVar, c cVar, c cVar2);

        public abstract boolean animatePersistence(x xVar, c cVar, c cVar2);

        public boolean canReuseUpdatedViewHolder(x xVar) {
            return true;
        }

        public abstract void endAnimation(x xVar);

        public abstract void endAnimations();

        public abstract boolean isRunning();

        public void onAnimationFinished(x xVar) {
        }

        public void onAnimationStarted(x xVar) {
        }

        public abstract void runPendingAnimations();

        public long getMoveDuration() {
            return this.mMoveDuration;
        }

        public void setMoveDuration(long j) {
            this.mMoveDuration = j;
        }

        public long getAddDuration() {
            return this.mAddDuration;
        }

        public void setAddDuration(long j) {
            this.mAddDuration = j;
        }

        public long getRemoveDuration() {
            return this.mRemoveDuration;
        }

        public void setRemoveDuration(long j) {
            this.mRemoveDuration = j;
        }

        public long getChangeDuration() {
            return this.mChangeDuration;
        }

        public void setChangeDuration(long j) {
            this.mChangeDuration = j;
        }

        void setListener(b bVar) {
            this.mListener = bVar;
        }

        public c recordPreLayoutInformation(u uVar, x xVar, int i, List<Object> list) {
            return obtainHolderInfo().a(xVar);
        }

        public c recordPostLayoutInformation(u uVar, x xVar) {
            return obtainHolderInfo().a(xVar);
        }

        static int buildAdapterChangeFlagsForAnimations(x xVar) {
            int i = xVar.mFlags & 14;
            if (xVar.isInvalid()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int oldPosition = xVar.getOldPosition();
            int adapterPosition = xVar.getAdapterPosition();
            return (oldPosition == -1 || adapterPosition == -1 || oldPosition == adapterPosition) ? i : i | FLAG_MOVED;
        }

        public final void dispatchAnimationFinished(x xVar) {
            onAnimationFinished(xVar);
            b bVar = this.mListener;
            if (bVar != null) {
                bVar.a(xVar);
            }
        }

        public final void dispatchAnimationStarted(x xVar) {
            onAnimationStarted(xVar);
        }

        public final boolean isRunning(a aVar) {
            boolean zIsRunning = isRunning();
            if (aVar != null) {
                if (!zIsRunning) {
                    aVar.a();
                } else {
                    this.mFinishedListeners.add(aVar);
                }
            }
            return zIsRunning;
        }

        public boolean canReuseUpdatedViewHolder(x xVar, List<Object> list) {
            return canReuseUpdatedViewHolder(xVar);
        }

        public final void dispatchAnimationsFinished() {
            int size = this.mFinishedListeners.size();
            for (int i = 0; i < size; i++) {
                this.mFinishedListeners.get(i).a();
            }
            this.mFinishedListeners.clear();
        }

        public c obtainHolderInfo() {
            return new c();
        }

        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f3076a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f3077b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f3078c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f3079d;

            public c a(x xVar) {
                return a(xVar, 0);
            }

            public c a(x xVar, int i) {
                View view = xVar.itemView;
                this.f3076a = view.getLeft();
                this.f3077b = view.getTop();
                this.f3078c = view.getRight();
                this.f3079d = view.getBottom();
                return this;
            }
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i2, int i3) {
        d dVar = this.aA;
        if (dVar == null) {
            return super.getChildDrawingOrder(i2, i3);
        }
        return dVar.a(i2, i3);
    }

    private androidx.core.g.m getScrollingChildHelper() {
        if (this.aC == null) {
            this.aC = new androidx.core.g.m(this);
        }
        return this.aC;
    }
}
