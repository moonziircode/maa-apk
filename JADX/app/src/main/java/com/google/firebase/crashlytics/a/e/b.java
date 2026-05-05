package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class b extends aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f9874d;
    private final String e;
    private final String f;
    private final aa.e g;
    private final aa.d h;

    private b(String str, String str2, int i, String str3, String str4, String str5, aa.e eVar, aa.d dVar) {
        this.f9871a = str;
        this.f9872b = str2;
        this.f9873c = i;
        this.f9874d = str3;
        this.e = str4;
        this.f = str5;
        this.g = eVar;
        this.h = dVar;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa
    public String a() {
        return this.f9871a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa
    public String b() {
        return this.f9872b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa
    public int c() {
        return this.f9873c;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa
    public String d() {
        return this.f9874d;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa
    public String e() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa
    public String f() {
        return this.f;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa
    public aa.e g() {
        return this.g;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa
    public aa.d h() {
        return this.h;
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f9871a + ", gmpAppId=" + this.f9872b + ", platform=" + this.f9873c + ", installationUuid=" + this.f9874d + ", buildVersion=" + this.e + ", displayVersion=" + this.f + ", session=" + this.g + ", ndkPayload=" + this.h + "}";
    }

    public boolean equals(Object obj) {
        aa.e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa)) {
            return false;
        }
        aa aaVar = (aa) obj;
        if (this.f9871a.equals(aaVar.a()) && this.f9872b.equals(aaVar.b()) && this.f9873c == aaVar.c() && this.f9874d.equals(aaVar.d()) && this.e.equals(aaVar.e()) && this.f.equals(aaVar.f()) && ((eVar = this.g) != null ? eVar.equals(aaVar.g()) : aaVar.g() == null)) {
            aa.d dVar = this.h;
            if (dVar == null) {
                if (aaVar.h() == null) {
                    return true;
                }
            } else if (dVar.equals(aaVar.h())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((((((this.f9871a.hashCode() ^ 1000003) * 1000003) ^ this.f9872b.hashCode()) * 1000003) ^ this.f9873c) * 1000003) ^ this.f9874d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003;
        aa.e eVar = this.g;
        int iHashCode2 = (iHashCode ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        aa.d dVar = this.h;
        return iHashCode2 ^ (dVar != null ? dVar.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.a.e.aa
    protected aa.b i() {
        return new a(this);
    }

    static final class a extends aa.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f9877c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f9878d;
        private String e;
        private String f;
        private aa.e g;
        private aa.d h;

        a() {
        }

        private a(aa aaVar) {
            this.f9875a = aaVar.a();
            this.f9876b = aaVar.b();
            this.f9877c = Integer.valueOf(aaVar.c());
            this.f9878d = aaVar.d();
            this.e = aaVar.e();
            this.f = aaVar.f();
            this.g = aaVar.g();
            this.h = aaVar.h();
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.b
        public aa.b a(String str) {
            Objects.requireNonNull(str, "Null sdkVersion");
            this.f9875a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.b
        public aa.b b(String str) {
            Objects.requireNonNull(str, "Null gmpAppId");
            this.f9876b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.b
        public aa.b a(int i) {
            this.f9877c = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.b
        public aa.b c(String str) {
            Objects.requireNonNull(str, "Null installationUuid");
            this.f9878d = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.b
        public aa.b d(String str) {
            Objects.requireNonNull(str, "Null buildVersion");
            this.e = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.b
        public aa.b e(String str) {
            Objects.requireNonNull(str, "Null displayVersion");
            this.f = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.b
        public aa.b a(aa.e eVar) {
            this.g = eVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.b
        public aa.b a(aa.d dVar) {
            this.h = dVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.b
        public aa a() {
            String str = this.f9875a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " sdkVersion";
            }
            if (this.f9876b == null) {
                str2 = str2 + " gmpAppId";
            }
            if (this.f9877c == null) {
                str2 = str2 + " platform";
            }
            if (this.f9878d == null) {
                str2 = str2 + " installationUuid";
            }
            if (this.e == null) {
                str2 = str2 + " buildVersion";
            }
            if (this.f == null) {
                str2 = str2 + " displayVersion";
            }
            if (!str2.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str2);
            }
            return new b(this.f9875a, this.f9876b, this.f9877c.intValue(), this.f9878d, this.e, this.f, this.g, this.h);
        }
    }
}
