package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;

/* JADX INFO: loaded from: classes.dex */
final class i extends aa.e.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9915a;

    @Override // com.google.firebase.crashlytics.a.e.aa.e.a.b
    public String a() {
        return this.f9915a;
    }

    public String toString() {
        return "Organization{clsId=" + this.f9915a + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aa.e.a.b) {
            return this.f9915a.equals(((aa.e.a.b) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f9915a.hashCode() ^ 1000003;
    }
}
