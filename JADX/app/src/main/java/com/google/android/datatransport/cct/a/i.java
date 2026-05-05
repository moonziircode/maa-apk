package com.google.android.datatransport.cct.a;

import com.google.android.datatransport.cct.a.o;

/* JADX INFO: loaded from: classes.dex */
final class i extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.c f4657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.b f4658b;

    private i(o.c cVar, o.b bVar) {
        this.f4657a = cVar;
        this.f4658b = bVar;
    }

    @Override // com.google.android.datatransport.cct.a.o
    public o.c a() {
        return this.f4657a;
    }

    @Override // com.google.android.datatransport.cct.a.o
    public o.b b() {
        return this.f4658b;
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f4657a + ", mobileSubtype=" + this.f4658b + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        o.c cVar = this.f4657a;
        if (cVar != null ? cVar.equals(oVar.a()) : oVar.a() == null) {
            o.b bVar = this.f4658b;
            if (bVar == null) {
                if (oVar.b() == null) {
                    return true;
                }
            } else if (bVar.equals(oVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        o.c cVar = this.f4657a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        o.b bVar = this.f4658b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    static final class a extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o.c f4659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o.b f4660b;

        a() {
        }

        @Override // com.google.android.datatransport.cct.a.o.a
        public o.a a(o.c cVar) {
            this.f4659a = cVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.o.a
        public o.a a(o.b bVar) {
            this.f4660b = bVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.o.a
        public o a() {
            return new i(this.f4659a, this.f4660b);
        }
    }
}
