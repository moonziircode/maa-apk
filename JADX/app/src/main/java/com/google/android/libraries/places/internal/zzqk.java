package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class zzqk extends zzqh {
    protected final byte[] zzb;

    zzqk(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.zzb = bArr;
    }

    protected int zze() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzqa
    public byte zza(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.libraries.places.internal.zzqa
    byte zzb(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.libraries.places.internal.zzqa
    public int zza() {
        return this.zzb.length;
    }

    @Override // com.google.android.libraries.places.internal.zzqa
    public final zzqa zza(int i, int i2) {
        int iZzb = zzb(0, i2, zza());
        if (iZzb == 0) {
            return zzqa.zza;
        }
        return new zzqd(this.zzb, zze(), iZzb);
    }

    @Override // com.google.android.libraries.places.internal.zzqa
    final void zza(zzpx zzpxVar) throws IOException {
        zzpxVar.zza(this.zzb, zze(), zza());
    }

    @Override // com.google.android.libraries.places.internal.zzqa
    protected final String zza(Charset charset) {
        return new String(this.zzb, zze(), zza(), charset);
    }

    @Override // com.google.android.libraries.places.internal.zzqa
    public final boolean zzc() {
        int iZze = zze();
        return zzua.zza(this.zzb, iZze, zza() + iZze);
    }

    @Override // com.google.android.libraries.places.internal.zzqa
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzqa) || zza() != ((zzqa) obj).zza()) {
            return false;
        }
        if (zza() == 0) {
            return true;
        }
        if (obj instanceof zzqk) {
            zzqk zzqkVar = (zzqk) obj;
            int iZzd = zzd();
            int iZzd2 = zzqkVar.zzd();
            if (iZzd == 0 || iZzd2 == 0 || iZzd == iZzd2) {
                return zza(zzqkVar, 0, zza());
            }
            return false;
        }
        return obj.equals(this);
    }

    @Override // com.google.android.libraries.places.internal.zzqh
    final boolean zza(zzqa zzqaVar, int i, int i2) {
        if (i2 > zzqaVar.zza()) {
            int iZza = zza();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(iZza);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i2 > zzqaVar.zza()) {
            int iZza2 = zzqaVar.zza();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(iZza2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (zzqaVar instanceof zzqk) {
            zzqk zzqkVar = (zzqk) zzqaVar;
            byte[] bArr = this.zzb;
            byte[] bArr2 = zzqkVar.zzb;
            int iZze = zze() + i2;
            int iZze2 = zze();
            int iZze3 = zzqkVar.zze();
            while (iZze2 < iZze) {
                if (bArr[iZze2] != bArr2[iZze3]) {
                    return false;
                }
                iZze2++;
                iZze3++;
            }
            return true;
        }
        return zzqaVar.zza(0, i2).equals(zza(0, i2));
    }

    @Override // com.google.android.libraries.places.internal.zzqa
    protected final int zza(int i, int i2, int i3) {
        return zzrd.zza(i, this.zzb, zze(), i3);
    }
}
