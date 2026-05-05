package com.google.android.gms.f.m;

/* JADX INFO: loaded from: classes.dex */
final class gl extends gn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.d f7307d;
    private final int e;

    /* synthetic */ gl(String str, boolean z, boolean z2, com.google.android.datatransport.d dVar, int i, gj gjVar) {
        this.f7304a = str;
        this.f7305b = z;
        this.f7306c = z2;
        this.f7307d = dVar;
        this.e = i;
    }

    @Override // com.google.android.gms.f.m.gn
    public final String a() {
        return this.f7304a;
    }

    @Override // com.google.android.gms.f.m.gn
    public final boolean b() {
        return this.f7305b;
    }

    @Override // com.google.android.gms.f.m.gn
    public final boolean c() {
        return this.f7306c;
    }

    @Override // com.google.android.gms.f.m.gn
    public final com.google.android.datatransport.d d() {
        return this.f7307d;
    }

    @Override // com.google.android.gms.f.m.gn
    public final int e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gn) {
            gn gnVar = (gn) obj;
            if (this.f7304a.equals(gnVar.a()) && this.f7305b == gnVar.b() && this.f7306c == gnVar.c() && this.f7307d.equals(gnVar.d()) && this.e == gnVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f7304a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f7305b ? 1237 : 1231)) * 1000003) ^ (true == this.f7306c ? 1231 : 1237)) * 1000003) ^ this.f7307d.hashCode()) * 1000003) ^ this.e;
    }

    public final String toString() {
        String str = this.f7304a;
        boolean z = this.f7305b;
        boolean z2 = this.f7306c;
        String strValueOf = String.valueOf(this.f7307d);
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
