package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class en extends iw<en, em> implements kg {
    private static final en zza;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;
    private String zzg = BuildConfig.FLAVOR;
    private eb zzh;

    static {
        en enVar = new en();
        zza = enVar;
        iw.a((Class<en>) en.class, enVar);
    }

    private en() {
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new en();
        }
        dy dyVar = null;
        if (i2 == 4) {
            return new em(dyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
