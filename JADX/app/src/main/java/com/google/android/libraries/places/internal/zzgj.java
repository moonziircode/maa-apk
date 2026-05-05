package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
abstract class zzgj extends zzfo<String> {
    final CharSequence zza;
    private final zzft zzb;
    private int zze;
    private int zzd = 0;
    private final boolean zzc = false;

    protected zzgj(zzgi zzgiVar, CharSequence charSequence) {
        this.zzb = zzgiVar.zza;
        this.zze = zzgiVar.zzd;
        this.zza = charSequence;
    }

    abstract int zza(int i);

    abstract int zzb(int i);

    @Override // com.google.android.libraries.places.internal.zzfo
    protected final /* synthetic */ String zza() {
        int iZza;
        int i = this.zzd;
        while (true) {
            int i2 = this.zzd;
            if (i2 != -1) {
                iZza = zza(i2);
                if (iZza == -1) {
                    iZza = this.zza.length();
                    this.zzd = -1;
                } else {
                    this.zzd = zzb(iZza);
                }
                int i3 = this.zzd;
                if (i3 == i) {
                    int i4 = i3 + 1;
                    this.zzd = i4;
                    if (i4 > this.zza.length()) {
                        this.zzd = -1;
                    }
                } else {
                    while (i < iZza && this.zzb.zzb(this.zza.charAt(i))) {
                        i++;
                    }
                    while (iZza > i && this.zzb.zzb(this.zza.charAt(iZza - 1))) {
                        iZza--;
                    }
                    if (!this.zzc || i != iZza) {
                        break;
                    }
                    i = this.zzd;
                }
            } else {
                zzb();
                return null;
            }
        }
        int i5 = this.zze;
        if (i5 == 1) {
            iZza = this.zza.length();
            this.zzd = -1;
            while (iZza > i && this.zzb.zzb(this.zza.charAt(iZza - 1))) {
                iZza--;
            }
        } else {
            this.zze = i5 - 1;
        }
        return this.zza.subSequence(i, iZza).toString();
    }
}
