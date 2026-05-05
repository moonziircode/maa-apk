package com.google.android.gms.f.j;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements m, q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f6064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map<String, q> f6065b = new HashMap();

    public j(String str) {
        this.f6064a = str;
    }

    public abstract q a(et etVar, List<q> list);

    @Override // com.google.android.gms.f.j.m
    public final q a(String str) {
        return this.f6065b.containsKey(str) ? this.f6065b.get(str) : f;
    }

    @Override // com.google.android.gms.f.j.q
    public final q a(String str, et etVar, List<q> list) {
        return "toString".equals(str) ? new u(this.f6064a) : k.a(this, new u(str), etVar, list);
    }

    public final String a() {
        return this.f6064a;
    }

    @Override // com.google.android.gms.f.j.m
    public final void a(String str, q qVar) {
        if (qVar == null) {
            this.f6065b.remove(str);
        } else {
            this.f6065b.put(str, qVar);
        }
    }

    @Override // com.google.android.gms.f.j.q
    public q c() {
        return this;
    }

    @Override // com.google.android.gms.f.j.m
    public final boolean c(String str) {
        return this.f6065b.containsKey(str);
    }

    @Override // com.google.android.gms.f.j.q
    public final Boolean d() {
        return true;
    }

    @Override // com.google.android.gms.f.j.q
    public final Double e() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        String str = this.f6064a;
        if (str != null) {
            return str.equals(jVar.f6064a);
        }
        return false;
    }

    @Override // com.google.android.gms.f.j.q
    public final String f() {
        return this.f6064a;
    }

    @Override // com.google.android.gms.f.j.q
    public final Iterator<q> h() {
        return k.a(this.f6065b);
    }

    public final int hashCode() {
        String str = this.f6064a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
