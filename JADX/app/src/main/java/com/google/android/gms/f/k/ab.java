package com.google.android.gms.f.k;

/* JADX INFO: loaded from: classes.dex */
final class ab extends ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f6307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.d f6308d;
    private final int e;

    /* synthetic */ ab(String str, boolean z, boolean z2, com.google.android.datatransport.d dVar, int i, z zVar) {
        this.f6305a = str;
        this.f6306b = z;
        this.f6307c = z2;
        this.f6308d = dVar;
        this.e = i;
    }

    @Override // com.google.android.gms.f.k.ad
    public final String a() {
        return this.f6305a;
    }

    @Override // com.google.android.gms.f.k.ad
    public final boolean b() {
        return this.f6306b;
    }

    @Override // com.google.android.gms.f.k.ad
    public final boolean c() {
        return this.f6307c;
    }

    @Override // com.google.android.gms.f.k.ad
    public final com.google.android.datatransport.d d() {
        return this.f6308d;
    }

    @Override // com.google.android.gms.f.k.ad
    public final int e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ad) {
            ad adVar = (ad) obj;
            if (this.f6305a.equals(adVar.a()) && this.f6306b == adVar.b() && this.f6307c == adVar.c() && this.f6308d.equals(adVar.d()) && this.e == adVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f6305a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f6306b ? 1237 : 1231)) * 1000003) ^ (true == this.f6307c ? 1231 : 1237)) * 1000003) ^ this.f6308d.hashCode()) * 1000003) ^ this.e;
    }

    public final String toString() {
        String str = this.f6305a;
        boolean z = this.f6306b;
        boolean z2 = this.f6307c;
        String strValueOf = String.valueOf(this.f6308d);
        int i = this.e;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 129 + String.valueOf(strValueOf).length());
        sb.append("MLKitLoggingOptions{libraryName=");
        sb.append(str);
        sb.append(", enableClearcut=");
        sb.append(z);
        sb.append(", enableFirelog=");
        sb.append(z2);
        sb.append(", firelogEventPriority=");
        sb.append(strValueOf);
        sb.append(", firelogEventType=");
        sb.append(i);
        sb.append("}");
        return sb.toString();
    }
}
