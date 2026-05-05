package com.google.android.libraries.places.internal;

import java.math.RoundingMode;
import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class zzhn {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean[] zzh;

    zzhn(String str, char[] cArr) {
        this.zze = (String) zzgg.zza(str);
        this.zzf = (char[]) zzgg.zza(cArr);
        try {
            int iZza = zzpq.zza(cArr.length, RoundingMode.UNNECESSARY);
            this.zzb = iZza;
            int iMin = Math.min(8, Integer.lowestOneBit(iZza));
            try {
                this.zzc = 8 / iMin;
                this.zzd = iZza / iMin;
                this.zza = cArr.length - 1;
                byte[] bArr = new byte[128];
                Arrays.fill(bArr, (byte) -1);
                for (int i = 0; i < cArr.length; i++) {
                    char c2 = cArr[i];
                    zzgg.zza(c2 < 128, "Non-ASCII character: %s", c2);
                    zzgg.zza(bArr[c2] == -1, "Duplicate character: %s", c2);
                    bArr[c2] = (byte) i;
                }
                this.zzg = bArr;
                boolean[] zArr = new boolean[this.zzc];
                for (int i2 = 0; i2 < this.zzd; i2++) {
                    zArr[zzpq.zza(i2 << 3, this.zzb, RoundingMode.CEILING)] = true;
                }
                this.zzh = zArr;
            } catch (ArithmeticException e) {
                String str2 = new String(cArr);
                throw new IllegalArgumentException(str2.length() != 0 ? "Illegal alphabet ".concat(str2) : new String("Illegal alphabet "), e);
            }
        } catch (ArithmeticException e2) {
            int length = cArr.length;
            StringBuilder sb = new StringBuilder(35);
            sb.append("Illegal alphabet length ");
            sb.append(length);
            throw new IllegalArgumentException(sb.toString(), e2);
        }
    }

    final char zza(int i) {
        return this.zzf[i];
    }

    public final boolean zza(char c2) {
        byte[] bArr = this.zzg;
        return c2 < bArr.length && bArr[c2] != -1;
    }

    public final String toString() {
        return this.zze;
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (obj instanceof zzhn) {
            return Arrays.equals(this.zzf, ((zzhn) obj).zzf);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzf);
    }
}
