package com.google.android.datatransport.cct.a;

/* JADX INFO: loaded from: classes.dex */
final class h extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4656a;

    h(long j) {
        this.f4656a = j;
    }

    @Override // com.google.android.datatransport.cct.a.n
    public long a() {
        return this.f4656a;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f4656a + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof n) && this.f4656a == ((n) obj).a();
    }

    public int hashCode() {
        long j = this.f4656a;
        return 1000003 ^ ((int) (j ^ (j >>> 32)));
    }
}
