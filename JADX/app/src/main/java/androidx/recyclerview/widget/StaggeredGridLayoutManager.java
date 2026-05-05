package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.g.a.c;
import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.i implements RecyclerView.t.b {
    private d A;
    private int B;
    private int[] G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e[] f3121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    k f3122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    k f3123c;
    private int j;
    private int k;
    private final g l;
    private BitSet m;
    private boolean o;
    private boolean z;
    private int i = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f3124d = false;
    boolean e = false;
    int f = -1;
    int g = Integer.MIN_VALUE;
    c h = new c();
    private int n = 2;
    private final Rect C = new Rect();
    private final a D = new a();
    private boolean E = false;
    private boolean F = true;
    private final Runnable H = new Runnable() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.1
        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.b();
        }
    };

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.i.b bVarA = a(context, attributeSet, i, i2);
        b(bVarA.f3087a);
        a(bVarA.f3088b);
        a(bVarA.f3089c);
        this.l = new g();
        R();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean d() {
        return this.n != 0;
    }

    private void R() {
        this.f3122b = k.a(this, this.j);
        this.f3123c = k.a(this, 1 - this.j);
    }

    boolean b() {
        int iP;
        int iO;
        if (y() == 0 || this.n == 0 || !s()) {
            return false;
        }
        if (this.e) {
            iP = o();
            iO = p();
        } else {
            iP = p();
            iO = o();
        }
        if (iP == 0 && h() != null) {
            this.h.a();
            P();
            q();
            return true;
        }
        if (!this.E) {
            return false;
        }
        int i = this.e ? -1 : 1;
        int i2 = iO + 1;
        c.a aVarA = this.h.a(iP, i2, i, true);
        if (aVarA == null) {
            this.E = false;
            this.h.a(i2);
            return false;
        }
        c.a aVarA2 = this.h.a(iP, aVarA.f3134a, i * (-1), true);
        if (aVarA2 == null) {
            this.h.a(aVarA.f3134a);
        } else {
            this.h.a(aVarA2.f3134a + 1);
        }
        P();
        q();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void l(int i) {
        if (i == 0) {
            b();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, RecyclerView.p pVar) {
        super.a(recyclerView, pVar);
        a(this.H);
        for (int i = 0; i < this.i; i++) {
            this.f3121a[i].e();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    android.view.View h() {
        /*
            r12 = this;
            int r0 = r12.y()
            r1 = 1
            int r0 = r0 - r1
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.i
            r2.<init>(r3)
            int r3 = r12.i
            r4 = 0
            r2.set(r4, r3, r1)
            int r3 = r12.j
            r5 = -1
            if (r3 != r1) goto L20
            boolean r3 = r12.j()
            if (r3 == 0) goto L20
            r3 = 1
            goto L21
        L20:
            r3 = -1
        L21:
            boolean r6 = r12.e
            if (r6 == 0) goto L27
            r6 = -1
            goto L2b
        L27:
            int r0 = r0 + 1
            r6 = r0
            r0 = 0
        L2b:
            if (r0 >= r6) goto L2e
            r5 = 1
        L2e:
            if (r0 == r6) goto Lab
            android.view.View r7 = r12.i(r0)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.b) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$e r9 = r8.f3130a
            int r9 = r9.e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L54
            androidx.recyclerview.widget.StaggeredGridLayoutManager$e r9 = r8.f3130a
            boolean r9 = r12.a(r9)
            if (r9 == 0) goto L4d
            return r7
        L4d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$e r9 = r8.f3130a
            int r9 = r9.e
            r2.clear(r9)
        L54:
            boolean r9 = r8.f3131b
            if (r9 == 0) goto L59
            goto La9
        L59:
            int r9 = r0 + r5
            if (r9 == r6) goto La9
            android.view.View r9 = r12.i(r9)
            boolean r10 = r12.e
            if (r10 == 0) goto L77
            androidx.recyclerview.widget.k r10 = r12.f3122b
            int r10 = r10.b(r7)
            androidx.recyclerview.widget.k r11 = r12.f3122b
            int r11 = r11.b(r9)
            if (r10 >= r11) goto L74
            return r7
        L74:
            if (r10 != r11) goto L8a
            goto L88
        L77:
            androidx.recyclerview.widget.k r10 = r12.f3122b
            int r10 = r10.a(r7)
            androidx.recyclerview.widget.k r11 = r12.f3122b
            int r11 = r11.a(r9)
            if (r10 <= r11) goto L86
            return r7
        L86:
            if (r10 != r11) goto L8a
        L88:
            r10 = 1
            goto L8b
        L8a:
            r10 = 0
        L8b:
            if (r10 == 0) goto La9
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.b) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$e r8 = r8.f3130a
            int r8 = r8.e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$e r9 = r9.f3130a
            int r9 = r9.e
            int r8 = r8 - r9
            if (r8 >= 0) goto La0
            r8 = 1
            goto La1
        La0:
            r8 = 0
        La1:
            if (r3 >= 0) goto La5
            r9 = 1
            goto La6
        La5:
            r9 = 0
        La6:
            if (r8 == r9) goto La9
            return r7
        La9:
            int r0 = r0 + r5
            goto L2e
        Lab:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.h():android.view.View");
    }

    private boolean a(e eVar) {
        if (this.e) {
            if (eVar.d() < this.f3122b.d()) {
                return !eVar.c(eVar.f3142a.get(eVar.f3142a.size() - 1)).f3131b;
            }
        } else if (eVar.b() > this.f3122b.c()) {
            return !eVar.c(eVar.f3142a.get(0)).f3131b;
        }
        return false;
    }

    public void a(int i) {
        a((String) null);
        if (i != this.i) {
            i();
            this.i = i;
            this.m = new BitSet(this.i);
            this.f3121a = new e[this.i];
            for (int i2 = 0; i2 < this.i; i2++) {
                this.f3121a[i2] = new e(i2);
            }
            q();
        }
    }

    public void b(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        a((String) null);
        if (i == this.j) {
            return;
        }
        this.j = i;
        k kVar = this.f3122b;
        this.f3122b = this.f3123c;
        this.f3123c = kVar;
        q();
    }

    public void a(boolean z) {
        a((String) null);
        d dVar = this.A;
        if (dVar != null && dVar.h != z) {
            this.A.h = z;
        }
        this.f3124d = z;
        q();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(String str) {
        if (this.A == null) {
            super.a(str);
        }
    }

    public void i() {
        this.h.a();
        q();
    }

    private void S() {
        if (this.j == 1 || !j()) {
            this.e = this.f3124d;
        } else {
            this.e = !this.f3124d;
        }
    }

    boolean j() {
        return v() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(Rect rect, int i, int i2) {
        int iA;
        int iA2;
        int iD = D() + F();
        int iE = E() + G();
        if (this.j == 1) {
            iA2 = a(i2, rect.height() + iE, N());
            iA = a(i, (this.k * this.i) + iD, M());
        } else {
            iA = a(i, rect.width() + iD, M());
            iA2 = a(i2, (this.k * this.i) + iE, N());
        }
        g(iA, iA2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void c(RecyclerView.p pVar, RecyclerView.u uVar) {
        a(pVar, uVar, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(androidx.recyclerview.widget.RecyclerView.p r9, androidx.recyclerview.widget.RecyclerView.u r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.a(androidx.recyclerview.widget.RecyclerView$p, androidx.recyclerview.widget.RecyclerView$u, boolean):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView.u uVar) {
        super.a(uVar);
        this.f = -1;
        this.g = Integer.MIN_VALUE;
        this.A = null;
        this.D.a();
    }

    private void T() {
        if (this.f3123c.h() == 1073741824) {
            return;
        }
        float fMax = 0.0f;
        int iY = y();
        for (int i = 0; i < iY; i++) {
            View viewI = i(i);
            float fE = this.f3123c.e(viewI);
            if (fE >= fMax) {
                if (((b) viewI.getLayoutParams()).a()) {
                    fE = (fE * 1.0f) / this.i;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i2 = this.k;
        int iRound = Math.round(fMax * this.i);
        if (this.f3123c.h() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f3123c.f());
        }
        f(iRound);
        if (this.k == i2) {
            return;
        }
        for (int i3 = 0; i3 < iY; i3++) {
            View viewI2 = i(i3);
            b bVar = (b) viewI2.getLayoutParams();
            if (!bVar.f3131b) {
                if (j() && this.j == 1) {
                    viewI2.offsetLeftAndRight(((-((this.i - 1) - bVar.f3130a.e)) * this.k) - ((-((this.i - 1) - bVar.f3130a.e)) * i2));
                } else {
                    int i4 = bVar.f3130a.e * this.k;
                    int i5 = bVar.f3130a.e * i2;
                    if (this.j == 1) {
                        viewI2.offsetLeftAndRight(i4 - i5);
                    } else {
                        viewI2.offsetTopAndBottom(i4 - i5);
                    }
                }
            }
        }
    }

    private void a(a aVar) {
        int iC;
        if (this.A.f3140c > 0) {
            if (this.A.f3140c == this.i) {
                for (int i = 0; i < this.i; i++) {
                    this.f3121a[i].e();
                    int i2 = this.A.f3141d[i];
                    if (i2 != Integer.MIN_VALUE) {
                        if (this.A.i) {
                            iC = this.f3122b.d();
                        } else {
                            iC = this.f3122b.c();
                        }
                        i2 += iC;
                    }
                    this.f3121a[i].c(i2);
                }
            } else {
                this.A.a();
                d dVar = this.A;
                dVar.f3138a = dVar.f3139b;
            }
        }
        this.z = this.A.j;
        a(this.A.h);
        S();
        if (this.A.f3138a != -1) {
            this.f = this.A.f3138a;
            aVar.f3128c = this.A.i;
        } else {
            aVar.f3128c = this.e;
        }
        if (this.A.e > 1) {
            this.h.f3132a = this.A.f;
            this.h.f3133b = this.A.g;
        }
    }

    void a(RecyclerView.u uVar, a aVar) {
        if (b(uVar, aVar) || c(uVar, aVar)) {
            return;
        }
        aVar.b();
        aVar.f3126a = 0;
    }

    private boolean c(RecyclerView.u uVar, a aVar) {
        int iV;
        if (this.o) {
            iV = w(uVar.e());
        } else {
            iV = v(uVar.e());
        }
        aVar.f3126a = iV;
        aVar.f3127b = Integer.MIN_VALUE;
        return true;
    }

    boolean b(RecyclerView.u uVar, a aVar) {
        int i;
        int iC;
        if (!uVar.a() && (i = this.f) != -1) {
            if (i < 0 || i >= uVar.e()) {
                this.f = -1;
                this.g = Integer.MIN_VALUE;
            } else {
                d dVar = this.A;
                if (dVar == null || dVar.f3138a == -1 || this.A.f3140c < 1) {
                    View viewC = c(this.f);
                    if (viewC != null) {
                        aVar.f3126a = this.e ? o() : p();
                        if (this.g != Integer.MIN_VALUE) {
                            if (aVar.f3128c) {
                                aVar.f3127b = (this.f3122b.d() - this.g) - this.f3122b.b(viewC);
                            } else {
                                aVar.f3127b = (this.f3122b.c() + this.g) - this.f3122b.a(viewC);
                            }
                            return true;
                        }
                        if (this.f3122b.e(viewC) > this.f3122b.f()) {
                            if (aVar.f3128c) {
                                iC = this.f3122b.d();
                            } else {
                                iC = this.f3122b.c();
                            }
                            aVar.f3127b = iC;
                            return true;
                        }
                        int iA = this.f3122b.a(viewC) - this.f3122b.c();
                        if (iA < 0) {
                            aVar.f3127b = -iA;
                            return true;
                        }
                        int iD = this.f3122b.d() - this.f3122b.b(viewC);
                        if (iD < 0) {
                            aVar.f3127b = iD;
                            return true;
                        }
                        aVar.f3127b = Integer.MIN_VALUE;
                    } else {
                        aVar.f3126a = this.f;
                        int i2 = this.g;
                        if (i2 == Integer.MIN_VALUE) {
                            aVar.f3128c = u(aVar.f3126a) == 1;
                            aVar.b();
                        } else {
                            aVar.a(i2);
                        }
                        aVar.f3129d = true;
                    }
                } else {
                    aVar.f3127b = Integer.MIN_VALUE;
                    aVar.f3126a = this.f;
                }
                return true;
            }
        }
        return false;
    }

    void f(int i) {
        this.k = i / this.i;
        this.B = View.MeasureSpec.makeMeasureSpec(i, this.f3123c.h());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean g_() {
        return this.A == null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int d(RecyclerView.u uVar) {
        return f(uVar);
    }

    private int f(RecyclerView.u uVar) {
        if (y() == 0) {
            return 0;
        }
        return n.a(uVar, this.f3122b, b(!this.F), c(!this.F), this, this.F, this.e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int e(RecyclerView.u uVar) {
        return f(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int g(RecyclerView.u uVar) {
        return i(uVar);
    }

    private int i(RecyclerView.u uVar) {
        if (y() == 0) {
            return 0;
        }
        return n.a(uVar, this.f3122b, b(!this.F), c(!this.F), this, this.F);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int h(RecyclerView.u uVar) {
        return i(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int b(RecyclerView.u uVar) {
        return j(uVar);
    }

    private int j(RecyclerView.u uVar) {
        if (y() == 0) {
            return 0;
        }
        return n.b(uVar, this.f3122b, b(!this.F), c(!this.F), this, this.F);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int c(RecyclerView.u uVar) {
        return j(uVar);
    }

    private void a(View view, b bVar, boolean z) {
        if (bVar.f3131b) {
            if (this.j == 1) {
                a(view, this.B, a(C(), A(), E() + G(), bVar.height, true), z);
                return;
            } else {
                a(view, a(B(), z(), D() + F(), bVar.width, true), this.B, z);
                return;
            }
        }
        if (this.j == 1) {
            a(view, a(this.k, z(), 0, bVar.width, false), a(C(), A(), E() + G(), bVar.height, true), z);
        } else {
            a(view, a(B(), z(), D() + F(), bVar.width, true), a(this.k, A(), 0, bVar.height, false), z);
        }
    }

    private void a(View view, int i, int i2, boolean z) {
        boolean zB;
        b(view, this.C);
        b bVar = (b) view.getLayoutParams();
        int iB = b(i, bVar.leftMargin + this.C.left, bVar.rightMargin + this.C.right);
        int iB2 = b(i2, bVar.topMargin + this.C.top, bVar.bottomMargin + this.C.bottom);
        if (z) {
            zB = a(view, iB, iB2, bVar);
        } else {
            zB = b(view, iB, iB2, bVar);
        }
        if (zB) {
            view.measure(iB, iB2);
        }
    }

    private int b(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.A = (d) parcelable;
            q();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public Parcelable e() {
        int iA;
        int iC;
        if (this.A != null) {
            return new d(this.A);
        }
        d dVar = new d();
        dVar.h = this.f3124d;
        dVar.i = this.o;
        dVar.j = this.z;
        c cVar = this.h;
        if (cVar != null && cVar.f3132a != null) {
            dVar.f = this.h.f3132a;
            dVar.e = dVar.f.length;
            dVar.g = this.h.f3133b;
        } else {
            dVar.e = 0;
        }
        if (y() > 0) {
            dVar.f3138a = this.o ? o() : p();
            dVar.f3139b = k();
            dVar.f3140c = this.i;
            dVar.f3141d = new int[this.i];
            for (int i = 0; i < this.i; i++) {
                if (this.o) {
                    iA = this.f3121a[i].b(Integer.MIN_VALUE);
                    if (iA != Integer.MIN_VALUE) {
                        iC = this.f3122b.d();
                        iA -= iC;
                    }
                } else {
                    iA = this.f3121a[i].a(Integer.MIN_VALUE);
                    if (iA != Integer.MIN_VALUE) {
                        iC = this.f3122b.c();
                        iA -= iC;
                    }
                }
                dVar.f3141d[i] = iA;
            }
        } else {
            dVar.f3138a = -1;
            dVar.f3139b = -1;
            dVar.f3140c = 0;
        }
        return dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView.p pVar, RecyclerView.u uVar, View view, androidx.core.g.a.c cVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.a(view, cVar);
            return;
        }
        b bVar = (b) layoutParams;
        if (this.j == 0) {
            cVar.b(c.C0046c.a(bVar.b(), bVar.f3131b ? this.i : 1, -1, -1, false, false));
        } else {
            cVar.b(c.C0046c.a(-1, -1, bVar.b(), bVar.f3131b ? this.i : 1, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(AccessibilityEvent accessibilityEvent) {
        super.a(accessibilityEvent);
        if (y() > 0) {
            View viewB = b(false);
            View viewC = c(false);
            if (viewB == null || viewC == null) {
                return;
            }
            int iD = d(viewB);
            int iD2 = d(viewC);
            if (iD < iD2) {
                accessibilityEvent.setFromIndex(iD);
                accessibilityEvent.setToIndex(iD2);
            } else {
                accessibilityEvent.setFromIndex(iD2);
                accessibilityEvent.setToIndex(iD);
            }
        }
    }

    int k() {
        View viewC = this.e ? c(true) : b(true);
        if (viewC == null) {
            return -1;
        }
        return d(viewC);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int a(RecyclerView.p pVar, RecyclerView.u uVar) {
        if (this.j == 0) {
            return this.i;
        }
        return super.a(pVar, uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int b(RecyclerView.p pVar, RecyclerView.u uVar) {
        if (this.j == 1) {
            return this.i;
        }
        return super.b(pVar, uVar);
    }

    View b(boolean z) {
        int iC = this.f3122b.c();
        int iD = this.f3122b.d();
        int iY = y();
        View view = null;
        for (int i = 0; i < iY; i++) {
            View viewI = i(i);
            int iA = this.f3122b.a(viewI);
            if (this.f3122b.b(viewI) > iC && iA < iD) {
                if (iA >= iC || !z) {
                    return viewI;
                }
                if (view == null) {
                    view = viewI;
                }
            }
        }
        return view;
    }

    View c(boolean z) {
        int iC = this.f3122b.c();
        int iD = this.f3122b.d();
        View view = null;
        for (int iY = y() - 1; iY >= 0; iY--) {
            View viewI = i(iY);
            int iA = this.f3122b.a(viewI);
            int iB = this.f3122b.b(viewI);
            if (iB > iC && iA < iD) {
                if (iB <= iD || !z) {
                    return viewI;
                }
                if (view == null) {
                    view = viewI;
                }
            }
        }
        return view;
    }

    private void b(RecyclerView.p pVar, RecyclerView.u uVar, boolean z) {
        int iD;
        int iR = r(Integer.MIN_VALUE);
        if (iR != Integer.MIN_VALUE && (iD = this.f3122b.d() - iR) > 0) {
            int i = iD - (-c(-iD, pVar, uVar));
            if (!z || i <= 0) {
                return;
            }
            this.f3122b.a(i);
        }
    }

    private void c(RecyclerView.p pVar, RecyclerView.u uVar, boolean z) {
        int iC;
        int iQ = q(Reader.READ_DONE);
        if (iQ != Integer.MAX_VALUE && (iC = iQ - this.f3122b.c()) > 0) {
            int iC2 = iC - c(iC, pVar, uVar);
            if (!z || iC2 <= 0) {
                return;
            }
            this.f3122b.a(-iC2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(int r5, androidx.recyclerview.widget.RecyclerView.u r6) {
        /*
            r4 = this;
            androidx.recyclerview.widget.g r0 = r4.l
            r1 = 0
            r0.f3219b = r1
            androidx.recyclerview.widget.g r0 = r4.l
            r0.f3220c = r5
            boolean r0 = r4.u()
            r2 = 1
            if (r0 == 0) goto L30
            int r6 = r6.c()
            r0 = -1
            if (r6 == r0) goto L30
            boolean r0 = r4.e
            if (r6 >= r5) goto L1d
            r5 = 1
            goto L1e
        L1d:
            r5 = 0
        L1e:
            if (r0 != r5) goto L27
            androidx.recyclerview.widget.k r5 = r4.f3122b
            int r5 = r5.f()
            goto L31
        L27:
            androidx.recyclerview.widget.k r5 = r4.f3122b
            int r5 = r5.f()
            r6 = r5
            r5 = 0
            goto L32
        L30:
            r5 = 0
        L31:
            r6 = 0
        L32:
            boolean r0 = r4.t()
            if (r0 == 0) goto L4f
            androidx.recyclerview.widget.g r0 = r4.l
            androidx.recyclerview.widget.k r3 = r4.f3122b
            int r3 = r3.c()
            int r3 = r3 - r6
            r0.f = r3
            androidx.recyclerview.widget.g r6 = r4.l
            androidx.recyclerview.widget.k r0 = r4.f3122b
            int r0 = r0.d()
            int r0 = r0 + r5
            r6.g = r0
            goto L5f
        L4f:
            androidx.recyclerview.widget.g r0 = r4.l
            androidx.recyclerview.widget.k r3 = r4.f3122b
            int r3 = r3.e()
            int r3 = r3 + r5
            r0.g = r3
            androidx.recyclerview.widget.g r5 = r4.l
            int r6 = -r6
            r5.f = r6
        L5f:
            androidx.recyclerview.widget.g r5 = r4.l
            r5.h = r1
            androidx.recyclerview.widget.g r5 = r4.l
            r5.f3218a = r2
            androidx.recyclerview.widget.g r5 = r4.l
            androidx.recyclerview.widget.k r6 = r4.f3122b
            int r6 = r6.h()
            if (r6 != 0) goto L7a
            androidx.recyclerview.widget.k r6 = r4.f3122b
            int r6 = r6.e()
            if (r6 != 0) goto L7a
            r1 = 1
        L7a:
            r5.i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.b(int, androidx.recyclerview.widget.RecyclerView$u):void");
    }

    private void m(int i) {
        this.l.e = i;
        this.l.f3221d = this.e != (i == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void j(int i) {
        super.j(i);
        for (int i2 = 0; i2 < this.i; i2++) {
            this.f3121a[i2].d(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void k(int i) {
        super.k(i);
        for (int i2 = 0; i2 < this.i; i2++) {
            this.f3121a[i2].d(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void b(RecyclerView recyclerView, int i, int i2) {
        c(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, int i, int i2) {
        c(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView) {
        this.h.a();
        q();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, int i, int i2, int i3) {
        c(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, int i, int i2, Object obj) {
        c(i, i2, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void c(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.e
            if (r0 == 0) goto L9
            int r0 = r6.o()
            goto Ld
        L9:
            int r0 = r6.p()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1a
            if (r7 >= r8) goto L16
            int r2 = r8 + 1
            goto L1c
        L16:
            int r2 = r7 + 1
            r3 = r8
            goto L1d
        L1a:
            int r2 = r7 + r8
        L1c:
            r3 = r7
        L1d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r4 = r6.h
            r4.b(r3)
            r4 = 1
            if (r9 == r4) goto L3c
            r5 = 2
            if (r9 == r5) goto L36
            if (r9 == r1) goto L2b
            goto L41
        L2b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r6.h
            r9.a(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r7 = r6.h
            r7.b(r8, r4)
            goto L41
        L36:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r6.h
            r9.a(r7, r8)
            goto L41
        L3c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = r6.h
            r9.b(r7, r8)
        L41:
            if (r2 > r0) goto L44
            return
        L44:
            boolean r7 = r6.e
            if (r7 == 0) goto L4d
            int r7 = r6.p()
            goto L51
        L4d:
            int r7 = r6.o()
        L51:
            if (r3 > r7) goto L56
            r6.q()
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.c(int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    private int a(RecyclerView.p pVar, g gVar, RecyclerView.u uVar) {
        int i;
        int i2;
        int iC;
        int iR;
        e eVarA;
        int iE;
        int i3;
        int iE2;
        int iE3;
        boolean zM;
        ?? r9 = 0;
        this.m.set(0, this.i, true);
        if (this.l.i) {
            i2 = gVar.e == 1 ? Reader.READ_DONE : Integer.MIN_VALUE;
        } else {
            if (gVar.e == 1) {
                i = gVar.g + gVar.f3219b;
            } else {
                i = gVar.f - gVar.f3219b;
            }
            i2 = i;
        }
        a(gVar.e, i2);
        if (this.e) {
            iC = this.f3122b.d();
        } else {
            iC = this.f3122b.c();
        }
        int i4 = iC;
        boolean z = false;
        while (gVar.a(uVar) && (this.l.i || !this.m.isEmpty())) {
            View viewA = gVar.a(pVar);
            b bVar = (b) viewA.getLayoutParams();
            int iK_ = bVar.k_();
            int iC2 = this.h.c(iK_);
            boolean z2 = iC2 == -1;
            if (z2) {
                eVarA = bVar.f3131b ? this.f3121a[r9] : a(gVar);
                this.h.a(iK_, eVarA);
            } else {
                eVarA = this.f3121a[iC2];
            }
            e eVar = eVarA;
            bVar.f3130a = eVar;
            if (gVar.e == 1) {
                b(viewA);
            } else {
                b(viewA, (int) r9);
            }
            a(viewA, bVar, (boolean) r9);
            if (gVar.e == 1) {
                int iR2 = bVar.f3131b ? r(i4) : eVar.b(i4);
                int iE4 = this.f3122b.e(viewA) + iR2;
                if (z2 && bVar.f3131b) {
                    c.a aVarN = n(iR2);
                    aVarN.f3135b = -1;
                    aVarN.f3134a = iK_;
                    this.h.a(aVarN);
                }
                i3 = iE4;
                iE = iR2;
            } else {
                int iQ = bVar.f3131b ? q(i4) : eVar.a(i4);
                iE = iQ - this.f3122b.e(viewA);
                if (z2 && bVar.f3131b) {
                    c.a aVarO = o(iQ);
                    aVarO.f3135b = 1;
                    aVarO.f3134a = iK_;
                    this.h.a(aVarO);
                }
                i3 = iQ;
            }
            if (bVar.f3131b && gVar.f3221d == -1) {
                if (z2) {
                    this.E = true;
                } else {
                    if (gVar.e == 1) {
                        zM = l();
                    } else {
                        zM = m();
                    }
                    if (!zM) {
                        c.a aVarF = this.h.f(iK_);
                        if (aVarF != null) {
                            aVarF.f3137d = true;
                        }
                        this.E = true;
                    }
                }
            }
            a(viewA, bVar, gVar);
            if (j() && this.j == 1) {
                int iD = bVar.f3131b ? this.f3123c.d() : this.f3123c.d() - (((this.i - 1) - eVar.e) * this.k);
                iE3 = iD;
                iE2 = iD - this.f3123c.e(viewA);
            } else {
                int iC3 = bVar.f3131b ? this.f3123c.c() : (eVar.e * this.k) + this.f3123c.c();
                iE2 = iC3;
                iE3 = this.f3123c.e(viewA) + iC3;
            }
            if (this.j == 1) {
                a(viewA, iE2, iE, iE3, i3);
            } else {
                a(viewA, iE, iE2, i3, iE3);
            }
            if (bVar.f3131b) {
                a(this.l.e, i2);
            } else {
                a(eVar, this.l.e, i2);
            }
            a(pVar, this.l);
            if (this.l.h && viewA.hasFocusable()) {
                if (bVar.f3131b) {
                    this.m.clear();
                } else {
                    this.m.set(eVar.e, false);
                }
            }
            z = true;
            r9 = 0;
        }
        if (!z) {
            a(pVar, this.l);
        }
        if (this.l.e == -1) {
            iR = this.f3122b.c() - q(this.f3122b.c());
        } else {
            iR = r(this.f3122b.d()) - this.f3122b.d();
        }
        if (iR > 0) {
            return Math.min(gVar.f3219b, iR);
        }
        return 0;
    }

    private c.a n(int i) {
        c.a aVar = new c.a();
        aVar.f3136c = new int[this.i];
        for (int i2 = 0; i2 < this.i; i2++) {
            aVar.f3136c[i2] = i - this.f3121a[i2].b(i);
        }
        return aVar;
    }

    private c.a o(int i) {
        c.a aVar = new c.a();
        aVar.f3136c = new int[this.i];
        for (int i2 = 0; i2 < this.i; i2++) {
            aVar.f3136c[i2] = this.f3121a[i2].a(i) - i;
        }
        return aVar;
    }

    private void a(View view, b bVar, g gVar) {
        if (gVar.e == 1) {
            if (bVar.f3131b) {
                p(view);
                return;
            } else {
                bVar.f3130a.b(view);
                return;
            }
        }
        if (bVar.f3131b) {
            q(view);
        } else {
            bVar.f3130a.a(view);
        }
    }

    private void a(RecyclerView.p pVar, g gVar) {
        int iMin;
        int iMin2;
        if (!gVar.f3218a || gVar.i) {
            return;
        }
        if (gVar.f3219b == 0) {
            if (gVar.e == -1) {
                b(pVar, gVar.g);
                return;
            } else {
                a(pVar, gVar.f);
                return;
            }
        }
        if (gVar.e == -1) {
            int iP = gVar.f - p(gVar.f);
            if (iP < 0) {
                iMin2 = gVar.g;
            } else {
                iMin2 = gVar.g - Math.min(iP, gVar.f3219b);
            }
            b(pVar, iMin2);
            return;
        }
        int iS = s(gVar.g) - gVar.g;
        if (iS < 0) {
            iMin = gVar.f;
        } else {
            iMin = Math.min(iS, gVar.f3219b) + gVar.f;
        }
        a(pVar, iMin);
    }

    private void p(View view) {
        for (int i = this.i - 1; i >= 0; i--) {
            this.f3121a[i].b(view);
        }
    }

    private void q(View view) {
        for (int i = this.i - 1; i >= 0; i--) {
            this.f3121a[i].a(view);
        }
    }

    private void a(int i, int i2) {
        for (int i3 = 0; i3 < this.i; i3++) {
            if (!this.f3121a[i3].f3142a.isEmpty()) {
                a(this.f3121a[i3], i, i2);
            }
        }
    }

    private void a(e eVar, int i, int i2) {
        int i3 = eVar.i();
        if (i == -1) {
            if (eVar.b() + i3 <= i2) {
                this.m.set(eVar.e, false);
            }
        } else if (eVar.d() - i3 >= i2) {
            this.m.set(eVar.e, false);
        }
    }

    private int p(int i) {
        int iA = this.f3121a[0].a(i);
        for (int i2 = 1; i2 < this.i; i2++) {
            int iA2 = this.f3121a[i2].a(i);
            if (iA2 > iA) {
                iA = iA2;
            }
        }
        return iA;
    }

    private int q(int i) {
        int iA = this.f3121a[0].a(i);
        for (int i2 = 1; i2 < this.i; i2++) {
            int iA2 = this.f3121a[i2].a(i);
            if (iA2 < iA) {
                iA = iA2;
            }
        }
        return iA;
    }

    boolean l() {
        int iB = this.f3121a[0].b(Integer.MIN_VALUE);
        for (int i = 1; i < this.i; i++) {
            if (this.f3121a[i].b(Integer.MIN_VALUE) != iB) {
                return false;
            }
        }
        return true;
    }

    boolean m() {
        int iA = this.f3121a[0].a(Integer.MIN_VALUE);
        for (int i = 1; i < this.i; i++) {
            if (this.f3121a[i].a(Integer.MIN_VALUE) != iA) {
                return false;
            }
        }
        return true;
    }

    private int r(int i) {
        int iB = this.f3121a[0].b(i);
        for (int i2 = 1; i2 < this.i; i2++) {
            int iB2 = this.f3121a[i2].b(i);
            if (iB2 > iB) {
                iB = iB2;
            }
        }
        return iB;
    }

    private int s(int i) {
        int iB = this.f3121a[0].b(i);
        for (int i2 = 1; i2 < this.i; i2++) {
            int iB2 = this.f3121a[i2].b(i);
            if (iB2 < iB) {
                iB = iB2;
            }
        }
        return iB;
    }

    private void a(RecyclerView.p pVar, int i) {
        while (y() > 0) {
            View viewI = i(0);
            if (this.f3122b.b(viewI) > i || this.f3122b.c(viewI) > i) {
                return;
            }
            b bVar = (b) viewI.getLayoutParams();
            if (bVar.f3131b) {
                for (int i2 = 0; i2 < this.i; i2++) {
                    if (this.f3121a[i2].f3142a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.i; i3++) {
                    this.f3121a[i3].h();
                }
            } else if (bVar.f3130a.f3142a.size() == 1) {
                return;
            } else {
                bVar.f3130a.h();
            }
            a(viewI, pVar);
        }
    }

    private void b(RecyclerView.p pVar, int i) {
        for (int iY = y() - 1; iY >= 0; iY--) {
            View viewI = i(iY);
            if (this.f3122b.a(viewI) < i || this.f3122b.d(viewI) < i) {
                return;
            }
            b bVar = (b) viewI.getLayoutParams();
            if (bVar.f3131b) {
                for (int i2 = 0; i2 < this.i; i2++) {
                    if (this.f3121a[i2].f3142a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.i; i3++) {
                    this.f3121a[i3].g();
                }
            } else if (bVar.f3130a.f3142a.size() == 1) {
                return;
            } else {
                bVar.f3130a.g();
            }
            a(viewI, pVar);
        }
    }

    private boolean t(int i) {
        if (this.j == 0) {
            return (i == -1) != this.e;
        }
        return ((i == -1) == this.e) == j();
    }

    private e a(g gVar) {
        int i;
        int i2;
        int i3 = -1;
        if (t(gVar.e)) {
            i = this.i - 1;
            i2 = -1;
        } else {
            i = 0;
            i3 = this.i;
            i2 = 1;
        }
        e eVar = null;
        if (gVar.e == 1) {
            int i4 = Reader.READ_DONE;
            int iC = this.f3122b.c();
            while (i != i3) {
                e eVar2 = this.f3121a[i];
                int iB = eVar2.b(iC);
                if (iB < i4) {
                    eVar = eVar2;
                    i4 = iB;
                }
                i += i2;
            }
            return eVar;
        }
        int i5 = Integer.MIN_VALUE;
        int iD = this.f3122b.d();
        while (i != i3) {
            e eVar3 = this.f3121a[i];
            int iA = eVar3.a(iD);
            if (iA > i5) {
                eVar = eVar3;
                i5 = iA;
            }
            i += i2;
        }
        return eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean g() {
        return this.j == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean f() {
        return this.j == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int a(int i, RecyclerView.p pVar, RecyclerView.u uVar) {
        return c(i, pVar, uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int b(int i, RecyclerView.p pVar, RecyclerView.u uVar) {
        return c(i, pVar, uVar);
    }

    private int u(int i) {
        if (y() == 0) {
            return this.e ? 1 : -1;
        }
        return (i < p()) != this.e ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t.b
    public PointF d(int i) {
        int iU = u(i);
        PointF pointF = new PointF();
        if (iU == 0) {
            return null;
        }
        if (this.j == 0) {
            pointF.x = iU;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iU;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, RecyclerView.u uVar, int i) {
        h hVar = new h(recyclerView.getContext());
        hVar.c(i);
        a(hVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void e(int i) {
        d dVar = this.A;
        if (dVar != null && dVar.f3138a != i) {
            this.A.b();
        }
        this.f = i;
        this.g = Integer.MIN_VALUE;
        q();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(int i, int i2, RecyclerView.u uVar, RecyclerView.i.a aVar) {
        int iB;
        int iA;
        if (this.j != 0) {
            i = i2;
        }
        if (y() == 0 || i == 0) {
            return;
        }
        a(i, uVar);
        int[] iArr = this.G;
        if (iArr == null || iArr.length < this.i) {
            this.G = new int[this.i];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.i; i4++) {
            if (this.l.f3221d == -1) {
                iB = this.l.f;
                iA = this.f3121a[i4].a(this.l.f);
            } else {
                iB = this.f3121a[i4].b(this.l.g);
                iA = this.l.g;
            }
            int i5 = iB - iA;
            if (i5 >= 0) {
                this.G[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.G, 0, i3);
        for (int i6 = 0; i6 < i3 && this.l.a(uVar); i6++) {
            aVar.b(this.l.f3220c, this.G[i6]);
            this.l.f3220c += this.l.f3221d;
        }
    }

    void a(int i, RecyclerView.u uVar) {
        int iP;
        int i2;
        if (i > 0) {
            iP = o();
            i2 = 1;
        } else {
            iP = p();
            i2 = -1;
        }
        this.l.f3218a = true;
        b(iP, uVar);
        m(i2);
        g gVar = this.l;
        gVar.f3220c = iP + gVar.f3221d;
        this.l.f3219b = Math.abs(i);
    }

    int c(int i, RecyclerView.p pVar, RecyclerView.u uVar) {
        if (y() == 0 || i == 0) {
            return 0;
        }
        a(i, uVar);
        int iA = a(pVar, this.l, uVar);
        if (this.l.f3219b >= iA) {
            i = i < 0 ? -iA : iA;
        }
        this.f3122b.a(-i);
        this.o = this.e;
        this.l.f3219b = 0;
        a(pVar, this.l);
        return i;
    }

    int o() {
        int iY = y();
        if (iY == 0) {
            return 0;
        }
        return d(i(iY - 1));
    }

    int p() {
        if (y() == 0) {
            return 0;
        }
        return d(i(0));
    }

    private int v(int i) {
        int iY = y();
        for (int i2 = 0; i2 < iY; i2++) {
            int iD = d(i(i2));
            if (iD >= 0 && iD < i) {
                return iD;
            }
        }
        return 0;
    }

    private int w(int i) {
        for (int iY = y() - 1; iY >= 0; iY--) {
            int iD = d(i(iY));
            if (iD >= 0 && iD < i) {
                return iD;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public RecyclerView.j a() {
        if (this.j == 0) {
            return new b(-2, -1);
        }
        return new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public RecyclerView.j a(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public RecyclerView.j a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new b((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new b(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean a(RecyclerView.j jVar) {
        return jVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public View a(View view, int i, RecyclerView.p pVar, RecyclerView.u uVar) {
        View viewE;
        int iP;
        int iK;
        int iK2;
        int iK3;
        View viewA;
        if (y() == 0 || (viewE = e(view)) == null) {
            return null;
        }
        S();
        int iX = x(i);
        if (iX == Integer.MIN_VALUE) {
            return null;
        }
        b bVar = (b) viewE.getLayoutParams();
        boolean z = bVar.f3131b;
        e eVar = bVar.f3130a;
        if (iX == 1) {
            iP = o();
        } else {
            iP = p();
        }
        b(iP, uVar);
        m(iX);
        g gVar = this.l;
        gVar.f3220c = gVar.f3221d + iP;
        this.l.f3219b = (int) (this.f3122b.f() * 0.33333334f);
        this.l.h = true;
        this.l.f3218a = false;
        a(pVar, this.l, uVar);
        this.o = this.e;
        if (!z && (viewA = eVar.a(iP, iX)) != null && viewA != viewE) {
            return viewA;
        }
        if (t(iX)) {
            for (int i2 = this.i - 1; i2 >= 0; i2--) {
                View viewA2 = this.f3121a[i2].a(iP, iX);
                if (viewA2 != null && viewA2 != viewE) {
                    return viewA2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.i; i3++) {
                View viewA3 = this.f3121a[i3].a(iP, iX);
                if (viewA3 != null && viewA3 != viewE) {
                    return viewA3;
                }
            }
        }
        boolean z2 = (this.f3124d ^ true) == (iX == -1);
        if (!z) {
            if (z2) {
                iK3 = eVar.j();
            } else {
                iK3 = eVar.k();
            }
            View viewC = c(iK3);
            if (viewC != null && viewC != viewE) {
                return viewC;
            }
        }
        if (t(iX)) {
            for (int i4 = this.i - 1; i4 >= 0; i4--) {
                if (i4 != eVar.e) {
                    if (z2) {
                        iK2 = this.f3121a[i4].j();
                    } else {
                        iK2 = this.f3121a[i4].k();
                    }
                    View viewC2 = c(iK2);
                    if (viewC2 != null && viewC2 != viewE) {
                        return viewC2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.i; i5++) {
                if (z2) {
                    iK = this.f3121a[i5].j();
                } else {
                    iK = this.f3121a[i5].k();
                }
                View viewC3 = c(iK);
                if (viewC3 != null && viewC3 != viewE) {
                    return viewC3;
                }
            }
        }
        return null;
    }

    private int x(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.j == 1) ? 1 : Integer.MIN_VALUE : this.j == 0 ? 1 : Integer.MIN_VALUE : this.j == 1 ? -1 : Integer.MIN_VALUE : this.j == 0 ? -1 : Integer.MIN_VALUE : (this.j != 1 && j()) ? -1 : 1 : (this.j != 1 && j()) ? 1 : -1;
    }

    public static class b extends RecyclerView.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e f3130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f3131b;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public b(int i, int i2) {
            super(i, i2);
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public boolean a() {
            return this.f3131b;
        }

        public final int b() {
            e eVar = this.f3130a;
            if (eVar == null) {
                return -1;
            }
            return eVar.e;
        }
    }

    class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList<View> f3142a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3143b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3144c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f3145d = 0;
        final int e;

        e(int i) {
            this.e = i;
        }

        int a(int i) {
            int i2 = this.f3143b;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f3142a.size() == 0) {
                return i;
            }
            a();
            return this.f3143b;
        }

        void a() {
            c.a aVarF;
            View view = this.f3142a.get(0);
            b bVarC = c(view);
            this.f3143b = StaggeredGridLayoutManager.this.f3122b.a(view);
            if (bVarC.f3131b && (aVarF = StaggeredGridLayoutManager.this.h.f(bVarC.k_())) != null && aVarF.f3135b == -1) {
                this.f3143b -= aVarF.a(this.e);
            }
        }

        int b() {
            int i = this.f3143b;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            a();
            return this.f3143b;
        }

        int b(int i) {
            int i2 = this.f3144c;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.f3142a.size() == 0) {
                return i;
            }
            c();
            return this.f3144c;
        }

        void c() {
            c.a aVarF;
            ArrayList<View> arrayList = this.f3142a;
            View view = arrayList.get(arrayList.size() - 1);
            b bVarC = c(view);
            this.f3144c = StaggeredGridLayoutManager.this.f3122b.b(view);
            if (bVarC.f3131b && (aVarF = StaggeredGridLayoutManager.this.h.f(bVarC.k_())) != null && aVarF.f3135b == 1) {
                this.f3144c += aVarF.a(this.e);
            }
        }

        int d() {
            int i = this.f3144c;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            c();
            return this.f3144c;
        }

        void a(View view) {
            b bVarC = c(view);
            bVarC.f3130a = this;
            this.f3142a.add(0, view);
            this.f3143b = Integer.MIN_VALUE;
            if (this.f3142a.size() == 1) {
                this.f3144c = Integer.MIN_VALUE;
            }
            if (bVarC.i_() || bVarC.j_()) {
                this.f3145d += StaggeredGridLayoutManager.this.f3122b.e(view);
            }
        }

        void b(View view) {
            b bVarC = c(view);
            bVarC.f3130a = this;
            this.f3142a.add(view);
            this.f3144c = Integer.MIN_VALUE;
            if (this.f3142a.size() == 1) {
                this.f3143b = Integer.MIN_VALUE;
            }
            if (bVarC.i_() || bVarC.j_()) {
                this.f3145d += StaggeredGridLayoutManager.this.f3122b.e(view);
            }
        }

        void a(boolean z, int i) {
            int iA;
            if (z) {
                iA = b(Integer.MIN_VALUE);
            } else {
                iA = a(Integer.MIN_VALUE);
            }
            e();
            if (iA == Integer.MIN_VALUE) {
                return;
            }
            if (!z || iA >= StaggeredGridLayoutManager.this.f3122b.d()) {
                if (z || iA <= StaggeredGridLayoutManager.this.f3122b.c()) {
                    if (i != Integer.MIN_VALUE) {
                        iA += i;
                    }
                    this.f3144c = iA;
                    this.f3143b = iA;
                }
            }
        }

        void e() {
            this.f3142a.clear();
            f();
            this.f3145d = 0;
        }

        void f() {
            this.f3143b = Integer.MIN_VALUE;
            this.f3144c = Integer.MIN_VALUE;
        }

        void c(int i) {
            this.f3143b = i;
            this.f3144c = i;
        }

        void g() {
            int size = this.f3142a.size();
            View viewRemove = this.f3142a.remove(size - 1);
            b bVarC = c(viewRemove);
            bVarC.f3130a = null;
            if (bVarC.i_() || bVarC.j_()) {
                this.f3145d -= StaggeredGridLayoutManager.this.f3122b.e(viewRemove);
            }
            if (size == 1) {
                this.f3143b = Integer.MIN_VALUE;
            }
            this.f3144c = Integer.MIN_VALUE;
        }

        void h() {
            View viewRemove = this.f3142a.remove(0);
            b bVarC = c(viewRemove);
            bVarC.f3130a = null;
            if (this.f3142a.size() == 0) {
                this.f3144c = Integer.MIN_VALUE;
            }
            if (bVarC.i_() || bVarC.j_()) {
                this.f3145d -= StaggeredGridLayoutManager.this.f3122b.e(viewRemove);
            }
            this.f3143b = Integer.MIN_VALUE;
        }

        public int i() {
            return this.f3145d;
        }

        b c(View view) {
            return (b) view.getLayoutParams();
        }

        void d(int i) {
            int i2 = this.f3143b;
            if (i2 != Integer.MIN_VALUE) {
                this.f3143b = i2 + i;
            }
            int i3 = this.f3144c;
            if (i3 != Integer.MIN_VALUE) {
                this.f3144c = i3 + i;
            }
        }

        public int j() {
            if (StaggeredGridLayoutManager.this.f3124d) {
                return a(this.f3142a.size() - 1, -1, true);
            }
            return a(0, this.f3142a.size(), true);
        }

        public int k() {
            if (StaggeredGridLayoutManager.this.f3124d) {
                return a(0, this.f3142a.size(), true);
            }
            return a(this.f3142a.size() - 1, -1, true);
        }

        int a(int i, int i2, boolean z, boolean z2, boolean z3) {
            int iC = StaggeredGridLayoutManager.this.f3122b.c();
            int iD = StaggeredGridLayoutManager.this.f3122b.d();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.f3142a.get(i);
                int iA = StaggeredGridLayoutManager.this.f3122b.a(view);
                int iB = StaggeredGridLayoutManager.this.f3122b.b(view);
                boolean z4 = false;
                boolean z5 = !z3 ? iA >= iD : iA > iD;
                if (!z3 ? iB > iC : iB >= iC) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (z && z2) {
                        if (iA >= iC && iB <= iD) {
                            return StaggeredGridLayoutManager.this.d(view);
                        }
                    } else {
                        if (z2) {
                            return StaggeredGridLayoutManager.this.d(view);
                        }
                        if (iA < iC || iB > iD) {
                            return StaggeredGridLayoutManager.this.d(view);
                        }
                    }
                }
                i += i3;
            }
            return -1;
        }

        int a(int i, int i2, boolean z) {
            return a(i, i2, false, false, z);
        }

        public View a(int i, int i2) {
            View view = null;
            if (i2 == -1) {
                int size = this.f3142a.size();
                int i3 = 0;
                while (i3 < size) {
                    View view2 = this.f3142a.get(i3);
                    if ((StaggeredGridLayoutManager.this.f3124d && StaggeredGridLayoutManager.this.d(view2) <= i) || ((!StaggeredGridLayoutManager.this.f3124d && StaggeredGridLayoutManager.this.d(view2) >= i) || !view2.hasFocusable())) {
                        break;
                    }
                    i3++;
                    view = view2;
                }
            } else {
                int size2 = this.f3142a.size() - 1;
                while (size2 >= 0) {
                    View view3 = this.f3142a.get(size2);
                    if ((StaggeredGridLayoutManager.this.f3124d && StaggeredGridLayoutManager.this.d(view3) >= i) || ((!StaggeredGridLayoutManager.this.f3124d && StaggeredGridLayoutManager.this.d(view3) <= i) || !view3.hasFocusable())) {
                        break;
                    }
                    size2--;
                    view = view3;
                }
            }
            return view;
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f3132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<a> f3133b;

        c() {
        }

        int a(int i) {
            List<a> list = this.f3133b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f3133b.get(size).f3134a >= i) {
                        this.f3133b.remove(size);
                    }
                }
            }
            return b(i);
        }

        int b(int i) {
            int[] iArr = this.f3132a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int iG = g(i);
            if (iG == -1) {
                int[] iArr2 = this.f3132a;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.f3132a.length;
            }
            int i2 = iG + 1;
            Arrays.fill(this.f3132a, i, i2, -1);
            return i2;
        }

        int c(int i) {
            int[] iArr = this.f3132a;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        void a(int i, e eVar) {
            e(i);
            this.f3132a[i] = eVar.e;
        }

        int d(int i) {
            int length = this.f3132a.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }

        void e(int i) {
            int[] iArr = this.f3132a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.f3132a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int[] iArr3 = new int[d(i)];
                this.f3132a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f3132a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        void a() {
            int[] iArr = this.f3132a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3133b = null;
        }

        void a(int i, int i2) {
            int[] iArr = this.f3132a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            e(i3);
            int[] iArr2 = this.f3132a;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.f3132a;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            c(i, i2);
        }

        private void c(int i, int i2) {
            List<a> list = this.f3133b;
            if (list == null) {
                return;
            }
            int i3 = i + i2;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f3133b.get(size);
                if (aVar.f3134a >= i) {
                    if (aVar.f3134a < i3) {
                        this.f3133b.remove(size);
                    } else {
                        aVar.f3134a -= i2;
                    }
                }
            }
        }

        void b(int i, int i2) {
            int[] iArr = this.f3132a;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            e(i3);
            int[] iArr2 = this.f3132a;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.f3132a, i, i3, -1);
            d(i, i2);
        }

        private void d(int i, int i2) {
            List<a> list = this.f3133b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f3133b.get(size);
                if (aVar.f3134a >= i) {
                    aVar.f3134a += i2;
                }
            }
        }

        private int g(int i) {
            if (this.f3133b == null) {
                return -1;
            }
            a aVarF = f(i);
            if (aVarF != null) {
                this.f3133b.remove(aVarF);
            }
            int size = this.f3133b.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                }
                if (this.f3133b.get(i2).f3134a >= i) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return -1;
            }
            a aVar = this.f3133b.get(i2);
            this.f3133b.remove(i2);
            return aVar.f3134a;
        }

        public void a(a aVar) {
            if (this.f3133b == null) {
                this.f3133b = new ArrayList();
            }
            int size = this.f3133b.size();
            for (int i = 0; i < size; i++) {
                a aVar2 = this.f3133b.get(i);
                if (aVar2.f3134a == aVar.f3134a) {
                    this.f3133b.remove(i);
                }
                if (aVar2.f3134a >= aVar.f3134a) {
                    this.f3133b.add(i, aVar);
                    return;
                }
            }
            this.f3133b.add(aVar);
        }

        public a f(int i) {
            List<a> list = this.f3133b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f3133b.get(size);
                if (aVar.f3134a == i) {
                    return aVar;
                }
            }
            return null;
        }

        public a a(int i, int i2, int i3, boolean z) {
            List<a> list = this.f3133b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                a aVar = this.f3133b.get(i4);
                if (aVar.f3134a >= i2) {
                    return null;
                }
                if (aVar.f3134a >= i && (i3 == 0 || aVar.f3135b == i3 || (z && aVar.f3137d))) {
                    return aVar;
                }
            }
            return null;
        }

        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.c.a.1
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i) {
                    return new a[i];
                }
            };

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f3134a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f3135b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int[] f3136c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f3137d;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            a(Parcel parcel) {
                this.f3134a = parcel.readInt();
                this.f3135b = parcel.readInt();
                this.f3137d = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.f3136c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            a() {
            }

            int a(int i) {
                int[] iArr = this.f3136c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.f3134a);
                parcel.writeInt(this.f3135b);
                parcel.writeInt(this.f3137d ? 1 : 0);
                int[] iArr = this.f3136c;
                if (iArr != null && iArr.length > 0) {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f3136c);
                } else {
                    parcel.writeInt(0);
                }
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f3134a + ", mGapDir=" + this.f3135b + ", mHasUnwantedGapAfter=" + this.f3137d + ", mGapPerSpan=" + Arrays.toString(this.f3136c) + '}';
            }
        }
    }

    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new Parcelable.Creator<d>() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.d.1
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
        int f3138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int[] f3141d;
        int e;
        int[] f;
        List<c.a> g;
        boolean h;
        boolean i;
        boolean j;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public d() {
        }

        d(Parcel parcel) {
            this.f3138a = parcel.readInt();
            this.f3139b = parcel.readInt();
            int i = parcel.readInt();
            this.f3140c = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.f3141d = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.e = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.h = parcel.readInt() == 1;
            this.i = parcel.readInt() == 1;
            this.j = parcel.readInt() == 1;
            this.g = parcel.readArrayList(c.a.class.getClassLoader());
        }

        public d(d dVar) {
            this.f3140c = dVar.f3140c;
            this.f3138a = dVar.f3138a;
            this.f3139b = dVar.f3139b;
            this.f3141d = dVar.f3141d;
            this.e = dVar.e;
            this.f = dVar.f;
            this.h = dVar.h;
            this.i = dVar.i;
            this.j = dVar.j;
            this.g = dVar.g;
        }

        void a() {
            this.f3141d = null;
            this.f3140c = 0;
            this.e = 0;
            this.f = null;
            this.g = null;
        }

        void b() {
            this.f3141d = null;
            this.f3140c = 0;
            this.f3138a = -1;
            this.f3139b = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f3138a);
            parcel.writeInt(this.f3139b);
            parcel.writeInt(this.f3140c);
            if (this.f3140c > 0) {
                parcel.writeIntArray(this.f3141d);
            }
            parcel.writeInt(this.e);
            if (this.e > 0) {
                parcel.writeIntArray(this.f);
            }
            parcel.writeInt(this.h ? 1 : 0);
            parcel.writeInt(this.i ? 1 : 0);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeList(this.g);
        }
    }

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f3129d;
        boolean e;
        int[] f;

        a() {
            a();
        }

        void a() {
            this.f3126a = -1;
            this.f3127b = Integer.MIN_VALUE;
            this.f3128c = false;
            this.f3129d = false;
            this.e = false;
            int[] iArr = this.f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void a(e[] eVarArr) {
            int length = eVarArr.length;
            int[] iArr = this.f;
            if (iArr == null || iArr.length < length) {
                this.f = new int[StaggeredGridLayoutManager.this.f3121a.length];
            }
            for (int i = 0; i < length; i++) {
                this.f[i] = eVarArr[i].a(Integer.MIN_VALUE);
            }
        }

        void b() {
            this.f3127b = this.f3128c ? StaggeredGridLayoutManager.this.f3122b.d() : StaggeredGridLayoutManager.this.f3122b.c();
        }

        void a(int i) {
            if (this.f3128c) {
                this.f3127b = StaggeredGridLayoutManager.this.f3122b.d() - i;
            } else {
                this.f3127b = StaggeredGridLayoutManager.this.f3122b.c() + i;
            }
        }
    }
}
