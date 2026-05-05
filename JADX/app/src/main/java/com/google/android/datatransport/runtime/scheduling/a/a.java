package com.google.android.datatransport.runtime.scheduling.a;

import com.google.android.datatransport.runtime.scheduling.a.d;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4781d;
    private final long e;
    private final int f;

    private a(long j, int i, int i2, long j2, int i3) {
        this.f4779b = j;
        this.f4780c = i;
        this.f4781d = i2;
        this.e = j2;
        this.f = i3;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.d
    long a() {
        return this.f4779b;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.d
    int b() {
        return this.f4780c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.d
    int c() {
        return this.f4781d;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.d
    long d() {
        return this.e;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.a.d
    int e() {
        return this.f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f4779b + ", loadBatchSize=" + this.f4780c + ", criticalSectionEnterTimeoutMs=" + this.f4781d + ", eventCleanUpAge=" + this.e + ", maxBlobByteSizePerRow=" + this.f + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f4779b == dVar.a() && this.f4780c == dVar.b() && this.f4781d == dVar.c() && this.e == dVar.d() && this.f == dVar.e();
    }

    public int hashCode() {
        long j = this.f4779b;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f4780c) * 1000003) ^ this.f4781d) * 1000003;
        long j2 = this.e;
        return this.f ^ ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.a.a$a, reason: collision with other inner class name */
    static final class C0121a extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f4782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f4783b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f4784c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f4785d;
        private Integer e;

        C0121a() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.a.d.a
        d.a a(long j) {
            this.f4782a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.a.d.a
        d.a a(int i) {
            this.f4783b = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.a.d.a
        d.a b(int i) {
            this.f4784c = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.a.d.a
        d.a b(long j) {
            this.f4785d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.a.d.a
        d.a c(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.a.d.a
        d a() {
            Long l = this.f4782a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " maxStorageSizeInBytes";
            }
            if (this.f4783b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f4784c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f4785d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new a(this.f4782a.longValue(), this.f4783b.intValue(), this.f4784c.intValue(), this.f4785d.longValue(), this.e.intValue());
        }
    }
}
