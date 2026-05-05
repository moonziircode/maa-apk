package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class ef extends iw<ef, ee> implements kg {
    private static final ef zza;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        ef efVar = new ef();
        zza = efVar;
        iw.a((Class<ef>) ef.class, efVar);
    }

    private ef() {
    }

    static /* synthetic */ void a(ef efVar, int i) {
        efVar.zze |= 1;
        efVar.zzf = i;
    }

    static /* synthetic */ void a(ef efVar, long j) {
        efVar.zze |= 2;
        efVar.zzg = j;
    }

    public static ee c() {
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
            return a(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new ef();
        }
        dy dyVar = null;
        if (i2 == 4) {
            return new ee(dyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final long b() {
        return this.zzg;
    }

    public final boolean e() {
        return (this.zze & 2) != 0;
    }

    public final boolean f() {
        return (this.zze & 1) != 0;
    }
}
