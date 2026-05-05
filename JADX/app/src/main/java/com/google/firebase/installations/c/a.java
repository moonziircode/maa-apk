package com.google.firebase.installations.c;

import com.google.firebase.installations.c.d;

/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f10141d;
    private final d.b e;

    private a(String str, String str2, String str3, f fVar, d.b bVar) {
        this.f10138a = str;
        this.f10139b = str2;
        this.f10140c = str3;
        this.f10141d = fVar;
        this.e = bVar;
    }

    @Override // com.google.firebase.installations.c.d
    public String a() {
        return this.f10138a;
    }

    @Override // com.google.firebase.installations.c.d
    public String b() {
        return this.f10139b;
    }

    @Override // com.google.firebase.installations.c.d
    public String c() {
        return this.f10140c;
    }

    @Override // com.google.firebase.installations.c.d
    public f d() {
        return this.f10141d;
    }

    @Override // com.google.firebase.installations.c.d
    public d.b e() {
        return this.e;
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f10138a + ", fid=" + this.f10139b + ", refreshToken=" + this.f10140c + ", authToken=" + this.f10141d + ", responseCode=" + this.e + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f10138a;
        if (str != null ? str.equals(dVar.a()) : dVar.a() == null) {
            String str2 = this.f10139b;
            if (str2 != null ? str2.equals(dVar.b()) : dVar.b() == null) {
                String str3 = this.f10140c;
                if (str3 != null ? str3.equals(dVar.c()) : dVar.c() == null) {
                    f fVar = this.f10141d;
                    if (fVar != null ? fVar.equals(dVar.d()) : dVar.d() == null) {
                        d.b bVar = this.e;
                        if (bVar == null) {
                            if (dVar.e() == null) {
                                return true;
                            }
                        } else if (bVar.equals(dVar.e())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f10138a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f10139b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f10140c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        f fVar = this.f10141d;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        d.b bVar = this.e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    /* JADX INFO: renamed from: com.google.firebase.installations.c.a$a, reason: collision with other inner class name */
    static final class C0224a extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f10142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f10143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f10144c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f10145d;
        private d.b e;

        C0224a() {
        }

        @Override // com.google.firebase.installations.c.d.a
        public d.a a(String str) {
            this.f10142a = str;
            return this;
        }

        @Override // com.google.firebase.installations.c.d.a
        public d.a b(String str) {
            this.f10143b = str;
            return this;
        }

        @Override // com.google.firebase.installations.c.d.a
        public d.a c(String str) {
            this.f10144c = str;
            return this;
        }

        @Override // com.google.firebase.installations.c.d.a
        public d.a a(f fVar) {
            this.f10145d = fVar;
            return this;
        }

        @Override // com.google.firebase.installations.c.d.a
        public d.a a(d.b bVar) {
            this.e = bVar;
            return this;
        }

        @Override // com.google.firebase.installations.c.d.a
        public d a() {
            return new a(this.f10142a, this.f10143b, this.f10144c, this.f10145d, this.e);
        }
    }
}
