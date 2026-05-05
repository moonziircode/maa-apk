package com.google.android.datatransport.cct.a;

import com.google.android.datatransport.cct.a.m;
import com.karumi.dexter.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f4650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f4651d;
    private final String e;
    private final List<l> f;
    private final p g;

    private g(long j, long j2, k kVar, Integer num, String str, List<l> list, p pVar) {
        this.f4648a = j;
        this.f4649b = j2;
        this.f4650c = kVar;
        this.f4651d = num;
        this.e = str;
        this.f = list;
        this.g = pVar;
    }

    @Override // com.google.android.datatransport.cct.a.m
    public long a() {
        return this.f4648a;
    }

    @Override // com.google.android.datatransport.cct.a.m
    public long b() {
        return this.f4649b;
    }

    @Override // com.google.android.datatransport.cct.a.m
    public k c() {
        return this.f4650c;
    }

    @Override // com.google.android.datatransport.cct.a.m
    public Integer d() {
        return this.f4651d;
    }

    @Override // com.google.android.datatransport.cct.a.m
    public String e() {
        return this.e;
    }

    @Override // com.google.android.datatransport.cct.a.m
    public List<l> f() {
        return this.f;
    }

    @Override // com.google.android.datatransport.cct.a.m
    public p g() {
        return this.g;
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f4648a + ", requestUptimeMs=" + this.f4649b + ", clientInfo=" + this.f4650c + ", logSource=" + this.f4651d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }

    public boolean equals(Object obj) {
        k kVar;
        Integer num;
        String str;
        List<l> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f4648a == mVar.a() && this.f4649b == mVar.b() && ((kVar = this.f4650c) != null ? kVar.equals(mVar.c()) : mVar.c() == null) && ((num = this.f4651d) != null ? num.equals(mVar.d()) : mVar.d() == null) && ((str = this.e) != null ? str.equals(mVar.e()) : mVar.e() == null) && ((list = this.f) != null ? list.equals(mVar.f()) : mVar.f() == null)) {
            p pVar = this.g;
            if (pVar == null) {
                if (mVar.g() == null) {
                    return true;
                }
            } else if (pVar.equals(mVar.g())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f4648a;
        long j2 = this.f4649b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        k kVar = this.f4650c;
        int iHashCode = (i ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        Integer num = this.f4651d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<l> list = this.f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        p pVar = this.g;
        return iHashCode4 ^ (pVar != null ? pVar.hashCode() : 0);
    }

    static final class a extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f4652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f4653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private k f4654c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f4655d;
        private String e;
        private List<l> f;
        private p g;

        a() {
        }

        @Override // com.google.android.datatransport.cct.a.m.a
        public m.a a(long j) {
            this.f4652a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.m.a
        public m.a b(long j) {
            this.f4653b = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.m.a
        public m.a a(k kVar) {
            this.f4654c = kVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.m.a
        m.a a(Integer num) {
            this.f4655d = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.m.a
        m.a a(String str) {
            this.e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.m.a
        public m.a a(List<l> list) {
            this.f = list;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.m.a
        public m.a a(p pVar) {
            this.g = pVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.m.a
        public m a() {
            Long l = this.f4652a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " requestTimeMs";
            }
            if (this.f4653b == null) {
                str = str + " requestUptimeMs";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new g(this.f4652a.longValue(), this.f4653b.longValue(), this.f4654c, this.f4655d, this.e, this.f, this.g);
        }
    }
}
