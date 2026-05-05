package com.google.b;

/* JADX INFO: loaded from: classes.dex */
public class ae {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p f8929b = p.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile ar f8930a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f8931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p f8932d;
    private volatile h e;

    public int hashCode() {
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ae)) {
            return false;
        }
        ae aeVar = (ae) obj;
        ar arVar = this.f8930a;
        ar arVar2 = aeVar.f8930a;
        if (arVar == null && arVar2 == null) {
            return c().equals(aeVar.c());
        }
        if (arVar != null && arVar2 != null) {
            return arVar.equals(arVar2);
        }
        if (arVar != null) {
            return arVar.equals(aeVar.a(arVar.N()));
        }
        return a(arVar2.N()).equals(arVar2);
    }

    public ar a(ar arVar) {
        c(arVar);
        return this.f8930a;
    }

    public ar b(ar arVar) {
        ar arVar2 = this.f8930a;
        this.f8931c = null;
        this.e = null;
        this.f8930a = arVar;
        return arVar2;
    }

    public int b() {
        if (this.e != null) {
            return this.e.b();
        }
        h hVar = this.f8931c;
        if (hVar != null) {
            return hVar.b();
        }
        if (this.f8930a != null) {
            return this.f8930a.H();
        }
        return 0;
    }

    public h c() {
        if (this.e != null) {
            return this.e;
        }
        h hVar = this.f8931c;
        if (hVar != null) {
            return hVar;
        }
        synchronized (this) {
            if (this.e != null) {
                return this.e;
            }
            if (this.f8930a == null) {
                this.e = h.f9053a;
            } else {
                this.e = this.f8930a.w();
            }
            return this.e;
        }
    }

    protected void c(ar arVar) {
        if (this.f8930a != null) {
            return;
        }
        synchronized (this) {
            if (this.f8930a != null) {
                return;
            }
            try {
                if (this.f8931c != null) {
                    this.f8930a = arVar.A().c(this.f8931c, this.f8932d);
                    this.e = this.f8931c;
                } else {
                    this.f8930a = arVar;
                    this.e = h.f9053a;
                }
            } catch (ab unused) {
                this.f8930a = arVar;
                this.e = h.f9053a;
            }
        }
    }
}
