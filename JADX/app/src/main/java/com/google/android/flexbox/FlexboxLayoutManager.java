package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.k;
import com.google.android.flexbox.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FlexboxLayoutManager extends RecyclerView.i implements RecyclerView.t.b, com.google.android.flexbox.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f4856a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Rect f4857b = new Rect();
    private k A;
    private d B;
    private int C;
    private int D;
    private int E;
    private int F;
    private boolean G;
    private SparseArray<View> H;
    private final Context I;
    private View J;
    private int K;
    private d.a L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4859d;
    private int e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private List<com.google.android.flexbox.c> j;
    private final com.google.android.flexbox.d k;
    private RecyclerView.p l;
    private RecyclerView.u m;
    private c n;
    private a o;
    private k z;

    @Override // com.google.android.flexbox.a
    public void a(com.google.android.flexbox.c cVar) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean d() {
        return true;
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    public FlexboxLayoutManager(Context context, int i, int i2) {
        this.g = -1;
        this.j = new ArrayList();
        this.k = new com.google.android.flexbox.d(this);
        this.o = new a();
        this.C = -1;
        this.D = Integer.MIN_VALUE;
        this.E = Integer.MIN_VALUE;
        this.F = Integer.MIN_VALUE;
        this.H = new SparseArray<>();
        this.K = -1;
        this.L = new d.a();
        b(i);
        f(i2);
        n(4);
        this.I = context;
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.g = -1;
        this.j = new ArrayList();
        this.k = new com.google.android.flexbox.d(this);
        this.o = new a();
        this.C = -1;
        this.D = Integer.MIN_VALUE;
        this.E = Integer.MIN_VALUE;
        this.F = Integer.MIN_VALUE;
        this.H = new SparseArray<>();
        this.K = -1;
        this.L = new d.a();
        RecyclerView.i.b bVarA = a(context, attributeSet, i, i2);
        int i3 = bVarA.f3087a;
        if (i3 != 0) {
            if (i3 == 1) {
                if (bVarA.f3089c) {
                    b(3);
                } else {
                    b(2);
                }
            }
        } else if (bVarA.f3089c) {
            b(1);
        } else {
            b(0);
        }
        f(1);
        n(4);
        this.I = context;
    }

    @Override // com.google.android.flexbox.a
    public int c() {
        return this.f4858c;
    }

    public void b(int i) {
        if (this.f4858c != i) {
            w();
            this.f4858c = i;
            this.z = null;
            this.A = null;
            W();
            q();
        }
    }

    @Override // com.google.android.flexbox.a
    public int h() {
        return this.f4859d;
    }

    public void f(int i) {
        if (i == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i2 = this.f4859d;
        if (i2 != i) {
            if (i2 == 0 || i == 0) {
                w();
                W();
            }
            this.f4859d = i;
            this.z = null;
            this.A = null;
            q();
        }
    }

    public void m(int i) {
        if (this.e != i) {
            this.e = i;
            q();
        }
    }

    @Override // com.google.android.flexbox.a
    public int i() {
        return this.f;
    }

    public void n(int i) {
        int i2 = this.f;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                w();
                W();
            }
            this.f = i;
            q();
        }
    }

    @Override // com.google.android.flexbox.a
    public int l() {
        return this.g;
    }

    @Override // com.google.android.flexbox.a
    public int a(View view, int i, int i2) {
        int iL;
        int iM;
        if (j()) {
            iL = n(view);
            iM = o(view);
        } else {
            iL = l(view);
            iM = m(view);
        }
        return iL + iM;
    }

    @Override // com.google.android.flexbox.a
    public int a_(View view) {
        int iN;
        int iO;
        if (j()) {
            iN = l(view);
            iO = m(view);
        } else {
            iN = n(view);
            iO = o(view);
        }
        return iN + iO;
    }

    @Override // com.google.android.flexbox.a
    public void a(View view, int i, int i2, com.google.android.flexbox.c cVar) {
        b(view, f4857b);
        if (j()) {
            int iN = n(view) + o(view);
            cVar.e += iN;
            cVar.f += iN;
        } else {
            int iL = l(view) + m(view);
            cVar.e += iL;
            cVar.f += iL;
        }
    }

    @Override // com.google.android.flexbox.a
    public int b() {
        return this.m.e();
    }

    public View o(int i) {
        View view = this.H.get(i);
        return view != null ? view : this.l.c(i);
    }

    @Override // com.google.android.flexbox.a
    public View a(int i) {
        return o(i);
    }

    @Override // com.google.android.flexbox.a
    public int a_(int i, int i2, int i3) {
        return a(B(), z(), i2, i3, f());
    }

    @Override // com.google.android.flexbox.a
    public int b(int i, int i2, int i3) {
        return a(C(), A(), i2, i3, g());
    }

    @Override // com.google.android.flexbox.a
    public int k() {
        if (this.j.size() == 0) {
            return 0;
        }
        int iMax = Integer.MIN_VALUE;
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            iMax = Math.max(iMax, this.j.get(i).e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.a
    public List<com.google.android.flexbox.c> m() {
        return this.j;
    }

    @Override // com.google.android.flexbox.a
    public void a(int i, View view) {
        this.H.put(i, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t.b
    public PointF d(int i) {
        View viewI;
        if (y() == 0 || (viewI = i(0)) == null) {
            return null;
        }
        int i2 = i < d(viewI) ? -1 : 1;
        if (j()) {
            return new PointF(0.0f, i2);
        }
        return new PointF(i2, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public RecyclerView.j a() {
        return new b(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public RecyclerView.j a(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean a(RecyclerView.j jVar) {
        return jVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView.a aVar, RecyclerView.a aVar2) {
        w();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public Parcelable e() {
        if (this.B != null) {
            return new d(this.B);
        }
        d dVar = new d();
        if (y() > 0) {
            View viewS = S();
            dVar.f4870a = d(viewS);
            dVar.f4871b = this.z.a(viewS) - this.z.c();
        } else {
            dVar.a();
        }
        return dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.B = (d) parcelable;
            q();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, int i, int i2) {
        super.a(recyclerView, i, i2);
        p(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.a(recyclerView, i, i2, obj);
        p(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void c(RecyclerView recyclerView, int i, int i2) {
        super.c(recyclerView, i, i2);
        p(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void b(RecyclerView recyclerView, int i, int i2) {
        super.b(recyclerView, i, i2);
        p(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, int i, int i2, int i3) {
        super.a(recyclerView, i, i2, i3);
        p(Math.min(i, i2));
    }

    private void p(int i) {
        if (i >= p()) {
            return;
        }
        int iY = y();
        this.k.c(iY);
        this.k.b(iY);
        this.k.d(iY);
        if (!f4856a && this.k.f4877a == null) {
            throw new AssertionError();
        }
        if (i >= this.k.f4877a.length) {
            return;
        }
        this.K = i;
        View viewS = S();
        if (viewS == null) {
            return;
        }
        this.C = d(viewS);
        if (!j() && this.h) {
            this.D = this.z.b(viewS) + this.z.g();
        } else {
            this.D = this.z.a(viewS) - this.z.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void c(RecyclerView.p pVar, RecyclerView.u uVar) {
        int i;
        int i2;
        this.l = pVar;
        this.m = uVar;
        int iE = uVar.e();
        if (iE == 0 && uVar.a()) {
            return;
        }
        R();
        U();
        V();
        this.k.c(iE);
        this.k.b(iE);
        this.k.d(iE);
        this.n.j = false;
        d dVar = this.B;
        if (dVar != null && dVar.a(iE)) {
            this.C = this.B.f4870a;
        }
        if (!this.o.h || this.C != -1 || this.B != null) {
            this.o.a();
            a(uVar, this.o);
            this.o.h = true;
        }
        a(pVar);
        if (this.o.g) {
            b(this.o, false, true);
        } else {
            a(this.o, false, true);
        }
        q(iE);
        a(pVar, uVar, this.n);
        if (this.o.g) {
            i2 = this.n.e;
            a(this.o, true, false);
            a(pVar, uVar, this.n);
            i = this.n.e;
        } else {
            i = this.n.e;
            b(this.o, true, false);
            a(pVar, uVar, this.n);
            i2 = this.n.e;
        }
        if (y() > 0) {
            if (this.o.g) {
                a(i2 + b(i, pVar, uVar, true), pVar, uVar, false);
            } else {
                b(i + a(i2, pVar, uVar, true), pVar, uVar, false);
            }
        }
    }

    private int a(int i, RecyclerView.p pVar, RecyclerView.u uVar, boolean z) {
        int iC;
        int iC2;
        if (!j() && this.h) {
            int iD = this.z.d() - i;
            if (iD <= 0) {
                return 0;
            }
            iC = c(-iD, pVar, uVar);
        } else {
            int iC3 = i - this.z.c();
            if (iC3 <= 0) {
                return 0;
            }
            iC = -c(iC3, pVar, uVar);
        }
        int i2 = i + iC;
        if (!z || (iC2 = i2 - this.z.c()) <= 0) {
            return iC;
        }
        this.z.a(-iC2);
        return iC - iC2;
    }

    private int b(int i, RecyclerView.p pVar, RecyclerView.u uVar, boolean z) {
        int iC;
        int iD;
        if (!j() && this.h) {
            int iC2 = i - this.z.c();
            if (iC2 <= 0) {
                return 0;
            }
            iC = c(iC2, pVar, uVar);
        } else {
            int iD2 = this.z.d() - i;
            if (iD2 <= 0) {
                return 0;
            }
            iC = -c(-iD2, pVar, uVar);
        }
        int i2 = i + iC;
        if (!z || (iD = this.z.d() - i2) <= 0) {
            return iC;
        }
        this.z.a(iD);
        return iD + iC;
    }

    private void q(int i) {
        boolean z;
        int i2;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(B(), z());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(C(), A());
        int iB = B();
        int iC = C();
        if (j()) {
            int i3 = this.E;
            z = (i3 == Integer.MIN_VALUE || i3 == iB) ? false : true;
            i2 = this.n.f4867b ? this.I.getResources().getDisplayMetrics().heightPixels : this.n.f4866a;
        } else {
            int i4 = this.F;
            z = (i4 == Integer.MIN_VALUE || i4 == iC) ? false : true;
            i2 = this.n.f4867b ? this.I.getResources().getDisplayMetrics().widthPixels : this.n.f4866a;
        }
        int i5 = i2;
        this.E = iB;
        this.F = iC;
        int i6 = this.K;
        if (i6 != -1 || (this.C == -1 && !z)) {
            int iMin = i6 != -1 ? Math.min(i6, this.o.f4862c) : this.o.f4862c;
            this.L.a();
            if (j()) {
                if (this.j.size() > 0) {
                    this.k.a(this.j, iMin);
                    this.k.a(this.L, iMakeMeasureSpec, iMakeMeasureSpec2, i5, iMin, this.o.f4862c, this.j);
                } else {
                    this.k.d(i);
                    this.k.a(this.L, iMakeMeasureSpec, iMakeMeasureSpec2, i5, 0, this.j);
                }
            } else if (this.j.size() > 0) {
                this.k.a(this.j, iMin);
                this.k.a(this.L, iMakeMeasureSpec2, iMakeMeasureSpec, i5, iMin, this.o.f4862c, this.j);
            } else {
                this.k.d(i);
                this.k.c(this.L, iMakeMeasureSpec, iMakeMeasureSpec2, i5, 0, this.j);
            }
            this.j = this.L.f4880a;
            this.k.a(iMakeMeasureSpec, iMakeMeasureSpec2, iMin);
            this.k.a(iMin);
            return;
        }
        if (this.o.g) {
            return;
        }
        this.j.clear();
        if (!f4856a && this.k.f4877a == null) {
            throw new AssertionError();
        }
        this.L.a();
        if (j()) {
            this.k.b(this.L, iMakeMeasureSpec, iMakeMeasureSpec2, i5, this.o.f4862c, this.j);
        } else {
            this.k.d(this.L, iMakeMeasureSpec, iMakeMeasureSpec2, i5, this.o.f4862c, this.j);
        }
        this.j = this.L.f4880a;
        this.k.a(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.k.a();
        this.o.f4863d = this.k.f4877a[this.o.f4862c];
        this.n.f4868c = this.o.f4863d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView.u uVar) {
        super.a(uVar);
        this.B = null;
        this.C = -1;
        this.D = Integer.MIN_VALUE;
        this.K = -1;
        this.o.a();
        this.H.clear();
    }

    private void R() {
        int iV = v();
        int i = this.f4858c;
        if (i == 0) {
            this.h = iV == 1;
            this.i = this.f4859d == 2;
            return;
        }
        if (i == 1) {
            this.h = iV != 1;
            this.i = this.f4859d == 2;
            return;
        }
        if (i == 2) {
            boolean z = iV == 1;
            this.h = z;
            if (this.f4859d == 2) {
                this.h = !z;
            }
            this.i = false;
            return;
        }
        if (i == 3) {
            boolean z2 = iV == 1;
            this.h = z2;
            if (this.f4859d == 2) {
                this.h = !z2;
            }
            this.i = true;
            return;
        }
        this.h = false;
        this.i = false;
    }

    private void a(RecyclerView.u uVar, a aVar) {
        if (a(uVar, aVar, this.B) || b(uVar, aVar)) {
            return;
        }
        aVar.b();
        aVar.f4862c = 0;
        aVar.f4863d = 0;
    }

    private boolean a(RecyclerView.u uVar, a aVar, d dVar) {
        int i;
        View viewI;
        int iA;
        if (!f4856a && this.k.f4877a == null) {
            throw new AssertionError();
        }
        if (!uVar.a() && (i = this.C) != -1) {
            if (i < 0 || i >= uVar.e()) {
                this.C = -1;
                this.D = Integer.MIN_VALUE;
            } else {
                aVar.f4862c = this.C;
                aVar.f4863d = this.k.f4877a[aVar.f4862c];
                d dVar2 = this.B;
                if (dVar2 == null || !dVar2.a(uVar.e())) {
                    if (this.D == Integer.MIN_VALUE) {
                        View viewC = c(this.C);
                        if (viewC != null) {
                            if (this.z.e(viewC) <= this.z.f()) {
                                if (this.z.a(viewC) - this.z.c() >= 0) {
                                    if (this.z.d() - this.z.b(viewC) < 0) {
                                        aVar.e = this.z.d();
                                        aVar.g = true;
                                        return true;
                                    }
                                    if (aVar.g) {
                                        iA = this.z.b(viewC) + this.z.b();
                                    } else {
                                        iA = this.z.a(viewC);
                                    }
                                    aVar.e = iA;
                                } else {
                                    aVar.e = this.z.c();
                                    aVar.g = false;
                                    return true;
                                }
                            } else {
                                aVar.b();
                                return true;
                            }
                        } else {
                            if (y() > 0 && (viewI = i(0)) != null) {
                                aVar.g = this.C < d(viewI);
                            }
                            aVar.b();
                        }
                        return true;
                    }
                    if (j() || !this.h) {
                        aVar.e = this.z.c() + this.D;
                    } else {
                        aVar.e = this.D - this.z.g();
                    }
                    return true;
                }
                aVar.e = this.z.c() + dVar.f4871b;
                aVar.i = true;
                aVar.f4863d = -1;
                return true;
            }
        }
        return false;
    }

    private boolean b(RecyclerView.u uVar, a aVar) {
        View viewR;
        int iC;
        if (y() == 0) {
            return false;
        }
        if (aVar.g) {
            viewR = s(uVar.e());
        } else {
            viewR = r(uVar.e());
        }
        if (viewR == null) {
            return false;
        }
        aVar.a(viewR);
        if (!uVar.a() && g_()) {
            if (this.z.a(viewR) >= this.z.d() || this.z.b(viewR) < this.z.c()) {
                if (aVar.g) {
                    iC = this.z.d();
                } else {
                    iC = this.z.c();
                }
                aVar.e = iC;
            }
        }
        return true;
    }

    private View r(int i) {
        if (!f4856a && this.k.f4877a == null) {
            throw new AssertionError();
        }
        View viewC = c(0, y(), i);
        if (viewC == null) {
            return null;
        }
        int i2 = this.k.f4877a[d(viewC)];
        if (i2 == -1) {
            return null;
        }
        return a(viewC, this.j.get(i2));
    }

    private View s(int i) {
        if (!f4856a && this.k.f4877a == null) {
            throw new AssertionError();
        }
        View viewC = c(y() - 1, -1, i);
        if (viewC == null) {
            return null;
        }
        return b(viewC, this.j.get(this.k.f4877a[d(viewC)]));
    }

    private View c(int i, int i2, int i3) {
        int iD;
        U();
        V();
        int iC = this.z.c();
        int iD2 = this.z.d();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewI = i(i);
            if (viewI != null && (iD = d(viewI)) >= 0 && iD < i3) {
                if (((RecyclerView.j) viewI.getLayoutParams()).i_()) {
                    if (view2 == null) {
                        view2 = viewI;
                    }
                } else {
                    if (this.z.a(viewI) >= iC && this.z.b(viewI) <= iD2) {
                        return viewI;
                    }
                    if (view == null) {
                        view = viewI;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    private View S() {
        return i(0);
    }

    private int a(RecyclerView.p pVar, RecyclerView.u uVar, c cVar) {
        if (cVar.f != Integer.MIN_VALUE) {
            if (cVar.f4866a < 0) {
                c.b(cVar, cVar.f4866a);
            }
            a(pVar, cVar);
        }
        int i = cVar.f4866a;
        int iA = cVar.f4866a;
        int iA2 = 0;
        boolean zJ = j();
        while (true) {
            if ((iA <= 0 && !this.n.f4867b) || !cVar.a(uVar, this.j)) {
                break;
            }
            com.google.android.flexbox.c cVar2 = this.j.get(cVar.f4868c);
            cVar.f4869d = cVar2.o;
            iA2 += a(cVar2, cVar);
            if (zJ || !this.h) {
                c.e(cVar, cVar2.a() * cVar.i);
            } else {
                c.d(cVar, cVar2.a() * cVar.i);
            }
            iA -= cVar2.a();
        }
        c.f(cVar, iA2);
        if (cVar.f != Integer.MIN_VALUE) {
            c.b(cVar, iA2);
            if (cVar.f4866a < 0) {
                c.b(cVar, cVar.f4866a);
            }
            a(pVar, cVar);
        }
        return i - cVar.f4866a;
    }

    private void a(RecyclerView.p pVar, c cVar) {
        if (cVar.j) {
            if (cVar.i == -1) {
                c(pVar, cVar);
            } else {
                b(pVar, cVar);
            }
        }
    }

    private void b(RecyclerView.p pVar, c cVar) {
        View viewI;
        if (cVar.f < 0) {
            return;
        }
        if (!f4856a && this.k.f4877a == null) {
            throw new AssertionError();
        }
        int iY = y();
        if (iY == 0 || (viewI = i(0)) == null) {
            return;
        }
        int i = this.k.f4877a[d(viewI)];
        int i2 = -1;
        if (i == -1) {
            return;
        }
        com.google.android.flexbox.c cVar2 = this.j.get(i);
        int i3 = 0;
        while (true) {
            if (i3 >= iY) {
                break;
            }
            View viewI2 = i(i3);
            if (viewI2 != null) {
                if (!e(viewI2, cVar.f)) {
                    break;
                }
                if (cVar2.p != d(viewI2)) {
                    continue;
                } else if (i >= this.j.size() - 1) {
                    i2 = i3;
                    break;
                } else {
                    i += cVar.i;
                    cVar2 = this.j.get(i);
                    i2 = i3;
                }
            }
            i3++;
        }
        a(pVar, 0, i2);
    }

    private boolean e(View view, int i) {
        return (j() || !this.h) ? this.z.b(view) <= i : this.z.e() - this.z.a(view) <= i;
    }

    private void c(RecyclerView.p pVar, c cVar) {
        int i;
        View viewI;
        int i2;
        if (cVar.f < 0) {
            return;
        }
        if (!f4856a && this.k.f4877a == null) {
            throw new AssertionError();
        }
        int iY = y();
        if (iY == 0 || (viewI = i(iY - 1)) == null || (i2 = this.k.f4877a[d(viewI)]) == -1) {
            return;
        }
        com.google.android.flexbox.c cVar2 = this.j.get(i2);
        int i3 = i;
        while (true) {
            if (i3 < 0) {
                break;
            }
            View viewI2 = i(i3);
            if (viewI2 != null) {
                if (!f(viewI2, cVar.f)) {
                    break;
                }
                if (cVar2.o != d(viewI2)) {
                    continue;
                } else if (i2 <= 0) {
                    iY = i3;
                    break;
                } else {
                    i2 += cVar.i;
                    cVar2 = this.j.get(i2);
                    iY = i3;
                }
            }
            i3--;
        }
        a(pVar, iY, i);
    }

    private boolean f(View view, int i) {
        return (j() || !this.h) ? this.z.a(view) >= this.z.e() - i : this.z.b(view) <= i;
    }

    private void a(RecyclerView.p pVar, int i, int i2) {
        while (i2 >= i) {
            a(i2, pVar);
            i2--;
        }
    }

    private int a(com.google.android.flexbox.c cVar, c cVar2) {
        if (j()) {
            return b(cVar, cVar2);
        }
        return c(cVar, cVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int b(com.google.android.flexbox.c r22, com.google.android.flexbox.FlexboxLayoutManager.c r23) {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.b(com.google.android.flexbox.c, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int c(com.google.android.flexbox.c r26, com.google.android.flexbox.FlexboxLayoutManager.c r27) {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.c(com.google.android.flexbox.c, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    @Override // com.google.android.flexbox.a
    public boolean j() {
        int i = this.f4858c;
        return i == 0 || i == 1;
    }

    private void a(a aVar, boolean z, boolean z2) {
        if (z2) {
            T();
        } else {
            this.n.f4867b = false;
        }
        if (!j() && this.h) {
            this.n.f4866a = aVar.e - F();
        } else {
            this.n.f4866a = this.z.d() - aVar.e;
        }
        this.n.f4869d = aVar.f4862c;
        this.n.h = 1;
        this.n.i = 1;
        this.n.e = aVar.e;
        this.n.f = Integer.MIN_VALUE;
        this.n.f4868c = aVar.f4863d;
        if (!z || this.j.size() <= 1 || aVar.f4863d < 0 || aVar.f4863d >= this.j.size() - 1) {
            return;
        }
        com.google.android.flexbox.c cVar = this.j.get(aVar.f4863d);
        c.i(this.n);
        c.m(this.n, cVar.b());
    }

    private void b(a aVar, boolean z, boolean z2) {
        if (z2) {
            T();
        } else {
            this.n.f4867b = false;
        }
        if (!j() && this.h) {
            this.n.f4866a = (this.J.getWidth() - aVar.e) - this.z.c();
        } else {
            this.n.f4866a = aVar.e - this.z.c();
        }
        this.n.f4869d = aVar.f4862c;
        this.n.h = 1;
        this.n.i = -1;
        this.n.e = aVar.e;
        this.n.f = Integer.MIN_VALUE;
        this.n.f4868c = aVar.f4863d;
        if (!z || aVar.f4863d <= 0 || this.j.size() <= aVar.f4863d) {
            return;
        }
        com.google.android.flexbox.c cVar = this.j.get(aVar.f4863d);
        c.j(this.n);
        c.n(this.n, cVar.b());
    }

    private void T() {
        int iZ;
        if (j()) {
            iZ = A();
        } else {
            iZ = z();
        }
        this.n.f4867b = iZ == 0 || iZ == Integer.MIN_VALUE;
    }

    private void U() {
        if (this.z != null) {
            return;
        }
        if (j()) {
            if (this.f4859d == 0) {
                this.z = k.a(this);
                this.A = k.b(this);
                return;
            } else {
                this.z = k.b(this);
                this.A = k.a(this);
                return;
            }
        }
        if (this.f4859d == 0) {
            this.z = k.b(this);
            this.A = k.a(this);
        } else {
            this.z = k.a(this);
            this.A = k.b(this);
        }
    }

    private void V() {
        if (this.n == null) {
            this.n = new c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void e(int i) {
        this.C = i;
        this.D = Integer.MIN_VALUE;
        d dVar = this.B;
        if (dVar != null) {
            dVar.a();
        }
        q();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, RecyclerView.u uVar, int i) {
        h hVar = new h(recyclerView.getContext());
        hVar.c(i);
        a(hVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void d(RecyclerView recyclerView) {
        super.d(recyclerView);
        this.J = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, RecyclerView.p pVar) {
        super.a(recyclerView, pVar);
        if (this.G) {
            c(pVar);
            pVar.a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean f() {
        if (this.f4859d == 0) {
            return j();
        }
        if (j()) {
            int iB = B();
            View view = this.J;
            if (iB <= (view != null ? view.getWidth() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean g() {
        if (this.f4859d == 0) {
            return !j();
        }
        if (j()) {
            return true;
        }
        int iC = C();
        View view = this.J;
        return iC > (view != null ? view.getHeight() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int a(int i, RecyclerView.p pVar, RecyclerView.u uVar) {
        if (!j() || this.f4859d == 0) {
            int iC = c(i, pVar, uVar);
            this.H.clear();
            return iC;
        }
        int iT = t(i);
        a.d(this.o, iT);
        this.A.a(-iT);
        return iT;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int b(int i, RecyclerView.p pVar, RecyclerView.u uVar) {
        if (j() || (this.f4859d == 0 && !j())) {
            int iC = c(i, pVar, uVar);
            this.H.clear();
            return iC;
        }
        int iT = t(i);
        a.d(this.o, iT);
        this.A.a(-iT);
        return iT;
    }

    private int c(int i, RecyclerView.p pVar, RecyclerView.u uVar) {
        if (y() == 0 || i == 0) {
            return 0;
        }
        U();
        int i2 = 1;
        this.n.j = true;
        boolean z = !j() && this.h;
        if (!z ? i <= 0 : i >= 0) {
            i2 = -1;
        }
        int iAbs = Math.abs(i);
        a(i2, iAbs);
        int iA = this.n.f + a(pVar, uVar, this.n);
        if (iA < 0) {
            return 0;
        }
        if (z) {
            if (iAbs > iA) {
                i = (-i2) * iA;
            }
        } else if (iAbs > iA) {
            i = i2 * iA;
        }
        this.z.a(-i);
        this.n.g = i;
        return i;
    }

    private int t(int i) {
        int iMin;
        if (y() == 0 || i == 0) {
            return 0;
        }
        U();
        boolean zJ = j();
        View view = this.J;
        int width = zJ ? view.getWidth() : view.getHeight();
        int iB = zJ ? B() : C();
        if (v() == 1) {
            int iAbs = Math.abs(i);
            if (i < 0) {
                iMin = Math.min((iB + this.o.f) - width, iAbs);
            } else {
                if (this.o.f + i <= 0) {
                    return i;
                }
                iMin = this.o.f;
            }
        } else {
            if (i > 0) {
                return Math.min((iB - this.o.f) - width, i);
            }
            if (this.o.f + i >= 0) {
                return i;
            }
            iMin = this.o.f;
        }
        return -iMin;
    }

    private void a(int i, int i2) {
        if (!f4856a && this.k.f4877a == null) {
            throw new AssertionError();
        }
        this.n.i = i;
        boolean zJ = j();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(B(), z());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(C(), A());
        boolean z = !zJ && this.h;
        if (i == 1) {
            View viewI = i(y() - 1);
            if (viewI == null) {
                return;
            }
            this.n.e = this.z.b(viewI);
            int iD = d(viewI);
            View viewB = b(viewI, this.j.get(this.k.f4877a[iD]));
            this.n.h = 1;
            c cVar = this.n;
            cVar.f4869d = iD + cVar.h;
            if (this.k.f4877a.length <= this.n.f4869d) {
                this.n.f4868c = -1;
            } else {
                this.n.f4868c = this.k.f4877a[this.n.f4869d];
            }
            if (z) {
                this.n.e = this.z.a(viewB);
                this.n.f = (-this.z.a(viewB)) + this.z.c();
                c cVar2 = this.n;
                cVar2.f = Math.max(cVar2.f, 0);
            } else {
                this.n.e = this.z.b(viewB);
                this.n.f = this.z.b(viewB) - this.z.d();
            }
            if ((this.n.f4868c == -1 || this.n.f4868c > this.j.size() - 1) && this.n.f4869d <= b()) {
                int i3 = i2 - this.n.f;
                this.L.a();
                if (i3 > 0) {
                    if (zJ) {
                        this.k.a(this.L, iMakeMeasureSpec, iMakeMeasureSpec2, i3, this.n.f4869d, this.j);
                    } else {
                        this.k.c(this.L, iMakeMeasureSpec, iMakeMeasureSpec2, i3, this.n.f4869d, this.j);
                    }
                    this.k.a(iMakeMeasureSpec, iMakeMeasureSpec2, this.n.f4869d);
                    this.k.a(this.n.f4869d);
                }
            }
        } else {
            View viewI2 = i(0);
            if (viewI2 == null) {
                return;
            }
            this.n.e = this.z.a(viewI2);
            int iD2 = d(viewI2);
            View viewA = a(viewI2, this.j.get(this.k.f4877a[iD2]));
            this.n.h = 1;
            int i4 = this.k.f4877a[iD2];
            if (i4 == -1) {
                i4 = 0;
            }
            if (i4 > 0) {
                this.n.f4869d = iD2 - this.j.get(i4 - 1).b();
            } else {
                this.n.f4869d = -1;
            }
            this.n.f4868c = i4 > 0 ? i4 - 1 : 0;
            if (z) {
                this.n.e = this.z.b(viewA);
                this.n.f = this.z.b(viewA) - this.z.d();
                c cVar3 = this.n;
                cVar3.f = Math.max(cVar3.f, 0);
            } else {
                this.n.e = this.z.a(viewA);
                this.n.f = (-this.z.a(viewA)) + this.z.c();
            }
        }
        c cVar4 = this.n;
        cVar4.f4866a = i2 - cVar4.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.view.View a(android.view.View r6, com.google.android.flexbox.c r7) {
        /*
            r5 = this;
            boolean r0 = r5.j()
            int r7 = r7.h
            r1 = 1
        L7:
            if (r1 >= r7) goto L3f
            android.view.View r2 = r5.i(r1)
            if (r2 == 0) goto L3c
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L18
            goto L3c
        L18:
            boolean r3 = r5.h
            if (r3 == 0) goto L2d
            if (r0 != 0) goto L2d
            androidx.recyclerview.widget.k r3 = r5.z
            int r3 = r3.b(r6)
            androidx.recyclerview.widget.k r4 = r5.z
            int r4 = r4.b(r2)
            if (r3 >= r4) goto L3c
            goto L3b
        L2d:
            androidx.recyclerview.widget.k r3 = r5.z
            int r3 = r3.a(r6)
            androidx.recyclerview.widget.k r4 = r5.z
            int r4 = r4.a(r2)
            if (r3 <= r4) goto L3c
        L3b:
            r6 = r2
        L3c:
            int r1 = r1 + 1
            goto L7
        L3f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.a(android.view.View, com.google.android.flexbox.c):android.view.View");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.view.View b(android.view.View r6, com.google.android.flexbox.c r7) {
        /*
            r5 = this;
            boolean r0 = r5.j()
            int r1 = r5.y()
            int r1 = r1 + (-2)
            int r2 = r5.y()
            int r7 = r7.h
            int r2 = r2 - r7
            int r2 = r2 + (-1)
        L13:
            if (r1 <= r2) goto L4b
            android.view.View r7 = r5.i(r1)
            if (r7 == 0) goto L48
            int r3 = r7.getVisibility()
            r4 = 8
            if (r3 != r4) goto L24
            goto L48
        L24:
            boolean r3 = r5.h
            if (r3 == 0) goto L39
            if (r0 != 0) goto L39
            androidx.recyclerview.widget.k r3 = r5.z
            int r3 = r3.a(r6)
            androidx.recyclerview.widget.k r4 = r5.z
            int r4 = r4.a(r7)
            if (r3 <= r4) goto L48
            goto L47
        L39:
            androidx.recyclerview.widget.k r3 = r5.z
            int r3 = r3.b(r6)
            androidx.recyclerview.widget.k r4 = r5.z
            int r4 = r4.b(r7)
            if (r3 >= r4) goto L48
        L47:
            r6 = r7
        L48:
            int r1 = r1 + (-1)
            goto L13
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.b(android.view.View, com.google.android.flexbox.c):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int g(RecyclerView.u uVar) {
        return f(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int h(RecyclerView.u uVar) {
        return f(uVar);
    }

    private int f(RecyclerView.u uVar) {
        if (y() == 0) {
            return 0;
        }
        int iE = uVar.e();
        U();
        View viewR = r(iE);
        View viewS = s(iE);
        if (uVar.e() == 0 || viewR == null || viewS == null) {
            return 0;
        }
        return Math.min(this.z.f(), this.z.b(viewS) - this.z.a(viewR));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int d(RecyclerView.u uVar) {
        return i(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int e(RecyclerView.u uVar) {
        return i(uVar);
    }

    private int i(RecyclerView.u uVar) {
        if (y() == 0) {
            return 0;
        }
        int iE = uVar.e();
        View viewR = r(iE);
        View viewS = s(iE);
        if (uVar.e() != 0 && viewR != null && viewS != null) {
            if (!f4856a && this.k.f4877a == null) {
                throw new AssertionError();
            }
            int iD = d(viewR);
            int iD2 = d(viewS);
            int iAbs = Math.abs(this.z.b(viewS) - this.z.a(viewR));
            int i = this.k.f4877a[iD];
            if (i != 0 && i != -1) {
                return Math.round((i * (iAbs / ((this.k.f4877a[iD2] - i) + 1))) + (this.z.c() - this.z.a(viewR)));
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int b(RecyclerView.u uVar) {
        return j(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int c(RecyclerView.u uVar) {
        return j(uVar);
    }

    private int j(RecyclerView.u uVar) {
        if (y() == 0) {
            return 0;
        }
        int iE = uVar.e();
        View viewR = r(iE);
        View viewS = s(iE);
        if (uVar.e() == 0 || viewR == null || viewS == null) {
            return 0;
        }
        if (!f4856a && this.k.f4877a == null) {
            throw new AssertionError();
        }
        int iO = o();
        return (int) ((Math.abs(this.z.b(viewS) - this.z.a(viewR)) / ((p() - iO) + 1)) * uVar.e());
    }

    private boolean c(View view, int i, int i2, RecyclerView.j jVar) {
        return (!view.isLayoutRequested() && L() && d(view.getWidth(), i, jVar.width) && d(view.getHeight(), i2, jVar.height)) ? false : true;
    }

    private static boolean d(int i, int i2, int i3) {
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

    private void W() {
        this.j.clear();
        this.o.a();
        this.o.f = 0;
    }

    private int p(View view) {
        return h(view) - ((RecyclerView.j) view.getLayoutParams()).leftMargin;
    }

    private int q(View view) {
        return j(view) + ((RecyclerView.j) view.getLayoutParams()).rightMargin;
    }

    private int r(View view) {
        return i(view) - ((RecyclerView.j) view.getLayoutParams()).topMargin;
    }

    private int s(View view) {
        return k(view) + ((RecyclerView.j) view.getLayoutParams()).bottomMargin;
    }

    private boolean a(View view, boolean z) {
        int iD = D();
        int iE = E();
        int iB = B() - F();
        int iC = C() - G();
        int iP = p(view);
        int iR = r(view);
        int iQ = q(view);
        int iS = s(view);
        return z ? (iD <= iP && iB >= iQ) && (iE <= iR && iC >= iS) : (iP >= iB || iQ >= iD) && (iR >= iC || iS >= iE);
    }

    public int o() {
        View viewA = a(0, y(), false);
        if (viewA == null) {
            return -1;
        }
        return d(viewA);
    }

    public int p() {
        View viewA = a(y() - 1, -1, false);
        if (viewA == null) {
            return -1;
        }
        return d(viewA);
    }

    private View a(int i, int i2, boolean z) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View viewI = i(i);
            if (a(viewI, z)) {
                return viewI;
            }
            i += i3;
        }
        return null;
    }

    public static class b extends RecyclerView.j implements com.google.android.flexbox.b {
        public static final Parcelable.Creator<b> CREATOR = new Parcelable.Creator<b>() { // from class: com.google.android.flexbox.FlexboxLayoutManager.b.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i) {
                return new b[i];
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f4864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f4865b;
        private int g;
        private float h;
        private int i;
        private int j;
        private int k;
        private int l;
        private boolean m;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.b
        public int a() {
            return this.width;
        }

        @Override // com.google.android.flexbox.b
        public int b() {
            return this.height;
        }

        @Override // com.google.android.flexbox.b
        public float c() {
            return this.f4864a;
        }

        public void a(float f) {
            this.f4864a = f;
        }

        @Override // com.google.android.flexbox.b
        public float d() {
            return this.f4865b;
        }

        @Override // com.google.android.flexbox.b
        public int e() {
            return this.g;
        }

        @Override // com.google.android.flexbox.b
        public int f() {
            return this.i;
        }

        @Override // com.google.android.flexbox.b
        public void a(int i) {
            this.i = i;
        }

        @Override // com.google.android.flexbox.b
        public int g() {
            return this.j;
        }

        @Override // com.google.android.flexbox.b
        public void b(int i) {
            this.j = i;
        }

        @Override // com.google.android.flexbox.b
        public int h() {
            return this.k;
        }

        @Override // com.google.android.flexbox.b
        public int i() {
            return this.l;
        }

        @Override // com.google.android.flexbox.b
        public boolean j() {
            return this.m;
        }

        @Override // com.google.android.flexbox.b
        public float k() {
            return this.h;
        }

        @Override // com.google.android.flexbox.b
        public int l() {
            return this.leftMargin;
        }

        @Override // com.google.android.flexbox.b
        public int m() {
            return this.topMargin;
        }

        @Override // com.google.android.flexbox.b
        public int n() {
            return this.rightMargin;
        }

        @Override // com.google.android.flexbox.b
        public int o() {
            return this.bottomMargin;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4864a = 0.0f;
            this.f4865b = 1.0f;
            this.g = -1;
            this.h = -1.0f;
            this.k = 16777215;
            this.l = 16777215;
        }

        public b(int i, int i2) {
            super(i, i2);
            this.f4864a = 0.0f;
            this.f4865b = 1.0f;
            this.g = -1;
            this.h = -1.0f;
            this.k = 16777215;
            this.l = 16777215;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.f4864a);
            parcel.writeFloat(this.f4865b);
            parcel.writeInt(this.g);
            parcel.writeFloat(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l);
            parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.bottomMargin);
            parcel.writeInt(this.leftMargin);
            parcel.writeInt(this.rightMargin);
            parcel.writeInt(this.topMargin);
            parcel.writeInt(this.height);
            parcel.writeInt(this.width);
        }

        protected b(Parcel parcel) {
            super(-2, -2);
            this.f4864a = 0.0f;
            this.f4865b = 1.0f;
            this.g = -1;
            this.h = -1.0f;
            this.k = 16777215;
            this.l = 16777215;
            this.f4864a = parcel.readFloat();
            this.f4865b = parcel.readFloat();
            this.g = parcel.readInt();
            this.h = parcel.readFloat();
            this.i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
            this.l = parcel.readInt();
            this.m = parcel.readByte() != 0;
            this.bottomMargin = parcel.readInt();
            this.leftMargin = parcel.readInt();
            this.rightMargin = parcel.readInt();
            this.topMargin = parcel.readInt();
            this.height = parcel.readInt();
            this.width = parcel.readInt();
        }
    }

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ boolean f4860a = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4862c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4863d;
        private int e;
        private int f;
        private boolean g;
        private boolean h;
        private boolean i;

        private a() {
            this.f = 0;
        }

        static /* synthetic */ int d(a aVar, int i) {
            int i2 = aVar.f + i;
            aVar.f = i2;
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.f4862c = -1;
            this.f4863d = -1;
            this.e = Integer.MIN_VALUE;
            this.h = false;
            this.i = false;
            if (FlexboxLayoutManager.this.j()) {
                if (FlexboxLayoutManager.this.f4859d == 0) {
                    this.g = FlexboxLayoutManager.this.f4858c == 1;
                    return;
                } else {
                    this.g = FlexboxLayoutManager.this.f4859d == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.f4859d == 0) {
                this.g = FlexboxLayoutManager.this.f4858c == 3;
            } else {
                this.g = FlexboxLayoutManager.this.f4859d == 2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            if (!FlexboxLayoutManager.this.j() && FlexboxLayoutManager.this.h) {
                this.e = this.g ? FlexboxLayoutManager.this.z.d() : FlexboxLayoutManager.this.B() - FlexboxLayoutManager.this.z.c();
            } else {
                this.e = this.g ? FlexboxLayoutManager.this.z.d() : FlexboxLayoutManager.this.z.c();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(View view) {
            k kVar = FlexboxLayoutManager.this.f4859d == 0 ? FlexboxLayoutManager.this.A : FlexboxLayoutManager.this.z;
            if (!FlexboxLayoutManager.this.j() && FlexboxLayoutManager.this.h) {
                if (this.g) {
                    this.e = kVar.a(view) + kVar.b();
                } else {
                    this.e = kVar.b(view);
                }
            } else if (this.g) {
                this.e = kVar.b(view) + kVar.b();
            } else {
                this.e = kVar.a(view);
            }
            this.f4862c = FlexboxLayoutManager.this.d(view);
            this.i = false;
            if (!f4860a && FlexboxLayoutManager.this.k.f4877a == null) {
                throw new AssertionError();
            }
            int[] iArr = FlexboxLayoutManager.this.k.f4877a;
            int i = this.f4862c;
            if (i == -1) {
                i = 0;
            }
            int i2 = iArr[i];
            this.f4863d = i2 != -1 ? i2 : 0;
            if (FlexboxLayoutManager.this.j.size() > this.f4863d) {
                this.f4862c = ((com.google.android.flexbox.c) FlexboxLayoutManager.this.j.get(this.f4863d)).o;
            }
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f4862c + ", mFlexLinePosition=" + this.f4863d + ", mCoordinate=" + this.e + ", mPerpendicularCoordinate=" + this.f + ", mLayoutFromEnd=" + this.g + ", mValid=" + this.h + ", mAssignedFromSavedState=" + this.i + '}';
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4869d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private boolean j;

        private c() {
            this.h = 1;
            this.i = 1;
        }

        static /* synthetic */ int b(c cVar, int i) {
            int i2 = cVar.f + i;
            cVar.f = i2;
            return i2;
        }

        static /* synthetic */ int d(c cVar, int i) {
            int i2 = cVar.e - i;
            cVar.e = i2;
            return i2;
        }

        static /* synthetic */ int e(c cVar, int i) {
            int i2 = cVar.e + i;
            cVar.e = i2;
            return i2;
        }

        static /* synthetic */ int f(c cVar, int i) {
            int i2 = cVar.f4866a - i;
            cVar.f4866a = i2;
            return i2;
        }

        static /* synthetic */ int g(c cVar, int i) {
            int i2 = cVar.f4868c + i;
            cVar.f4868c = i2;
            return i2;
        }

        static /* synthetic */ int i(c cVar) {
            int i = cVar.f4868c;
            cVar.f4868c = i + 1;
            return i;
        }

        static /* synthetic */ int j(c cVar) {
            int i = cVar.f4868c;
            cVar.f4868c = i - 1;
            return i;
        }

        static /* synthetic */ int m(c cVar, int i) {
            int i2 = cVar.f4869d + i;
            cVar.f4869d = i2;
            return i2;
        }

        static /* synthetic */ int n(c cVar, int i) {
            int i2 = cVar.f4869d - i;
            cVar.f4869d = i2;
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(RecyclerView.u uVar, List<com.google.android.flexbox.c> list) {
            int i;
            int i2 = this.f4869d;
            return i2 >= 0 && i2 < uVar.e() && (i = this.f4868c) >= 0 && i < list.size();
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f4866a + ", mFlexLinePosition=" + this.f4868c + ", mPosition=" + this.f4869d + ", mOffset=" + this.e + ", mScrollingOffset=" + this.f + ", mLastScrollDelta=" + this.g + ", mItemDirection=" + this.h + ", mLayoutDirection=" + this.i + '}';
        }
    }

    private static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new Parcelable.Creator<d>() { // from class: com.google.android.flexbox.FlexboxLayoutManager.d.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i) {
                return new d[i];
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4871b;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f4870a);
            parcel.writeInt(this.f4871b);
        }

        d() {
        }

        private d(Parcel parcel) {
            this.f4870a = parcel.readInt();
            this.f4871b = parcel.readInt();
        }

        private d(d dVar) {
            this.f4870a = dVar.f4870a;
            this.f4871b = dVar.f4871b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.f4870a = -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(int i) {
            int i2 = this.f4870a;
            return i2 >= 0 && i2 < i;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f4870a + ", mAnchorOffset=" + this.f4871b + '}';
        }
    }
}
