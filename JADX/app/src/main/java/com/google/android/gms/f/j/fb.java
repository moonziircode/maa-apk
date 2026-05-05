package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class fb extends iw<fb, fa> implements kg {
    private static final fb zza;
    private int zze;
    private long zzf;
    private String zzg = BuildConfig.FLAVOR;
    private String zzh = BuildConfig.FLAVOR;
    private long zzi;
    private float zzj;
    private double zzk;

    static {
        fb fbVar = new fb();
        zza = fbVar;
        iw.a((Class<fb>) fb.class, fbVar);
    }

    private fb() {
    }

    static /* synthetic */ void a(fb fbVar) {
        fbVar.zze &= -5;
        fbVar.zzh = zza.zzh;
    }

    static /* synthetic */ void a(fb fbVar, double d2) {
        fbVar.zze |= 32;
        fbVar.zzk = d2;
    }

    static /* synthetic */ void a(fb fbVar, long j) {
        fbVar.zze |= 1;
        fbVar.zzf = j;
    }

    static /* synthetic */ void a(fb fbVar, String str) {
        str.getClass();
        fbVar.zze |= 2;
        fbVar.zzg = str;
    }

    static /* synthetic */ void b(fb fbVar) {
        fbVar.zze &= -9;
        fbVar.zzi = 0L;
    }

    static /* synthetic */ void b(fb fbVar, long j) {
        fbVar.zze |= 8;
        fbVar.zzi = j;
    }

    static /* synthetic */ void b(fb fbVar, String str) {
        str.getClass();
        fbVar.zze |= 4;
        fbVar.zzh = str;
    }

    static /* synthetic */ void c(fb fbVar) {
        fbVar.zze &= -33;
        fbVar.zzk = 0.0d;
    }

    public static fa d() {
        return zza.am();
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
            return a(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new fb();
        }
        dy dyVar = null;
        if (i2 == 4) {
            return new fa(dyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final long b() {
        return this.zzi;
    }

    public final long c() {
        return this.zzf;
    }

    public final String f() {
        return this.zzg;
    }

    public final String g() {
        return this.zzh;
    }

    public final boolean h() {
        return (this.zze & 32) != 0;
    }

    public final boolean i() {
        return (this.zze & 8) != 0;
    }

    public final boolean j() {
        return (this.zze & 1) != 0;
    }

    public final boolean k() {
        return (this.zze & 4) != 0;
    }
}
