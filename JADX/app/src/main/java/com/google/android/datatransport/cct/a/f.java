package com.google.android.datatransport.cct.a;

import com.google.android.datatransport.cct.a.l;
import com.karumi.dexter.BuildConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class f extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f4641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f4643d;
    private final String e;
    private final long f;
    private final o g;

    private f(long j, Integer num, long j2, byte[] bArr, String str, long j3, o oVar) {
        this.f4640a = j;
        this.f4641b = num;
        this.f4642c = j2;
        this.f4643d = bArr;
        this.e = str;
        this.f = j3;
        this.g = oVar;
    }

    @Override // com.google.android.datatransport.cct.a.l
    public long a() {
        return this.f4640a;
    }

    @Override // com.google.android.datatransport.cct.a.l
    public Integer b() {
        return this.f4641b;
    }

    @Override // com.google.android.datatransport.cct.a.l
    public long c() {
        return this.f4642c;
    }

    @Override // com.google.android.datatransport.cct.a.l
    public byte[] d() {
        return this.f4643d;
    }

    @Override // com.google.android.datatransport.cct.a.l
    public String e() {
        return this.e;
    }

    @Override // com.google.android.datatransport.cct.a.l
    public long f() {
        return this.f;
    }

    @Override // com.google.android.datatransport.cct.a.l
    public o g() {
        return this.g;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f4640a + ", eventCode=" + this.f4641b + ", eventUptimeMs=" + this.f4642c + ", sourceExtension=" + Arrays.toString(this.f4643d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f4640a == lVar.a() && ((num = this.f4641b) != null ? num.equals(lVar.b()) : lVar.b() == null) && this.f4642c == lVar.c()) {
            if (Arrays.equals(this.f4643d, lVar instanceof f ? ((f) lVar).f4643d : lVar.d()) && ((str = this.e) != null ? str.equals(lVar.e()) : lVar.e() == null) && this.f == lVar.f()) {
                o oVar = this.g;
                if (oVar == null) {
                    if (lVar.g() == null) {
                        return true;
                    }
                } else if (oVar.equals(lVar.g())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f4640a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f4641b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j2 = this.f4642c;
        int iHashCode2 = (((((i ^ iHashCode) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f4643d)) * 1000003;
        String str = this.e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j3 = this.f;
        int i2 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        o oVar = this.g;
        return i2 ^ (oVar != null ? oVar.hashCode() : 0);
    }

    static final class a extends l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f4644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f4645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f4646c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f4647d;
        private String e;
        private Long f;
        private o g;

        a() {
        }

        @Override // com.google.android.datatransport.cct.a.l.a
        public l.a a(long j) {
            this.f4644a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.l.a
        public l.a a(Integer num) {
            this.f4645b = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.l.a
        public l.a b(long j) {
            this.f4646c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.l.a
        l.a a(byte[] bArr) {
            this.f4647d = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.l.a
        l.a a(String str) {
            this.e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.l.a
        public l.a c(long j) {
            this.f = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.l.a
        public l.a a(o oVar) {
            this.g = oVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.l.a
        public l a() {
            Long l = this.f4644a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " eventTimeMs";
            }
            if (this.f4646c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new f(this.f4644a.longValue(), this.f4645b, this.f4646c.longValue(), this.f4647d, this.e, this.f.longValue(), this.g);
        }
    }
}
