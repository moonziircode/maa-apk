package com.google.android.datatransport.cct.a;

import com.google.android.datatransport.cct.a.a;

/* JADX INFO: loaded from: classes.dex */
final class c extends com.google.android.datatransport.cct.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f4627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4630d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;

    private c(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f4627a = num;
        this.f4628b = str;
        this.f4629c = str2;
        this.f4630d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
    }

    @Override // com.google.android.datatransport.cct.a.a
    public Integer a() {
        return this.f4627a;
    }

    @Override // com.google.android.datatransport.cct.a.a
    public String b() {
        return this.f4628b;
    }

    @Override // com.google.android.datatransport.cct.a.a
    public String c() {
        return this.f4629c;
    }

    @Override // com.google.android.datatransport.cct.a.a
    public String d() {
        return this.f4630d;
    }

    @Override // com.google.android.datatransport.cct.a.a
    public String e() {
        return this.e;
    }

    @Override // com.google.android.datatransport.cct.a.a
    public String f() {
        return this.f;
    }

    @Override // com.google.android.datatransport.cct.a.a
    public String g() {
        return this.g;
    }

    @Override // com.google.android.datatransport.cct.a.a
    public String h() {
        return this.h;
    }

    @Override // com.google.android.datatransport.cct.a.a
    public String i() {
        return this.i;
    }

    @Override // com.google.android.datatransport.cct.a.a
    public String j() {
        return this.j;
    }

    @Override // com.google.android.datatransport.cct.a.a
    public String k() {
        return this.k;
    }

    @Override // com.google.android.datatransport.cct.a.a
    public String l() {
        return this.l;
    }

    public String toString() {
        return "AndroidClientInfo{sdkVersion=" + this.f4627a + ", model=" + this.f4628b + ", hardware=" + this.f4629c + ", device=" + this.f4630d + ", product=" + this.e + ", osBuild=" + this.f + ", manufacturer=" + this.g + ", fingerprint=" + this.h + ", locale=" + this.i + ", country=" + this.j + ", mccMnc=" + this.k + ", applicationBuild=" + this.l + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.android.datatransport.cct.a.a)) {
            return false;
        }
        com.google.android.datatransport.cct.a.a aVar = (com.google.android.datatransport.cct.a.a) obj;
        Integer num = this.f4627a;
        if (num != null ? num.equals(aVar.a()) : aVar.a() == null) {
            String str = this.f4628b;
            if (str != null ? str.equals(aVar.b()) : aVar.b() == null) {
                String str2 = this.f4629c;
                if (str2 != null ? str2.equals(aVar.c()) : aVar.c() == null) {
                    String str3 = this.f4630d;
                    if (str3 != null ? str3.equals(aVar.d()) : aVar.d() == null) {
                        String str4 = this.e;
                        if (str4 != null ? str4.equals(aVar.e()) : aVar.e() == null) {
                            String str5 = this.f;
                            if (str5 != null ? str5.equals(aVar.f()) : aVar.f() == null) {
                                String str6 = this.g;
                                if (str6 != null ? str6.equals(aVar.g()) : aVar.g() == null) {
                                    String str7 = this.h;
                                    if (str7 != null ? str7.equals(aVar.h()) : aVar.h() == null) {
                                        String str8 = this.i;
                                        if (str8 != null ? str8.equals(aVar.i()) : aVar.i() == null) {
                                            String str9 = this.j;
                                            if (str9 != null ? str9.equals(aVar.j()) : aVar.j() == null) {
                                                String str10 = this.k;
                                                if (str10 != null ? str10.equals(aVar.k()) : aVar.k() == null) {
                                                    String str11 = this.l;
                                                    if (str11 == null) {
                                                        if (aVar.l() == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(aVar.l())) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f4627a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f4628b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f4629c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f4630d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.l;
        return iHashCode11 ^ (str11 != null ? str11.hashCode() : 0);
    }

    static final class a extends a.AbstractC0116a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f4631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f4634d;
        private String e;
        private String f;
        private String g;
        private String h;
        private String i;
        private String j;
        private String k;
        private String l;

        a() {
        }

        @Override // com.google.android.datatransport.cct.a.a.AbstractC0116a
        public a.AbstractC0116a a(Integer num) {
            this.f4631a = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.a.AbstractC0116a
        public a.AbstractC0116a a(String str) {
            this.f4632b = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.a.AbstractC0116a
        public a.AbstractC0116a b(String str) {
            this.f4633c = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.a.AbstractC0116a
        public a.AbstractC0116a c(String str) {
            this.f4634d = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.a.AbstractC0116a
        public a.AbstractC0116a d(String str) {
            this.e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.a.AbstractC0116a
        public a.AbstractC0116a e(String str) {
            this.f = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.a.AbstractC0116a
        public a.AbstractC0116a f(String str) {
            this.g = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.a.AbstractC0116a
        public a.AbstractC0116a g(String str) {
            this.h = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.a.AbstractC0116a
        public a.AbstractC0116a i(String str) {
            this.i = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.a.AbstractC0116a
        public a.AbstractC0116a h(String str) {
            this.j = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.a.AbstractC0116a
        public a.AbstractC0116a j(String str) {
            this.k = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.a.AbstractC0116a
        public a.AbstractC0116a k(String str) {
            this.l = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.a.AbstractC0116a
        public com.google.android.datatransport.cct.a.a a() {
            return new c(this.f4631a, this.f4632b, this.f4633c, this.f4634d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
        }
    }
}
