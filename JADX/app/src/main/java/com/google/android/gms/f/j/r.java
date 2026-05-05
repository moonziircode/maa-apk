package com.google.android.gms.f.j;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<q> f6292b;

    public r(String str, List<q> list) {
        this.f6291a = str;
        ArrayList<q> arrayList = new ArrayList<>();
        this.f6292b = arrayList;
        arrayList.addAll(list);
    }

    @Override // com.google.android.gms.f.j.q
    public final q a(String str, et etVar, List<q> list) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    public final String a() {
        return this.f6291a;
    }

    public final ArrayList<q> b() {
        return this.f6292b;
    }

    @Override // com.google.android.gms.f.j.q
    public final q c() {
        return this;
    }

    @Override // com.google.android.gms.f.j.q
    public final Boolean d() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // com.google.android.gms.f.j.q
    public final Double e() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        String str = this.f6291a;
        if (str == null ? rVar.f6291a == null : str.equals(rVar.f6291a)) {
            return this.f6292b.equals(rVar.f6292b);
        }
        return false;
    }

    @Override // com.google.android.gms.f.j.q
    public final String f() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.google.android.gms.f.j.q
    public final Iterator<q> h() {
        return null;
    }

    public final int hashCode() {
        String str = this.f6291a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f6292b.hashCode();
    }
}
