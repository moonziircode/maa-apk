package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class o extends aa.e.d.a.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ab<aa.e.d.a.b.AbstractC0214e.AbstractC0216b> f9958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final aa.e.d.a.b.c f9959d;
    private final int e;

    private o(String str, String str2, ab<aa.e.d.a.b.AbstractC0214e.AbstractC0216b> abVar, aa.e.d.a.b.c cVar, int i) {
        this.f9956a = str;
        this.f9957b = str2;
        this.f9958c = abVar;
        this.f9959d = cVar;
        this.e = i;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.c
    public String a() {
        return this.f9956a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.c
    public String b() {
        return this.f9957b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.c
    public ab<aa.e.d.a.b.AbstractC0214e.AbstractC0216b> c() {
        return this.f9958c;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.c
    public aa.e.d.a.b.c d() {
        return this.f9959d;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.c
    public int e() {
        return this.e;
    }

    public String toString() {
        return "Exception{type=" + this.f9956a + ", reason=" + this.f9957b + ", frames=" + this.f9958c + ", causedBy=" + this.f9959d + ", overflowCount=" + this.e + "}";
    }

    public boolean equals(Object obj) {
        String str;
        aa.e.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.e.d.a.b.c)) {
            return false;
        }
        aa.e.d.a.b.c cVar2 = (aa.e.d.a.b.c) obj;
        return this.f9956a.equals(cVar2.a()) && ((str = this.f9957b) != null ? str.equals(cVar2.b()) : cVar2.b() == null) && this.f9958c.equals(cVar2.c()) && ((cVar = this.f9959d) != null ? cVar.equals(cVar2.d()) : cVar2.d() == null) && this.e == cVar2.e();
    }

    public int hashCode() {
        int iHashCode = (this.f9956a.hashCode() ^ 1000003) * 1000003;
        String str = this.f9957b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f9958c.hashCode()) * 1000003;
        aa.e.d.a.b.c cVar = this.f9959d;
        return ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003) ^ this.e;
    }

    static final class a extends aa.e.d.a.b.c.AbstractC0211a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ab<aa.e.d.a.b.AbstractC0214e.AbstractC0216b> f9962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private aa.e.d.a.b.c f9963d;
        private Integer e;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.c.AbstractC0211a
        public aa.e.d.a.b.c.AbstractC0211a a(String str) {
            Objects.requireNonNull(str, "Null type");
            this.f9960a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.c.AbstractC0211a
        public aa.e.d.a.b.c.AbstractC0211a b(String str) {
            this.f9961b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.c.AbstractC0211a
        public aa.e.d.a.b.c.AbstractC0211a a(ab<aa.e.d.a.b.AbstractC0214e.AbstractC0216b> abVar) {
            Objects.requireNonNull(abVar, "Null frames");
            this.f9962c = abVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.c.AbstractC0211a
        public aa.e.d.a.b.c.AbstractC0211a a(aa.e.d.a.b.c cVar) {
            this.f9963d = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.c.AbstractC0211a
        public aa.e.d.a.b.c.AbstractC0211a a(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.c.AbstractC0211a
        public aa.e.d.a.b.c a() {
            String str = this.f9960a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " type";
            }
            if (this.f9962c == null) {
                str2 = str2 + " frames";
            }
            if (this.e == null) {
                str2 = str2 + " overflowCount";
            }
            if (!str2.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str2);
            }
            return new o(this.f9960a, this.f9961b, this.f9962c, this.f9963d, this.e.intValue());
        }
    }
}
