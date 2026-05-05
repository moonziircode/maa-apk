package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class ej extends iw<ej, ei> implements kg {
    private static final ej zza;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;
    private long zzg;

    static {
        ej ejVar = new ej();
        zza = ejVar;
        iw.a((Class<ej>) ej.class, ejVar);
    }

    private ej() {
    }

    public static ei a() {
        return zza.am();
    }

    static /* synthetic */ void a(ej ejVar, long j) {
        ejVar.zze |= 2;
        ejVar.zzg = j;
    }

    static /* synthetic */ void a(ej ejVar, String str) {
        str.getClass();
        ejVar.zze |= 1;
        ejVar.zzf = str;
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new ej();
        }
        dy dyVar = null;
        if (i2 == 4) {
            return new ei(dyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
