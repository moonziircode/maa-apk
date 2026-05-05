package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class c extends aa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9882d;
    private final long e;
    private final long f;
    private final long g;
    private final String h;

    private c(int i, String str, int i2, int i3, long j, long j2, long j3, String str2) {
        this.f9879a = i;
        this.f9880b = str;
        this.f9881c = i2;
        this.f9882d = i3;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = str2;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.a
    public int a() {
        return this.f9879a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.a
    public String b() {
        return this.f9880b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.a
    public int c() {
        return this.f9881c;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.a
    public int d() {
        return this.f9882d;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.a
    public long e() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.a
    public long f() {
        return this.f;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.a
    public long g() {
        return this.g;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.a
    public String h() {
        return this.h;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.f9879a + ", processName=" + this.f9880b + ", reasonCode=" + this.f9881c + ", importance=" + this.f9882d + ", pss=" + this.e + ", rss=" + this.f + ", timestamp=" + this.g + ", traceFile=" + this.h + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.a)) {
            return false;
        }
        aa.a aVar = (aa.a) obj;
        if (this.f9879a == aVar.a() && this.f9880b.equals(aVar.b()) && this.f9881c == aVar.c() && this.f9882d == aVar.d() && this.e == aVar.e() && this.f == aVar.f() && this.g == aVar.g()) {
            String str = this.h;
            if (str == null) {
                if (aVar.h() == null) {
                    return true;
                }
            } else if (str.equals(aVar.h())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f9879a ^ 1000003) * 1000003) ^ this.f9880b.hashCode()) * 1000003) ^ this.f9881c) * 1000003) ^ this.f9882d) * 1000003;
        long j = this.e;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.g;
        int i3 = (i2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        String str = this.h;
        return i3 ^ (str == null ? 0 : str.hashCode());
    }

    static final class a extends aa.a.AbstractC0205a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f9883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f9885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f9886d;
        private Long e;
        private Long f;
        private Long g;
        private String h;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.a.AbstractC0205a
        public aa.a.AbstractC0205a a(int i) {
            this.f9883a = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.a.AbstractC0205a
        public aa.a.AbstractC0205a a(String str) {
            Objects.requireNonNull(str, "Null processName");
            this.f9884b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.a.AbstractC0205a
        public aa.a.AbstractC0205a b(int i) {
            this.f9885c = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.a.AbstractC0205a
        public aa.a.AbstractC0205a c(int i) {
            this.f9886d = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.a.AbstractC0205a
        public aa.a.AbstractC0205a a(long j) {
            this.e = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.a.AbstractC0205a
        public aa.a.AbstractC0205a b(long j) {
            this.f = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.a.AbstractC0205a
        public aa.a.AbstractC0205a c(long j) {
            this.g = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.a.AbstractC0205a
        public aa.a.AbstractC0205a b(String str) {
            this.h = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.a.AbstractC0205a
        public aa.a a() {
            Integer num = this.f9883a;
            String str = BuildConfig.FLAVOR;
            if (num == null) {
                str = BuildConfig.FLAVOR + " pid";
            }
            if (this.f9884b == null) {
                str = str + " processName";
            }
            if (this.f9885c == null) {
                str = str + " reasonCode";
            }
            if (this.f9886d == null) {
                str = str + " importance";
            }
            if (this.e == null) {
                str = str + " pss";
            }
            if (this.f == null) {
                str = str + " rss";
            }
            if (this.g == null) {
                str = str + " timestamp";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new c(this.f9883a.intValue(), this.f9884b, this.f9885c.intValue(), this.f9886d.intValue(), this.e.longValue(), this.f.longValue(), this.g.longValue(), this.h);
        }
    }
}
