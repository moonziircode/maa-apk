package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class p extends aa.e.d.a.b.AbstractC0212d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9966c;

    private p(String str, String str2, long j) {
        this.f9964a = str;
        this.f9965b = str2;
        this.f9966c = j;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0212d
    public String a() {
        return this.f9964a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0212d
    public String b() {
        return this.f9965b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0212d
    public long c() {
        return this.f9966c;
    }

    public String toString() {
        return "Signal{name=" + this.f9964a + ", code=" + this.f9965b + ", address=" + this.f9966c + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.e.d.a.b.AbstractC0212d)) {
            return false;
        }
        aa.e.d.a.b.AbstractC0212d abstractC0212d = (aa.e.d.a.b.AbstractC0212d) obj;
        return this.f9964a.equals(abstractC0212d.a()) && this.f9965b.equals(abstractC0212d.b()) && this.f9966c == abstractC0212d.c();
    }

    public int hashCode() {
        int iHashCode = (((this.f9964a.hashCode() ^ 1000003) * 1000003) ^ this.f9965b.hashCode()) * 1000003;
        long j = this.f9966c;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    static final class a extends aa.e.d.a.b.AbstractC0212d.AbstractC0213a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f9969c;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0212d.AbstractC0213a
        public aa.e.d.a.b.AbstractC0212d.AbstractC0213a a(String str) {
            Objects.requireNonNull(str, "Null name");
            this.f9967a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0212d.AbstractC0213a
        public aa.e.d.a.b.AbstractC0212d.AbstractC0213a b(String str) {
            Objects.requireNonNull(str, "Null code");
            this.f9968b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0212d.AbstractC0213a
        public aa.e.d.a.b.AbstractC0212d.AbstractC0213a a(long j) {
            this.f9969c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0212d.AbstractC0213a
        public aa.e.d.a.b.AbstractC0212d a() {
            String str = this.f9967a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " name";
            }
            if (this.f9968b == null) {
                str2 = str2 + " code";
            }
            if (this.f9969c == null) {
                str2 = str2 + " address";
            }
            if (!str2.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str2);
            }
            return new p(this.f9967a, this.f9968b, this.f9969c.longValue());
        }
    }
}
