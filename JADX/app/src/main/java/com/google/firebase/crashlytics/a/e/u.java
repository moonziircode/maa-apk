package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class u extends aa.e.AbstractC0219e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f9997d;

    private u(int i, String str, String str2, boolean z) {
        this.f9994a = i;
        this.f9995b = str;
        this.f9996c = str2;
        this.f9997d = z;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.AbstractC0219e
    public int a() {
        return this.f9994a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.AbstractC0219e
    public String b() {
        return this.f9995b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.AbstractC0219e
    public String c() {
        return this.f9996c;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.AbstractC0219e
    public boolean d() {
        return this.f9997d;
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f9994a + ", version=" + this.f9995b + ", buildVersion=" + this.f9996c + ", jailbroken=" + this.f9997d + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.e.AbstractC0219e)) {
            return false;
        }
        aa.e.AbstractC0219e abstractC0219e = (aa.e.AbstractC0219e) obj;
        return this.f9994a == abstractC0219e.a() && this.f9995b.equals(abstractC0219e.b()) && this.f9996c.equals(abstractC0219e.c()) && this.f9997d == abstractC0219e.d();
    }

    public int hashCode() {
        return ((((((this.f9994a ^ 1000003) * 1000003) ^ this.f9995b.hashCode()) * 1000003) ^ this.f9996c.hashCode()) * 1000003) ^ (this.f9997d ? 1231 : 1237);
    }

    static final class a extends aa.e.AbstractC0219e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f9998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f10000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f10001d;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.AbstractC0219e.a
        public aa.e.AbstractC0219e.a a(int i) {
            this.f9998a = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.AbstractC0219e.a
        public aa.e.AbstractC0219e.a a(String str) {
            Objects.requireNonNull(str, "Null version");
            this.f9999b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.AbstractC0219e.a
        public aa.e.AbstractC0219e.a b(String str) {
            Objects.requireNonNull(str, "Null buildVersion");
            this.f10000c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.AbstractC0219e.a
        public aa.e.AbstractC0219e.a a(boolean z) {
            this.f10001d = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.AbstractC0219e.a
        public aa.e.AbstractC0219e a() {
            Integer num = this.f9998a;
            String str = BuildConfig.FLAVOR;
            if (num == null) {
                str = BuildConfig.FLAVOR + " platform";
            }
            if (this.f9999b == null) {
                str = str + " version";
            }
            if (this.f10000c == null) {
                str = str + " buildVersion";
            }
            if (this.f10001d == null) {
                str = str + " jailbroken";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new u(this.f9998a.intValue(), this.f9999b, this.f10000c, this.f10001d.booleanValue());
        }
    }
}
