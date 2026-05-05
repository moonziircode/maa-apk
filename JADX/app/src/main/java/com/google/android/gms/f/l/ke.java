package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
final class ke extends kg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f6861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.d f6862d;
    private final int e;

    /* synthetic */ ke(String str, boolean z, boolean z2, com.google.android.datatransport.d dVar, int i, kc kcVar) {
        this.f6859a = str;
        this.f6860b = z;
        this.f6861c = z2;
        this.f6862d = dVar;
        this.e = i;
    }

    @Override // com.google.android.gms.f.l.kg
    public final String a() {
        return this.f6859a;
    }

    @Override // com.google.android.gms.f.l.kg
    public final boolean b() {
        return this.f6860b;
    }

    @Override // com.google.android.gms.f.l.kg
    public final boolean c() {
        return this.f6861c;
    }

    @Override // com.google.android.gms.f.l.kg
    public final com.google.android.datatransport.d d() {
        return this.f6862d;
    }

    @Override // com.google.android.gms.f.l.kg
    public final int e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kg) {
            kg kgVar = (kg) obj;
            if (this.f6859a.equals(kgVar.a()) && this.f6860b == kgVar.b() && this.f6861c == kgVar.c() && this.f6862d.equals(kgVar.d()) && this.e == kgVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f6859a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f6860b ? 1237 : 1231)) * 1000003) ^ (true == this.f6861c ? 1231 : 1237)) * 1000003) ^ this.f6862d.hashCode()) * 1000003) ^ this.e;
    }

    public final String toString() {
        String str = this.f6859a;
        boolean z = this.f6860b;
        boolean z2 = this.f6861c;
        String strValueOf = String.valueOf(this.f6862d);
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
