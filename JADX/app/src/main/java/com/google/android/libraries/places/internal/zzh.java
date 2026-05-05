package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
public final class zzh {
    private final String zza;

    public static zzh zza(String str) {
        return new zzh((String) zzfp.zza(str));
    }

    public static zzh zza(String str, String str2) {
        String strValueOf = String.valueOf((String) zzfp.zza(str));
        String strValueOf2 = String.valueOf((String) zzfp.zza(str2));
        return new zzh(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
    }

    private zzh(String str) {
        this.zza = str;
    }

    public final String toString() {
        return this.zza;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzh) {
            return this.zza.equals(((zzh) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }
}
