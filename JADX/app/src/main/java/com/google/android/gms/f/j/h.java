package com.google.android.gms.f.j;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f5997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5998b;

    public h() {
        q qVar = f;
        throw null;
    }

    public h(String str) {
        this.f5997a = f;
        this.f5998b = str;
    }

    public h(String str, q qVar) {
        this.f5997a = qVar;
        this.f5998b = str;
    }

    public final q a() {
        return this.f5997a;
    }

    @Override // com.google.android.gms.f.j.q
    public final q a(String str, et etVar, List<q> list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public final String b() {
        return this.f5998b;
    }

    @Override // com.google.android.gms.f.j.q
    public final q c() {
        return new h(this.f5998b, this.f5997a.c());
    }

    @Override // com.google.android.gms.f.j.q
    public final Boolean d() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // com.google.android.gms.f.j.q
    public final Double e() {
        throw new IllegalStateException("Control is not a double");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f5998b.equals(hVar.f5998b) && this.f5997a.equals(hVar.f5997a);
    }

    @Override // com.google.android.gms.f.j.q
    public final String f() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.f.j.q
    public final Iterator<q> h() {
        return null;
    }

    public final int hashCode() {
        return (this.f5998b.hashCode() * 31) + this.f5997a.hashCode();
    }
}
