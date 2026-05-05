package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class di extends iw<di, de> implements kg {
    private static final di zza;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = BuildConfig.FLAVOR;
    private String zzi = BuildConfig.FLAVOR;
    private String zzj = BuildConfig.FLAVOR;

    static {
        di diVar = new di();
        zza = diVar;
        iw.a((Class<di>) di.class, diVar);
    }

    private di() {
    }

    public static di b() {
        return zza;
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", dg.f5930a, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new di();
        }
        cx cxVar = null;
        if (i2 == 4) {
            return new de(cxVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String c() {
        return this.zzh;
    }

    public final String d() {
        return this.zzj;
    }

    public final String e() {
        return this.zzi;
    }

    public final boolean f() {
        return this.zzg;
    }

    public final boolean g() {
        return (this.zze & 1) != 0;
    }

    public final boolean h() {
        return (this.zze & 4) != 0;
    }

    public final boolean i() {
        return (this.zze & 2) != 0;
    }

    public final boolean j() {
        return (this.zze & 16) != 0;
    }

    public final boolean k() {
        return (this.zze & 8) != 0;
    }

    public final int l() {
        int iA = dh.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
