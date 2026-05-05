package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
class zzhs extends zzho {
    final zzhn zza;

    @NullableDecl
    private final Character zzb;

    zzhs(String str, String str2, @NullableDecl Character ch) {
        this(new zzhn(str, str2.toCharArray()), ch);
    }

    zzhs(zzhn zzhnVar, @NullableDecl Character ch) {
        this.zza = (zzhn) zzgg.zza(zzhnVar);
        if (!(ch == null || !zzhnVar.zza(ch.charValue()))) {
            throw new IllegalArgumentException(zzgl.zza("Padding character %s was already in alphabet", ch));
        }
        this.zzb = ch;
    }

    @Override // com.google.android.libraries.places.internal.zzho
    final int zza(int i) {
        return this.zza.zzc * zzpq.zza(i, this.zza.zzd, RoundingMode.CEILING);
    }

    @Override // com.google.android.libraries.places.internal.zzho
    void zza(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        zzgg.zza(appendable);
        int i3 = 0;
        zzgg.zza(0, i2 + 0, bArr.length);
        while (i3 < i2) {
            zzb(appendable, bArr, i3 + 0, Math.min(this.zza.zzd, i2 - i3));
            i3 += this.zza.zzd;
        }
    }

    final void zzb(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        zzgg.zza(appendable);
        zzgg.zza(i, i + i2, bArr.length);
        int i3 = 0;
        zzgg.zza(i2 <= this.zza.zzd);
        long j = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            j = (j | ((long) (bArr[i + i4] & 255))) << 8;
        }
        int i5 = ((i2 + 1) << 3) - this.zza.zzb;
        while (i3 < (i2 << 3)) {
            appendable.append(this.zza.zza(((int) (j >>> (i5 - i3))) & this.zza.zza));
            i3 += this.zza.zzb;
        }
        if (this.zzb != null) {
            while (i3 < (this.zza.zzd << 3)) {
                appendable.append(this.zzb.charValue());
                i3 += this.zza.zzb;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.zza.toString());
        if (8 % this.zza.zzb != 0) {
            if (this.zzb == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.zzb);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public boolean equals(@NullableDecl Object obj) {
        if (obj instanceof zzhs) {
            zzhs zzhsVar = (zzhs) obj;
            if (this.zza.equals(zzhsVar.zza) && zzgd.zza(this.zzb, zzhsVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.zza.hashCode() ^ Arrays.hashCode(new Object[]{this.zzb});
    }
}
