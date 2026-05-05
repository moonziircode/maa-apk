package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.g.a.c;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f3038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f3039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int[] f3040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    View[] f3041d;
    final SparseIntArray e;
    final SparseIntArray f;
    c g;
    final Rect h;
    private boolean z;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f3038a = false;
        this.f3039b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        this.g = new a();
        this.h = new Rect();
        a(a(context, attributeSet, i, i2).f3088b);
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        this.f3038a = false;
        this.f3039b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        this.g = new a();
        this.h = new Rect();
        a(i);
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        this.f3038a = false;
        this.f3039b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        this.g = new a();
        this.h = new Rect();
        a(i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void a(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.a(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int a(RecyclerView.p pVar, RecyclerView.u uVar) {
        if (this.i == 0) {
            return this.f3039b;
        }
        if (uVar.e() < 1) {
            return 0;
        }
        return a(pVar, uVar, uVar.e() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public int b(RecyclerView.p pVar, RecyclerView.u uVar) {
        if (this.i == 1) {
            return this.f3039b;
        }
        if (uVar.e() < 1) {
            return 0;
        }
        return a(pVar, uVar, uVar.e() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView.p pVar, RecyclerView.u uVar, View view, androidx.core.g.a.c cVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.a(view, cVar);
            return;
        }
        b bVar = (b) layoutParams;
        int iA = a(pVar, uVar, bVar.k_());
        if (this.i == 0) {
            cVar.b(c.C0046c.a(bVar.a(), bVar.b(), iA, 1, false, false));
        } else {
            cVar.b(c.C0046c.a(iA, 1, bVar.a(), bVar.b(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.i
    public void c(RecyclerView.p pVar, RecyclerView.u uVar) {
        if (uVar.a()) {
            S();
        }
        super.c(pVar, uVar);
        R();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView.u uVar) {
        super.a(uVar);
        this.f3038a = false;
    }

    private void R() {
        this.e.clear();
        this.f.clear();
    }

    private void S() {
        int iY = y();
        for (int i = 0; i < iY; i++) {
            b bVar = (b) i(i).getLayoutParams();
            int iK_ = bVar.k_();
            this.e.put(iK_, bVar.b());
            this.f.put(iK_, bVar.a());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, int i, int i2) {
        this.g.a();
        this.g.b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView) {
        this.g.a();
        this.g.b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void b(RecyclerView recyclerView, int i, int i2) {
        this.g.a();
        this.g.b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.g.a();
        this.g.b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(RecyclerView recyclerView, int i, int i2, int i3) {
        this.g.a();
        this.g.b();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.i
    public RecyclerView.j a() {
        if (this.i == 0) {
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

    private void T() {
        int iC;
        int iE;
        if (h() == 1) {
            iC = B() - F();
            iE = D();
        } else {
            iC = C() - G();
            iE = E();
        }
        m(iC - iE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void a(Rect rect, int i, int i2) {
        int iA;
        int iA2;
        if (this.f3040c == null) {
            super.a(rect, i, i2);
        }
        int iD = D() + F();
        int iE = E() + G();
        if (this.i == 1) {
            iA2 = a(i2, rect.height() + iE, N());
            int[] iArr = this.f3040c;
            iA = a(i, iArr[iArr.length - 1] + iD, M());
        } else {
            iA = a(i, rect.width() + iD, M());
            int[] iArr2 = this.f3040c;
            iA2 = a(i2, iArr2[iArr2.length - 1] + iE, N());
        }
        g(iA, iA2);
    }

    private void m(int i) {
        this.f3040c = a(this.f3040c, this.f3039b, i);
    }

    static int[] a(int[] iArr, int i, int i2) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    int a(int i, int i2) {
        if (this.i == 1 && i()) {
            int[] iArr = this.f3040c;
            int i3 = this.f3039b;
            return iArr[i3 - i] - iArr[(i3 - i) - i2];
        }
        int[] iArr2 = this.f3040c;
        return iArr2[i2 + i] - iArr2[i];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void a(RecyclerView.p pVar, RecyclerView.u uVar, LinearLayoutManager.a aVar, int i) {
        super.a(pVar, uVar, aVar, i);
        T();
        if (uVar.e() > 0 && !uVar.a()) {
            b(pVar, uVar, aVar, i);
        }
        U();
    }

    private void U() {
        View[] viewArr = this.f3041d;
        if (viewArr == null || viewArr.length != this.f3039b) {
            this.f3041d = new View[this.f3039b];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.i
    public int a(int i, RecyclerView.p pVar, RecyclerView.u uVar) {
        T();
        U();
        return super.a(i, pVar, uVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.i
    public int b(int i, RecyclerView.p pVar, RecyclerView.u uVar) {
        T();
        U();
        return super.b(i, pVar, uVar);
    }

    private void b(RecyclerView.p pVar, RecyclerView.u uVar, LinearLayoutManager.a aVar, int i) {
        boolean z = i == 1;
        int iB = b(pVar, uVar, aVar.f3053b);
        if (z) {
            while (iB > 0 && aVar.f3053b > 0) {
                aVar.f3053b--;
                iB = b(pVar, uVar, aVar.f3053b);
            }
            return;
        }
        int iE = uVar.e() - 1;
        int i2 = aVar.f3053b;
        while (i2 < iE) {
            int i3 = i2 + 1;
            int iB2 = b(pVar, uVar, i3);
            if (iB2 <= iB) {
                break;
            }
            i2 = i3;
            iB = iB2;
        }
        aVar.f3053b = i2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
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
            if (iD2 >= 0 && iD2 < i3 && b(pVar, uVar, iD2) == 0) {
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

    private int a(RecyclerView.p pVar, RecyclerView.u uVar, int i) {
        if (!uVar.a()) {
            return this.g.c(i, this.f3039b);
        }
        int iB = pVar.b(i);
        if (iB == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
            return 0;
        }
        return this.g.c(iB, this.f3039b);
    }

    private int b(RecyclerView.p pVar, RecyclerView.u uVar, int i) {
        if (!uVar.a()) {
            return this.g.b(i, this.f3039b);
        }
        int i2 = this.f.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iB = pVar.b(i);
        if (iB == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
            return 0;
        }
        return this.g.b(iB, this.f3039b);
    }

    private int c(RecyclerView.p pVar, RecyclerView.u uVar, int i) {
        if (!uVar.a()) {
            return this.g.a(i);
        }
        int i2 = this.e.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iB = pVar.b(i);
        if (iB == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
            return 1;
        }
        return this.g.a(iB);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void a(RecyclerView.u uVar, LinearLayoutManager.c cVar, RecyclerView.i.a aVar) {
        int iA = this.f3039b;
        for (int i = 0; i < this.f3039b && cVar.a(uVar) && iA > 0; i++) {
            int i2 = cVar.f3063d;
            aVar.b(i2, Math.max(0, cVar.g));
            iA -= this.g.a(i2);
            cVar.f3063d += cVar.e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0219  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v19 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void a(androidx.recyclerview.widget.RecyclerView.p r18, androidx.recyclerview.widget.RecyclerView.u r19, androidx.recyclerview.widget.LinearLayoutManager.c r20, androidx.recyclerview.widget.LinearLayoutManager.b r21) {
        /*
            Method dump skipped, instruction units count: 564
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.a(androidx.recyclerview.widget.RecyclerView$p, androidx.recyclerview.widget.RecyclerView$u, androidx.recyclerview.widget.LinearLayoutManager$c, androidx.recyclerview.widget.LinearLayoutManager$b):void");
    }

    private void a(View view, int i, boolean z) {
        int iA;
        int iA2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f3092d;
        int i2 = rect.top + rect.bottom + bVar.topMargin + bVar.bottomMargin;
        int i3 = rect.left + rect.right + bVar.leftMargin + bVar.rightMargin;
        int iA3 = a(bVar.f3042a, bVar.f3043b);
        if (this.i == 1) {
            iA2 = a(iA3, i, i3, bVar.width, false);
            iA = a(this.j.f(), A(), i2, bVar.height, true);
        } else {
            int iA4 = a(iA3, i, i2, bVar.height, false);
            int iA5 = a(this.j.f(), z(), i3, bVar.width, true);
            iA = iA4;
            iA2 = iA5;
        }
        a(view, iA2, iA, z);
    }

    private void a(float f, int i) {
        m(Math.max(Math.round(f * this.f3039b), i));
    }

    private void a(View view, int i, int i2, boolean z) {
        boolean zB;
        RecyclerView.j jVar = (RecyclerView.j) view.getLayoutParams();
        if (z) {
            zB = a(view, i, i2, jVar);
        } else {
            zB = b(view, i, i2, jVar);
        }
        if (zB) {
            view.measure(i, i2);
        }
    }

    private void a(RecyclerView.p pVar, RecyclerView.u uVar, int i, boolean z) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = -1;
        if (z) {
            i5 = i;
            i2 = 0;
            i3 = 1;
        } else {
            i2 = i - 1;
            i3 = -1;
        }
        while (i2 != i5) {
            View view = this.f3041d[i2];
            b bVar = (b) view.getLayoutParams();
            bVar.f3043b = c(pVar, uVar, d(view));
            bVar.f3042a = i4;
            i4 += bVar.f3043b;
            i2 += i3;
        }
    }

    public int b() {
        return this.f3039b;
    }

    public void a(int i) {
        if (i == this.f3039b) {
            return;
        }
        this.f3038a = true;
        if (i < 1) {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
        }
        this.f3039b = i;
        this.g.a();
        q();
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final SparseIntArray f3044a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final SparseIntArray f3045b = new SparseIntArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f3046c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f3047d = false;

        public abstract int a(int i);

        public void a() {
            this.f3044a.clear();
        }

        public void b() {
            this.f3045b.clear();
        }

        int b(int i, int i2) {
            if (!this.f3046c) {
                return a(i, i2);
            }
            int i3 = this.f3044a.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iA = a(i, i2);
            this.f3044a.put(i, iA);
            return iA;
        }

        int c(int i, int i2) {
            if (!this.f3047d) {
                return d(i, i2);
            }
            int i3 = this.f3045b.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iD = d(i, i2);
            this.f3045b.put(i, iD);
            return iD;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int a(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.a(r6)
                r1 = 0
                if (r0 != r7) goto L8
                return r1
            L8:
                boolean r2 = r5.f3046c
                if (r2 == 0) goto L20
                android.util.SparseIntArray r2 = r5.f3044a
                int r2 = a(r2, r6)
                if (r2 < 0) goto L20
                android.util.SparseIntArray r3 = r5.f3044a
                int r3 = r3.get(r2)
                int r4 = r5.a(r2)
                int r3 = r3 + r4
                goto L30
            L20:
                r2 = 0
                r3 = 0
            L22:
                if (r2 >= r6) goto L33
                int r4 = r5.a(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L2d
                r3 = 0
                goto L30
            L2d:
                if (r3 <= r7) goto L30
                r3 = r4
            L30:
                int r2 = r2 + 1
                goto L22
            L33:
                int r0 = r0 + r3
                if (r0 > r7) goto L37
                return r3
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.c.a(int, int):int");
        }

        static int a(SparseIntArray sparseIntArray, int i) {
            int size = sparseIntArray.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (sparseIntArray.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i4);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int d(int r7, int r8) {
            /*
                r6 = this;
                boolean r0 = r6.f3047d
                r1 = 0
                if (r0 == 0) goto L24
                android.util.SparseIntArray r0 = r6.f3045b
                int r0 = a(r0, r7)
                r2 = -1
                if (r0 == r2) goto L24
                android.util.SparseIntArray r2 = r6.f3045b
                int r2 = r2.get(r0)
                int r3 = r0 + 1
                int r4 = r6.b(r0, r8)
                int r0 = r6.a(r0)
                int r4 = r4 + r0
                if (r4 != r8) goto L27
                int r2 = r2 + 1
                goto L26
            L24:
                r2 = 0
                r3 = 0
            L26:
                r4 = 0
            L27:
                int r0 = r6.a(r7)
            L2b:
                if (r3 >= r7) goto L40
                int r5 = r6.a(r3)
                int r4 = r4 + r5
                if (r4 != r8) goto L38
                int r2 = r2 + 1
                r4 = 0
                goto L3d
            L38:
                if (r4 <= r8) goto L3d
                int r2 = r2 + 1
                r4 = r5
            L3d:
                int r3 = r3 + 1
                goto L2b
            L40:
                int r4 = r4 + r0
                if (r4 <= r8) goto L45
                int r2 = r2 + 1
            L45:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.c.d(int, int):int");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d8, code lost:
    
        if (r13 == (r2 > r15)) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0109  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View a(android.view.View r23, int r24, androidx.recyclerview.widget.RecyclerView.p r25, androidx.recyclerview.widget.RecyclerView.u r26) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.a(android.view.View, int, androidx.recyclerview.widget.RecyclerView$p, androidx.recyclerview.widget.RecyclerView$u):android.view.View");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.i
    public boolean g_() {
        return this.n == null && !this.f3038a;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.i
    public int b(RecyclerView.u uVar) {
        if (this.z) {
            return i(uVar);
        }
        return super.b(uVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.i
    public int c(RecyclerView.u uVar) {
        if (this.z) {
            return i(uVar);
        }
        return super.c(uVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.i
    public int d(RecyclerView.u uVar) {
        if (this.z) {
            return j(uVar);
        }
        return super.d(uVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.i
    public int e(RecyclerView.u uVar) {
        if (this.z) {
            return j(uVar);
        }
        return super.e(uVar);
    }

    private int i(RecyclerView.u uVar) {
        if (y() != 0 && uVar.e() != 0) {
            j();
            View viewA = a(!l(), true);
            View viewB = b(!l(), true);
            if (viewA != null && viewB != null) {
                if (!l()) {
                    return this.g.c(uVar.e() - 1, this.f3039b) + 1;
                }
                int iB = this.j.b(viewB) - this.j.a(viewA);
                int iC = this.g.c(d(viewA), this.f3039b);
                return (int) ((iB / ((this.g.c(d(viewB), this.f3039b) - iC) + 1)) * (this.g.c(uVar.e() - 1, this.f3039b) + 1));
            }
        }
        return 0;
    }

    private int j(RecyclerView.u uVar) {
        int iMax;
        if (y() != 0 && uVar.e() != 0) {
            j();
            boolean zL = l();
            View viewA = a(!zL, true);
            View viewB = b(!zL, true);
            if (viewA != null && viewB != null) {
                int iC = this.g.c(d(viewA), this.f3039b);
                int iC2 = this.g.c(d(viewB), this.f3039b);
                int iMin = Math.min(iC, iC2);
                int iMax2 = Math.max(iC, iC2);
                int iC3 = this.g.c(uVar.e() - 1, this.f3039b) + 1;
                if (this.k) {
                    iMax = Math.max(0, (iC3 - iMax2) - 1);
                } else {
                    iMax = Math.max(0, iMin);
                }
                if (!zL) {
                    return iMax;
                }
                return Math.round((iMax * (Math.abs(this.j.b(viewB) - this.j.a(viewA)) / ((this.g.c(d(viewB), this.f3039b) - this.g.c(d(viewA), this.f3039b)) + 1))) + (this.j.c() - this.j.a(viewA)));
            }
        }
        return 0;
    }

    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int a(int i) {
            return 1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int a(int i, int i2) {
            return i % i2;
        }
    }

    public static class b extends RecyclerView.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3043b;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3042a = -1;
            this.f3043b = 0;
        }

        public b(int i, int i2) {
            super(i, i2);
            this.f3042a = -1;
            this.f3043b = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3042a = -1;
            this.f3043b = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3042a = -1;
            this.f3043b = 0;
        }

        public int a() {
            return this.f3042a;
        }

        public int b() {
            return this.f3043b;
        }
    }
}
