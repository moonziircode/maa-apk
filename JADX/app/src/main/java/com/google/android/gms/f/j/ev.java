package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class ev extends iw<ev, es> implements kg {
    private static final ev zza;
    private int zze;
    private int zzf = 1;
    private je<ej> zzg = aq();

    static {
        ev evVar = new ev();
        zza = evVar;
        iw.a((Class<ev>) ev.class, evVar);
    }

    private ev() {
    }

    public static es a() {
        return zza.am();
    }

    static /* synthetic */ void a(ev evVar, ej ejVar) {
        ejVar.getClass();
        je<ej> jeVar = evVar.zzg;
        if (!jeVar.c()) {
            evVar.zzg = iw.a(jeVar);
        }
        evVar.zzg.add(ejVar);
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zze", "zzf", eu.f5947a, "zzg", ej.class});
        }
        if (i2 == 3) {
            return new ev();
        }
        dy dyVar = null;
        if (i2 == 4) {
            return new es(dyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
