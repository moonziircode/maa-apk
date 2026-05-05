package com.google.android.gms.f.j;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ez extends iw<ez, ey> implements kg {
    private static final ez zza;
    private int zze;
    private int zzf;
    private jd zzg = ap();

    static {
        ez ezVar = new ez();
        zza = ezVar;
        iw.a((Class<ez>) ez.class, ezVar);
    }

    private ez() {
    }

    static /* synthetic */ void a(ez ezVar, int i) {
        ezVar.zze |= 1;
        ezVar.zzf = i;
    }

    static /* synthetic */ void a(ez ezVar, Iterable iterable) {
        jd jdVar = ezVar.zzg;
        if (!jdVar.c()) {
            ezVar.zzg = iw.a(jdVar);
        }
        hd.a(iterable, ezVar.zzg);
    }

    public static ey c() {
        return zza.am();
    }

    public final int a() {
        return this.zzg.size();
    }

    public final long a(int i) {
        return this.zzg.b(i);
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new ez();
        }
        dy dyVar = null;
        if (i2 == 4) {
            return new ey(dyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int b() {
        return this.zzf;
    }

    public final List<Long> e() {
        return this.zzg;
    }

    public final boolean f() {
        return (this.zze & 1) != 0;
    }
}
