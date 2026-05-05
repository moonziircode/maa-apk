package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzdb;

/* JADX INFO: loaded from: classes.dex */
final class zzcv extends zzdb {
    private final String zza;
    private final int zzb;
    private final zzdb.zzb zzc;

    private zzcv(String str, int i, zzdb.zzb zzbVar) {
        this.zza = str;
        this.zzb = i;
        this.zzc = zzbVar;
    }

    @Override // com.google.android.libraries.places.internal.zzdb
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzdb
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzdb
    public final zzdb.zzb zzc() {
        return this.zzc;
    }

    public final String toString() {
        String str = this.zza;
        int i = this.zzb;
        String strValueOf = String.valueOf(this.zzc);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(strValueOf).length());
        sb.append("ClientProfile{packageName=");
        sb.append(str);
        sb.append(", versionCode=");
        sb.append(i);
        sb.append(", requestSource=");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzdb) {
            zzdb zzdbVar = (zzdb) obj;
            if (this.zza.equals(zzdbVar.zza()) && this.zzb == zzdbVar.zzb() && this.zzc.equals(zzdbVar.zzc())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb) * 1000003) ^ this.zzc.hashCode();
    }
}
