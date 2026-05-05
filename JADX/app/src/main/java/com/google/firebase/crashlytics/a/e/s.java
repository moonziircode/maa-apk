package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
final class s extends aa.e.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Double f9984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9987d;
    private final long e;
    private final long f;

    private s(Double d2, int i, boolean z, int i2, long j, long j2) {
        this.f9984a = d2;
        this.f9985b = i;
        this.f9986c = z;
        this.f9987d = i2;
        this.e = j;
        this.f = j2;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.c
    public Double a() {
        return this.f9984a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.c
    public int b() {
        return this.f9985b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.c
    public boolean c() {
        return this.f9986c;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.c
    public int d() {
        return this.f9987d;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.c
    public long e() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.c
    public long f() {
        return this.f;
    }

    public String toString() {
        return "Device{batteryLevel=" + this.f9984a + ", batteryVelocity=" + this.f9985b + ", proximityOn=" + this.f9986c + ", orientation=" + this.f9987d + ", ramUsed=" + this.e + ", diskUsed=" + this.f + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.e.d.c)) {
            return false;
        }
        aa.e.d.c cVar = (aa.e.d.c) obj;
        Double d2 = this.f9984a;
        if (d2 != null ? d2.equals(cVar.a()) : cVar.a() == null) {
            if (this.f9985b == cVar.b() && this.f9986c == cVar.c() && this.f9987d == cVar.d() && this.e == cVar.e() && this.f == cVar.f()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Double d2 = this.f9984a;
        int iHashCode = ((((((((d2 == null ? 0 : d2.hashCode()) ^ 1000003) * 1000003) ^ this.f9985b) * 1000003) ^ (this.f9986c ? 1231 : 1237)) * 1000003) ^ this.f9987d) * 1000003;
        long j = this.e;
        long j2 = this.f;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    static final class a extends aa.e.d.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Double f9988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f9989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Boolean f9990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f9991d;
        private Long e;
        private Long f;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.c.a
        public aa.e.d.c.a a(Double d2) {
            this.f9988a = d2;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.c.a
        public aa.e.d.c.a a(int i) {
            this.f9989b = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.c.a
        public aa.e.d.c.a a(boolean z) {
            this.f9990c = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.c.a
        public aa.e.d.c.a b(int i) {
            this.f9991d = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.c.a
        public aa.e.d.c.a a(long j) {
            this.e = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.c.a
        public aa.e.d.c.a b(long j) {
            this.f = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.c.a
        public aa.e.d.c a() {
            Integer num = this.f9989b;
            String str = BuildConfig.FLAVOR;
            if (num == null) {
                str = BuildConfig.FLAVOR + " batteryVelocity";
            }
            if (this.f9990c == null) {
                str = str + " proximityOn";
            }
            if (this.f9991d == null) {
                str = str + " orientation";
            }
            if (this.e == null) {
                str = str + " ramUsed";
            }
            if (this.f == null) {
                str = str + " diskUsed";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new s(this.f9988a, this.f9989b.intValue(), this.f9990c.booleanValue(), this.f9991d.intValue(), this.e.longValue(), this.f.longValue());
        }
    }
}
