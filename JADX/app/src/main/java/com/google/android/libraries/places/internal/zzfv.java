package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
final class zzfv extends zzfs {
    private final char zza;

    zzfv(char c2) {
        this.zza = c2;
    }

    @Override // com.google.android.libraries.places.internal.zzft
    public final boolean zzb(char c2) {
        return c2 == this.zza;
    }

    public final String toString() {
        String strZzd = zzft.zzd(this.zza);
        StringBuilder sb = new StringBuilder(String.valueOf(strZzd).length() + 18);
        sb.append("CharMatcher.is('");
        sb.append(strZzd);
        sb.append("')");
        return sb.toString();
    }
}
