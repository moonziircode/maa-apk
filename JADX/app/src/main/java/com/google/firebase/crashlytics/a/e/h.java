package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class h extends aa.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final aa.e.a.b f9910d;
    private final String e;
    private final String f;
    private final String g;

    private h(String str, String str2, String str3, aa.e.a.b bVar, String str4, String str5, String str6) {
        this.f9907a = str;
        this.f9908b = str2;
        this.f9909c = str3;
        this.f9910d = bVar;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.a
    public String a() {
        return this.f9907a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.a
    public String b() {
        return this.f9908b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.a
    public String c() {
        return this.f9909c;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.a
    public aa.e.a.b d() {
        return this.f9910d;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.a
    public String e() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.a
    public String f() {
        return this.f;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.a
    public String g() {
        return this.g;
    }

    public String toString() {
        return "Application{identifier=" + this.f9907a + ", version=" + this.f9908b + ", displayVersion=" + this.f9909c + ", organization=" + this.f9910d + ", installationUuid=" + this.e + ", developmentPlatform=" + this.f + ", developmentPlatformVersion=" + this.g + "}";
    }

    public boolean equals(Object obj) {
        String str;
        aa.e.a.b bVar;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.e.a)) {
            return false;
        }
        aa.e.a aVar = (aa.e.a) obj;
        if (this.f9907a.equals(aVar.a()) && this.f9908b.equals(aVar.b()) && ((str = this.f9909c) != null ? str.equals(aVar.c()) : aVar.c() == null) && ((bVar = this.f9910d) != null ? bVar.equals(aVar.d()) : aVar.d() == null) && ((str2 = this.e) != null ? str2.equals(aVar.e()) : aVar.e() == null) && ((str3 = this.f) != null ? str3.equals(aVar.f()) : aVar.f() == null)) {
            String str4 = this.g;
            if (str4 == null) {
                if (aVar.g() == null) {
                    return true;
                }
            } else if (str4.equals(aVar.g())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f9907a.hashCode() ^ 1000003) * 1000003) ^ this.f9908b.hashCode()) * 1000003;
        String str = this.f9909c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        aa.e.a.b bVar = this.f9910d;
        int iHashCode3 = (iHashCode2 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        String str2 = this.e;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.g;
        return iHashCode5 ^ (str4 != null ? str4.hashCode() : 0);
    }

    static final class a extends aa.e.a.AbstractC0206a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9912b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f9913c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private aa.e.a.b f9914d;
        private String e;
        private String f;
        private String g;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.a.AbstractC0206a
        public aa.e.a.AbstractC0206a a(String str) {
            Objects.requireNonNull(str, "Null identifier");
            this.f9911a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.a.AbstractC0206a
        public aa.e.a.AbstractC0206a b(String str) {
            Objects.requireNonNull(str, "Null version");
            this.f9912b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.a.AbstractC0206a
        public aa.e.a.AbstractC0206a c(String str) {
            this.f9913c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.a.AbstractC0206a
        public aa.e.a.AbstractC0206a d(String str) {
            this.e = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.a.AbstractC0206a
        public aa.e.a.AbstractC0206a e(String str) {
            this.f = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.a.AbstractC0206a
        public aa.e.a.AbstractC0206a f(String str) {
            this.g = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.a.AbstractC0206a
        public aa.e.a a() {
            String str = this.f9911a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " identifier";
            }
            if (this.f9912b == null) {
                str2 = str2 + " version";
            }
            if (!str2.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str2);
            }
            return new h(this.f9911a, this.f9912b, this.f9913c, this.f9914d, this.e, this.f, this.g);
        }
    }
}
