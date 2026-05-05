package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class ed extends iw<ed, ec> implements kg {
    private static final ed zza;
    private int zze;
    private int zzf;
    private ex zzg;
    private ex zzh;
    private boolean zzi;

    static {
        ed edVar = new ed();
        zza = edVar;
        iw.a((Class<ed>) ed.class, edVar);
    }

    private ed() {
    }

    static /* synthetic */ void a(ed edVar, int i) {
        edVar.zze |= 1;
        edVar.zzf = i;
    }

    static /* synthetic */ void a(ed edVar, ex exVar) {
        exVar.getClass();
        edVar.zzg = exVar;
        edVar.zze |= 2;
    }

    static /* synthetic */ void a(ed edVar, boolean z) {
        edVar.zze |= 8;
        edVar.zzi = z;
    }

    public static ec b() {
        return zza.am();
    }

    static /* synthetic */ void b(ed edVar, ex exVar) {
        edVar.zzh = exVar;
        edVar.zze |= 4;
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
            return a(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ed();
        }
        dy dyVar = null;
        if (i2 == 4) {
            return new ec(dyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final ex d() {
        ex exVar = this.zzg;
        return exVar == null ? ex.g() : exVar;
    }

    public final ex e() {
        ex exVar = this.zzh;
        return exVar == null ? ex.g() : exVar;
    }

    public final boolean f() {
        return this.zzi;
    }

    public final boolean g() {
        return (this.zze & 1) != 0;
    }

    public final boolean h() {
        return (this.zze & 8) != 0;
    }

    public final boolean i() {
        return (this.zze & 4) != 0;
    }
}
