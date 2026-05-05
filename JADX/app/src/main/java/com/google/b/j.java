package com.google.b;

import com.google.b.bv;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class j implements bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f9069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9072d = 0;

    public static j a(i iVar) {
        if (iVar.f9068d != null) {
            return iVar.f9068d;
        }
        return new j(iVar);
    }

    private j(i iVar) {
        i iVar2 = (i) aa.a(iVar, "input");
        this.f9069a = iVar2;
        iVar2.f9068d = this;
    }

    @Override // com.google.b.bh
    public int a() throws IOException {
        int i = this.f9072d;
        if (i != 0) {
            this.f9070b = i;
            this.f9072d = 0;
        } else {
            this.f9070b = this.f9069a.a();
        }
        int i2 = this.f9070b;
        return (i2 == 0 || i2 == this.f9071c) ? Reader.READ_DONE : bv.b(i2);
    }

    @Override // com.google.b.bh
    public int b() {
        return this.f9070b;
    }

    @Override // com.google.b.bh
    public boolean c() throws IOException {
        int i;
        if (this.f9069a.t() || (i = this.f9070b) == this.f9071c) {
            return false;
        }
        return this.f9069a.b(i);
    }

    private void a(int i) throws IOException {
        if (bv.a(this.f9070b) != i) {
            throw ab.f();
        }
    }

    @Override // com.google.b.bh
    public double d() throws IOException {
        a(1);
        return this.f9069a.b();
    }

    @Override // com.google.b.bh
    public float e() throws IOException {
        a(5);
        return this.f9069a.c();
    }

    @Override // com.google.b.bh
    public long f() throws IOException {
        a(0);
        return this.f9069a.d();
    }

    @Override // com.google.b.bh
    public long g() throws IOException {
        a(0);
        return this.f9069a.e();
    }

    @Override // com.google.b.bh
    public int h() throws IOException {
        a(0);
        return this.f9069a.f();
    }

    @Override // com.google.b.bh
    public long i() throws IOException {
        a(1);
        return this.f9069a.g();
    }

    @Override // com.google.b.bh
    public int j() throws IOException {
        a(5);
        return this.f9069a.h();
    }

    @Override // com.google.b.bh
    public boolean k() throws IOException {
        a(0);
        return this.f9069a.i();
    }

    @Override // com.google.b.bh
    public String l() throws IOException {
        a(2);
        return this.f9069a.j();
    }

    @Override // com.google.b.bh
    public String m() throws IOException {
        a(2);
        return this.f9069a.k();
    }

    @Override // com.google.b.bh
    public <T> T a(Class<T> cls, p pVar) throws IOException {
        a(2);
        return (T) c(bd.a().a((Class) cls), pVar);
    }

    @Override // com.google.b.bh
    public <T> T a(bi<T> biVar, p pVar) throws IOException {
        a(2);
        return (T) c(biVar, pVar);
    }

    @Override // com.google.b.bh
    public <T> T b(Class<T> cls, p pVar) throws IOException {
        a(3);
        return (T) d(bd.a().a((Class) cls), pVar);
    }

    @Override // com.google.b.bh
    public <T> T b(bi<T> biVar, p pVar) throws IOException {
        a(3);
        return (T) d(biVar, pVar);
    }

    private <T> T c(bi<T> biVar, p pVar) throws IOException {
        int iM = this.f9069a.m();
        if (this.f9069a.f9065a >= this.f9069a.f9066b) {
            throw ab.g();
        }
        int iC = this.f9069a.c(iM);
        T tA = biVar.a();
        this.f9069a.f9065a++;
        biVar.a(tA, this, pVar);
        biVar.c(tA);
        this.f9069a.a(0);
        i iVar = this.f9069a;
        iVar.f9065a--;
        this.f9069a.d(iC);
        return tA;
    }

    private <T> T d(bi<T> biVar, p pVar) throws IOException {
        int i = this.f9071c;
        this.f9071c = bv.a(bv.b(this.f9070b), 4);
        try {
            T tA = biVar.a();
            biVar.a(tA, this, pVar);
            biVar.c(tA);
            if (this.f9070b == this.f9071c) {
                return tA;
            }
            throw ab.h();
        } finally {
            this.f9071c = i;
        }
    }

    @Override // com.google.b.bh
    public h n() throws IOException {
        a(2);
        return this.f9069a.l();
    }

    @Override // com.google.b.bh
    public int o() throws IOException {
        a(0);
        return this.f9069a.m();
    }

    @Override // com.google.b.bh
    public int p() throws IOException {
        a(0);
        return this.f9069a.n();
    }

    @Override // com.google.b.bh
    public int q() throws IOException {
        a(5);
        return this.f9069a.o();
    }

    @Override // com.google.b.bh
    public long r() throws IOException {
        a(1);
        return this.f9069a.p();
    }

    @Override // com.google.b.bh
    public int s() throws IOException {
        a(0);
        return this.f9069a.q();
    }

    @Override // com.google.b.bh
    public long t() throws IOException {
        a(0);
        return this.f9069a.r();
    }

    @Override // com.google.b.bh
    public void a(List<Double> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof m) {
            m mVar = (m) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 1) {
                do {
                    mVar.a(this.f9069a.b());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            if (iA3 == 2) {
                int iM = this.f9069a.m();
                b(iM);
                int iU = this.f9069a.u() + iM;
                do {
                    mVar.a(this.f9069a.b());
                } while (this.f9069a.u() < iU);
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 1) {
            do {
                list.add(Double.valueOf(this.f9069a.b()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        if (iA4 == 2) {
            int iM2 = this.f9069a.m();
            b(iM2);
            int iU2 = this.f9069a.u() + iM2;
            do {
                list.add(Double.valueOf(this.f9069a.b()));
            } while (this.f9069a.u() < iU2);
            return;
        }
        throw ab.f();
    }

    @Override // com.google.b.bh
    public void b(List<Float> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof w) {
            w wVar = (w) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 2) {
                int iM = this.f9069a.m();
                c(iM);
                int iU = this.f9069a.u() + iM;
                do {
                    wVar.a(this.f9069a.c());
                } while (this.f9069a.u() < iU);
                return;
            }
            if (iA3 == 5) {
                do {
                    wVar.a(this.f9069a.c());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 2) {
            int iM2 = this.f9069a.m();
            c(iM2);
            int iU2 = this.f9069a.u() + iM2;
            do {
                list.add(Float.valueOf(this.f9069a.c()));
            } while (this.f9069a.u() < iU2);
            return;
        }
        if (iA4 == 5) {
            do {
                list.add(Float.valueOf(this.f9069a.c()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        throw ab.f();
    }

    @Override // com.google.b.bh
    public void c(List<Long> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof ai) {
            ai aiVar = (ai) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 0) {
                do {
                    aiVar.a(this.f9069a.d());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            if (iA3 == 2) {
                int iU = this.f9069a.u() + this.f9069a.m();
                do {
                    aiVar.a(this.f9069a.d());
                } while (this.f9069a.u() < iU);
                d(iU);
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 0) {
            do {
                list.add(Long.valueOf(this.f9069a.d()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        if (iA4 == 2) {
            int iU2 = this.f9069a.u() + this.f9069a.m();
            do {
                list.add(Long.valueOf(this.f9069a.d()));
            } while (this.f9069a.u() < iU2);
            d(iU2);
            return;
        }
        throw ab.f();
    }

    @Override // com.google.b.bh
    public void d(List<Long> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof ai) {
            ai aiVar = (ai) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 0) {
                do {
                    aiVar.a(this.f9069a.e());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            if (iA3 == 2) {
                int iU = this.f9069a.u() + this.f9069a.m();
                do {
                    aiVar.a(this.f9069a.e());
                } while (this.f9069a.u() < iU);
                d(iU);
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 0) {
            do {
                list.add(Long.valueOf(this.f9069a.e()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        if (iA4 == 2) {
            int iU2 = this.f9069a.u() + this.f9069a.m();
            do {
                list.add(Long.valueOf(this.f9069a.e()));
            } while (this.f9069a.u() < iU2);
            d(iU2);
            return;
        }
        throw ab.f();
    }

    @Override // com.google.b.bh
    public void e(List<Integer> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof z) {
            z zVar = (z) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 0) {
                do {
                    zVar.d(this.f9069a.f());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            if (iA3 == 2) {
                int iU = this.f9069a.u() + this.f9069a.m();
                do {
                    zVar.d(this.f9069a.f());
                } while (this.f9069a.u() < iU);
                d(iU);
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 0) {
            do {
                list.add(Integer.valueOf(this.f9069a.f()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        if (iA4 == 2) {
            int iU2 = this.f9069a.u() + this.f9069a.m();
            do {
                list.add(Integer.valueOf(this.f9069a.f()));
            } while (this.f9069a.u() < iU2);
            d(iU2);
            return;
        }
        throw ab.f();
    }

    @Override // com.google.b.bh
    public void f(List<Long> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof ai) {
            ai aiVar = (ai) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 1) {
                do {
                    aiVar.a(this.f9069a.g());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            if (iA3 == 2) {
                int iM = this.f9069a.m();
                b(iM);
                int iU = this.f9069a.u() + iM;
                do {
                    aiVar.a(this.f9069a.g());
                } while (this.f9069a.u() < iU);
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 1) {
            do {
                list.add(Long.valueOf(this.f9069a.g()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        if (iA4 == 2) {
            int iM2 = this.f9069a.m();
            b(iM2);
            int iU2 = this.f9069a.u() + iM2;
            do {
                list.add(Long.valueOf(this.f9069a.g()));
            } while (this.f9069a.u() < iU2);
            return;
        }
        throw ab.f();
    }

    @Override // com.google.b.bh
    public void g(List<Integer> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof z) {
            z zVar = (z) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 2) {
                int iM = this.f9069a.m();
                c(iM);
                int iU = this.f9069a.u() + iM;
                do {
                    zVar.d(this.f9069a.h());
                } while (this.f9069a.u() < iU);
                return;
            }
            if (iA3 == 5) {
                do {
                    zVar.d(this.f9069a.h());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 2) {
            int iM2 = this.f9069a.m();
            c(iM2);
            int iU2 = this.f9069a.u() + iM2;
            do {
                list.add(Integer.valueOf(this.f9069a.h()));
            } while (this.f9069a.u() < iU2);
            return;
        }
        if (iA4 == 5) {
            do {
                list.add(Integer.valueOf(this.f9069a.h()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        throw ab.f();
    }

    @Override // com.google.b.bh
    public void h(List<Boolean> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof f) {
            f fVar = (f) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 0) {
                do {
                    fVar.a(this.f9069a.i());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            if (iA3 == 2) {
                int iU = this.f9069a.u() + this.f9069a.m();
                do {
                    fVar.a(this.f9069a.i());
                } while (this.f9069a.u() < iU);
                d(iU);
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 0) {
            do {
                list.add(Boolean.valueOf(this.f9069a.i()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        if (iA4 == 2) {
            int iU2 = this.f9069a.u() + this.f9069a.m();
            do {
                list.add(Boolean.valueOf(this.f9069a.i()));
            } while (this.f9069a.u() < iU2);
            d(iU2);
            return;
        }
        throw ab.f();
    }

    @Override // com.google.b.bh
    public void i(List<String> list) throws IOException {
        a(list, false);
    }

    @Override // com.google.b.bh
    public void j(List<String> list) throws IOException {
        a(list, true);
    }

    public void a(List<String> list, boolean z) throws IOException {
        int iA;
        int iA2;
        if (bv.a(this.f9070b) != 2) {
            throw ab.f();
        }
        if ((list instanceof ag) && !z) {
            ag agVar = (ag) list;
            do {
                agVar.a(n());
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA2 = this.f9069a.a();
                }
            } while (iA2 == this.f9070b);
            this.f9072d = iA2;
            return;
        }
        do {
            list.add(z ? m() : l());
            if (this.f9069a.t()) {
                return;
            } else {
                iA = this.f9069a.a();
            }
        } while (iA == this.f9070b);
        this.f9072d = iA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.b.bh
    public <T> void a(List<T> list, bi<T> biVar, p pVar) throws IOException {
        int iA;
        if (bv.a(this.f9070b) != 2) {
            throw ab.f();
        }
        int i = this.f9070b;
        do {
            list.add(c(biVar, pVar));
            if (this.f9069a.t() || this.f9072d != 0) {
                return;
            } else {
                iA = this.f9069a.a();
            }
        } while (iA == i);
        this.f9072d = iA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.b.bh
    public <T> void b(List<T> list, bi<T> biVar, p pVar) throws IOException {
        int iA;
        if (bv.a(this.f9070b) != 3) {
            throw ab.f();
        }
        int i = this.f9070b;
        do {
            list.add(d(biVar, pVar));
            if (this.f9069a.t() || this.f9072d != 0) {
                return;
            } else {
                iA = this.f9069a.a();
            }
        } while (iA == i);
        this.f9072d = iA;
    }

    @Override // com.google.b.bh
    public void k(List<h> list) throws IOException {
        int iA;
        if (bv.a(this.f9070b) != 2) {
            throw ab.f();
        }
        do {
            list.add(n());
            if (this.f9069a.t()) {
                return;
            } else {
                iA = this.f9069a.a();
            }
        } while (iA == this.f9070b);
        this.f9072d = iA;
    }

    @Override // com.google.b.bh
    public void l(List<Integer> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof z) {
            z zVar = (z) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 0) {
                do {
                    zVar.d(this.f9069a.m());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            if (iA3 == 2) {
                int iU = this.f9069a.u() + this.f9069a.m();
                do {
                    zVar.d(this.f9069a.m());
                } while (this.f9069a.u() < iU);
                d(iU);
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 0) {
            do {
                list.add(Integer.valueOf(this.f9069a.m()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        if (iA4 == 2) {
            int iU2 = this.f9069a.u() + this.f9069a.m();
            do {
                list.add(Integer.valueOf(this.f9069a.m()));
            } while (this.f9069a.u() < iU2);
            d(iU2);
            return;
        }
        throw ab.f();
    }

    @Override // com.google.b.bh
    public void m(List<Integer> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof z) {
            z zVar = (z) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 0) {
                do {
                    zVar.d(this.f9069a.n());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            if (iA3 == 2) {
                int iU = this.f9069a.u() + this.f9069a.m();
                do {
                    zVar.d(this.f9069a.n());
                } while (this.f9069a.u() < iU);
                d(iU);
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 0) {
            do {
                list.add(Integer.valueOf(this.f9069a.n()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        if (iA4 == 2) {
            int iU2 = this.f9069a.u() + this.f9069a.m();
            do {
                list.add(Integer.valueOf(this.f9069a.n()));
            } while (this.f9069a.u() < iU2);
            d(iU2);
            return;
        }
        throw ab.f();
    }

    @Override // com.google.b.bh
    public void n(List<Integer> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof z) {
            z zVar = (z) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 2) {
                int iM = this.f9069a.m();
                c(iM);
                int iU = this.f9069a.u() + iM;
                do {
                    zVar.d(this.f9069a.o());
                } while (this.f9069a.u() < iU);
                return;
            }
            if (iA3 == 5) {
                do {
                    zVar.d(this.f9069a.o());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 2) {
            int iM2 = this.f9069a.m();
            c(iM2);
            int iU2 = this.f9069a.u() + iM2;
            do {
                list.add(Integer.valueOf(this.f9069a.o()));
            } while (this.f9069a.u() < iU2);
            return;
        }
        if (iA4 == 5) {
            do {
                list.add(Integer.valueOf(this.f9069a.o()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        throw ab.f();
    }

    @Override // com.google.b.bh
    public void o(List<Long> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof ai) {
            ai aiVar = (ai) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 1) {
                do {
                    aiVar.a(this.f9069a.p());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            if (iA3 == 2) {
                int iM = this.f9069a.m();
                b(iM);
                int iU = this.f9069a.u() + iM;
                do {
                    aiVar.a(this.f9069a.p());
                } while (this.f9069a.u() < iU);
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 1) {
            do {
                list.add(Long.valueOf(this.f9069a.p()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        if (iA4 == 2) {
            int iM2 = this.f9069a.m();
            b(iM2);
            int iU2 = this.f9069a.u() + iM2;
            do {
                list.add(Long.valueOf(this.f9069a.p()));
            } while (this.f9069a.u() < iU2);
            return;
        }
        throw ab.f();
    }

    @Override // com.google.b.bh
    public void p(List<Integer> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof z) {
            z zVar = (z) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 0) {
                do {
                    zVar.d(this.f9069a.q());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            if (iA3 == 2) {
                int iU = this.f9069a.u() + this.f9069a.m();
                do {
                    zVar.d(this.f9069a.q());
                } while (this.f9069a.u() < iU);
                d(iU);
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 0) {
            do {
                list.add(Integer.valueOf(this.f9069a.q()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        if (iA4 == 2) {
            int iU2 = this.f9069a.u() + this.f9069a.m();
            do {
                list.add(Integer.valueOf(this.f9069a.q()));
            } while (this.f9069a.u() < iU2);
            d(iU2);
            return;
        }
        throw ab.f();
    }

    @Override // com.google.b.bh
    public void q(List<Long> list) throws IOException {
        int iA;
        int iA2;
        if (list instanceof ai) {
            ai aiVar = (ai) list;
            int iA3 = bv.a(this.f9070b);
            if (iA3 == 0) {
                do {
                    aiVar.a(this.f9069a.r());
                    if (this.f9069a.t()) {
                        return;
                    } else {
                        iA2 = this.f9069a.a();
                    }
                } while (iA2 == this.f9070b);
                this.f9072d = iA2;
                return;
            }
            if (iA3 == 2) {
                int iU = this.f9069a.u() + this.f9069a.m();
                do {
                    aiVar.a(this.f9069a.r());
                } while (this.f9069a.u() < iU);
                d(iU);
                return;
            }
            throw ab.f();
        }
        int iA4 = bv.a(this.f9070b);
        if (iA4 == 0) {
            do {
                list.add(Long.valueOf(this.f9069a.r()));
                if (this.f9069a.t()) {
                    return;
                } else {
                    iA = this.f9069a.a();
                }
            } while (iA == this.f9070b);
            this.f9072d = iA;
            return;
        }
        if (iA4 == 2) {
            int iU2 = this.f9069a.u() + this.f9069a.m();
            do {
                list.add(Long.valueOf(this.f9069a.r()));
            } while (this.f9069a.u() < iU2);
            d(iU2);
            return;
        }
        throw ab.f();
    }

    private void b(int i) throws IOException {
        if ((i & 7) != 0) {
            throw ab.h();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.b.bh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <K, V> void a(java.util.Map<K, V> r8, com.google.b.ak.a<K, V> r9, com.google.b.p r10) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 2
            r7.a(r0)
            com.google.b.i r1 = r7.f9069a
            int r1 = r1.m()
            com.google.b.i r2 = r7.f9069a
            int r1 = r2.c(r1)
            K r2 = r9.f8949b
            V r3 = r9.f8951d
        L14:
            int r4 = r7.a()     // Catch: java.lang.Throwable -> L65
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5c
            com.google.b.i r5 = r7.f9069a     // Catch: java.lang.Throwable -> L65
            boolean r5 = r5.t()     // Catch: java.lang.Throwable -> L65
            if (r5 == 0) goto L26
            goto L5c
        L26:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L47
            if (r4 == r0) goto L3a
            boolean r4 = r7.c()     // Catch: com.google.b.ab.a -> L4f java.lang.Throwable -> L65
            if (r4 == 0) goto L34
            goto L14
        L34:
            com.google.b.ab r4 = new com.google.b.ab     // Catch: com.google.b.ab.a -> L4f java.lang.Throwable -> L65
            r4.<init>(r6)     // Catch: com.google.b.ab.a -> L4f java.lang.Throwable -> L65
            throw r4     // Catch: com.google.b.ab.a -> L4f java.lang.Throwable -> L65
        L3a:
            com.google.b.bv$a r4 = r9.f8950c     // Catch: com.google.b.ab.a -> L4f java.lang.Throwable -> L65
            V r5 = r9.f8951d     // Catch: com.google.b.ab.a -> L4f java.lang.Throwable -> L65
            java.lang.Class r5 = r5.getClass()     // Catch: com.google.b.ab.a -> L4f java.lang.Throwable -> L65
            java.lang.Object r3 = r7.a(r4, r5, r10)     // Catch: com.google.b.ab.a -> L4f java.lang.Throwable -> L65
            goto L14
        L47:
            com.google.b.bv$a r4 = r9.f8948a     // Catch: com.google.b.ab.a -> L4f java.lang.Throwable -> L65
            r5 = 0
            java.lang.Object r2 = r7.a(r4, r5, r5)     // Catch: com.google.b.ab.a -> L4f java.lang.Throwable -> L65
            goto L14
        L4f:
            boolean r4 = r7.c()     // Catch: java.lang.Throwable -> L65
            if (r4 == 0) goto L56
            goto L14
        L56:
            com.google.b.ab r8 = new com.google.b.ab     // Catch: java.lang.Throwable -> L65
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L65
            throw r8     // Catch: java.lang.Throwable -> L65
        L5c:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L65
            com.google.b.i r8 = r7.f9069a
            r8.d(r1)
            return
        L65:
            r8 = move-exception
            com.google.b.i r9 = r7.f9069a
            r9.d(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.b.j.a(java.util.Map, com.google.b.ak$a, com.google.b.p):void");
    }

    /* JADX INFO: renamed from: com.google.b.j$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9073a;

        static {
            int[] iArr = new int[bv.a.values().length];
            f9073a = iArr;
            try {
                iArr[bv.a.h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9073a[bv.a.l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9073a[bv.a.f9031a.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9073a[bv.a.n.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9073a[bv.a.g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9073a[bv.a.f.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9073a[bv.a.f9032b.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9073a[bv.a.e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9073a[bv.a.f9033c.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9073a[bv.a.k.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9073a[bv.a.o.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9073a[bv.a.p.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9073a[bv.a.q.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9073a[bv.a.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f9073a[bv.a.i.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f9073a[bv.a.m.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f9073a[bv.a.f9034d.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private Object a(bv.a aVar, Class<?> cls, p pVar) throws IOException {
        switch (AnonymousClass1.f9073a[aVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(k());
            case 2:
                return n();
            case 3:
                return Double.valueOf(d());
            case 4:
                return Integer.valueOf(p());
            case 5:
                return Integer.valueOf(j());
            case 6:
                return Long.valueOf(i());
            case 7:
                return Float.valueOf(e());
            case 8:
                return Integer.valueOf(h());
            case 9:
                return Long.valueOf(g());
            case 10:
                return a(cls, pVar);
            case 11:
                return Integer.valueOf(q());
            case 12:
                return Long.valueOf(r());
            case 13:
                return Integer.valueOf(s());
            case 14:
                return Long.valueOf(t());
            case 15:
                return m();
            case 16:
                return Integer.valueOf(o());
            case 17:
                return Long.valueOf(f());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private void c(int i) throws IOException {
        if ((i & 3) != 0) {
            throw ab.h();
        }
    }

    private void d(int i) throws IOException {
        if (this.f9069a.u() != i) {
            throw ab.a();
        }
    }
}
