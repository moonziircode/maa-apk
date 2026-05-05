package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class j extends aa.e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f9919d;
    private final long e;
    private final boolean f;
    private final int g;
    private final String h;
    private final String i;

    private j(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.f9916a = i;
        this.f9917b = str;
        this.f9918c = i2;
        this.f9919d = j;
        this.e = j2;
        this.f = z;
        this.g = i3;
        this.h = str2;
        this.i = str3;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.c
    public int a() {
        return this.f9916a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.c
    public String b() {
        return this.f9917b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.c
    public int c() {
        return this.f9918c;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.c
    public long d() {
        return this.f9919d;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.c
    public long e() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.c
    public boolean f() {
        return this.f;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.c
    public int g() {
        return this.g;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.c
    public String h() {
        return this.h;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.c
    public String i() {
        return this.i;
    }

    public String toString() {
        return "Device{arch=" + this.f9916a + ", model=" + this.f9917b + ", cores=" + this.f9918c + ", ram=" + this.f9919d + ", diskSpace=" + this.e + ", simulator=" + this.f + ", state=" + this.g + ", manufacturer=" + this.h + ", modelClass=" + this.i + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.e.c)) {
            return false;
        }
        aa.e.c cVar = (aa.e.c) obj;
        return this.f9916a == cVar.a() && this.f9917b.equals(cVar.b()) && this.f9918c == cVar.c() && this.f9919d == cVar.d() && this.e == cVar.e() && this.f == cVar.f() && this.g == cVar.g() && this.h.equals(cVar.h()) && this.i.equals(cVar.i());
    }

    public int hashCode() {
        int iHashCode = (((((this.f9916a ^ 1000003) * 1000003) ^ this.f9917b.hashCode()) * 1000003) ^ this.f9918c) * 1000003;
        long j = this.f9919d;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return ((((((((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i.hashCode();
    }

    static final class a extends aa.e.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f9920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f9922c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f9923d;
        private Long e;
        private Boolean f;
        private Integer g;
        private String h;
        private String i;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.c.a
        public aa.e.c.a a(int i) {
            this.f9920a = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.c.a
        public aa.e.c.a a(String str) {
            Objects.requireNonNull(str, "Null model");
            this.f9921b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.c.a
        public aa.e.c.a b(int i) {
            this.f9922c = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.c.a
        public aa.e.c.a a(long j) {
            this.f9923d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.c.a
        public aa.e.c.a b(long j) {
            this.e = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.c.a
        public aa.e.c.a a(boolean z) {
            this.f = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.c.a
        public aa.e.c.a c(int i) {
            this.g = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.c.a
        public aa.e.c.a b(String str) {
            Objects.requireNonNull(str, "Null manufacturer");
            this.h = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.c.a
        public aa.e.c.a c(String str) {
            Objects.requireNonNull(str, "Null modelClass");
            this.i = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.c.a
        public aa.e.c a() {
            Integer num = this.f9920a;
            String str = BuildConfig.FLAVOR;
            if (num == null) {
                str = BuildConfig.FLAVOR + " arch";
            }
            if (this.f9921b == null) {
                str = str + " model";
            }
            if (this.f9922c == null) {
                str = str + " cores";
            }
            if (this.f9923d == null) {
                str = str + " ram";
            }
            if (this.e == null) {
                str = str + " diskSpace";
            }
            if (this.f == null) {
                str = str + " simulator";
            }
            if (this.g == null) {
                str = str + " state";
            }
            if (this.h == null) {
                str = str + " manufacturer";
            }
            if (this.i == null) {
                str = str + " modelClass";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new j(this.f9920a.intValue(), this.f9921b, this.f9922c.intValue(), this.f9923d.longValue(), this.e.longValue(), this.f.booleanValue(), this.g.intValue(), this.h, this.i);
        }
    }
}
