package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class n extends aa.e.d.a.b.AbstractC0208a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f9951d;

    private n(long j, long j2, String str, String str2) {
        this.f9948a = j;
        this.f9949b = j2;
        this.f9950c = str;
        this.f9951d = str2;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0208a
    public long a() {
        return this.f9948a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0208a
    public long b() {
        return this.f9949b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0208a
    public String c() {
        return this.f9950c;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0208a
    public String d() {
        return this.f9951d;
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.f9948a + ", size=" + this.f9949b + ", name=" + this.f9950c + ", uuid=" + this.f9951d + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.e.d.a.b.AbstractC0208a)) {
            return false;
        }
        aa.e.d.a.b.AbstractC0208a abstractC0208a = (aa.e.d.a.b.AbstractC0208a) obj;
        if (this.f9948a == abstractC0208a.a() && this.f9949b == abstractC0208a.b() && this.f9950c.equals(abstractC0208a.c())) {
            String str = this.f9951d;
            if (str == null) {
                if (abstractC0208a.d() == null) {
                    return true;
                }
            } else if (str.equals(abstractC0208a.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f9948a;
        long j2 = this.f9949b;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f9950c.hashCode()) * 1000003;
        String str = this.f9951d;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    static final class a extends aa.e.d.a.b.AbstractC0208a.AbstractC0209a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f9952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f9953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f9954c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f9955d;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0208a.AbstractC0209a
        public aa.e.d.a.b.AbstractC0208a.AbstractC0209a a(long j) {
            this.f9952a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0208a.AbstractC0209a
        public aa.e.d.a.b.AbstractC0208a.AbstractC0209a b(long j) {
            this.f9953b = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0208a.AbstractC0209a
        public aa.e.d.a.b.AbstractC0208a.AbstractC0209a a(String str) {
            Objects.requireNonNull(str, "Null name");
            this.f9954c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0208a.AbstractC0209a
        public aa.e.d.a.b.AbstractC0208a.AbstractC0209a b(String str) {
            this.f9955d = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0208a.AbstractC0209a
        public aa.e.d.a.b.AbstractC0208a a() {
            Long l = this.f9952a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " baseAddress";
            }
            if (this.f9953b == null) {
                str = str + " size";
            }
            if (this.f9954c == null) {
                str = str + " name";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new n(this.f9952a.longValue(), this.f9953b.longValue(), this.f9954c, this.f9955d);
        }
    }
}
