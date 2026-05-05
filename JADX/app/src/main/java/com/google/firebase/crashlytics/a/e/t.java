package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class t extends aa.e.d.AbstractC0218d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9992a;

    private t(String str) {
        this.f9992a = str;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.AbstractC0218d
    public String a() {
        return this.f9992a;
    }

    public String toString() {
        return "Log{content=" + this.f9992a + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aa.e.d.AbstractC0218d) {
            return this.f9992a.equals(((aa.e.d.AbstractC0218d) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f9992a.hashCode() ^ 1000003;
    }

    static final class a extends aa.e.d.AbstractC0218d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9993a;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.AbstractC0218d.a
        public aa.e.d.AbstractC0218d.a a(String str) {
            Objects.requireNonNull(str, "Null content");
            this.f9993a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.AbstractC0218d.a
        public aa.e.d.AbstractC0218d a() {
            String str = this.f9993a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " content";
            }
            if (!str2.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str2);
            }
            return new t(this.f9993a);
        }
    }
}
