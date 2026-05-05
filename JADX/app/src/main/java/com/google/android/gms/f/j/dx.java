package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class dx extends iw<dx, dw> implements kg {
    private static final dx zza;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;
    private String zzg = BuildConfig.FLAVOR;

    static {
        dx dxVar = new dx();
        zza = dxVar;
        iw.a((Class<dx>) dx.class, dxVar);
    }

    private dx() {
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new dx();
        }
        dq dqVar = null;
        if (i2 == 4) {
            return new dw(dqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String b() {
        return this.zzf;
    }

    public final String c() {
        return this.zzg;
    }
}
