package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class el extends iw<el, ek> implements kg {
    private static final el zza;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = BuildConfig.FLAVOR;
    private String zzg = BuildConfig.FLAVOR;
    private je<el> zzk = aq();

    static {
        el elVar = new el();
        zza = elVar;
        iw.a((Class<el>) el.class, elVar);
    }

    private el() {
    }

    static /* synthetic */ void a(el elVar) {
        elVar.zze &= -3;
        elVar.zzg = zza.zzg;
    }

    static /* synthetic */ void a(el elVar, double d2) {
        elVar.zze |= 16;
        elVar.zzj = d2;
    }

    static /* synthetic */ void a(el elVar, long j) {
        elVar.zze |= 4;
        elVar.zzh = j;
    }

    static /* synthetic */ void a(el elVar, el elVar2) {
        elVar2.getClass();
        elVar.o();
        elVar.zzk.add(elVar2);
    }

    static /* synthetic */ void a(el elVar, Iterable iterable) {
        elVar.o();
        hd.a(iterable, elVar.zzk);
    }

    static /* synthetic */ void a(el elVar, String str) {
        str.getClass();
        elVar.zze |= 1;
        elVar.zzf = str;
    }

    static /* synthetic */ void b(el elVar) {
        elVar.zze &= -5;
        elVar.zzh = 0L;
    }

    static /* synthetic */ void b(el elVar, String str) {
        str.getClass();
        elVar.zze |= 2;
        elVar.zzg = str;
    }

    static /* synthetic */ void c(el elVar) {
        elVar.zze &= -17;
        elVar.zzj = 0.0d;
    }

    public static ek e() {
        return zza.am();
    }

    private final void o() {
        je<el> jeVar = this.zzk;
        if (jeVar.c()) {
            return;
        }
        this.zzk = iw.a(jeVar);
    }

    public final double a() {
        return this.zzj;
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", el.class});
        }
        if (i2 == 3) {
            return new el();
        }
        dy dyVar = null;
        if (i2 == 4) {
            return new ek(dyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final float b() {
        return this.zzi;
    }

    public final int c() {
        return this.zzk.size();
    }

    public final long d() {
        return this.zzh;
    }

    public final String g() {
        return this.zzf;
    }

    public final String h() {
        return this.zzg;
    }

    public final List<el> i() {
        return this.zzk;
    }

    public final boolean j() {
        return (this.zze & 16) != 0;
    }

    public final boolean k() {
        return (this.zze & 8) != 0;
    }

    public final boolean l() {
        return (this.zze & 4) != 0;
    }

    public final boolean m() {
        return (this.zze & 1) != 0;
    }

    public final boolean n() {
        return (this.zze & 2) != 0;
    }
}
