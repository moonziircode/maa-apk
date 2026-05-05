package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class eb extends iw<eb, ea> implements kg {
    private static final eb zza;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;
    private String zzg = BuildConfig.FLAVOR;
    private String zzh = BuildConfig.FLAVOR;
    private String zzi = BuildConfig.FLAVOR;
    private String zzj = BuildConfig.FLAVOR;
    private String zzk = BuildConfig.FLAVOR;
    private String zzl = BuildConfig.FLAVOR;

    static {
        eb ebVar = new eb();
        zza = ebVar;
        iw.a((Class<eb>) eb.class, ebVar);
    }

    private eb() {
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new eb();
        }
        dy dyVar = null;
        if (i2 == 4) {
            return new ea(dyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
