package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class l extends aa.e.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final aa.e.d.a.b f9932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ab<aa.c> f9933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ab<aa.c> f9934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f9935d;
    private final int e;

    private l(aa.e.d.a.b bVar, ab<aa.c> abVar, ab<aa.c> abVar2, Boolean bool, int i) {
        this.f9932a = bVar;
        this.f9933b = abVar;
        this.f9934c = abVar2;
        this.f9935d = bool;
        this.e = i;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a
    public aa.e.d.a.b a() {
        return this.f9932a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a
    public ab<aa.c> b() {
        return this.f9933b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a
    public ab<aa.c> c() {
        return this.f9934c;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a
    public Boolean d() {
        return this.f9935d;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a
    public int e() {
        return this.e;
    }

    public String toString() {
        return "Application{execution=" + this.f9932a + ", customAttributes=" + this.f9933b + ", internalKeys=" + this.f9934c + ", background=" + this.f9935d + ", uiOrientation=" + this.e + "}";
    }

    public boolean equals(Object obj) {
        ab<aa.c> abVar;
        ab<aa.c> abVar2;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.e.d.a)) {
            return false;
        }
        aa.e.d.a aVar = (aa.e.d.a) obj;
        return this.f9932a.equals(aVar.a()) && ((abVar = this.f9933b) != null ? abVar.equals(aVar.b()) : aVar.b() == null) && ((abVar2 = this.f9934c) != null ? abVar2.equals(aVar.c()) : aVar.c() == null) && ((bool = this.f9935d) != null ? bool.equals(aVar.d()) : aVar.d() == null) && this.e == aVar.e();
    }

    public int hashCode() {
        int iHashCode = (this.f9932a.hashCode() ^ 1000003) * 1000003;
        ab<aa.c> abVar = this.f9933b;
        int iHashCode2 = (iHashCode ^ (abVar == null ? 0 : abVar.hashCode())) * 1000003;
        ab<aa.c> abVar2 = this.f9934c;
        int iHashCode3 = (iHashCode2 ^ (abVar2 == null ? 0 : abVar2.hashCode())) * 1000003;
        Boolean bool = this.f9935d;
        return ((iHashCode3 ^ (bool != null ? bool.hashCode() : 0)) * 1000003) ^ this.e;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a
    public aa.e.d.a.AbstractC0207a f() {
        return new a(this);
    }

    static final class a extends aa.e.d.a.AbstractC0207a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private aa.e.d.a.b f9936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ab<aa.c> f9937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ab<aa.c> f9938c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f9939d;
        private Integer e;

        a() {
        }

        private a(aa.e.d.a aVar) {
            this.f9936a = aVar.a();
            this.f9937b = aVar.b();
            this.f9938c = aVar.c();
            this.f9939d = aVar.d();
            this.e = Integer.valueOf(aVar.e());
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.AbstractC0207a
        public aa.e.d.a.AbstractC0207a a(aa.e.d.a.b bVar) {
            Objects.requireNonNull(bVar, "Null execution");
            this.f9936a = bVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.AbstractC0207a
        public aa.e.d.a.AbstractC0207a a(ab<aa.c> abVar) {
            this.f9937b = abVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.AbstractC0207a
        public aa.e.d.a.AbstractC0207a b(ab<aa.c> abVar) {
            this.f9938c = abVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.AbstractC0207a
        public aa.e.d.a.AbstractC0207a a(Boolean bool) {
            this.f9939d = bool;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.AbstractC0207a
        public aa.e.d.a.AbstractC0207a a(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.AbstractC0207a
        public aa.e.d.a a() {
            aa.e.d.a.b bVar = this.f9936a;
            String str = BuildConfig.FLAVOR;
            if (bVar == null) {
                str = BuildConfig.FLAVOR + " execution";
            }
            if (this.e == null) {
                str = str + " uiOrientation";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new l(this.f9936a, this.f9937b, this.f9938c, this.f9939d, this.e.intValue());
        }
    }
}
