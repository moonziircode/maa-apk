package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.backends.g;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f4717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4718b;

    b(g.a aVar, long j) {
        Objects.requireNonNull(aVar, "Null status");
        this.f4717a = aVar;
        this.f4718b = j;
    }

    @Override // com.google.android.datatransport.runtime.backends.g
    public g.a a() {
        return this.f4717a;
    }

    @Override // com.google.android.datatransport.runtime.backends.g
    public long b() {
        return this.f4718b;
    }

    public String toString() {
        return "BackendResponse{status=" + this.f4717a + ", nextRequestWaitMillis=" + this.f4718b + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f4717a.equals(gVar.a()) && this.f4718b == gVar.b();
    }

    public int hashCode() {
        int iHashCode = (this.f4717a.hashCode() ^ 1000003) * 1000003;
        long j = this.f4718b;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }
}
