package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class dd extends iw<dd, dc> implements kg {
    private static final dd zza;
    private int zze;
    private dp zzf;
    private di zzg;
    private boolean zzh;
    private String zzi = BuildConfig.FLAVOR;

    static {
        dd ddVar = new dd();
        zza = ddVar;
        iw.a((Class<dd>) dd.class, ddVar);
    }

    private dd() {
    }

    static /* synthetic */ void a(dd ddVar, String str) {
        ddVar.zze |= 8;
        ddVar.zzi = str;
    }

    public static dd b() {
        return zza;
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new dd();
        }
        cx cxVar = null;
        if (i2 == 4) {
            return new dc(cxVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final di c() {
        di diVar = this.zzg;
        return diVar == null ? di.b() : diVar;
    }

    public final dp d() {
        dp dpVar = this.zzf;
        return dpVar == null ? dp.c() : dpVar;
    }

    public final String e() {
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
        return (this.zze & 8) != 0;
    }

    public final boolean j() {
        return (this.zze & 1) != 0;
    }
}
