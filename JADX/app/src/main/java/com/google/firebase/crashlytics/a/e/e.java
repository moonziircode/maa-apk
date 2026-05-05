package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class e extends aa.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ab<aa.d.b> f9891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9892b;

    private e(ab<aa.d.b> abVar, String str) {
        this.f9891a = abVar;
        this.f9892b = str;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.d
    public ab<aa.d.b> a() {
        return this.f9891a;
    }

    @Override // com.google.firebase.crashlytics.a.e.aa.d
    public String b() {
        return this.f9892b;
    }

    public String toString() {
        return "FilesPayload{files=" + this.f9891a + ", orgId=" + this.f9892b + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aa.d)) {
            return false;
        }
        aa.d dVar = (aa.d) obj;
        if (this.f9891a.equals(dVar.a())) {
            String str = this.f9892b;
            if (str == null) {
                if (dVar.b() == null) {
                    return true;
                }
            } else if (str.equals(dVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f9891a.hashCode() ^ 1000003) * 1000003;
        String str = this.f9892b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    static final class a extends aa.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ab<aa.d.b> f9893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9894b;

        a() {
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.d.a
        public aa.d.a a(ab<aa.d.b> abVar) {
            Objects.requireNonNull(abVar, "Null files");
            this.f9893a = abVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.d.a
        public aa.d.a a(String str) {
            this.f9894b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.a.e.aa.d.a
        public aa.d a() {
            ab<aa.d.b> abVar = this.f9893a;
            String str = BuildConfig.FLAVOR;
            if (abVar == null) {
                str = BuildConfig.FLAVOR + " files";
            }
            if (!str.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + str);
            }
            return new e(this.f9893a, this.f9894b);
        }
    }
}
