package com.google.firebase.installations.b;

import com.google.firebase.installations.b.c;
import com.google.firebase.installations.b.d;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c.a f10115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f10116d;
    private final String e;
    private final long f;
    private final long g;
    private final String h;

    private a(String str, c.a aVar, String str2, String str3, long j, long j2, String str4) {
        this.f10114b = str;
        this.f10115c = aVar;
        this.f10116d = str2;
        this.e = str3;
        this.f = j;
        this.g = j2;
        this.h = str4;
    }

    @Override // com.google.firebase.installations.b.d
    public String a() {
        return this.f10114b;
    }

    @Override // com.google.firebase.installations.b.d
    public c.a b() {
        return this.f10115c;
    }

    @Override // com.google.firebase.installations.b.d
    public String c() {
        return this.f10116d;
    }

    @Override // com.google.firebase.installations.b.d
    public String d() {
        return this.e;
    }

    @Override // com.google.firebase.installations.b.d
    public long e() {
        return this.f;
    }

    @Override // com.google.firebase.installations.b.d
    public long f() {
        return this.g;
    }

    @Override // com.google.firebase.installations.b.d
    public String g() {
        return this.h;
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f10114b + ", registrationStatus=" + this.f10115c + ", authToken=" + this.f10116d + ", refreshToken=" + this.e + ", expiresInSecs=" + this.f + ", tokenCreationEpochInSecs=" + this.g + ", fisError=" + this.h + "}";
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str3 = this.f10114b;
        if (str3 != null ? str3.equals(dVar.a()) : dVar.a() == null) {
            if (this.f10115c.equals(dVar.b()) && ((str = this.f10116d) != null ? str.equals(dVar.c()) : dVar.c() == null) && ((str2 = this.e) != null ? str2.equals(dVar.d()) : dVar.d() == null) && this.f == dVar.e() && this.g == dVar.f()) {
                String str4 = this.h;
                if (str4 == null) {
                    if (dVar.g() == null) {
                        return true;
                    }
                } else if (str4.equals(dVar.g())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f10114b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f10115c.hashCode()) * 1000003;
        String str2 = this.f10116d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j = this.f;
        int i = (iHashCode3 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.g;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str4 = this.h;
        return i2 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.google.firebase.installations.b.d
    public d.a h() {
        return new C0223a(this);
    }

    /* JADX INFO: renamed from: com.google.firebase.installations.b.a$a, reason: collision with other inner class name */
    static final class C0223a extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f10117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c.a f10118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f10119c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f10120d;
        private Long e;
        private Long f;
        private String g;

        C0223a() {
        }

        private C0223a(d dVar) {
            this.f10117a = dVar.a();
            this.f10118b = dVar.b();
            this.f10119c = dVar.c();
            this.f10120d = dVar.d();
            this.e = Long.valueOf(dVar.e());
            this.f = Long.valueOf(dVar.f());
            this.g = dVar.g();
        }

        @Override // com.google.firebase.installations.b.d.a
        public d.a a(String str) {
            this.f10117a = str;
            return this;
        }

        @Override // com.google.firebase.installations.b.d.a
        public d.a a(c.a aVar) {
            Objects.requireNonNull(aVar, "Null registrationStatus");
            this.f10118b = aVar;
            return this;
        }

        @Override // com.google.firebase.installations.b.d.a
        public d.a b(String str) {
            this.f10119c = str;
            return this;
        }

        @Override // com.google.firebase.installations.b.d.a
        public d.a c(String str) {
            this.f10120d = str;
            return this;
        }

        @Override // com.google.firebase.installations.b.d.a
        public d.a a(long j) {
            this.e = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.b.d.a
        public d.a b(long j) {
            this.f = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.b.d.a
        public d.a d(String str) {
            this.g = str;
            return this;
        }

        @Override // com.google.firebase.installations.b.d.a
        public d a() {
            c.a aVar = this.f10118b;
            String str = BuildConfig.FLAVOR;
            if (aVar == null) {
                str = BuildConfig.FLAVOR + " registrationStatus";
            }
            if (this.e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new a(this.f10117a, this.f10118b, this.f10119c, this.f10120d, this.e.longValue(), this.f.longValue(), this.g);
        }
    }
}
