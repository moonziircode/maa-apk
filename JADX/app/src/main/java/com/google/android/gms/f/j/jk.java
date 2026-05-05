package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public class jk {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ii f6074b = ii.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile kf f6075a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile hu f6076c;

    public final int a() {
        if (this.f6076c != null) {
            return ((hr) this.f6076c).f6013a.length;
        }
        if (this.f6075a != null) {
            return this.f6075a.al();
        }
        return 0;
    }

    protected final void a(kf kfVar) {
        if (this.f6075a != null) {
            return;
        }
        synchronized (this) {
            if (this.f6075a == null) {
                try {
                    this.f6075a = kfVar;
                    this.f6076c = hu.f6015b;
                } catch (jh unused) {
                    this.f6075a = kfVar;
                    this.f6076c = hu.f6015b;
                }
            }
        }
    }

    public final hu b() {
        if (this.f6076c != null) {
            return this.f6076c;
        }
        synchronized (this) {
            if (this.f6076c != null) {
                return this.f6076c;
            }
            if (this.f6075a == null) {
                this.f6076c = hu.f6015b;
            } else {
                this.f6076c = this.f6075a.aj();
            }
            return this.f6076c;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jk)) {
            return false;
        }
        jk jkVar = (jk) obj;
        kf kfVar = this.f6075a;
        kf kfVar2 = jkVar.f6075a;
        if (kfVar == null && kfVar2 == null) {
            return b().equals(jkVar.b());
        }
        if (kfVar != null && kfVar2 != null) {
            return kfVar.equals(kfVar2);
        }
        if (kfVar != null) {
            jkVar.a(kfVar.n_());
            return kfVar.equals(jkVar.f6075a);
        }
        a(kfVar2.n_());
        return this.f6075a.equals(kfVar2);
    }

    public int hashCode() {
        return 1;
    }
}
