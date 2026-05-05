package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.g.a.c;
import androidx.core.g.a.f;
import androidx.core.g.ad;
import androidx.core.g.v;
import androidx.e.b.c;
import com.google.android.material.a;
import com.google.android.material.internal.l;
import com.google.android.material.q.g;
import com.google.android.material.q.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.b<V> {
    private static final int E = a.k.h;
    private k A;
    private boolean B;
    private BottomSheetBehavior<V>.c C;
    private ValueAnimator D;
    private boolean F;
    private boolean G;
    private boolean H;
    private int I;
    private boolean J;
    private final ArrayList<a> K;
    private VelocityTracker L;
    private int M;
    private Map<View, Integer> N;
    private final c.a O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f8372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f8375d;
    int e;
    float f;
    boolean g;
    int h;
    androidx.e.b.c i;
    int j;
    int k;
    WeakReference<V> l;
    WeakReference<View> m;
    int n;
    boolean o;
    private int p;
    private boolean q;
    private boolean r;
    private float s;
    private int t;
    private boolean u;
    private int v;
    private boolean w;
    private g x;
    private int y;
    private boolean z;

    public static abstract class a {
        public abstract void a(View view, float f);

        public abstract void a(View view, int i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    public BottomSheetBehavior() {
        this.p = 0;
        this.q = true;
        this.r = false;
        this.C = null;
        this.f8375d = 0.5f;
        this.f = -1.0f;
        this.G = true;
        this.h = 4;
        this.K = new ArrayList<>();
        this.O = new c.a() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.4
            @Override // androidx.e.b.c.a
            public boolean b(View view, int i) {
                if (BottomSheetBehavior.this.h == 1 || BottomSheetBehavior.this.o) {
                    return false;
                }
                if (BottomSheetBehavior.this.h == 3 && BottomSheetBehavior.this.n == i) {
                    View view2 = BottomSheetBehavior.this.m != null ? BottomSheetBehavior.this.m.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                return BottomSheetBehavior.this.l != null && BottomSheetBehavior.this.l.get() == view;
            }

            @Override // androidx.e.b.c.a
            public void a(View view, int i, int i2, int i3, int i4) {
                BottomSheetBehavior.this.f(i2);
            }

            @Override // androidx.e.b.c.a
            public void a(int i) {
                if (i == 1 && BottomSheetBehavior.this.G) {
                    BottomSheetBehavior.this.e(1);
                }
            }

            private boolean c(View view) {
                return view.getTop() > (BottomSheetBehavior.this.k + BottomSheetBehavior.this.b()) / 2;
            }

            @Override // androidx.e.b.c.a
            public void a(View view, float f, float f2) {
                int i;
                int i2 = 4;
                if (f2 < 0.0f) {
                    if (BottomSheetBehavior.this.q) {
                        i = BottomSheetBehavior.this.f8373b;
                    } else if (view.getTop() > BottomSheetBehavior.this.f8374c) {
                        i = BottomSheetBehavior.this.f8374c;
                        i2 = 6;
                    } else {
                        i = BottomSheetBehavior.this.f8372a;
                    }
                    i2 = 3;
                } else if (BottomSheetBehavior.this.g && BottomSheetBehavior.this.a(view, f2)) {
                    if ((Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) && !c(view)) {
                        if (BottomSheetBehavior.this.q) {
                            i = BottomSheetBehavior.this.f8373b;
                        } else if (Math.abs(view.getTop() - BottomSheetBehavior.this.f8372a) < Math.abs(view.getTop() - BottomSheetBehavior.this.f8374c)) {
                            i = BottomSheetBehavior.this.f8372a;
                        } else {
                            i = BottomSheetBehavior.this.f8374c;
                            i2 = 6;
                        }
                        i2 = 3;
                    } else {
                        i = BottomSheetBehavior.this.k;
                        i2 = 5;
                    }
                } else if (f2 != 0.0f && Math.abs(f) <= Math.abs(f2)) {
                    if (BottomSheetBehavior.this.q) {
                        i = BottomSheetBehavior.this.e;
                    } else {
                        int top = view.getTop();
                        if (Math.abs(top - BottomSheetBehavior.this.f8374c) < Math.abs(top - BottomSheetBehavior.this.e)) {
                            i = BottomSheetBehavior.this.f8374c;
                            i2 = 6;
                        } else {
                            i = BottomSheetBehavior.this.e;
                        }
                    }
                } else {
                    int top2 = view.getTop();
                    if (BottomSheetBehavior.this.q) {
                        if (Math.abs(top2 - BottomSheetBehavior.this.f8373b) < Math.abs(top2 - BottomSheetBehavior.this.e)) {
                            i = BottomSheetBehavior.this.f8373b;
                            i2 = 3;
                        } else {
                            i = BottomSheetBehavior.this.e;
                        }
                    } else {
                        if (top2 < BottomSheetBehavior.this.f8374c) {
                            if (top2 < Math.abs(top2 - BottomSheetBehavior.this.e)) {
                                i = BottomSheetBehavior.this.f8372a;
                                i2 = 3;
                            } else {
                                i = BottomSheetBehavior.this.f8374c;
                            }
                        } else if (Math.abs(top2 - BottomSheetBehavior.this.f8374c) < Math.abs(top2 - BottomSheetBehavior.this.e)) {
                            i = BottomSheetBehavior.this.f8374c;
                        } else {
                            i = BottomSheetBehavior.this.e;
                        }
                        i2 = 6;
                    }
                }
                BottomSheetBehavior.this.a(view, i2, i, true);
            }

            @Override // androidx.e.b.c.a
            public int b(View view, int i, int i2) {
                return androidx.core.b.a.a(i, BottomSheetBehavior.this.b(), BottomSheetBehavior.this.g ? BottomSheetBehavior.this.k : BottomSheetBehavior.this.e);
            }

            @Override // androidx.e.b.c.a
            public int a(View view, int i, int i2) {
                return view.getLeft();
            }

            @Override // androidx.e.b.c.a
            public int b(View view) {
                if (BottomSheetBehavior.this.g) {
                    return BottomSheetBehavior.this.k;
                }
                return BottomSheetBehavior.this.e;
            }
        };
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = 0;
        this.q = true;
        this.r = false;
        this.C = null;
        this.f8375d = 0.5f;
        this.f = -1.0f;
        this.G = true;
        this.h = 4;
        this.K = new ArrayList<>();
        this.O = new c.a() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.4
            @Override // androidx.e.b.c.a
            public boolean b(View view, int i) {
                if (BottomSheetBehavior.this.h == 1 || BottomSheetBehavior.this.o) {
                    return false;
                }
                if (BottomSheetBehavior.this.h == 3 && BottomSheetBehavior.this.n == i) {
                    View view2 = BottomSheetBehavior.this.m != null ? BottomSheetBehavior.this.m.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                return BottomSheetBehavior.this.l != null && BottomSheetBehavior.this.l.get() == view;
            }

            @Override // androidx.e.b.c.a
            public void a(View view, int i, int i2, int i3, int i4) {
                BottomSheetBehavior.this.f(i2);
            }

            @Override // androidx.e.b.c.a
            public void a(int i) {
                if (i == 1 && BottomSheetBehavior.this.G) {
                    BottomSheetBehavior.this.e(1);
                }
            }

            private boolean c(View view) {
                return view.getTop() > (BottomSheetBehavior.this.k + BottomSheetBehavior.this.b()) / 2;
            }

            @Override // androidx.e.b.c.a
            public void a(View view, float f, float f2) {
                int i;
                int i2 = 4;
                if (f2 < 0.0f) {
                    if (BottomSheetBehavior.this.q) {
                        i = BottomSheetBehavior.this.f8373b;
                    } else if (view.getTop() > BottomSheetBehavior.this.f8374c) {
                        i = BottomSheetBehavior.this.f8374c;
                        i2 = 6;
                    } else {
                        i = BottomSheetBehavior.this.f8372a;
                    }
                    i2 = 3;
                } else if (BottomSheetBehavior.this.g && BottomSheetBehavior.this.a(view, f2)) {
                    if ((Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) && !c(view)) {
                        if (BottomSheetBehavior.this.q) {
                            i = BottomSheetBehavior.this.f8373b;
                        } else if (Math.abs(view.getTop() - BottomSheetBehavior.this.f8372a) < Math.abs(view.getTop() - BottomSheetBehavior.this.f8374c)) {
                            i = BottomSheetBehavior.this.f8372a;
                        } else {
                            i = BottomSheetBehavior.this.f8374c;
                            i2 = 6;
                        }
                        i2 = 3;
                    } else {
                        i = BottomSheetBehavior.this.k;
                        i2 = 5;
                    }
                } else if (f2 != 0.0f && Math.abs(f) <= Math.abs(f2)) {
                    if (BottomSheetBehavior.this.q) {
                        i = BottomSheetBehavior.this.e;
                    } else {
                        int top = view.getTop();
                        if (Math.abs(top - BottomSheetBehavior.this.f8374c) < Math.abs(top - BottomSheetBehavior.this.e)) {
                            i = BottomSheetBehavior.this.f8374c;
                            i2 = 6;
                        } else {
                            i = BottomSheetBehavior.this.e;
                        }
                    }
                } else {
                    int top2 = view.getTop();
                    if (BottomSheetBehavior.this.q) {
                        if (Math.abs(top2 - BottomSheetBehavior.this.f8373b) < Math.abs(top2 - BottomSheetBehavior.this.e)) {
                            i = BottomSheetBehavior.this.f8373b;
                            i2 = 3;
                        } else {
                            i = BottomSheetBehavior.this.e;
                        }
                    } else {
                        if (top2 < BottomSheetBehavior.this.f8374c) {
                            if (top2 < Math.abs(top2 - BottomSheetBehavior.this.e)) {
                                i = BottomSheetBehavior.this.f8372a;
                                i2 = 3;
                            } else {
                                i = BottomSheetBehavior.this.f8374c;
                            }
                        } else if (Math.abs(top2 - BottomSheetBehavior.this.f8374c) < Math.abs(top2 - BottomSheetBehavior.this.e)) {
                            i = BottomSheetBehavior.this.f8374c;
                        } else {
                            i = BottomSheetBehavior.this.e;
                        }
                        i2 = 6;
                    }
                }
                BottomSheetBehavior.this.a(view, i2, i, true);
            }

            @Override // androidx.e.b.c.a
            public int b(View view, int i, int i2) {
                return androidx.core.b.a.a(i, BottomSheetBehavior.this.b(), BottomSheetBehavior.this.g ? BottomSheetBehavior.this.k : BottomSheetBehavior.this.e);
            }

            @Override // androidx.e.b.c.a
            public int a(View view, int i, int i2) {
                return view.getLeft();
            }

            @Override // androidx.e.b.c.a
            public int b(View view) {
                if (BottomSheetBehavior.this.g) {
                    return BottomSheetBehavior.this.k;
                }
                return BottomSheetBehavior.this.e;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.l.ab);
        this.w = typedArrayObtainStyledAttributes.hasValue(a.l.an);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(a.l.ad);
        if (zHasValue) {
            a(context, attributeSet, zHasValue, com.google.android.material.n.c.a(context, typedArrayObtainStyledAttributes, a.l.ad));
        } else {
            a(context, attributeSet, zHasValue);
        }
        j();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f = typedArrayObtainStyledAttributes.getDimension(a.l.ac, -1.0f);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(a.l.aj);
        if (typedValuePeekValue != null && typedValuePeekValue.data == -1) {
            a(typedValuePeekValue.data);
        } else {
            a(typedArrayObtainStyledAttributes.getDimensionPixelSize(a.l.aj, -1));
        }
        b(typedArrayObtainStyledAttributes.getBoolean(a.l.ai, false));
        e(typedArrayObtainStyledAttributes.getBoolean(a.l.am, false));
        a(typedArrayObtainStyledAttributes.getBoolean(a.l.ag, true));
        c(typedArrayObtainStyledAttributes.getBoolean(a.l.al, false));
        d(typedArrayObtainStyledAttributes.getBoolean(a.l.ae, true));
        c(typedArrayObtainStyledAttributes.getInt(a.l.ak, 0));
        a(typedArrayObtainStyledAttributes.getFloat(a.l.ah, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(a.l.af);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            b(typedValuePeekValue2.data);
        } else {
            b(typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.l.af, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.s = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Parcelable d(CoordinatorLayout coordinatorLayout, V v) {
        return new b(super.d(coordinatorLayout, v), (BottomSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void a(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        b bVar = (b) parcelable;
        super.a(coordinatorLayout, v, bVar.a());
        a(bVar);
        if (bVar.f8384a == 1 || bVar.f8384a == 2) {
            this.h = 4;
        } else {
            this.h = bVar.f8384a;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void a(CoordinatorLayout.e eVar) {
        super.a(eVar);
        this.l = null;
        this.i = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void a() {
        super.a();
        this.l = null;
        this.i = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean a(CoordinatorLayout coordinatorLayout, V v, int i) {
        g gVar;
        if (v.r(coordinatorLayout) && !v.r(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.l == null) {
            this.v = coordinatorLayout.getResources().getDimensionPixelSize(a.d.j);
            c(v);
            this.l = new WeakReference<>(v);
            if (this.w && (gVar = this.x) != null) {
                v.a(v, gVar);
            }
            g gVar2 = this.x;
            if (gVar2 != null) {
                float fN = this.f;
                if (fN == -1.0f) {
                    fN = v.n(v);
                }
                gVar2.r(fN);
                boolean z = this.h == 3;
                this.B = z;
                this.x.p(z ? 0.0f : 1.0f);
            }
            l();
            if (v.f(v) == 0) {
                v.b((View) v, 1);
            }
        }
        if (this.i == null) {
            this.i = androidx.e.b.c.a(coordinatorLayout, this.O);
        }
        int top = v.getTop();
        coordinatorLayout.b(v, i);
        this.j = coordinatorLayout.getWidth();
        int height = coordinatorLayout.getHeight();
        this.k = height;
        this.f8373b = Math.max(0, height - v.getHeight());
        h();
        g();
        int i2 = this.h;
        if (i2 == 3) {
            v.e(v, b());
        } else if (i2 == 6) {
            v.e(v, this.f8374c);
        } else if (this.g && i2 == 5) {
            v.e(v, this.k);
        } else if (i2 == 4) {
            v.e(v, this.e);
        } else if (i2 == 1 || i2 == 2) {
            v.e(v, top - v.getTop());
        }
        this.m = new WeakReference<>(a(v));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        androidx.e.b.c cVar;
        if (!v.isShown() || !this.G) {
            this.H = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            i();
        }
        if (this.L == null) {
            this.L = VelocityTracker.obtain();
        }
        this.L.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.M = (int) motionEvent.getY();
            if (this.h != 2) {
                WeakReference<View> weakReference = this.m;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.a(view, x, this.M)) {
                    this.n = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.o = true;
                }
            }
            this.H = this.n == -1 && !coordinatorLayout.a(v, x, this.M);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.o = false;
            this.n = -1;
            if (this.H) {
                this.H = false;
                return false;
            }
        }
        if (!this.H && (cVar = this.i) != null && cVar.a(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.m;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.H || this.h == 1 || coordinatorLayout.a(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.i == null || Math.abs(((float) this.M) - motionEvent.getY()) <= ((float) this.i.b())) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.h == 1 && actionMasked == 0) {
            return true;
        }
        androidx.e.b.c cVar = this.i;
        if (cVar != null) {
            cVar.b(motionEvent);
        }
        if (actionMasked == 0) {
            i();
        }
        if (this.L == null) {
            this.L = VelocityTracker.obtain();
        }
        this.L.addMovement(motionEvent);
        if (actionMasked == 2 && !this.H && Math.abs(this.M - motionEvent.getY()) > this.i.b()) {
            this.i.a(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.H;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.I = 0;
        this.J = false;
        return (i & 2) != 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.m;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < b()) {
                iArr[1] = top - b();
                v.e(v, -iArr[1]);
                e(3);
            } else {
                if (!this.G) {
                    return;
                }
                iArr[1] = i2;
                v.e(v, -i2);
                e(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i5 = this.e;
            if (i4 <= i5 || this.g) {
                if (!this.G) {
                    return;
                }
                iArr[1] = i2;
                v.e(v, -i2);
                e(1);
            } else {
                iArr[1] = top - i5;
                v.e(v, -iArr[1]);
                e(4);
            }
        }
        f(v.getTop());
        this.I = i2;
        this.J = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void a(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int i2;
        int i3 = 3;
        if (v.getTop() == b()) {
            e(3);
            return;
        }
        WeakReference<View> weakReference = this.m;
        if (weakReference != null && view == weakReference.get() && this.J) {
            if (this.I > 0) {
                if (this.q) {
                    i2 = this.f8373b;
                } else {
                    int top = v.getTop();
                    int i4 = this.f8374c;
                    if (top > i4) {
                        i2 = i4;
                        i3 = 6;
                    } else {
                        i2 = this.f8372a;
                    }
                }
            } else if (this.g && a(v, k())) {
                i2 = this.k;
                i3 = 5;
            } else if (this.I == 0) {
                int top2 = v.getTop();
                if (this.q) {
                    if (Math.abs(top2 - this.f8373b) < Math.abs(top2 - this.e)) {
                        i2 = this.f8373b;
                    } else {
                        i2 = this.e;
                        i3 = 4;
                    }
                } else {
                    int i5 = this.f8374c;
                    if (top2 < i5) {
                        if (top2 < Math.abs(top2 - this.e)) {
                            i2 = this.f8372a;
                        } else {
                            i2 = this.f8374c;
                        }
                    } else if (Math.abs(top2 - i5) < Math.abs(top2 - this.e)) {
                        i2 = this.f8374c;
                    } else {
                        i2 = this.e;
                        i3 = 4;
                    }
                    i3 = 6;
                }
            } else {
                if (this.q) {
                    i2 = this.e;
                } else {
                    int top3 = v.getTop();
                    if (Math.abs(top3 - this.f8374c) < Math.abs(top3 - this.e)) {
                        i2 = this.f8374c;
                        i3 = 6;
                    } else {
                        i2 = this.e;
                    }
                }
                i3 = 4;
            }
            a((View) v, i3, i2, false);
            this.J = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean a(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.m;
        if (weakReference == null || view != weakReference.get()) {
            return false;
        }
        return this.h != 3 || super.a(coordinatorLayout, v, view, f, f2);
    }

    public void a(boolean z) {
        if (this.q == z) {
            return;
        }
        this.q = z;
        if (this.l != null) {
            g();
        }
        e((this.q && this.h == 6) ? 3 : this.h);
        l();
    }

    public void a(int i) {
        a(i, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r4, boolean r5) {
        /*
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = -1
            if (r4 != r2) goto Lc
            boolean r4 = r3.u
            if (r4 != 0) goto L15
            r3.u = r0
            goto L1f
        Lc:
            boolean r2 = r3.u
            if (r2 != 0) goto L17
            int r2 = r3.t
            if (r2 == r4) goto L15
            goto L17
        L15:
            r0 = 0
            goto L1f
        L17:
            r3.u = r1
            int r4 = java.lang.Math.max(r1, r4)
            r3.t = r4
        L1f:
            if (r0 == 0) goto L24
            r3.f(r5)
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.a(int, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(boolean z) {
        V v;
        if (this.l != null) {
            g();
            if (this.h != 4 || (v = this.l.get()) == null) {
                return;
            }
            if (z) {
                g(this.h);
            } else {
                v.requestLayout();
            }
        }
    }

    public void a(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f8375d = f;
        if (this.l != null) {
            h();
        }
    }

    public void b(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f8372a = i;
    }

    public int b() {
        return this.q ? this.f8373b : this.f8372a;
    }

    public void b(boolean z) {
        if (this.g != z) {
            this.g = z;
            if (!z && this.h == 5) {
                d(4);
            }
            l();
        }
    }

    public boolean c() {
        return this.g;
    }

    public void c(boolean z) {
        this.F = z;
    }

    public void d(boolean z) {
        this.G = z;
    }

    public void c(int i) {
        this.p = i;
    }

    public void a(a aVar) {
        if (this.K.contains(aVar)) {
            return;
        }
        this.K.add(aVar);
    }

    public void b(a aVar) {
        this.K.remove(aVar);
    }

    public void d(int i) {
        if (i == this.h) {
            return;
        }
        if (this.l == null) {
            if (i == 4 || i == 3 || i == 6 || (this.g && i == 5)) {
                this.h = i;
                return;
            }
            return;
        }
        g(i);
    }

    public void e(boolean z) {
        this.z = z;
    }

    public boolean d() {
        return this.z;
    }

    private void g(final int i) {
        final V v = this.l.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested() && v.C(v)) {
            v.post(new Runnable() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.1
                @Override // java.lang.Runnable
                public void run() {
                    BottomSheetBehavior.this.a(v, i);
                }
            });
        } else {
            a((View) v, i);
        }
    }

    public int e() {
        return this.h;
    }

    void e(int i) {
        V v;
        if (this.h == i) {
            return;
        }
        this.h = i;
        WeakReference<V> weakReference = this.l;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            g(true);
        } else if (i == 6 || i == 5 || i == 4) {
            g(false);
        }
        h(i);
        for (int i2 = 0; i2 < this.K.size(); i2++) {
            this.K.get(i2).a((View) v, i);
        }
        l();
    }

    private void h(int i) {
        ValueAnimator valueAnimator;
        if (i == 2) {
            return;
        }
        boolean z = i == 3;
        if (this.B != z) {
            this.B = z;
            if (this.x == null || (valueAnimator = this.D) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.D.reverse();
                return;
            }
            float f = z ? 0.0f : 1.0f;
            this.D.setFloatValues(1.0f - f, f);
            this.D.start();
        }
    }

    private int f() {
        if (this.u) {
            return Math.max(this.v, this.k - ((this.j * 9) / 16));
        }
        return this.t + (this.z ? 0 : this.y);
    }

    private void g() {
        int iF = f();
        if (this.q) {
            this.e = Math.max(this.k - iF, this.f8373b);
        } else {
            this.e = this.k - iF;
        }
    }

    private void h() {
        this.f8374c = (int) (this.k * (1.0f - this.f8375d));
    }

    private void i() {
        this.n = -1;
        VelocityTracker velocityTracker = this.L;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.L = null;
        }
    }

    private void a(b bVar) {
        int i = this.p;
        if (i == 0) {
            return;
        }
        if (i == -1 || (i & 1) == 1) {
            this.t = bVar.f8385b;
        }
        int i2 = this.p;
        if (i2 == -1 || (i2 & 2) == 2) {
            this.q = bVar.f8386d;
        }
        int i3 = this.p;
        if (i3 == -1 || (i3 & 4) == 4) {
            this.g = bVar.e;
        }
        int i4 = this.p;
        if (i4 == -1 || (i4 & 8) == 8) {
            this.F = bVar.f;
        }
    }

    boolean a(View view, float f) {
        if (this.F) {
            return true;
        }
        if (view.getTop() < this.e) {
            return false;
        }
        return Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.e)) / ((float) f()) > 0.5f;
    }

    View a(View view) {
        if (v.x(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewA = a(viewGroup.getChildAt(i));
            if (viewA != null) {
                return viewA;
            }
        }
        return null;
    }

    private void a(Context context, AttributeSet attributeSet, boolean z) {
        a(context, attributeSet, z, (ColorStateList) null);
    }

    private void a(Context context, AttributeSet attributeSet, boolean z, ColorStateList colorStateList) {
        if (this.w) {
            this.A = k.a(context, attributeSet, a.b.f, E).a();
            g gVar = new g(this.A);
            this.x = gVar;
            gVar.a(context);
            if (z && colorStateList != null) {
                this.x.g(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
            this.x.setTint(typedValue.data);
        }
    }

    private void j() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.D = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.D.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (BottomSheetBehavior.this.x != null) {
                    BottomSheetBehavior.this.x.p(fFloatValue);
                }
            }
        });
    }

    private void c(View view) {
        if (Build.VERSION.SDK_INT < 29 || d() || this.u) {
            return;
        }
        l.a(view, new l.a() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.3
            @Override // com.google.android.material.internal.l.a
            public ad a(View view2, ad adVar, l.b bVar) {
                BottomSheetBehavior.this.y = adVar.j().e;
                BottomSheetBehavior.this.f(false);
                return adVar;
            }
        });
    }

    private float k() {
        VelocityTracker velocityTracker = this.L;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS, this.s);
        return this.L.getYVelocity(this.n);
    }

    void a(View view, int i) {
        int iB;
        int i2;
        if (i == 4) {
            iB = this.e;
        } else if (i == 6) {
            int i3 = this.f8374c;
            if (!this.q || i3 > (i2 = this.f8373b)) {
                iB = i3;
            } else {
                iB = i2;
                i = 3;
            }
        } else if (i == 3) {
            iB = b();
        } else if (this.g && i == 5) {
            iB = this.k;
        } else {
            throw new IllegalArgumentException("Illegal state argument: " + i);
        }
        a(view, i, iB, false);
    }

    void a(View view, int i, int i2, boolean z) {
        boolean zA;
        if (z) {
            zA = this.i.a(view.getLeft(), i2);
        } else {
            zA = this.i.a(view, view.getLeft(), i2);
        }
        if (zA) {
            e(2);
            h(i);
            if (this.C == null) {
                this.C = new c(view, i);
            }
            if (!((c) this.C).f8390d) {
                this.C.f8387a = i;
                v.a(view, this.C);
                ((c) this.C).f8390d = true;
                return;
            }
            this.C.f8387a = i;
            return;
        }
        e(i);
    }

    void f(int i) {
        float f;
        float fB;
        V v = this.l.get();
        if (v == null || this.K.isEmpty()) {
            return;
        }
        int i2 = this.e;
        if (i > i2 || i2 == b()) {
            int i3 = this.e;
            f = i3 - i;
            fB = this.k - i3;
        } else {
            int i4 = this.e;
            f = i4 - i;
            fB = i4 - b();
        }
        float f2 = f / fB;
        for (int i5 = 0; i5 < this.K.size(); i5++) {
            this.K.get(i5).a(v, f2);
        }
    }

    private class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8387a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final View f8389c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f8390d;

        c(View view, int i) {
            this.f8389c = view;
            this.f8387a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BottomSheetBehavior.this.i != null && BottomSheetBehavior.this.i.a(true)) {
                v.a(this.f8389c, this);
            } else {
                BottomSheetBehavior.this.e(this.f8387a);
            }
            this.f8390d = false;
        }
    }

    protected static class b extends androidx.e.a.a {
        public static final Parcelable.Creator<b> CREATOR = new Parcelable.ClassLoaderCreator<b>() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.b.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i) {
                return new b[i];
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f8384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8385b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f8386d;
        boolean e;
        boolean f;

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8384a = parcel.readInt();
            this.f8385b = parcel.readInt();
            this.f8386d = parcel.readInt() == 1;
            this.e = parcel.readInt() == 1;
            this.f = parcel.readInt() == 1;
        }

        public b(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f8384a = bottomSheetBehavior.h;
            this.f8385b = ((BottomSheetBehavior) bottomSheetBehavior).t;
            this.f8386d = ((BottomSheetBehavior) bottomSheetBehavior).q;
            this.e = bottomSheetBehavior.g;
            this.f = ((BottomSheetBehavior) bottomSheetBehavior).F;
        }

        @Override // androidx.e.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f8384a);
            parcel.writeInt(this.f8385b);
            parcel.writeInt(this.f8386d ? 1 : 0);
            parcel.writeInt(this.e ? 1 : 0);
            parcel.writeInt(this.f ? 1 : 0);
        }
    }

    public static <V extends View> BottomSheetBehavior<V> b(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.e)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.b bVarB = ((CoordinatorLayout.e) layoutParams).b();
        if (!(bVarB instanceof BottomSheetBehavior)) {
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        return (BottomSheetBehavior) bVarB;
    }

    private void g(boolean z) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.l;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (Build.VERSION.SDK_INT >= 16 && z) {
                if (this.N != null) {
                    return;
                } else {
                    this.N = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.l.get()) {
                    if (z) {
                        if (Build.VERSION.SDK_INT >= 16) {
                            this.N.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        }
                        if (this.r) {
                            v.b(childAt, 4);
                        }
                    } else if (this.r && (map = this.N) != null && map.containsKey(childAt)) {
                        v.b(childAt, this.N.get(childAt).intValue());
                    }
                }
            }
            if (z) {
                return;
            }
            this.N = null;
        }
    }

    private void l() {
        V v;
        WeakReference<V> weakReference = this.l;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        v.c(v, 524288);
        v.c(v, 262144);
        v.c(v, 1048576);
        if (this.g && this.h != 5) {
            a(v, c.a.u, 5);
        }
        int i = this.h;
        if (i == 3) {
            a(v, c.a.t, this.q ? 4 : 6);
            return;
        }
        if (i == 4) {
            a(v, c.a.s, this.q ? 3 : 6);
        } else {
            if (i != 6) {
                return;
            }
            a(v, c.a.t, 4);
            a(v, c.a.s, 3);
        }
    }

    private void a(V v, c.a aVar, final int i) {
        v.a(v, aVar, null, new f() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.5
            @Override // androidx.core.g.a.f
            public boolean a(View view, f.a aVar2) {
                BottomSheetBehavior.this.d(i);
                return true;
            }
        });
    }
}
