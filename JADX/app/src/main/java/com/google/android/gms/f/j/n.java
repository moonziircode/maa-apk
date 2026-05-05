package com.google.android.gms.f.j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class n implements m, q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<String, q> f6194a = new HashMap();

    @Override // com.google.android.gms.f.j.m
    public final q a(String str) {
        return this.f6194a.containsKey(str) ? this.f6194a.get(str) : f;
    }

    public q a(String str, et etVar, List<q> list) {
        return "toString".equals(str) ? new u(toString()) : k.a(this, new u(str), etVar, list);
    }

    public final List<String> a() {
        return new ArrayList(this.f6194a.keySet());
    }

    @Override // com.google.android.gms.f.j.m
    public final void a(String str, q qVar) {
        if (qVar == null) {
            this.f6194a.remove(str);
        } else {
            this.f6194a.put(str, qVar);
        }
    }

    @Override // com.google.android.gms.f.j.q
    public final q c() {
        n nVar = new n();
        for (Map.Entry<String, q> entry : this.f6194a.entrySet()) {
            if (entry.getValue() instanceof m) {
                nVar.f6194a.put(entry.getKey(), entry.getValue());
            } else {
                nVar.f6194a.put(entry.getKey(), entry.getValue().c());
            }
        }
        return nVar;
    }

    @Override // com.google.android.gms.f.j.m
    public final boolean c(String str) {
        return this.f6194a.containsKey(str);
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
        if (obj instanceof n) {
            return this.f6194a.equals(((n) obj).f6194a);
        }
        return false;
    }

    @Override // com.google.android.gms.f.j.q
    public final String f() {
        return "[object Object]";
    }

    @Override // com.google.android.gms.f.j.q
    public final Iterator<q> h() {
        return k.a(this.f6194a);
    }

    public final int hashCode() {
        return this.f6194a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        if (!this.f6194a.isEmpty()) {
            for (String str : this.f6194a.keySet()) {
                sb.append(String.format("%s: %s,", str, this.f6194a.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
