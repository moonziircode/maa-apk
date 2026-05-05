package com.google.android.gms.f.j;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class et {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final et f5943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final y f5944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<String, q> f5945c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map<String, Boolean> f5946d = new HashMap();

    public et(et etVar, y yVar) {
        this.f5943a = etVar;
        this.f5944b = yVar;
    }

    public final et a() {
        return new et(this, this.f5944b);
    }

    public final q a(f fVar) {
        q qVarA = q.f;
        Iterator<Integer> itG = fVar.g();
        while (itG.hasNext()) {
            qVarA = this.f5944b.a(this, fVar.a(itG.next().intValue()));
            if (qVarA instanceof h) {
                break;
            }
        }
        return qVarA;
    }

    public final q a(q qVar) {
        return this.f5944b.a(this, qVar);
    }

    public final q a(String str) {
        if (this.f5945c.containsKey(str)) {
            return this.f5945c.get(str);
        }
        et etVar = this.f5943a;
        if (etVar != null) {
            return etVar.a(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }

    public final void a(String str, q qVar) {
        if (this.f5946d.containsKey(str)) {
            return;
        }
        if (qVar == null) {
            this.f5945c.remove(str);
        } else {
            this.f5945c.put(str, qVar);
        }
    }

    public final void b(String str, q qVar) {
        a(str, qVar);
        this.f5946d.put(str, true);
    }

    public final boolean b(String str) {
        if (this.f5945c.containsKey(str)) {
            return true;
        }
        et etVar = this.f5943a;
        if (etVar != null) {
            return etVar.b(str);
        }
        return false;
    }

    public final void c(String str, q qVar) {
        et etVar;
        if (!this.f5945c.containsKey(str) && (etVar = this.f5943a) != null && etVar.b(str)) {
            this.f5943a.c(str, qVar);
        } else {
            if (this.f5946d.containsKey(str)) {
                return;
            }
            if (qVar == null) {
                this.f5945c.remove(str);
            } else {
                this.f5945c.put(str, qVar);
            }
        }
    }
}
