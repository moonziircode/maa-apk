package com.google.android.libraries.places.internal;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzqa implements Serializable, Iterable<Byte> {
    public static final zzqa zza = new zzqk(zzrd.zzb);
    private static final zzqg zzb;
    private static final Comparator<zzqa> zzd;
    private int zzc = 0;

    zzqa() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzb(byte b2) {
        return b2 & 255;
    }

    public abstract boolean equals(Object obj);

    public abstract byte zza(int i);

    public abstract int zza();

    protected abstract int zza(int i, int i2, int i3);

    public abstract zzqa zza(int i, int i2);

    protected abstract String zza(Charset charset);

    abstract void zza(zzpx zzpxVar) throws IOException;

    abstract byte zzb(int i);

    public abstract boolean zzc();

    public static zzqa zza(String str) {
        return new zzqk(str.getBytes(zzrd.zza));
    }

    public final String zzb() {
        return zza() == 0 ? BuildConfig.FLAVOR : zza(zzrd.zza);
    }

    public final int hashCode() {
        int iZza = this.zzc;
        if (iZza == 0) {
            int iZza2 = zza();
            iZza = zza(iZza2, 0, iZza2);
            if (iZza == 0) {
                iZza = 1;
            }
            this.zzc = iZza;
        }
        return iZza;
    }

    static zzqi zzc(int i) {
        return new zzqi(i, null);
    }

    protected final int zzd() {
        return this.zzc;
    }

    static int zzb(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(zza()));
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzpz(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        zzpz zzpzVar = null;
        zzb = zzpy.zza() ? new zzqj(zzpzVar) : new zzqe(zzpzVar);
        zzd = new zzqc();
    }
}
