package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC0077b f3154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f3155b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<View> f3156c = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    interface InterfaceC0077b {
        int a();

        int a(View view);

        void a(int i);

        void a(View view, int i);

        void a(View view, int i, ViewGroup.LayoutParams layoutParams);

        View b(int i);

        RecyclerView.x b(View view);

        void b();

        void c(int i);

        void c(View view);

        void d(View view);
    }

    b(InterfaceC0077b interfaceC0077b) {
        this.f3154a = interfaceC0077b;
    }

    private void g(View view) {
        this.f3156c.add(view);
        this.f3154a.c(view);
    }

    private boolean h(View view) {
        if (!this.f3156c.remove(view)) {
            return false;
        }
        this.f3154a.d(view);
        return true;
    }

    void a(View view, boolean z) {
        a(view, -1, z);
    }

    void a(View view, int i, boolean z) {
        int iF;
        if (i < 0) {
            iF = this.f3154a.a();
        } else {
            iF = f(i);
        }
        this.f3155b.a(iF, z);
        if (z) {
            g(view);
        }
        this.f3154a.a(view, iF);
    }

    private int f(int i) {
        if (i < 0) {
            return -1;
        }
        int iA = this.f3154a.a();
        int i2 = i;
        while (i2 < iA) {
            int iE = i - (i2 - this.f3155b.e(i2));
            if (iE == 0) {
                while (this.f3155b.c(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iE;
        }
        return -1;
    }

    void a(View view) {
        int iA = this.f3154a.a(view);
        if (iA < 0) {
            return;
        }
        if (this.f3155b.d(iA)) {
            h(view);
        }
        this.f3154a.a(iA);
    }

    void a(int i) {
        int iF = f(i);
        View viewB = this.f3154a.b(iF);
        if (viewB == null) {
            return;
        }
        if (this.f3155b.d(iF)) {
            h(viewB);
        }
        this.f3154a.a(iF);
    }

    View b(int i) {
        return this.f3154a.b(f(i));
    }

    void a() {
        this.f3155b.a();
        for (int size = this.f3156c.size() - 1; size >= 0; size--) {
            this.f3154a.d(this.f3156c.get(size));
            this.f3156c.remove(size);
        }
        this.f3154a.b();
    }

    View c(int i) {
        int size = this.f3156c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f3156c.get(i2);
            RecyclerView.x xVarB = this.f3154a.b(view);
            if (xVarB.getLayoutPosition() == i && !xVarB.isInvalid() && !xVarB.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    void a(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iF;
        if (i < 0) {
            iF = this.f3154a.a();
        } else {
            iF = f(i);
        }
        this.f3155b.a(iF, z);
        if (z) {
            g(view);
        }
        this.f3154a.a(view, iF, layoutParams);
    }

    int b() {
        return this.f3154a.a() - this.f3156c.size();
    }

    int c() {
        return this.f3154a.a();
    }

    View d(int i) {
        return this.f3154a.b(i);
    }

    void e(int i) {
        int iF = f(i);
        this.f3155b.d(iF);
        this.f3154a.c(iF);
    }

    int b(View view) {
        int iA = this.f3154a.a(view);
        if (iA == -1 || this.f3155b.c(iA)) {
            return -1;
        }
        return iA - this.f3155b.e(iA);
    }

    boolean c(View view) {
        return this.f3156c.contains(view);
    }

    void d(View view) {
        int iA = this.f3154a.a(view);
        if (iA < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        this.f3155b.a(iA);
        g(view);
    }

    void e(View view) {
        int iA = this.f3154a.a(view);
        if (iA < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (!this.f3155b.c(iA)) {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
        this.f3155b.b(iA);
        h(view);
    }

    public String toString() {
        return this.f3155b.toString() + ", hidden list:" + this.f3156c.size();
    }

    boolean f(View view) {
        int iA = this.f3154a.a(view);
        if (iA == -1) {
            h(view);
            return true;
        }
        if (!this.f3155b.c(iA)) {
            return false;
        }
        this.f3155b.d(iA);
        h(view);
        this.f3154a.a(iA);
        return true;
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f3157a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f3158b;

        a() {
        }

        void a(int i) {
            if (i >= 64) {
                b();
                this.f3158b.a(i - 64);
            } else {
                this.f3157a |= 1 << i;
            }
        }

        private void b() {
            if (this.f3158b == null) {
                this.f3158b = new a();
            }
        }

        void b(int i) {
            if (i >= 64) {
                a aVar = this.f3158b;
                if (aVar != null) {
                    aVar.b(i - 64);
                    return;
                }
                return;
            }
            this.f3157a &= ~(1 << i);
        }

        boolean c(int i) {
            if (i < 64) {
                return (this.f3157a & (1 << i)) != 0;
            }
            b();
            return this.f3158b.c(i - 64);
        }

        void a() {
            this.f3157a = 0L;
            a aVar = this.f3158b;
            if (aVar != null) {
                aVar.a();
            }
        }

        void a(int i, boolean z) {
            if (i >= 64) {
                b();
                this.f3158b.a(i - 64, z);
                return;
            }
            long j = this.f3157a;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.f3157a = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                a(i);
            } else {
                b(i);
            }
            if (z2 || this.f3158b != null) {
                b();
                this.f3158b.a(0, z2);
            }
        }

        boolean d(int i) {
            if (i >= 64) {
                b();
                return this.f3158b.d(i - 64);
            }
            long j = 1 << i;
            long j2 = this.f3157a;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (~j);
            this.f3157a = j3;
            long j4 = j - 1;
            this.f3157a = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            a aVar = this.f3158b;
            if (aVar != null) {
                if (aVar.c(0)) {
                    a(63);
                }
                this.f3158b.d(0);
            }
            return z;
        }

        int e(int i) {
            a aVar = this.f3158b;
            if (aVar == null) {
                if (i >= 64) {
                    return Long.bitCount(this.f3157a);
                }
                return Long.bitCount(this.f3157a & ((1 << i) - 1));
            }
            if (i < 64) {
                return Long.bitCount(this.f3157a & ((1 << i) - 1));
            }
            return aVar.e(i - 64) + Long.bitCount(this.f3157a);
        }

        public String toString() {
            if (this.f3158b == null) {
                return Long.toBinaryString(this.f3157a);
            }
            return this.f3158b.toString() + "xx" + Long.toBinaryString(this.f3157a);
        }
    }
}
