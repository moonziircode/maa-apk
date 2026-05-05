package com.google.firebase.crashlytics.a.c;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class b extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.a.e.aa f9660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9661b;

    b(com.google.firebase.crashlytics.a.e.aa aaVar, String str) {
        Objects.requireNonNull(aaVar, "Null report");
        this.f9660a = aaVar;
        Objects.requireNonNull(str, "Null sessionId");
        this.f9661b = str;
    }

    @Override // com.google.firebase.crashlytics.a.c.m
    public com.google.firebase.crashlytics.a.e.aa a() {
        return this.f9660a;
    }

    @Override // com.google.firebase.crashlytics.a.c.m
    public String b() {
        return this.f9661b;
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f9660a + ", sessionId=" + this.f9661b + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f9660a.equals(mVar.a()) && this.f9661b.equals(mVar.b());
    }

    public int hashCode() {
        return ((this.f9660a.hashCode() ^ 1000003) * 1000003) ^ this.f9661b.hashCode();
    }
}
