package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class v extends aa.e.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10002a;

    private v(String str) {
        this.f10002a = str;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.f
    public String a() {
        return this.f10002a;
    }

    public String toString() {
        return "User{identifier=" + this.f10002a + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aa.e.f) {
            return this.f10002a.equals(((aa.e.f) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f10002a.hashCode() ^ 1000003;
    }

    static final class a extends aa.e.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f10003a;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.f.a
        public aa.e.f.a a(String str) {
            Objects.requireNonNull(str, "Null identifier");
            this.f10003a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.f.a
        public aa.e.f a() {
            String str = this.f10003a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " identifier";
            }
            if (!str2.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str2);
            }
            return new v(this.f10003a);
        }
    }
}
