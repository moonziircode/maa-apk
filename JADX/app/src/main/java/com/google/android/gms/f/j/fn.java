package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fn extends iw<fn, fj> implements kg {
    private static final fn zza;
    private int zze;
    private int zzf;
    private je<fn> zzg = aq();
    private String zzh = BuildConfig.FLAVOR;
    private String zzi = BuildConfig.FLAVOR;
    private boolean zzj;
    private double zzk;

    static {
        fn fnVar = new fn();
        zza = fnVar;
        iw.a((Class<fn>) fn.class, fnVar);
    }

    private fn() {
    }

    public final double a() {
        return this.zzk;
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", fl.f5951a, "zzg", fn.class, "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new fn();
        }
        fc fcVar = null;
        if (i2 == 4) {
            return new fj(fcVar);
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
        return this.zzi;
    }

    public final List<fn> e() {
        return this.zzg;
    }

    public final boolean f() {
        return this.zzj;
    }

    public final boolean g() {
        return (this.zze & 8) != 0;
    }

    public final boolean h() {
        return (this.zze & 16) != 0;
    }

    public final boolean i() {
        return (this.zze & 4) != 0;
    }

    public final int j() {
        int iA = fm.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
