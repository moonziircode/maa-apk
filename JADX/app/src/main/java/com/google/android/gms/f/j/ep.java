package com.google.android.gms.f.j;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ep extends iw<ep, eo> implements kg {
    private static final ep zza;
    private je<er> zze = aq();

    static {
        ep epVar = new ep();
        zza = epVar;
        iw.a((Class<ep>) ep.class, epVar);
    }

    private ep() {
    }

    public static eo a() {
        return zza.am();
    }

    static /* synthetic */ void a(ep epVar, er erVar) {
        erVar.getClass();
        je<er> jeVar = epVar.zze;
        if (!jeVar.c()) {
            epVar.zze = iw.a(jeVar);
        }
        epVar.zze.add(erVar);
    }

    public final er a(int i) {
        return this.zze.get(0);
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", er.class});
        }
        if (i2 == 3) {
            return new ep();
        }
        dy dyVar = null;
        if (i2 == 4) {
            return new eo(dyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final List<er> c() {
        return this.zze;
    }
}
