package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
public class zzru {
    private static final zzqs zza = zzqs.zza();
    private zzqa zzb;
    private volatile zzsm zzc;
    private volatile zzqa zzd;

    public int hashCode() {
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzru)) {
            return false;
        }
        zzru zzruVar = (zzru) obj;
        zzsm zzsmVar = this.zzc;
        zzsm zzsmVar2 = zzruVar.zzc;
        if (zzsmVar == null && zzsmVar2 == null) {
            return zzc().equals(zzruVar.zzc());
        }
        if (zzsmVar != null && zzsmVar2 != null) {
            return zzsmVar.equals(zzsmVar2);
        }
        if (zzsmVar != null) {
            return zzsmVar.equals(zzruVar.zzb(zzsmVar.zzm()));
        }
        return zzb(zzsmVar2.zzm()).equals(zzsmVar2);
    }

    private final zzsm zzb(zzsm zzsmVar) {
        if (this.zzc == null) {
            synchronized (this) {
                if (this.zzc == null) {
                    try {
                        this.zzc = zzsmVar;
                        this.zzd = zzqa.zza;
                    } catch (zzrl unused) {
                        this.zzc = zzsmVar;
                        this.zzd = zzqa.zza;
                    }
                }
            }
        }
        return this.zzc;
    }

    public final zzsm zza(zzsm zzsmVar) {
        zzsm zzsmVar2 = this.zzc;
        this.zzb = null;
        this.zzd = null;
        this.zzc = zzsmVar;
        return zzsmVar2;
    }

    public final int zzb() {
        if (this.zzd != null) {
            return this.zzd.zza();
        }
        if (this.zzc != null) {
            return this.zzc.zzh();
        }
        return 0;
    }

    public final zzqa zzc() {
        if (this.zzd != null) {
            return this.zzd;
        }
        synchronized (this) {
            if (this.zzd != null) {
                return this.zzd;
            }
            if (this.zzc == null) {
                this.zzd = zzqa.zza;
            } else {
                this.zzd = this.zzc.zzc();
            }
            return this.zzd;
        }
    }
}
