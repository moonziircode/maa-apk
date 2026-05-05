package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class dv extends iw<dv, du> implements kg {
    private static final dv zza;
    private int zze;
    private long zzf;
    private int zzh;
    private boolean zzm;
    private String zzg = BuildConfig.FLAVOR;
    private je<dx> zzi = aq();
    private je<dt> zzj = aq();
    private je<cz> zzk = aq();
    private String zzl = BuildConfig.FLAVOR;
    private je<fi> zzn = aq();

    static {
        dv dvVar = new dv();
        zza = dvVar;
        iw.a((Class<dv>) dv.class, dvVar);
    }

    private dv() {
    }

    static /* synthetic */ void a(dv dvVar, int i, dt dtVar) {
        dtVar.getClass();
        je<dt> jeVar = dvVar.zzj;
        if (!jeVar.c()) {
            dvVar.zzj = iw.a(jeVar);
        }
        dvVar.zzj.set(i, dtVar);
    }

    public static du d() {
        return zza.am();
    }

    public static dv f() {
        return zza;
    }

    public final int a() {
        return this.zzn.size();
    }

    public final dt a(int i) {
        return this.zzj.get(i);
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0004\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", dx.class, "zzj", dt.class, "zzk", cz.class, "zzl", "zzm", "zzn", fi.class});
        }
        if (i2 == 3) {
            return new dv();
        }
        dq dqVar = null;
        if (i2 == 4) {
            return new du(dqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int b() {
        return this.zzj.size();
    }

    public final long c() {
        return this.zzf;
    }

    public final String g() {
        return this.zzg;
    }

    public final List<cz> h() {
        return this.zzk;
    }

    public final List<fi> i() {
        return this.zzn;
    }

    public final List<dx> j() {
        return this.zzi;
    }

    public final boolean k() {
        return this.zzm;
    }

    public final boolean l() {
        return (this.zze & 2) != 0;
    }

    public final boolean m() {
        return (this.zze & 1) != 0;
    }
}
