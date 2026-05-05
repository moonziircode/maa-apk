package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.i implements RecyclerView.t.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f3048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3051d;
    private boolean e;
    private boolean f;
    private final b g;
    private int h;
    int i;
    k j;
    boolean k;
    int l;
    int m;
    d n;
    final a o;
    private int[] z;

    void a(RecyclerView.p pVar, RecyclerView.u uVar, a aVar, int i) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean d() {
        return true;
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.i = 1;
        this.f3050c = false;
        this.k = false;
        this.f3051d = false;
        this.e = true;
        this.l = -1;
        this.m = Integer.MIN_VALUE;
        this.n = null;
        this.o = new a();
        this.g = new b();
        this.h = 2;
        this.z = new int[2];
        b(i);
        b(z);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.i = 1;
        this.f3050c = false;
        this.k = false;
        this.f3051d = false;
        this.e = true;
        this.l = -1;
        this.m = Integer.MIN_VALUE;
        this.n = null;
        this.o = new a();
        this.g = new b();
        this.h = 2;
        this.z = new int[2];
        RecyclerView.i.b bVarA = a(context, attributeSet, i, i2);
        b(bVarA.f3087a);
        b(bVarA.f3089c);
        a(bVarA.f3090d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public RecyclerView.j a() {
        return new RecyclerView.j(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, RecyclerView.p pVar) {
        super.a(recyclerView, pVar);
        if (this.f) {
            c(pVar);
            pVar.a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(AccessibilityEvent accessibilityEvent) {
        super.a(accessibilityEvent);
        if (y() > 0) {
            accessibilityEvent.setFromIndex(o());
            accessibilityEvent.setToIndex(p());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public Parcelable e() {
        if (this.n != null) {
            return new d(this.n);
        }
        d dVar = new d();
        if (y() > 0) {
            j();
            boolean z = this.f3049b ^ this.k;
            dVar.f3066c = z;
            if (z) {
                View viewS = S();
                dVar.f3065b = this.j.d() - this.j.b(viewS);
                dVar.f3064a = d(viewS);
            } else {
                View viewR = R();
                dVar.f3064a = d(viewR);
                dVar.f3065b = this.j.a(viewR) - this.j.c();
            }
        } else {
            dVar.b();
        }
        return dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.n = (d) parcelable;
            q();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean f() {
        return this.i == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean g() {
        return this.i == 1;
    }

    public void a(boolean z) {
        a((String) null);
        if (this.f3051d == z) {
            return;
        }
        this.f3051d = z;
        q();
    }

    public int h() {
        return this.i;
    }

    public void b(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        a((String) null);
        if (i != this.i || this.j == null) {
            k kVarA = k.a(this, i);
            this.j = kVarA;
            this.o.f3052a = kVarA;
            this.i = i;
            q();
        }
    }

    private void b() {
        if (this.i == 1 || !i()) {
            this.k = this.f3050c;
        } else {
            this.k = !this.f3050c;
        }
    }

    public void b(boolean z) {
        a((String) null);
        if (z == this.f3050c) {
            return;
        }
        this.f3050c = z;
        q();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public View c(int i) {
        int iY = y();
        if (iY == 0) {
            return null;
        }
        int iD = i - d(i(0));
        if (iD >= 0 && iD < iY) {
            View viewI = i(iD);
            if (d(viewI) == i) {
                return viewI;
            }
        }
        return super.c(i);
    }

    @Deprecated
    protected int f(RecyclerView.u uVar) {
        if (uVar.d()) {
            return this.j.f();
        }
        return 0;
    }

    protected void a(RecyclerView.u uVar, int[] iArr) {
        int i;
        int iF = f(uVar);
        if (this.f3048a.f == -1) {
            i = 0;
        } else {
            i = iF;
            iF = 0;
        }
        iArr[0] = iF;
        iArr[1] = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, RecyclerView.u uVar, int i) {
        h hVar = new h(recyclerView.getContext());
        hVar.c(i);
        a(hVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t.b
    public PointF d(int i) {
        if (y() == 0) {
            return null;
        }
        int i2 = (i < d(i(0))) != this.k ? -1 : 1;
        if (this.i == 0) {
            return new PointF(i2, 0.0f);
        }
        return new PointF(0.0f, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void c(RecyclerView.p pVar, RecyclerView.u uVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int iA;
        int i5;
        View viewC;
        int iA2;
        int iD;
        int i6 = -1;
        if ((this.n != null || this.l != -1) && uVar.e() == 0) {
            c(pVar);
            return;
        }
        d dVar = this.n;
        if (dVar != null && dVar.a()) {
            this.l = this.n.f3064a;
        }
        j();
        this.f3048a.f3060a = false;
        b();
        View viewJ = J();
        if (!this.o.e || this.l != -1 || this.n != null) {
            this.o.a();
            this.o.f3055d = this.k ^ this.f3051d;
            a(pVar, uVar, this.o);
            this.o.e = true;
        } else if (viewJ != null && (this.j.a(viewJ) >= this.j.d() || this.j.b(viewJ) <= this.j.c())) {
            this.o.a(viewJ, d(viewJ));
        }
        c cVar = this.f3048a;
        cVar.f = cVar.k >= 0 ? 1 : -1;
        int[] iArr = this.z;
        iArr[0] = 0;
        iArr[1] = 0;
        a(uVar, iArr);
        int iMax = Math.max(0, this.z[0]) + this.j.c();
        int iMax2 = Math.max(0, this.z[1]) + this.j.g();
        if (uVar.a() && (i5 = this.l) != -1 && this.m != Integer.MIN_VALUE && (viewC = c(i5)) != null) {
            if (this.k) {
                iD = this.j.d() - this.j.b(viewC);
                iA2 = this.m;
            } else {
                iA2 = this.j.a(viewC) - this.j.c();
                iD = this.m;
            }
            int i7 = iD - iA2;
            if (i7 > 0) {
                iMax += i7;
            } else {
                iMax2 -= i7;
            }
        }
        if (!this.o.f3055d ? !this.k : this.k) {
            i6 = 1;
        }
        a(pVar, uVar, this.o, i6);
        a(pVar);
        this.f3048a.m = m();
        this.f3048a.j = uVar.a();
        this.f3048a.i = 0;
        if (this.o.f3055d) {
            b(this.o);
            this.f3048a.h = iMax;
            a(pVar, this.f3048a, uVar, false);
            i2 = this.f3048a.f3061b;
            int i8 = this.f3048a.f3063d;
            if (this.f3048a.f3062c > 0) {
                iMax2 += this.f3048a.f3062c;
            }
            a(this.o);
            this.f3048a.h = iMax2;
            this.f3048a.f3063d += this.f3048a.e;
            a(pVar, this.f3048a, uVar, false);
            i = this.f3048a.f3061b;
            if (this.f3048a.f3062c > 0) {
                int i9 = this.f3048a.f3062c;
                h(i8, i2);
                this.f3048a.h = i9;
                a(pVar, this.f3048a, uVar, false);
                i2 = this.f3048a.f3061b;
            }
        } else {
            a(this.o);
            this.f3048a.h = iMax2;
            a(pVar, this.f3048a, uVar, false);
            i = this.f3048a.f3061b;
            int i10 = this.f3048a.f3063d;
            if (this.f3048a.f3062c > 0) {
                iMax += this.f3048a.f3062c;
            }
            b(this.o);
            this.f3048a.h = iMax;
            this.f3048a.f3063d += this.f3048a.e;
            a(pVar, this.f3048a, uVar, false);
            i2 = this.f3048a.f3061b;
            if (this.f3048a.f3062c > 0) {
                int i11 = this.f3048a.f3062c;
                a(i10, i);
                this.f3048a.h = i11;
                a(pVar, this.f3048a, uVar, false);
                i = this.f3048a.f3061b;
            }
        }
        if (y() > 0) {
            if (this.k ^ this.f3051d) {
                int iA3 = a(i, pVar, uVar, true);
                i3 = i2 + iA3;
                i4 = i + iA3;
                iA = b(i3, pVar, uVar, false);
            } else {
                int iB = b(i2, pVar, uVar, true);
                i3 = i2 + iB;
                i4 = i + iB;
                iA = a(i4, pVar, uVar, false);
            }
            i2 = i3 + iA;
            i = i4 + iA;
        }
        b(pVar, uVar, i2, i);
        if (!uVar.a()) {
            this.j.a();
        } else {
            this.o.a();
        }
        this.f3049b = this.f3051d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView.u uVar) {
        super.a(uVar);
        this.n = null;
        this.l = -1;
        this.m = Integer.MIN_VALUE;
        this.o.a();
    }

    private void b(RecyclerView.p pVar, RecyclerView.u uVar, int i, int i2) {
        if (!uVar.b() || y() == 0 || uVar.a() || !g_()) {
            return;
        }
        List<RecyclerView.x> listC = pVar.c();
        int size = listC.size();
        int iD = d(i(0));
        int iE = 0;
        int iE2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView.x xVar = listC.get(i3);
            if (!xVar.isRemoved()) {
                if (((xVar.getLayoutPosition() < iD) != this.k ? (byte) -1 : (byte) 1) == -1) {
                    iE += this.j.e(xVar.itemView);
                } else {
                    iE2 += this.j.e(xVar.itemView);
                }
            }
        }
        this.f3048a.l = listC;
        if (iE > 0) {
            h(d(R()), i);
            this.f3048a.h = iE;
            this.f3048a.f3062c = 0;
            this.f3048a.a();
            a(pVar, this.f3048a, uVar, false);
        }
        if (iE2 > 0) {
            a(d(S()), i2);
            this.f3048a.h = iE2;
            this.f3048a.f3062c = 0;
            this.f3048a.a();
            a(pVar, this.f3048a, uVar, false);
        }
        this.f3048a.l = null;
    }

    private void a(RecyclerView.p pVar, RecyclerView.u uVar, a aVar) {
        if (a(uVar, aVar) || b(pVar, uVar, aVar)) {
            return;
        }
        aVar.b();
        aVar.f3053b = this.f3051d ? uVar.e() - 1 : 0;
    }

    private boolean b(RecyclerView.p pVar, RecyclerView.u uVar, a aVar) {
        View viewG;
        int iC;
        if (y() == 0) {
            return false;
        }
        View viewJ = J();
        if (viewJ != null && aVar.a(viewJ, uVar)) {
            aVar.a(viewJ, d(viewJ));
            return true;
        }
        if (this.f3049b != this.f3051d) {
            return false;
        }
        if (aVar.f3055d) {
            viewG = f(pVar, uVar);
        } else {
            viewG = g(pVar, uVar);
        }
        if (viewG == null) {
            return false;
        }
        aVar.b(viewG, d(viewG));
        if (!uVar.a() && g_()) {
            if (this.j.a(viewG) >= this.j.d() || this.j.b(viewG) < this.j.c()) {
                if (aVar.f3055d) {
                    iC = this.j.d();
                } else {
                    iC = this.j.c();
                }
                aVar.f3054c = iC;
            }
        }
        return true;
    }

    private boolean a(RecyclerView.u uVar, a aVar) {
        int i;
        int iA;
        if (!uVar.a() && (i = this.l) != -1) {
            if (i < 0 || i >= uVar.e()) {
                this.l = -1;
                this.m = Integer.MIN_VALUE;
            } else {
                aVar.f3053b = this.l;
                d dVar = this.n;
                if (dVar != null && dVar.a()) {
                    aVar.f3055d = this.n.f3066c;
                    if (aVar.f3055d) {
                        aVar.f3054c = this.j.d() - this.n.f3065b;
                    } else {
                        aVar.f3054c = this.j.c() + this.n.f3065b;
                    }
                    return true;
                }
                if (this.m == Integer.MIN_VALUE) {
                    View viewC = c(this.l);
                    if (viewC != null) {
                        if (this.j.e(viewC) > this.j.f()) {
                            aVar.b();
                            return true;
                        }
                        if (this.j.a(viewC) - this.j.c() < 0) {
                            aVar.f3054c = this.j.c();
                            aVar.f3055d = false;
                            return true;
                        }
                        if (this.j.d() - this.j.b(viewC) < 0) {
                            aVar.f3054c = this.j.d();
                            aVar.f3055d = true;
                            return true;
                        }
                        if (aVar.f3055d) {
                            iA = this.j.b(viewC) + this.j.b();
                        } else {
                            iA = this.j.a(viewC);
                        }
                        aVar.f3054c = iA;
                    } else {
                        if (y() > 0) {
                            aVar.f3055d = (this.l < d(i(0))) == this.k;
                        }
                        aVar.b();
                    }
                    return true;
                }
                aVar.f3055d = this.k;
                if (this.k) {
                    aVar.f3054c = this.j.d() - this.m;
                } else {
                    aVar.f3054c = this.j.c() + this.m;
                }
                return true;
            }
        }
        return false;
    }

    private int a(int i, RecyclerView.p pVar, RecyclerView.u uVar, boolean z) {
        int iD;
        int iD2 = this.j.d() - i;
        if (iD2 <= 0) {
            return 0;
        }
        int i2 = -c(-iD2, pVar, uVar);
        int i3 = i + i2;
        if (!z || (iD = this.j.d() - i3) <= 0) {
            return i2;
        }
        this.j.a(iD);
        return iD + i2;
    }

    private int b(int i, RecyclerView.p pVar, RecyclerView.u uVar, boolean z) {
        int iC;
        int iC2 = i - this.j.c();
        if (iC2 <= 0) {
            return 0;
        }
        int i2 = -c(iC2, pVar, uVar);
        int i3 = i + i2;
        if (!z || (iC = i3 - this.j.c()) <= 0) {
            return i2;
        }
        this.j.a(-iC);
        return i2 - iC;
    }

    private void a(a aVar) {
        a(aVar.f3053b, aVar.f3054c);
    }

    private void a(int i, int i2) {
        this.f3048a.f3062c = this.j.d() - i2;
        this.f3048a.e = this.k ? -1 : 1;
        this.f3048a.f3063d = i;
        this.f3048a.f = 1;
        this.f3048a.f3061b = i2;
        this.f3048a.g = Integer.MIN_VALUE;
    }

    private void b(a aVar) {
        h(aVar.f3053b, aVar.f3054c);
    }

    private void h(int i, int i2) {
        this.f3048a.f3062c = i2 - this.j.c();
        this.f3048a.f3063d = i;
        this.f3048a.e = this.k ? 1 : -1;
        this.f3048a.f = -1;
        this.f3048a.f3061b = i2;
        this.f3048a.g = Integer.MIN_VALUE;
    }

    protected boolean i() {
        return v() == 1;
    }

    void j() {
        if (this.f3048a == null) {
            this.f3048a = k();
        }
    }

    c k() {
        return new c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void e(int i) {
        this.l = i;
        this.m = Integer.MIN_VALUE;
        d dVar = this.n;
        if (dVar != null) {
            dVar.b();
        }
        q();
    }

    public void b(int i, int i2) {
        this.l = i;
        this.m = i2;
        d dVar = this.n;
        if (dVar != null) {
            dVar.b();
        }
        q();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int a(int i, RecyclerView.p pVar, RecyclerView.u uVar) {
        if (this.i == 1) {
            return 0;
        }
        return c(i, pVar, uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int b(int i, RecyclerView.p pVar, RecyclerView.u uVar) {
        if (this.i == 0) {
            return 0;
        }
        return c(i, pVar, uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int d(RecyclerView.u uVar) {
        return i(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int e(RecyclerView.u uVar) {
        return i(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int g(RecyclerView.u uVar) {
        return j(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int h(RecyclerView.u uVar) {
        return j(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int b(RecyclerView.u uVar) {
        return k(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int c(RecyclerView.u uVar) {
        return k(uVar);
    }

    private int i(RecyclerView.u uVar) {
        if (y() == 0) {
            return 0;
        }
        j();
        return n.a(uVar, this.j, a(!this.e, true), b(!this.e, true), this, this.e, this.k);
    }

    private int j(RecyclerView.u uVar) {
        if (y() == 0) {
            return 0;
        }
        j();
        return n.a(uVar, this.j, a(!this.e, true), b(!this.e, true), this, this.e);
    }

    private int k(RecyclerView.u uVar) {
        if (y() == 0) {
            return 0;
        }
        j();
        return n.b(uVar, this.j, a(!this.e, true), b(!this.e, true), this, this.e);
    }

    public boolean l() {
        return this.e;
    }

    private void a(int i, int i2, boolean z, RecyclerView.u uVar) {
        int iC;
        this.f3048a.m = m();
        this.f3048a.f = i;
        int[] iArr = this.z;
        iArr[0] = 0;
        iArr[1] = 0;
        a(uVar, iArr);
        int iMax = Math.max(0, this.z[0]);
        int iMax2 = Math.max(0, this.z[1]);
        boolean z2 = i == 1;
        this.f3048a.h = z2 ? iMax2 : iMax;
        c cVar = this.f3048a;
        if (!z2) {
            iMax = iMax2;
        }
        cVar.i = iMax;
        if (z2) {
            this.f3048a.h += this.j.g();
            View viewS = S();
            this.f3048a.e = this.k ? -1 : 1;
            this.f3048a.f3063d = d(viewS) + this.f3048a.e;
            this.f3048a.f3061b = this.j.b(viewS);
            iC = this.j.b(viewS) - this.j.d();
        } else {
            View viewR = R();
            this.f3048a.h += this.j.c();
            this.f3048a.e = this.k ? 1 : -1;
            this.f3048a.f3063d = d(viewR) + this.f3048a.e;
            this.f3048a.f3061b = this.j.a(viewR);
            iC = (-this.j.a(viewR)) + this.j.c();
        }
        this.f3048a.f3062c = i2;
        if (z) {
            this.f3048a.f3062c -= iC;
        }
        this.f3048a.g = iC;
    }

    boolean m() {
        return this.j.h() == 0 && this.j.e() == 0;
    }

    void a(RecyclerView.u uVar, c cVar, RecyclerView.i.a aVar) {
        int i = cVar.f3063d;
        if (i < 0 || i >= uVar.e()) {
            return;
        }
        aVar.b(i, Math.max(0, cVar.g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(int i, RecyclerView.i.a aVar) {
        boolean z;
        int i2;
        d dVar = this.n;
        if (dVar != null && dVar.a()) {
            z = this.n.f3066c;
            i2 = this.n.f3064a;
        } else {
            b();
            z = this.k;
            i2 = this.l;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.h && i2 >= 0 && i2 < i; i4++) {
            aVar.b(i2, 0);
            i2 += i3;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(int i, int i2, RecyclerView.u uVar, RecyclerView.i.a aVar) {
        if (this.i != 0) {
            i = i2;
        }
        if (y() == 0 || i == 0) {
            return;
        }
        j();
        a(i > 0 ? 1 : -1, Math.abs(i), true, uVar);
        a(uVar, this.f3048a, aVar);
    }

    int c(int i, RecyclerView.p pVar, RecyclerView.u uVar) {
        if (y() == 0 || i == 0) {
            return 0;
        }
        j();
        this.f3048a.f3060a = true;
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        a(i2, iAbs, true, uVar);
        int iA = this.f3048a.g + a(pVar, this.f3048a, uVar, false);
        if (iA < 0) {
            return 0;
        }
        if (iAbs > iA) {
            i = i2 * iA;
        }
        this.j.a(-i);
        this.f3048a.k = i;
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(String str) {
        if (this.n == null) {
            super.a(str);
        }
    }

    private void a(RecyclerView.p pVar, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                a(i, pVar);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                a(i3, pVar);
            }
        }
    }

    private void b(RecyclerView.p pVar, int i, int i2) {
        if (i < 0) {
            return;
        }
        int i3 = i - i2;
        int iY = y();
        if (!this.k) {
            for (int i4 = 0; i4 < iY; i4++) {
                View viewI = i(i4);
                if (this.j.b(viewI) > i3 || this.j.c(viewI) > i3) {
                    a(pVar, 0, i4);
                    return;
                }
            }
            return;
        }
        int i5 = iY - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            View viewI2 = i(i6);
            if (this.j.b(viewI2) > i3 || this.j.c(viewI2) > i3) {
                a(pVar, i5, i6);
                return;
            }
        }
    }

    private void c(RecyclerView.p pVar, int i, int i2) {
        int iY = y();
        if (i < 0) {
            return;
        }
        int iE = (this.j.e() - i) + i2;
        if (this.k) {
            for (int i3 = 0; i3 < iY; i3++) {
                View viewI = i(i3);
                if (this.j.a(viewI) < iE || this.j.d(viewI) < iE) {
                    a(pVar, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = iY - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            View viewI2 = i(i5);
            if (this.j.a(viewI2) < iE || this.j.d(viewI2) < iE) {
                a(pVar, i4, i5);
                return;
            }
        }
    }

    private void a(RecyclerView.p pVar, c cVar) {
        if (!cVar.f3060a || cVar.m) {
            return;
        }
        int i = cVar.g;
        int i2 = cVar.i;
        if (cVar.f == -1) {
            c(pVar, i, i2);
        } else {
            b(pVar, i, i2);
        }
    }

    int a(RecyclerView.p pVar, c cVar, RecyclerView.u uVar, boolean z) {
        int i = cVar.f3062c;
        if (cVar.g != Integer.MIN_VALUE) {
            if (cVar.f3062c < 0) {
                cVar.g += cVar.f3062c;
            }
            a(pVar, cVar);
        }
        int i2 = cVar.f3062c + cVar.h;
        b bVar = this.g;
        while (true) {
            if ((!cVar.m && i2 <= 0) || !cVar.a(uVar)) {
                break;
            }
            bVar.a();
            a(pVar, uVar, cVar, bVar);
            if (!bVar.f3057b) {
                cVar.f3061b += bVar.f3056a * cVar.f;
                if (!bVar.f3058c || cVar.l != null || !uVar.a()) {
                    cVar.f3062c -= bVar.f3056a;
                    i2 -= bVar.f3056a;
                }
                if (cVar.g != Integer.MIN_VALUE) {
                    cVar.g += bVar.f3056a;
                    if (cVar.f3062c < 0) {
                        cVar.g += cVar.f3062c;
                    }
                    a(pVar, cVar);
                }
                if (z && bVar.f3059d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.f3062c;
    }

    void a(RecyclerView.p pVar, RecyclerView.u uVar, c cVar, b bVar) {
        int i;
        int i2;
        int i3;
        int iD;
        int iF;
        View viewA = cVar.a(pVar);
        if (viewA == null) {
            bVar.f3057b = true;
            return;
        }
        RecyclerView.j jVar = (RecyclerView.j) viewA.getLayoutParams();
        if (cVar.l == null) {
            if (this.k == (cVar.f == -1)) {
                b(viewA);
            } else {
                b(viewA, 0);
            }
        } else {
            if (this.k == (cVar.f == -1)) {
                a(viewA);
            } else {
                a(viewA, 0);
            }
        }
        a_(viewA, 0, 0);
        bVar.f3056a = this.j.e(viewA);
        if (this.i == 1) {
            if (i()) {
                iF = B() - F();
                iD = iF - this.j.f(viewA);
            } else {
                iD = D();
                iF = this.j.f(viewA) + iD;
            }
            if (cVar.f == -1) {
                int i4 = cVar.f3061b;
                i2 = cVar.f3061b - bVar.f3056a;
                i = iF;
                i3 = i4;
            } else {
                int i5 = cVar.f3061b;
                i3 = cVar.f3061b + bVar.f3056a;
                i = iF;
                i2 = i5;
            }
        } else {
            int iE = E();
            int iF2 = this.j.f(viewA) + iE;
            if (cVar.f == -1) {
                i2 = iE;
                i = cVar.f3061b;
                i3 = iF2;
                iD = cVar.f3061b - bVar.f3056a;
            } else {
                int i6 = cVar.f3061b;
                i = cVar.f3061b + bVar.f3056a;
                i2 = iE;
                i3 = iF2;
                iD = i6;
            }
        }
        a(viewA, iD, i2, i, i3);
        if (jVar.i_() || jVar.j_()) {
            bVar.f3058c = true;
        }
        bVar.f3059d = viewA.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    boolean n() {
        return (A() == 1073741824 || z() == 1073741824 || !Q()) ? false : true;
    }

    int f(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.i == 1) ? 1 : Integer.MIN_VALUE : this.i == 0 ? 1 : Integer.MIN_VALUE : this.i == 1 ? -1 : Integer.MIN_VALUE : this.i == 0 ? -1 : Integer.MIN_VALUE : (this.i != 1 && i()) ? -1 : 1 : (this.i != 1 && i()) ? 1 : -1;
    }

    private View R() {
        return i(this.k ? y() - 1 : 0);
    }

    private View S() {
        return i(this.k ? 0 : y() - 1);
    }

    View a(boolean z, boolean z2) {
        if (this.k) {
            return a(y() - 1, -1, z, z2);
        }
        return a(0, y(), z, z2);
    }

    View b(boolean z, boolean z2) {
        if (this.k) {
            return a(0, y(), z, z2);
        }
        return a(y() - 1, -1, z, z2);
    }

    private View f(RecyclerView.p pVar, RecyclerView.u uVar) {
        return this.k ? h(pVar, uVar) : i(pVar, uVar);
    }

    private View g(RecyclerView.p pVar, RecyclerView.u uVar) {
        return this.k ? i(pVar, uVar) : h(pVar, uVar);
    }

    private View h(RecyclerView.p pVar, RecyclerView.u uVar) {
        return a(pVar, uVar, 0, y(), uVar.e());
    }

    private View i(RecyclerView.p pVar, RecyclerView.u uVar) {
        return a(pVar, uVar, y() - 1, -1, uVar.e());
    }

    View a(RecyclerView.p pVar, RecyclerView.u uVar, int i, int i2, int i3) {
        j();
        int iC = this.j.c();
        int iD = this.j.d();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewI = i(i);
            int iD2 = d(viewI);
            if (iD2 >= 0 && iD2 < i3) {
                if (((RecyclerView.j) viewI.getLayoutParams()).i_()) {
                    if (view2 == null) {
                        view2 = viewI;
                    }
                } else {
                    if (this.j.a(viewI) < iD && this.j.b(viewI) >= iC) {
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

    private View T() {
        return this.k ? V() : W();
    }

    private View U() {
        return this.k ? W() : V();
    }

    private View V() {
        return c(0, y());
    }

    private View W() {
        return c(y() - 1, -1);
    }

    public int o() {
        View viewA = a(0, y(), false, true);
        if (viewA == null) {
            return -1;
        }
        return d(viewA);
    }

    public int p() {
        View viewA = a(y() - 1, -1, false, true);
        if (viewA == null) {
            return -1;
        }
        return d(viewA);
    }

    View a(int i, int i2, boolean z, boolean z2) {
        j();
        int i3 = z ? 24579 : 320;
        int i4 = z2 ? 320 : 0;
        if (this.i == 0) {
            return this.r.a(i, i2, i3, i4);
        }
        return this.s.a(i, i2, i3, i4);
    }

    View c(int i, int i2) {
        int i3;
        int i4;
        j();
        if ((i2 > i ? (byte) 1 : i2 < i ? (byte) -1 : (byte) 0) == 0) {
            return i(i);
        }
        if (this.j.a(i(i)) < this.j.c()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        if (this.i == 0) {
            return this.r.a(i, i2, i3, i4);
        }
        return this.s.a(i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public View a(View view, int i, RecyclerView.p pVar, RecyclerView.u uVar) {
        int iF;
        View viewT;
        View viewS;
        b();
        if (y() == 0 || (iF = f(i)) == Integer.MIN_VALUE) {
            return null;
        }
        j();
        a(iF, (int) (this.j.f() * 0.33333334f), false, uVar);
        this.f3048a.g = Integer.MIN_VALUE;
        this.f3048a.f3060a = false;
        a(pVar, this.f3048a, uVar, true);
        if (iF == -1) {
            viewT = U();
        } else {
            viewT = T();
        }
        if (iF == -1) {
            viewS = R();
        } else {
            viewS = S();
        }
        if (!viewS.hasFocusable()) {
            return viewT;
        }
        if (viewT == null) {
            return null;
        }
        return viewS;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean g_() {
        return this.n == null && this.f3049b == this.f3051d;
    }

    static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f3063d;
        int e;
        int f;
        int g;
        int k;
        boolean m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f3060a = true;
        int h = 0;
        int i = 0;
        boolean j = false;
        List<RecyclerView.x> l = null;

        c() {
        }

        boolean a(RecyclerView.u uVar) {
            int i = this.f3063d;
            return i >= 0 && i < uVar.e();
        }

        View a(RecyclerView.p pVar) {
            if (this.l != null) {
                return b();
            }
            View viewC = pVar.c(this.f3063d);
            this.f3063d += this.e;
            return viewC;
        }

        private View b() {
            int size = this.l.size();
            for (int i = 0; i < size; i++) {
                View view = this.l.get(i).itemView;
                RecyclerView.j jVar = (RecyclerView.j) view.getLayoutParams();
                if (!jVar.i_() && this.f3063d == jVar.k_()) {
                    a(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            a((View) null);
        }

        public void a(View view) {
            View viewB = b(view);
            if (viewB == null) {
                this.f3063d = -1;
            } else {
                this.f3063d = ((RecyclerView.j) viewB.getLayoutParams()).k_();
            }
        }

        public View b(View view) {
            int iK_;
            int size = this.l.size();
            View view2 = null;
            int i = Reader.READ_DONE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.l.get(i2).itemView;
                RecyclerView.j jVar = (RecyclerView.j) view3.getLayoutParams();
                if (view3 != view && !jVar.i_() && (iK_ = (jVar.k_() - this.f3063d) * this.e) >= 0 && iK_ < i) {
                    view2 = view3;
                    if (iK_ == 0) {
                        break;
                    }
                    i = iK_;
                }
            }
            return view2;
        }
    }

    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new Parcelable.Creator<d>() { // from class: androidx.recyclerview.widget.LinearLayoutManager.d.1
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
        int f3064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3065b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3066c;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public d() {
        }

        d(Parcel parcel) {
            this.f3064a = parcel.readInt();
            this.f3065b = parcel.readInt();
            this.f3066c = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f3064a = dVar.f3064a;
            this.f3065b = dVar.f3065b;
            this.f3066c = dVar.f3066c;
        }

        boolean a() {
            return this.f3064a >= 0;
        }

        void b() {
            this.f3064a = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f3064a);
            parcel.writeInt(this.f3065b);
            parcel.writeInt(this.f3066c ? 1 : 0);
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        k f3052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f3055d;
        boolean e;

        a() {
            a();
        }

        void a() {
            this.f3053b = -1;
            this.f3054c = Integer.MIN_VALUE;
            this.f3055d = false;
            this.e = false;
        }

        void b() {
            int iC;
            if (this.f3055d) {
                iC = this.f3052a.d();
            } else {
                iC = this.f3052a.c();
            }
            this.f3054c = iC;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f3053b + ", mCoordinate=" + this.f3054c + ", mLayoutFromEnd=" + this.f3055d + ", mValid=" + this.e + '}';
        }

        boolean a(View view, RecyclerView.u uVar) {
            RecyclerView.j jVar = (RecyclerView.j) view.getLayoutParams();
            return !jVar.i_() && jVar.k_() >= 0 && jVar.k_() < uVar.e();
        }

        public void a(View view, int i) {
            int iB = this.f3052a.b();
            if (iB >= 0) {
                b(view, i);
                return;
            }
            this.f3053b = i;
            if (this.f3055d) {
                int iD = (this.f3052a.d() - iB) - this.f3052a.b(view);
                this.f3054c = this.f3052a.d() - iD;
                if (iD > 0) {
                    int iE = this.f3054c - this.f3052a.e(view);
                    int iC = this.f3052a.c();
                    int iMin = iE - (iC + Math.min(this.f3052a.a(view) - iC, 0));
                    if (iMin < 0) {
                        this.f3054c += Math.min(iD, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iA = this.f3052a.a(view);
            int iC2 = iA - this.f3052a.c();
            this.f3054c = iA;
            if (iC2 > 0) {
                int iD2 = (this.f3052a.d() - Math.min(0, (this.f3052a.d() - iB) - this.f3052a.b(view))) - (iA + this.f3052a.e(view));
                if (iD2 < 0) {
                    this.f3054c -= Math.min(iC2, -iD2);
                }
            }
        }

        public void b(View view, int i) {
            if (this.f3055d) {
                this.f3054c = this.f3052a.b(view) + this.f3052a.b();
            } else {
                this.f3054c = this.f3052a.a(view);
            }
            this.f3053b = i;
        }
    }

    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f3059d;

        protected b() {
        }

        void a() {
            this.f3056a = 0;
            this.f3057b = false;
            this.f3058c = false;
            this.f3059d = false;
        }
    }
}
