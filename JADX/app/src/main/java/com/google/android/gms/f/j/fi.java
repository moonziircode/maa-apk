package com.google.android.gms.f.j;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fi extends iw<fi, fh> implements kg {
    private static final fi zza;
    private int zze;
    private je<fn> zzf = aq();
    private fe zzg;

    static {
        fi fiVar = new fi();
        zza = fiVar;
        iw.a((Class<fi>) fi.class, fiVar);
    }

    private fi() {
    }

    public final fe a() {
        fe feVar = this.zzg;
        return feVar == null ? fe.c() : feVar;
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", fn.class, "zzg"});
        }
        if (i2 == 3) {
            return new fi();
        }
        fc fcVar = null;
        if (i2 == 4) {
            return new fh(fcVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final List<fn> c() {
        return this.zzf;
    }
}
