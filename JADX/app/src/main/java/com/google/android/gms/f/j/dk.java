package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class dk extends iw<dk, dj> implements kg {
    private static final dk zza;
    private int zze;
    private int zzf;
    private String zzg = BuildConfig.FLAVOR;
    private dd zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        dk dkVar = new dk();
        zza = dkVar;
        iw.a((Class<dk>) dk.class, dkVar);
    }

    private dk() {
    }

    static /* synthetic */ void a(dk dkVar, String str) {
        dkVar.zze |= 2;
        dkVar.zzg = str;
    }

    public static dj c() {
        return zza.am();
    }

    public final int a() {
        return this.zzf;
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new dk();
        }
        cx cxVar = null;
        if (i2 == 4) {
            return new dj(cxVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final dd b() {
        dd ddVar = this.zzh;
        return ddVar == null ? dd.b() : ddVar;
    }

    public final String e() {
        return this.zzg;
    }

    public final boolean f() {
        return this.zzi;
    }

    public final boolean g() {
        return this.zzj;
    }

    public final boolean h() {
        return this.zzk;
    }

    public final boolean i() {
        return (this.zze & 1) != 0;
    }

    public final boolean j() {
        return (this.zze & 32) != 0;
    }
}
