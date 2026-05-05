package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.e;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class c extends e.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<e.c> f4827c;

    private c(long j, long j2, Set<e.c> set) {
        this.f4825a = j;
        this.f4826b = j2;
        this.f4827c = set;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.e.b
    long a() {
        return this.f4825a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.e.b
    long b() {
        return this.f4826b;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.e.b
    Set<e.c> c() {
        return this.f4827c;
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f4825a + ", maxAllowedDelay=" + this.f4826b + ", flags=" + this.f4827c + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e.b)) {
            return false;
        }
        e.b bVar = (e.b) obj;
        return this.f4825a == bVar.a() && this.f4826b == bVar.b() && this.f4827c.equals(bVar.c());
    }

    public int hashCode() {
        long j = this.f4825a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.f4826b;
        return this.f4827c.hashCode() ^ ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    static final class a extends e.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f4828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f4829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<e.c> f4830c;

        a() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.e.b.a
        public e.b.a a(long j) {
            this.f4828a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.e.b.a
        public e.b.a b(long j) {
            this.f4829b = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.e.b.a
        public e.b.a a(Set<e.c> set) {
            Objects.requireNonNull(set, "Null flags");
            this.f4830c = set;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.e.b.a
        public e.b a() {
            Long l = this.f4828a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " delta";
            }
            if (this.f4829b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f4830c == null) {
                str = str + " flags";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new c(this.f4828a.longValue(), this.f4829b.longValue(), this.f4830c);
        }
    }
}
