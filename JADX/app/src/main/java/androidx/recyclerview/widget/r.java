package androidx.recyclerview.widget;

import androidx.core.f.e;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.b.g<RecyclerView.x, a> f3249a = new androidx.b.g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.b.d<RecyclerView.x> f3250b = new androidx.b.d<>();

    interface b {
        void a(RecyclerView.x xVar);

        void a(RecyclerView.x xVar, RecyclerView.f.c cVar, RecyclerView.f.c cVar2);

        void b(RecyclerView.x xVar, RecyclerView.f.c cVar, RecyclerView.f.c cVar2);

        void c(RecyclerView.x xVar, RecyclerView.f.c cVar, RecyclerView.f.c cVar2);
    }

    r() {
    }

    void a() {
        this.f3249a.clear();
        this.f3250b.d();
    }

    void a(RecyclerView.x xVar, RecyclerView.f.c cVar) {
        a aVarA = this.f3249a.get(xVar);
        if (aVarA == null) {
            aVarA = a.a();
            this.f3249a.put(xVar, aVarA);
        }
        aVarA.f3253b = cVar;
        aVarA.f3252a |= 4;
    }

    boolean a(RecyclerView.x xVar) {
        a aVar = this.f3249a.get(xVar);
        return (aVar == null || (aVar.f3252a & 1) == 0) ? false : true;
    }

    RecyclerView.f.c b(RecyclerView.x xVar) {
        return a(xVar, 4);
    }

    RecyclerView.f.c c(RecyclerView.x xVar) {
        return a(xVar, 8);
    }

    private RecyclerView.f.c a(RecyclerView.x xVar, int i) {
        a aVarC;
        RecyclerView.f.c cVar;
        int iA = this.f3249a.a(xVar);
        if (iA < 0 || (aVarC = this.f3249a.c(iA)) == null || (aVarC.f3252a & i) == 0) {
            return null;
        }
        aVarC.f3252a &= ~i;
        if (i == 4) {
            cVar = aVarC.f3253b;
        } else if (i == 8) {
            cVar = aVarC.f3254c;
        } else {
            throw new IllegalArgumentException("Must provide flag PRE or POST");
        }
        if ((aVarC.f3252a & 12) == 0) {
            this.f3249a.d(iA);
            a.a(aVarC);
        }
        return cVar;
    }

    void a(long j, RecyclerView.x xVar) {
        this.f3250b.b(j, xVar);
    }

    void b(RecyclerView.x xVar, RecyclerView.f.c cVar) {
        a aVarA = this.f3249a.get(xVar);
        if (aVarA == null) {
            aVarA = a.a();
            this.f3249a.put(xVar, aVarA);
        }
        aVarA.f3252a |= 2;
        aVarA.f3253b = cVar;
    }

    boolean d(RecyclerView.x xVar) {
        a aVar = this.f3249a.get(xVar);
        return (aVar == null || (aVar.f3252a & 4) == 0) ? false : true;
    }

    RecyclerView.x a(long j) {
        return this.f3250b.a(j);
    }

    void c(RecyclerView.x xVar, RecyclerView.f.c cVar) {
        a aVarA = this.f3249a.get(xVar);
        if (aVarA == null) {
            aVarA = a.a();
            this.f3249a.put(xVar, aVarA);
        }
        aVarA.f3254c = cVar;
        aVarA.f3252a |= 8;
    }

    void e(RecyclerView.x xVar) {
        a aVarA = this.f3249a.get(xVar);
        if (aVarA == null) {
            aVarA = a.a();
            this.f3249a.put(xVar, aVarA);
        }
        aVarA.f3252a |= 1;
    }

    void f(RecyclerView.x xVar) {
        a aVar = this.f3249a.get(xVar);
        if (aVar == null) {
            return;
        }
        aVar.f3252a &= -2;
    }

    void a(b bVar) {
        for (int size = this.f3249a.size() - 1; size >= 0; size--) {
            RecyclerView.x xVarB = this.f3249a.b(size);
            a aVarD = this.f3249a.d(size);
            if ((aVarD.f3252a & 3) == 3) {
                bVar.a(xVarB);
            } else if ((aVarD.f3252a & 1) != 0) {
                if (aVarD.f3253b == null) {
                    bVar.a(xVarB);
                } else {
                    bVar.a(xVarB, aVarD.f3253b, aVarD.f3254c);
                }
            } else if ((aVarD.f3252a & 14) == 14) {
                bVar.b(xVarB, aVarD.f3253b, aVarD.f3254c);
            } else if ((aVarD.f3252a & 12) == 12) {
                bVar.c(xVarB, aVarD.f3253b, aVarD.f3254c);
            } else if ((aVarD.f3252a & 4) != 0) {
                bVar.a(xVarB, aVarD.f3253b, null);
            } else if ((aVarD.f3252a & 8) != 0) {
                bVar.b(xVarB, aVarD.f3253b, aVarD.f3254c);
            } else {
                int i = aVarD.f3252a;
            }
            a.a(aVarD);
        }
    }

    void g(RecyclerView.x xVar) {
        int iB = this.f3250b.b() - 1;
        while (true) {
            if (iB < 0) {
                break;
            }
            if (xVar == this.f3250b.c(iB)) {
                this.f3250b.a(iB);
                break;
            }
            iB--;
        }
        a aVarRemove = this.f3249a.remove(xVar);
        if (aVarRemove != null) {
            a.a(aVarRemove);
        }
    }

    void b() {
        a.b();
    }

    public void h(RecyclerView.x xVar) {
        f(xVar);
    }

    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static e.a<a> f3251d = new e.b(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.f.c f3253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RecyclerView.f.c f3254c;

        private a() {
        }

        static a a() {
            a aVarA = f3251d.a();
            return aVarA == null ? new a() : aVarA;
        }

        static void a(a aVar) {
            aVar.f3252a = 0;
            aVar.f3253b = null;
            aVar.f3254c = null;
            f3251d.a(aVar);
        }

        static void b() {
            while (f3251d.a() != null) {
            }
        }
    }
}
