package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class q extends aa.e.d.a.b.AbstractC0214e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ab<aa.e.d.a.b.AbstractC0214e.AbstractC0216b> f9972c;

    private q(String str, int i, ab<aa.e.d.a.b.AbstractC0214e.AbstractC0216b> abVar) {
        this.f9970a = str;
        this.f9971b = i;
        this.f9972c = abVar;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e
    public String a() {
        return this.f9970a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e
    public int b() {
        return this.f9971b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e
    public ab<aa.e.d.a.b.AbstractC0214e.AbstractC0216b> c() {
        return this.f9972c;
    }

    public String toString() {
        return "Thread{name=" + this.f9970a + ", importance=" + this.f9971b + ", frames=" + this.f9972c + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.e.d.a.b.AbstractC0214e)) {
            return false;
        }
        aa.e.d.a.b.AbstractC0214e abstractC0214e = (aa.e.d.a.b.AbstractC0214e) obj;
        return this.f9970a.equals(abstractC0214e.a()) && this.f9971b == abstractC0214e.b() && this.f9972c.equals(abstractC0214e.c());
    }

    public int hashCode() {
        return ((((this.f9970a.hashCode() ^ 1000003) * 1000003) ^ this.f9971b) * 1000003) ^ this.f9972c.hashCode();
    }

    static final class a extends aa.e.d.a.b.AbstractC0214e.AbstractC0215a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f9974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ab<aa.e.d.a.b.AbstractC0214e.AbstractC0216b> f9975c;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0215a
        public aa.e.d.a.b.AbstractC0214e.AbstractC0215a a(String str) {
            Objects.requireNonNull(str, "Null name");
            this.f9973a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0215a
        public aa.e.d.a.b.AbstractC0214e.AbstractC0215a a(int i) {
            this.f9974b = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0215a
        public aa.e.d.a.b.AbstractC0214e.AbstractC0215a a(ab<aa.e.d.a.b.AbstractC0214e.AbstractC0216b> abVar) {
            Objects.requireNonNull(abVar, "Null frames");
            this.f9975c = abVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0214e.AbstractC0215a
        public aa.e.d.a.b.AbstractC0214e a() {
            String str = this.f9973a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " name";
            }
            if (this.f9974b == null) {
                str2 = str2 + " importance";
            }
            if (this.f9975c == null) {
                str2 = str2 + " frames";
            }
            if (!str2.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str2);
            }
            return new q(this.f9973a, this.f9974b.intValue(), this.f9975c);
        }
    }
}
