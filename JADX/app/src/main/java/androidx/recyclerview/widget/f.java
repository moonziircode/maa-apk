package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ThreadLocal<f> f3206a = new ThreadLocal<>();
    static Comparator<b> e = new Comparator<b>() { // from class: androidx.recyclerview.widget.f.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            if ((bVar.f3217d == null) != (bVar2.f3217d == null)) {
                return bVar.f3217d == null ? 1 : -1;
            }
            if (bVar.f3214a != bVar2.f3214a) {
                return bVar.f3214a ? -1 : 1;
            }
            int i = bVar2.f3215b - bVar.f3215b;
            if (i != 0) {
                return i;
            }
            int i2 = bVar.f3216c - bVar2.f3216c;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f3208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f3209d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<RecyclerView> f3207b = new ArrayList<>();
    private ArrayList<b> f = new ArrayList<>();

    f() {
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3215b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3216c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f3217d;
        public int e;

        b() {
        }

        public void a() {
            this.f3214a = false;
            this.f3215b = 0;
            this.f3216c = 0;
            this.f3217d = null;
            this.e = 0;
        }
    }

    static class a implements RecyclerView.i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f3212c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f3213d;

        a() {
        }

        void a(int i, int i2) {
            this.f3210a = i;
            this.f3211b = i2;
        }

        void a(RecyclerView recyclerView, boolean z) {
            this.f3213d = 0;
            int[] iArr = this.f3212c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.i iVar = recyclerView.n;
            if (recyclerView.m == null || iVar == null || !iVar.r()) {
                return;
            }
            if (z) {
                if (!recyclerView.f.d()) {
                    iVar.a(recyclerView.m.getItemCount(), this);
                }
            } else if (!recyclerView.v()) {
                iVar.a(this.f3210a, this.f3211b, recyclerView.D, this);
            }
            if (this.f3213d > iVar.x) {
                iVar.x = this.f3213d;
                iVar.y = z;
                recyclerView.e.b();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i.a
        public void b(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.f3213d * 2;
            int[] iArr = this.f3212c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f3212c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i3 >= iArr.length) {
                int[] iArr3 = new int[i3 * 2];
                this.f3212c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f3212c;
            iArr4[i3] = i;
            iArr4[i3 + 1] = i2;
            this.f3213d++;
        }

        boolean a(int i) {
            if (this.f3212c != null) {
                int i2 = this.f3213d * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f3212c[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        void a() {
            int[] iArr = this.f3212c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f3213d = 0;
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f3207b.add(recyclerView);
    }

    public void b(RecyclerView recyclerView) {
        this.f3207b.remove(recyclerView);
    }

    void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f3208c == 0) {
            this.f3208c = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.C.a(i, i2);
    }

    private void a() {
        b bVar;
        int size = this.f3207b.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.f3207b.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.C.a(recyclerView, false);
                i += recyclerView.C.f3213d;
            }
        }
        this.f.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.f3207b.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                a aVar = recyclerView2.C;
                int iAbs = Math.abs(aVar.f3210a) + Math.abs(aVar.f3211b);
                for (int i5 = 0; i5 < aVar.f3213d * 2; i5 += 2) {
                    if (i3 >= this.f.size()) {
                        bVar = new b();
                        this.f.add(bVar);
                    } else {
                        bVar = this.f.get(i3);
                    }
                    int i6 = aVar.f3212c[i5 + 1];
                    bVar.f3214a = i6 <= iAbs;
                    bVar.f3215b = iAbs;
                    bVar.f3216c = i6;
                    bVar.f3217d = recyclerView2;
                    bVar.e = aVar.f3212c[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.f, e);
    }

    static boolean a(RecyclerView recyclerView, int i) {
        int iC = recyclerView.g.c();
        for (int i2 = 0; i2 < iC; i2++) {
            RecyclerView.x xVarE = RecyclerView.e(recyclerView.g.d(i2));
            if (xVarE.mPosition == i && !xVarE.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    private RecyclerView.x a(RecyclerView recyclerView, int i, long j) {
        if (a(recyclerView, i)) {
            return null;
        }
        RecyclerView.p pVar = recyclerView.e;
        try {
            recyclerView.l();
            RecyclerView.x xVarA = pVar.a(i, false, j);
            if (xVarA != null) {
                if (xVarA.isBound() && !xVarA.isInvalid()) {
                    pVar.a(xVarA.itemView);
                } else {
                    pVar.a(xVarA, false);
                }
            }
            return xVarA;
        } finally {
            recyclerView.b(false);
        }
    }

    private void a(RecyclerView recyclerView, long j) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.x && recyclerView.g.c() != 0) {
            recyclerView.c();
        }
        a aVar = recyclerView.C;
        aVar.a(recyclerView, true);
        if (aVar.f3213d != 0) {
            try {
                androidx.core.c.j.a("RV Nested Prefetch");
                recyclerView.D.a(recyclerView.m);
                for (int i = 0; i < aVar.f3213d * 2; i += 2) {
                    a(recyclerView, aVar.f3212c[i], j);
                }
            } finally {
                androidx.core.c.j.a();
            }
        }
    }

    private void a(b bVar, long j) {
        RecyclerView.x xVarA = a(bVar.f3217d, bVar.e, bVar.f3214a ? Long.MAX_VALUE : j);
        if (xVarA == null || xVarA.mNestedRecyclerView == null || !xVarA.isBound() || xVarA.isInvalid()) {
            return;
        }
        a(xVarA.mNestedRecyclerView.get(), j);
    }

    private void b(long j) {
        for (int i = 0; i < this.f.size(); i++) {
            b bVar = this.f.get(i);
            if (bVar.f3217d == null) {
                return;
            }
            a(bVar, j);
            bVar.a();
        }
    }

    void a(long j) {
        a();
        b(j);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            androidx.core.c.j.a("RV Prefetch");
            if (!this.f3207b.isEmpty()) {
                int size = this.f3207b.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.f3207b.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    a(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f3209d);
                }
            }
        } finally {
            this.f3208c = 0L;
            androidx.core.c.j.a();
        }
    }
}
