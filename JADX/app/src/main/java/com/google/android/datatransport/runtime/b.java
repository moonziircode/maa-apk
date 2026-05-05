package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.l;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class b extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f4705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.c<?> f4707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.e<?, byte[]> f4708d;
    private final com.google.android.datatransport.b e;

    private b(m mVar, String str, com.google.android.datatransport.c<?> cVar, com.google.android.datatransport.e<?, byte[]> eVar, com.google.android.datatransport.b bVar) {
        this.f4705a = mVar;
        this.f4706b = str;
        this.f4707c = cVar;
        this.f4708d = eVar;
        this.e = bVar;
    }

    @Override // com.google.android.datatransport.runtime.l
    public m a() {
        return this.f4705a;
    }

    @Override // com.google.android.datatransport.runtime.l
    public String b() {
        return this.f4706b;
    }

    @Override // com.google.android.datatransport.runtime.l
    com.google.android.datatransport.c<?> c() {
        return this.f4707c;
    }

    @Override // com.google.android.datatransport.runtime.l
    com.google.android.datatransport.e<?, byte[]> d() {
        return this.f4708d;
    }

    @Override // com.google.android.datatransport.runtime.l
    public com.google.android.datatransport.b e() {
        return this.e;
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f4705a + ", transportName=" + this.f4706b + ", event=" + this.f4707c + ", transformer=" + this.f4708d + ", encoding=" + this.e + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f4705a.equals(lVar.a()) && this.f4706b.equals(lVar.b()) && this.f4707c.equals(lVar.c()) && this.f4708d.equals(lVar.d()) && this.e.equals(lVar.e());
    }

    public int hashCode() {
        return ((((((((this.f4705a.hashCode() ^ 1000003) * 1000003) ^ this.f4706b.hashCode()) * 1000003) ^ this.f4707c.hashCode()) * 1000003) ^ this.f4708d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    static final class a extends l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private m f4709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.android.datatransport.c<?> f4711c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.google.android.datatransport.e<?, byte[]> f4712d;
        private com.google.android.datatransport.b e;

        a() {
        }

        @Override // com.google.android.datatransport.runtime.l.a
        public l.a a(m mVar) {
            Objects.requireNonNull(mVar, "Null transportContext");
            this.f4709a = mVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.l.a
        public l.a a(String str) {
            Objects.requireNonNull(str, "Null transportName");
            this.f4710b = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.l.a
        l.a a(com.google.android.datatransport.c<?> cVar) {
            Objects.requireNonNull(cVar, "Null event");
            this.f4711c = cVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.l.a
        l.a a(com.google.android.datatransport.e<?, byte[]> eVar) {
            Objects.requireNonNull(eVar, "Null transformer");
            this.f4712d = eVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.l.a
        l.a a(com.google.android.datatransport.b bVar) {
            Objects.requireNonNull(bVar, "Null encoding");
            this.e = bVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.l.a
        public l a() {
            m mVar = this.f4709a;
            String str = BuildConfig.FLAVOR;
            if (mVar == null) {
                str = BuildConfig.FLAVOR + " transportContext";
            }
            if (this.f4710b == null) {
                str = str + " transportName";
            }
            if (this.f4711c == null) {
                str = str + " event";
            }
            if (this.f4712d == null) {
                str = str + " transformer";
            }
            if (this.e == null) {
                str = str + " encoding";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new b(this.f4709a, this.f4710b, this.f4711c, this.f4712d, this.e);
        }
    }
}
