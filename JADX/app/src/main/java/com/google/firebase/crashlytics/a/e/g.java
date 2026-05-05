package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class g extends aa.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Long f9902d;
    private final boolean e;
    private final aa.e.a f;
    private final aa.e.f g;
    private final aa.e.AbstractC0219e h;
    private final aa.e.c i;
    private final ab<aa.e.d> j;
    private final int k;

    private g(String str, String str2, long j, Long l, boolean z, aa.e.a aVar, aa.e.f fVar, aa.e.AbstractC0219e abstractC0219e, aa.e.c cVar, ab<aa.e.d> abVar, int i) {
        this.f9899a = str;
        this.f9900b = str2;
        this.f9901c = j;
        this.f9902d = l;
        this.e = z;
        this.f = aVar;
        this.g = fVar;
        this.h = abstractC0219e;
        this.i = cVar;
        this.j = abVar;
        this.k = i;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e
    public String a() {
        return this.f9899a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e
    public String b() {
        return this.f9900b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e
    public long c() {
        return this.f9901c;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e
    public Long d() {
        return this.f9902d;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e
    public boolean e() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e
    public aa.e.a f() {
        return this.f;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e
    public aa.e.f g() {
        return this.g;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e
    public aa.e.AbstractC0219e h() {
        return this.h;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e
    public aa.e.c i() {
        return this.i;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e
    public ab<aa.e.d> j() {
        return this.j;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e
    public int k() {
        return this.k;
    }

    public String toString() {
        return "Session{generator=" + this.f9899a + ", identifier=" + this.f9900b + ", startedAt=" + this.f9901c + ", endedAt=" + this.f9902d + ", crashed=" + this.e + ", app=" + this.f + ", user=" + this.g + ", os=" + this.h + ", device=" + this.i + ", events=" + this.j + ", generatorType=" + this.k + "}";
    }

    public boolean equals(Object obj) {
        Long l;
        aa.e.f fVar;
        aa.e.AbstractC0219e abstractC0219e;
        aa.e.c cVar;
        ab<aa.e.d> abVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.e)) {
            return false;
        }
        aa.e eVar = (aa.e) obj;
        return this.f9899a.equals(eVar.a()) && this.f9900b.equals(eVar.b()) && this.f9901c == eVar.c() && ((l = this.f9902d) != null ? l.equals(eVar.d()) : eVar.d() == null) && this.e == eVar.e() && this.f.equals(eVar.f()) && ((fVar = this.g) != null ? fVar.equals(eVar.g()) : eVar.g() == null) && ((abstractC0219e = this.h) != null ? abstractC0219e.equals(eVar.h()) : eVar.h() == null) && ((cVar = this.i) != null ? cVar.equals(eVar.i()) : eVar.i() == null) && ((abVar = this.j) != null ? abVar.equals(eVar.j()) : eVar.j() == null) && this.k == eVar.k();
    }

    public int hashCode() {
        int iHashCode = (((this.f9899a.hashCode() ^ 1000003) * 1000003) ^ this.f9900b.hashCode()) * 1000003;
        long j = this.f9901c;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        Long l = this.f9902d;
        int iHashCode2 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.e ? 1231 : 1237)) * 1000003) ^ this.f.hashCode()) * 1000003;
        aa.e.f fVar = this.g;
        int iHashCode3 = (iHashCode2 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        aa.e.AbstractC0219e abstractC0219e = this.h;
        int iHashCode4 = (iHashCode3 ^ (abstractC0219e == null ? 0 : abstractC0219e.hashCode())) * 1000003;
        aa.e.c cVar = this.i;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        ab<aa.e.d> abVar = this.j;
        return ((iHashCode5 ^ (abVar != null ? abVar.hashCode() : 0)) * 1000003) ^ this.k;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e
    public aa.e.b l() {
        return new a(this);
    }

    static final class a extends aa.e.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9904b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f9905c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f9906d;
        private Boolean e;
        private aa.e.a f;
        private aa.e.f g;
        private aa.e.AbstractC0219e h;
        private aa.e.c i;
        private ab<aa.e.d> j;
        private Integer k;

        a() {
        }

        private a(aa.e eVar) {
            this.f9903a = eVar.a();
            this.f9904b = eVar.b();
            this.f9905c = Long.valueOf(eVar.c());
            this.f9906d = eVar.d();
            this.e = Boolean.valueOf(eVar.e());
            this.f = eVar.f();
            this.g = eVar.g();
            this.h = eVar.h();
            this.i = eVar.i();
            this.j = eVar.j();
            this.k = Integer.valueOf(eVar.k());
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.b
        public aa.e.b a(String str) {
            Objects.requireNonNull(str, "Null generator");
            this.f9903a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.b
        public aa.e.b b(String str) {
            Objects.requireNonNull(str, "Null identifier");
            this.f9904b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.b
        public aa.e.b a(long j) {
            this.f9905c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.b
        public aa.e.b a(Long l) {
            this.f9906d = l;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.b
        public aa.e.b a(boolean z) {
            this.e = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.b
        public aa.e.b a(aa.e.a aVar) {
            Objects.requireNonNull(aVar, "Null app");
            this.f = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.b
        public aa.e.b a(aa.e.f fVar) {
            this.g = fVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.b
        public aa.e.b a(aa.e.AbstractC0219e abstractC0219e) {
            this.h = abstractC0219e;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.b
        public aa.e.b a(aa.e.c cVar) {
            this.i = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.b
        public aa.e.b a(ab<aa.e.d> abVar) {
            this.j = abVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.b
        public aa.e.b a(int i) {
            this.k = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.b
        public aa.e a() {
            String str = this.f9903a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " generator";
            }
            if (this.f9904b == null) {
                str2 = str2 + " identifier";
            }
            if (this.f9905c == null) {
                str2 = str2 + " startedAt";
            }
            if (this.e == null) {
                str2 = str2 + " crashed";
            }
            if (this.f == null) {
                str2 = str2 + " app";
            }
            if (this.k == null) {
                str2 = str2 + " generatorType";
            }
            if (!str2.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str2);
            }
            return new g(this.f9903a, this.f9904b, this.f9905c.longValue(), this.f9906d, this.e.booleanValue(), this.f, this.g, this.h, this.i, this.j, this.k.intValue());
        }
    }
}
