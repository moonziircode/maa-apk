package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class db extends iw<db, da> implements kg {
    private static final db zza;
    private int zze;
    private int zzf;
    private String zzg = BuildConfig.FLAVOR;
    private je<dd> zzh = aq();
    private boolean zzi;
    private di zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    static {
        db dbVar = new db();
        zza = dbVar;
        iw.a((Class<db>) db.class, dbVar);
    }

    private db() {
    }

    static /* synthetic */ void a(db dbVar, int i, dd ddVar) {
        ddVar.getClass();
        je<dd> jeVar = dbVar.zzh;
        if (!jeVar.c()) {
            dbVar.zzh = iw.a(jeVar);
        }
        dbVar.zzh.set(i, ddVar);
    }

    static /* synthetic */ void a(db dbVar, String str) {
        dbVar.zze |= 2;
        dbVar.zzg = str;
    }

    public static da c() {
        return zza.am();
    }

    public final int a() {
        return this.zzh.size();
    }

    public final dd a(int i) {
        return this.zzh.get(i);
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", dd.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new db();
        }
        cx cxVar = null;
        if (i2 == 4) {
            return new da(cxVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int b() {
        return this.zzf;
    }

    public final di e() {
        di diVar = this.zzj;
        return diVar == null ? di.b() : diVar;
    }

    public final String f() {
        return this.zzg;
    }

    public final List<dd> g() {
        return this.zzh;
    }

    public final boolean h() {
        return this.zzk;
    }

    public final boolean i() {
        return this.zzl;
    }

    public final boolean j() {
        return this.zzm;
    }

    public final boolean k() {
        return (this.zze & 8) != 0;
    }

    public final boolean l() {
        return (this.zze & 1) != 0;
    }

    public final boolean m() {
        return (this.zze & 64) != 0;
    }
}
