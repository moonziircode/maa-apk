package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class zztu {
    private static final zztu zza = new zztu(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    public static zztu zza() {
        return zza;
    }

    static zztu zza(zztu zztuVar, zztu zztuVar2) {
        int i = zztuVar.zzb + zztuVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zztuVar.zzc, i);
        System.arraycopy(zztuVar2.zzc, 0, iArrCopyOf, zztuVar.zzb, zztuVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zztuVar.zzd, i);
        System.arraycopy(zztuVar2.zzd, 0, objArrCopyOf, zztuVar.zzb, zztuVar2.zzb);
        return new zztu(i, iArrCopyOf, objArrCopyOf, true);
    }

    private zztu() {
        this(0, new int[8], new Object[8], true);
    }

    private zztu(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public final void zzb() {
        this.zzf = false;
    }

    final void zza(zzul zzulVar) throws IOException {
        if (zzulVar.zza() == zzrb.zzc.zzk) {
            for (int i = this.zzb - 1; i >= 0; i--) {
                zzulVar.zza(this.zzc[i] >>> 3, this.zzd[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzulVar.zza(this.zzc[i2] >>> 3, this.zzd[i2]);
        }
    }

    public final void zzb(zzul zzulVar) throws IOException {
        if (this.zzb == 0) {
            return;
        }
        if (zzulVar.zza() == zzrb.zzc.zzj) {
            for (int i = 0; i < this.zzb; i++) {
                zza(this.zzc[i], this.zzd[i], zzulVar);
            }
            return;
        }
        for (int i2 = this.zzb - 1; i2 >= 0; i2--) {
            zza(this.zzc[i2], this.zzd[i2], zzulVar);
        }
    }

    private static void zza(int i, Object obj, zzul zzulVar) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            zzulVar.zza(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 1) {
            zzulVar.zzd(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 2) {
            zzulVar.zza(i2, (zzqa) obj);
            return;
        }
        if (i3 != 3) {
            if (i3 == 5) {
                zzulVar.zzd(i2, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(zzrl.zza());
        }
        if (zzulVar.zza() == zzrb.zzc.zzj) {
            zzulVar.zza(i2);
            ((zztu) obj).zzb(zzulVar);
            zzulVar.zzb(i2);
        } else {
            zzulVar.zzb(i2);
            ((zztu) obj).zzb(zzulVar);
            zzulVar.zza(i2);
        }
    }

    public final int zzc() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iZzd = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            iZzd += zzqn.zzd(this.zzc[i2] >>> 3, (zzqa) this.zzd[i2]);
        }
        this.zze = iZzd;
        return iZzd;
    }

    public final int zzd() {
        int iZze;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iZze = zzqn.zze(i5, ((Long) this.zzd[i3]).longValue());
            } else if (i6 == 1) {
                iZze = zzqn.zzg(i5, ((Long) this.zzd[i3]).longValue());
            } else if (i6 == 2) {
                iZze = zzqn.zzc(i5, (zzqa) this.zzd[i3]);
            } else if (i6 == 3) {
                iZze = (zzqn.zze(i5) << 1) + ((zztu) this.zzd[i3]).zzd();
            } else if (i6 == 5) {
                iZze = zzqn.zzi(i5, ((Integer) this.zzd[i3]).intValue());
            } else {
                throw new IllegalStateException(zzrl.zza());
            }
            i2 += iZze;
        }
        this.zze = i2;
        return i2;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zztu)) {
            return false;
        }
        zztu zztuVar = (zztu) obj;
        int i = this.zzb;
        if (i == zztuVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zztuVar.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    z = true;
                    break;
                }
                if (iArr[i2] != iArr2[i2]) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (z) {
                Object[] objArr = this.zzd;
                Object[] objArr2 = zztuVar.zzd;
                int i3 = this.zzb;
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        z2 = true;
                        break;
                    }
                    if (!objArr[i4].equals(objArr2[i4])) {
                        z2 = false;
                        break;
                    }
                    i4++;
                }
                if (z2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = (i + 527) * 31;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.zzd;
        int i6 = this.zzb;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    final void zza(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzsn.zza(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }
}
