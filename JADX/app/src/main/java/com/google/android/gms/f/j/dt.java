package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class dt extends iw<dt, dr> implements kg {
    private static final dt zza;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    static {
        dt dtVar = new dt();
        zza = dtVar;
        iw.a((Class<dt>) dt.class, dtVar);
    }

    private dt() {
    }

    static /* synthetic */ void a(dt dtVar, String str) {
        str.getClass();
        dtVar.zze |= 1;
        dtVar.zzf = str;
    }

    public final int a() {
        return this.zzi;
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new dt();
        }
        dq dqVar = null;
        if (i2 == 4) {
            return new dr(dqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String c() {
        return this.zzf;
    }

    public final boolean d() {
        return this.zzg;
    }

    public final boolean e() {
        return this.zzh;
    }

    public final boolean f() {
        return (this.zze & 8) != 0;
    }
}
