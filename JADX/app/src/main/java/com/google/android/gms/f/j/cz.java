package com.google.android.gms.f.j;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class cz extends iw<cz, cy> implements kg {
    private static final cz zza;
    private int zze;
    private int zzf;
    private je<dk> zzg = aq();
    private je<db> zzh = aq();
    private boolean zzi;
    private boolean zzj;

    static {
        cz czVar = new cz();
        zza = czVar;
        iw.a((Class<cz>) cz.class, czVar);
    }

    private cz() {
    }

    static /* synthetic */ void a(cz czVar, int i, db dbVar) {
        dbVar.getClass();
        je<db> jeVar = czVar.zzh;
        if (!jeVar.c()) {
            czVar.zzh = iw.a(jeVar);
        }
        czVar.zzh.set(i, dbVar);
    }

    static /* synthetic */ void a(cz czVar, int i, dk dkVar) {
        dkVar.getClass();
        je<dk> jeVar = czVar.zzg;
        if (!jeVar.c()) {
            czVar.zzg = iw.a(jeVar);
        }
        czVar.zzg.set(i, dkVar);
    }

    public final int a() {
        return this.zzf;
    }

    public final db a(int i) {
        return this.zzh.get(i);
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", dk.class, "zzh", db.class, "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new cz();
        }
        cx cxVar = null;
        if (i2 == 4) {
            return new cy(cxVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int b() {
        return this.zzh.size();
    }

    public final dk b(int i) {
        return this.zzg.get(i);
    }

    public final int c() {
        return this.zzg.size();
    }

    public final List<db> e() {
        return this.zzh;
    }

    public final List<dk> f() {
        return this.zzg;
    }

    public final boolean g() {
        return (this.zze & 1) != 0;
    }
}
