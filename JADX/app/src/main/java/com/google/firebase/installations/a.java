package com.google.firebase.installations;

import com.google.firebase.installations.h;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10108c;

    private a(String str, long j, long j2) {
        this.f10106a = str;
        this.f10107b = j;
        this.f10108c = j2;
    }

    @Override // com.google.firebase.installations.h
    public String a() {
        return this.f10106a;
    }

    @Override // com.google.firebase.installations.h
    public long b() {
        return this.f10107b;
    }

    @Override // com.google.firebase.installations.h
    public long c() {
        return this.f10108c;
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f10106a + ", tokenExpirationTimestamp=" + this.f10107b + ", tokenCreationTimestamp=" + this.f10108c + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f10106a.equals(hVar.a()) && this.f10107b == hVar.b() && this.f10108c == hVar.c();
    }

    public int hashCode() {
        int iHashCode = (this.f10106a.hashCode() ^ 1000003) * 1000003;
        long j = this.f10107b;
        long j2 = this.f10108c;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    /* JADX INFO: renamed from: com.google.firebase.installations.a$a, reason: collision with other inner class name */
    static final class C0222a extends h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f10109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f10110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f10111c;

        C0222a() {
        }

        @Override // com.google.firebase.installations.h.a
        public h.a a(String str) {
            Objects.requireNonNull(str, "Null token");
            this.f10109a = str;
            return this;
        }

        @Override // com.google.firebase.installations.h.a
        public h.a a(long j) {
            this.f10110b = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.h.a
        public h.a b(long j) {
            this.f10111c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.h.a
        public h a() {
            String str = this.f10109a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " token";
            }
            if (this.f10110b == null) {
                str2 = str2 + " tokenExpirationTimestamp";
            }
            if (this.f10111c == null) {
                str2 = str2 + " tokenCreationTimestamp";
            }
            if (!str2.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str2);
            }
            return new a(this.f10109a, this.f10110b.longValue(), this.f10111c.longValue());
        }
    }
}
