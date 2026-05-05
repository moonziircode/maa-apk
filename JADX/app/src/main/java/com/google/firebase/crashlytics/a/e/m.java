package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class m extends aa.e.d.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ab<aa.e.d.a.b.AbstractC0214e> f9940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final aa.e.d.a.b.c f9941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final aa.a f9942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final aa.e.d.a.b.AbstractC0212d f9943d;
    private final ab<aa.e.d.a.b.AbstractC0208a> e;

    private m(ab<aa.e.d.a.b.AbstractC0214e> abVar, aa.e.d.a.b.c cVar, aa.a aVar, aa.e.d.a.b.AbstractC0212d abstractC0212d, ab<aa.e.d.a.b.AbstractC0208a> abVar2) {
        this.f9940a = abVar;
        this.f9941b = cVar;
        this.f9942c = aVar;
        this.f9943d = abstractC0212d;
        this.e = abVar2;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b
    public ab<aa.e.d.a.b.AbstractC0214e> a() {
        return this.f9940a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b
    public aa.e.d.a.b.c b() {
        return this.f9941b;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b
    public aa.a c() {
        return this.f9942c;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b
    public aa.e.d.a.b.AbstractC0212d d() {
        return this.f9943d;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b
    public ab<aa.e.d.a.b.AbstractC0208a> e() {
        return this.e;
    }

    public String toString() {
        return "Execution{threads=" + this.f9940a + ", exception=" + this.f9941b + ", appExitInfo=" + this.f9942c + ", signal=" + this.f9943d + ", binaries=" + this.e + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.e.d.a.b)) {
            return false;
        }
        aa.e.d.a.b bVar = (aa.e.d.a.b) obj;
        ab<aa.e.d.a.b.AbstractC0214e> abVar = this.f9940a;
        if (abVar != null ? abVar.equals(bVar.a()) : bVar.a() == null) {
            aa.e.d.a.b.c cVar = this.f9941b;
            if (cVar != null ? cVar.equals(bVar.b()) : bVar.b() == null) {
                aa.a aVar = this.f9942c;
                if (aVar != null ? aVar.equals(bVar.c()) : bVar.c() == null) {
                    if (this.f9943d.equals(bVar.d()) && this.e.equals(bVar.e())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        ab<aa.e.d.a.b.AbstractC0214e> abVar = this.f9940a;
        int iHashCode = ((abVar == null ? 0 : abVar.hashCode()) ^ 1000003) * 1000003;
        aa.e.d.a.b.c cVar = this.f9941b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        aa.a aVar = this.f9942c;
        return ((((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ this.f9943d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    static final class a extends aa.e.d.a.b.AbstractC0210b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ab<aa.e.d.a.b.AbstractC0214e> f9944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private aa.e.d.a.b.c f9945b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private aa.a f9946c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private aa.e.d.a.b.AbstractC0212d f9947d;
        private ab<aa.e.d.a.b.AbstractC0208a> e;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0210b
        public aa.e.d.a.b.AbstractC0210b a(ab<aa.e.d.a.b.AbstractC0214e> abVar) {
            this.f9944a = abVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0210b
        public aa.e.d.a.b.AbstractC0210b a(aa.e.d.a.b.c cVar) {
            this.f9945b = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0210b
        public aa.e.d.a.b.AbstractC0210b a(aa.a aVar) {
            this.f9946c = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0210b
        public aa.e.d.a.b.AbstractC0210b a(aa.e.d.a.b.AbstractC0212d abstractC0212d) {
            Objects.requireNonNull(abstractC0212d, "Null signal");
            this.f9947d = abstractC0212d;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0210b
        public aa.e.d.a.b.AbstractC0210b b(ab<aa.e.d.a.b.AbstractC0208a> abVar) {
            Objects.requireNonNull(abVar, "Null binaries");
            this.e = abVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.e.d.a.b.AbstractC0210b
        public aa.e.d.a.b a() {
            aa.e.d.a.b.AbstractC0212d abstractC0212d = this.f9947d;
            String str = BuildConfig.FLAVOR;
            if (abstractC0212d == null) {
                str = BuildConfig.FLAVOR + " signal";
            }
            if (this.e == null) {
                str = str + " binaries";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new m(this.f9944a, this.f9945b, this.f9946c, this.f9947d, this.e);
        }
    }
}
