package com.google.android.datatransport.cct.a;

import com.google.android.datatransport.cct.a.k;

/* JADX INFO: loaded from: classes.dex */
final class e extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k.b f4636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.cct.a.a f4637b;

    private e(k.b bVar, com.google.android.datatransport.cct.a.a aVar) {
        this.f4636a = bVar;
        this.f4637b = aVar;
    }

    @Override // com.google.android.datatransport.cct.a.k
    public k.b a() {
        return this.f4636a;
    }

    @Override // com.google.android.datatransport.cct.a.k
    public com.google.android.datatransport.cct.a.a b() {
        return this.f4637b;
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f4636a + ", androidClientInfo=" + this.f4637b + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        k.b bVar = this.f4636a;
        if (bVar != null ? bVar.equals(kVar.a()) : kVar.a() == null) {
            com.google.android.datatransport.cct.a.a aVar = this.f4637b;
            if (aVar == null) {
                if (kVar.b() == null) {
                    return true;
                }
            } else if (aVar.equals(kVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        k.b bVar = this.f4636a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        com.google.android.datatransport.cct.a.a aVar = this.f4637b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    static final class a extends k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k.b f4638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.google.android.datatransport.cct.a.a f4639b;

        a() {
        }

        @Override // com.google.android.datatransport.cct.a.k.a
        public k.a a(k.b bVar) {
            this.f4638a = bVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.k.a
        public k.a a(com.google.android.datatransport.cct.a.a aVar) {
            this.f4639b = aVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.a.k.a
        public k a() {
            return new e(this.f4638a, this.f4639b);
        }
    }
}
