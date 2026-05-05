package androidx.constraintlayout.a.a;

import androidx.constraintlayout.a.a.e;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1756d;
    private ArrayList<a> e = new ArrayList<>();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f1757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f1758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e.b f1760d;
        private int e;

        public a(e eVar) {
            this.f1757a = eVar;
            this.f1758b = eVar.g();
            this.f1759c = eVar.e();
            this.f1760d = eVar.f();
            this.e = eVar.h();
        }

        public void a(f fVar) {
            e eVarA = fVar.a(this.f1757a.d());
            this.f1757a = eVarA;
            if (eVarA != null) {
                this.f1758b = eVarA.g();
                this.f1759c = this.f1757a.e();
                this.f1760d = this.f1757a.f();
                this.e = this.f1757a.h();
                return;
            }
            this.f1758b = null;
            this.f1759c = 0;
            this.f1760d = e.b.STRONG;
            this.e = 0;
        }

        public void b(f fVar) {
            fVar.a(this.f1757a.d()).a(this.f1758b, this.f1759c, this.f1760d, this.e);
        }
    }

    public p(f fVar) {
        this.f1753a = fVar.n();
        this.f1754b = fVar.o();
        this.f1755c = fVar.p();
        this.f1756d = fVar.r();
        ArrayList<e> arrayListC = fVar.C();
        int size = arrayListC.size();
        for (int i = 0; i < size; i++) {
            this.e.add(new a(arrayListC.get(i)));
        }
    }

    public void a(f fVar) {
        this.f1753a = fVar.n();
        this.f1754b = fVar.o();
        this.f1755c = fVar.p();
        this.f1756d = fVar.r();
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            this.e.get(i).a(fVar);
        }
    }

    public void b(f fVar) {
        fVar.h(this.f1753a);
        fVar.i(this.f1754b);
        fVar.j(this.f1755c);
        fVar.k(this.f1756d);
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            this.e.get(i).b(fVar);
        }
    }
}
