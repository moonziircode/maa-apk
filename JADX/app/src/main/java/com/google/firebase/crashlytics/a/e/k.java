package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class k extends aa.e.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final aa.e.d.a f9926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final aa.e.d.c f9927d;
    private final aa.e.d.AbstractC0218d e;

    private k(long j, String str, aa.e.d.a aVar, aa.e.d.c cVar, aa.e.d.AbstractC0218d abstractC0218d) {
        this.f9924a = j;
        this.f9925b = str;
        this.f9926c = aVar;
        this.f9927d = cVar;
        this.e = abstractC0218d;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d
    public long a() {
        return this.f9924a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d
    public String b() {
        return this.f9925b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d
    public aa.e.d.a c() {
        return this.f9926c;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d
    public aa.e.d.c d() {
        return this.f9927d;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d
    public aa.e.d.AbstractC0218d e() {
        return this.e;
    }

    public String toString() {
        return "Event{timestamp=" + this.f9924a + ", type=" + this.f9925b + ", app=" + this.f9926c + ", device=" + this.f9927d + ", log=" + this.e + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.e.d)) {
            return false;
        }
        aa.e.d dVar = (aa.e.d) obj;
        if (this.f9924a == dVar.a() && this.f9925b.equals(dVar.b()) && this.f9926c.equals(dVar.c()) && this.f9927d.equals(dVar.d())) {
            aa.e.d.AbstractC0218d abstractC0218d = this.e;
            if (abstractC0218d == null) {
                if (dVar.e() == null) {
                    return true;
                }
            } else if (abstractC0218d.equals(dVar.e())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f9924a;
        int iHashCode = (((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f9925b.hashCode()) * 1000003) ^ this.f9926c.hashCode()) * 1000003) ^ this.f9927d.hashCode()) * 1000003;
        aa.e.d.AbstractC0218d abstractC0218d = this.e;
        return (abstractC0218d == null ? 0 : abstractC0218d.hashCode()) ^ iHashCode;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d
    public aa.e.d.b f() {
        return new a(this);
    }

    static final class a extends aa.e.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f9928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private aa.e.d.a f9930c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private aa.e.d.c f9931d;
        private aa.e.d.AbstractC0218d e;

        a() {
        }

        private a(aa.e.d dVar) {
            this.f9928a = Long.valueOf(dVar.a());
            this.f9929b = dVar.b();
            this.f9930c = dVar.c();
            this.f9931d = dVar.d();
            this.e = dVar.e();
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.b
        public aa.e.d.b a(long j) {
            this.f9928a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.b
        public aa.e.d.b a(String str) {
            Objects.requireNonNull(str, "Null type");
            this.f9929b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.b
        public aa.e.d.b a(aa.e.d.a aVar) {
            Objects.requireNonNull(aVar, "Null app");
            this.f9930c = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.b
        public aa.e.d.b a(aa.e.d.c cVar) {
            Objects.requireNonNull(cVar, "Null device");
            this.f9931d = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.b
        public aa.e.d.b a(aa.e.d.AbstractC0218d abstractC0218d) {
            this.e = abstractC0218d;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.b
        public aa.e.d a() {
            Long l = this.f9928a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " timestamp";
            }
            if (this.f9929b == null) {
                str = str + " type";
            }
            if (this.f9930c == null) {
                str = str + " app";
            }
            if (this.f9931d == null) {
                str = str + " device";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new k(this.f9928a.longValue(), this.f9929b, this.f9930c, this.f9931d, this.e);
        }
    }
}
