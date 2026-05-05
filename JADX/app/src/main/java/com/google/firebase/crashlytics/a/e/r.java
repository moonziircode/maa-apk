package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class r extends aa.e.d.a.b.AbstractC0214e.AbstractC0216b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f9979d;
    private final int e;

    private r(long j, String str, String str2, long j2, int i) {
        this.f9976a = j;
        this.f9977b = str;
        this.f9978c = str2;
        this.f9979d = j2;
        this.e = i;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0216b
    public long a() {
        return this.f9976a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0216b
    public String b() {
        return this.f9977b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0216b
    public String c() {
        return this.f9978c;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0216b
    public long d() {
        return this.f9979d;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0216b
    public int e() {
        return this.e;
    }

    public String toString() {
        return "Frame{pc=" + this.f9976a + ", symbol=" + this.f9977b + ", file=" + this.f9978c + ", offset=" + this.f9979d + ", importance=" + this.e + "}";
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.e.d.a.b.AbstractC0214e.AbstractC0216b)) {
            return false;
        }
        aa.e.d.a.b.AbstractC0214e.AbstractC0216b abstractC0216b = (aa.e.d.a.b.AbstractC0214e.AbstractC0216b) obj;
        return this.f9976a == abstractC0216b.a() && this.f9977b.equals(abstractC0216b.b()) && ((str = this.f9978c) != null ? str.equals(abstractC0216b.c()) : abstractC0216b.c() == null) && this.f9979d == abstractC0216b.d() && this.e == abstractC0216b.e();
    }

    public int hashCode() {
        long j = this.f9976a;
        int iHashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f9977b.hashCode()) * 1000003;
        String str = this.f9978c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j2 = this.f9979d;
        return this.e ^ ((iHashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    static final class a extends aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f9980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f9982c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f9983d;
        private Integer e;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a
        public aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a a(long j) {
            this.f9980a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a
        public aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a a(String str) {
            Objects.requireNonNull(str, "Null symbol");
            this.f9981b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a
        public aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a b(String str) {
            this.f9982c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a
        public aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a b(long j) {
            this.f9983d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a
        public aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a a(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a
        public aa.e.d.a.b.AbstractC0214e.AbstractC0216b a() {
            Long l = this.f9980a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " pc";
            }
            if (this.f9981b == null) {
                str = str + " symbol";
            }
            if (this.f9983d == null) {
                str = str + " offset";
            }
            if (this.e == null) {
                str = str + " importance";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new r(this.f9980a.longValue(), this.f9981b, this.f9982c, this.f9983d.longValue(), this.e.intValue());
        }
    }
}
