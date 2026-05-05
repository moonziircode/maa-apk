package com.google.android.datatransport.runtime.scheduling.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.m f4787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.h f4788c;

    b(long j, com.google.android.datatransport.runtime.m mVar, com.google.android.datatransport.runtime.h hVar) {
        this.f4786a = j;
        Objects.requireNonNull(mVar, "Null transportContext");
        this.f4787b = mVar;
        Objects.requireNonNull(hVar, "Null event");
        this.f4788c = hVar;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.i
    public long a() {
        return this.f4786a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.i
    public com.google.android.datatransport.runtime.m b() {
        return this.f4787b;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.i
    public com.google.android.datatransport.runtime.h c() {
        return this.f4788c;
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f4786a + ", transportContext=" + this.f4787b + ", event=" + this.f4788c + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f4786a == iVar.a() && this.f4787b.equals(iVar.b()) && this.f4788c.equals(iVar.c());
    }

    public int hashCode() {
        long j = this.f4786a;
        return this.f4788c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f4787b.hashCode()) * 1000003);
    }
}
