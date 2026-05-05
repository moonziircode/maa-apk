package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends l implements Iterable<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<l> f10648a = new ArrayList();

    public void a(l lVar) {
        if (lVar == null) {
            lVar = n.f10796a;
        }
        this.f10648a.add(lVar);
    }

    @Override // java.lang.Iterable
    public Iterator<l> iterator() {
        return this.f10648a.iterator();
    }

    @Override // com.google.gson.l
    public Number a() {
        if (this.f10648a.size() == 1) {
            return this.f10648a.get(0).a();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.l
    public String b() {
        if (this.f10648a.size() == 1) {
            return this.f10648a.get(0).b();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.l
    public double c() {
        if (this.f10648a.size() == 1) {
            return this.f10648a.get(0).c();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.l
    public long d() {
        if (this.f10648a.size() == 1) {
            return this.f10648a.get(0).d();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.l
    public int e() {
        if (this.f10648a.size() == 1) {
            return this.f10648a.get(0).e();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.l
    public boolean f() {
        if (this.f10648a.size() == 1) {
            return this.f10648a.get(0).f();
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof i) && ((i) obj).f10648a.equals(this.f10648a));
    }

    public int hashCode() {
        return this.f10648a.hashCode();
    }
}
