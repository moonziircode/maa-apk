package com.google.firebase.installations.c;

import com.google.firebase.installations.c.f;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.b f10148c;

    private b(String str, long j, f.b bVar) {
        this.f10146a = str;
        this.f10147b = j;
        this.f10148c = bVar;
    }

    @Override // com.google.firebase.installations.c.f
    public String a() {
        return this.f10146a;
    }

    @Override // com.google.firebase.installations.c.f
    public long b() {
        return this.f10147b;
    }

    @Override // com.google.firebase.installations.c.f
    public f.b c() {
        return this.f10148c;
    }

    public String toString() {
        return "TokenResult{token=" + this.f10146a + ", tokenExpirationTimestamp=" + this.f10147b + ", responseCode=" + this.f10148c + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.f10146a;
        if (str != null ? str.equals(fVar.a()) : fVar.a() == null) {
            if (this.f10147b == fVar.b()) {
                f.b bVar = this.f10148c;
                if (bVar == null) {
                    if (fVar.c() == null) {
                        return true;
                    }
                } else if (bVar.equals(fVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f10146a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f10147b;
        int i = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        f.b bVar = this.f10148c;
        return i ^ (bVar != null ? bVar.hashCode() : 0);
    }

    static final class a extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f10149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f10150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.b f10151c;

        a() {
        }

        @Override // com.google.firebase.installations.c.f.a
        public f.a a(String str) {
            this.f10149a = str;
            return this;
        }

        @Override // com.google.firebase.installations.c.f.a
        public f.a a(long j) {
            this.f10150b = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.c.f.a
        public f.a a(f.b bVar) {
            this.f10151c = bVar;
            return this;
        }

        @Override // com.google.firebase.installations.c.f.a
        public f a() {
            Long l = this.f10150b;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " tokenExpirationTimestamp";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new b(this.f10149a, this.f10150b.longValue(), this.f10151c);
        }
    }
}
