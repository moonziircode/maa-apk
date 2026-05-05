package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.h;
import com.karumi.dexter.BuildConfig;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f4692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f4693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f4694d;
    private final long e;
    private final Map<String, String> f;

    private a(String str, Integer num, g gVar, long j, long j2, Map<String, String> map) {
        this.f4691a = str;
        this.f4692b = num;
        this.f4693c = gVar;
        this.f4694d = j;
        this.e = j2;
        this.f = map;
    }

    @Override // com.google.android.datatransport.runtime.h
    public String a() {
        return this.f4691a;
    }

    @Override // com.google.android.datatransport.runtime.h
    public Integer b() {
        return this.f4692b;
    }

    @Override // com.google.android.datatransport.runtime.h
    public g c() {
        return this.f4693c;
    }

    @Override // com.google.android.datatransport.runtime.h
    public long d() {
        return this.f4694d;
    }

    @Override // com.google.android.datatransport.runtime.h
    public long e() {
        return this.e;
    }

    @Override // com.google.android.datatransport.runtime.h
    protected Map<String, String> f() {
        return this.f;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f4691a + ", code=" + this.f4692b + ", encodedPayload=" + this.f4693c + ", eventMillis=" + this.f4694d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f4691a.equals(hVar.a()) && ((num = this.f4692b) != null ? num.equals(hVar.b()) : hVar.b() == null) && this.f4693c.equals(hVar.c()) && this.f4694d == hVar.d() && this.e == hVar.e() && this.f.equals(hVar.f());
    }

    public int hashCode() {
        int iHashCode = (this.f4691a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f4692b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f4693c.hashCode()) * 1000003;
        long j = this.f4694d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f.hashCode();
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.a$a, reason: collision with other inner class name */
    static final class C0119a extends h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f4696b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g f4697c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f4698d;
        private Long e;
        private Map<String, String> f;

        C0119a() {
        }

        @Override // com.google.android.datatransport.runtime.h.a
        public h.a a(String str) {
            Objects.requireNonNull(str, "Null transportName");
            this.f4695a = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.h.a
        public h.a a(Integer num) {
            this.f4696b = num;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.h.a
        public h.a a(g gVar) {
            Objects.requireNonNull(gVar, "Null encodedPayload");
            this.f4697c = gVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.h.a
        public h.a a(long j) {
            this.f4698d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.h.a
        public h.a b(long j) {
            this.e = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.h.a
        protected h.a a(Map<String, String> map) {
            Objects.requireNonNull(map, "Null autoMetadata");
            this.f = map;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.h.a
        protected Map<String, String> a() {
            Map<String, String> map = this.f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // com.google.android.datatransport.runtime.h.a
        public h b() {
            String str = this.f4695a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " transportName";
            }
            if (this.f4697c == null) {
                str2 = str2 + " encodedPayload";
            }
            if (this.f4698d == null) {
                str2 = str2 + " eventMillis";
            }
            if (this.e == null) {
                str2 = str2 + " uptimeMillis";
            }
            if (this.f == null) {
                str2 = str2 + " autoMetadata";
            }
            if (!str2.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str2);
            }
            return new a(this.f4695a, this.f4696b, this.f4697c, this.f4698d.longValue(), this.e.longValue(), this.f);
        }
    }
}
