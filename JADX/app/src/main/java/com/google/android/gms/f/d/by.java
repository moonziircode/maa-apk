package com.google.android.gms.f.d;

/* JADX INFO: loaded from: classes.dex */
public class by {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final av f5463a = av.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ad f5464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile cs f5465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile ad f5466d;

    private final cs b(cs csVar) {
        if (this.f5465c == null) {
            synchronized (this) {
                if (this.f5465c == null) {
                    try {
                        this.f5465c = csVar;
                        this.f5466d = ad.f5365a;
                    } catch (br unused) {
                        this.f5465c = csVar;
                        this.f5466d = ad.f5365a;
                    }
                }
            }
        }
        return this.f5465c;
    }

    public final cs a(cs csVar) {
        cs csVar2 = this.f5465c;
        this.f5464b = null;
        this.f5466d = null;
        this.f5465c = csVar;
        return csVar2;
    }

    public final int b() {
        if (this.f5466d != null) {
            return this.f5466d.a();
        }
        if (this.f5465c != null) {
            return this.f5465c.e();
        }
        return 0;
    }

    public final ad c() {
        if (this.f5466d != null) {
            return this.f5466d;
        }
        synchronized (this) {
            if (this.f5466d != null) {
                return this.f5466d;
            }
            this.f5466d = this.f5465c == null ? ad.f5365a : this.f5465c.b();
            return this.f5466d;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof by)) {
            return false;
        }
        by byVar = (by) obj;
        cs csVar = this.f5465c;
        cs csVar2 = byVar.f5465c;
        return (csVar == null && csVar2 == null) ? c().equals(byVar.c()) : (csVar == null || csVar2 == null) ? csVar != null ? csVar.equals(byVar.b(csVar.k())) : b(csVar2.k()).equals(csVar2) : csVar.equals(csVar2);
    }

    public int hashCode() {
        return 1;
    }
}
