package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class d extends aa.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9888b;

    private d(String str, String str2) {
        this.f9887a = str;
        this.f9888b = str2;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.c
    public String a() {
        return this.f9887a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.c
    public String b() {
        return this.f9888b;
    }

    public String toString() {
        return "CustomAttribute{key=" + this.f9887a + ", value=" + this.f9888b + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.c)) {
            return false;
        }
        aa.c cVar = (aa.c) obj;
        return this.f9887a.equals(cVar.a()) && this.f9888b.equals(cVar.b());
    }

    public int hashCode() {
        return ((this.f9887a.hashCode() ^ 1000003) * 1000003) ^ this.f9888b.hashCode();
    }

    static final class a extends aa.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9890b;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.c.a
        public aa.c.a a(String str) {
            Objects.requireNonNull(str, "Null key");
            this.f9889a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.c.a
        public aa.c.a b(String str) {
            Objects.requireNonNull(str, "Null value");
            this.f9890b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.c.a
        public aa.c a() {
            String str = this.f9889a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " key";
            }
            if (this.f9890b == null) {
                str2 = str2 + " value";
            }
            if (!str2.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str2);
            }
            return new d(this.f9889a, this.f9890b);
        }
    }
}
