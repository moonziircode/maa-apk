package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class dp extends iw<dp, dl> implements kg {
    private static final dp zza;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = BuildConfig.FLAVOR;
    private je<String> zzi = iw.aq();

    static {
        dp dpVar = new dp();
        zza = dpVar;
        iw.a((Class<dp>) dp.class, dpVar);
    }

    private dp() {
    }

    public static dp c() {
        return zza;
    }

    public final int a() {
        return this.zzi.size();
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", dn.f5932a, "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new dp();
        }
        cx cxVar = null;
        if (i2 == 4) {
            return new dl(cxVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String d() {
        return this.zzg;
    }

    public final List<String> e() {
        return this.zzi;
    }

    public final boolean f() {
        return this.zzh;
    }

    public final boolean g() {
        return (this.zze & 4) != 0;
    }

    public final boolean h() {
        return (this.zze & 2) != 0;
    }

    public final boolean i() {
        return (this.zze & 1) != 0;
    }

    public final int j() {
        int iA = Cdo.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
