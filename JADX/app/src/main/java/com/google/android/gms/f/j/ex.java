package com.google.android.gms.f.j;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ex extends iw<ex, ew> implements kg {
    private static final ex zza;
    private jd zze = ap();
    private jd zzf = ap();
    private je<ef> zzg = aq();
    private je<ez> zzh = aq();

    static {
        ex exVar = new ex();
        zza = exVar;
        iw.a((Class<ex>) ex.class, exVar);
    }

    private ex() {
    }

    static /* synthetic */ void a(ex exVar, int i) {
        exVar.l();
        exVar.zzg.remove(i);
    }

    static /* synthetic */ void a(ex exVar, Iterable iterable) {
        jd jdVar = exVar.zze;
        if (!jdVar.c()) {
            exVar.zze = iw.a(jdVar);
        }
        hd.a(iterable, exVar.zze);
    }

    static /* synthetic */ void b(ex exVar, int i) {
        exVar.m();
        exVar.zzh.remove(i);
    }

    static /* synthetic */ void b(ex exVar, Iterable iterable) {
        jd jdVar = exVar.zzf;
        if (!jdVar.c()) {
            exVar.zzf = iw.a(jdVar);
        }
        hd.a(iterable, exVar.zzf);
    }

    static /* synthetic */ void c(ex exVar, Iterable iterable) {
        exVar.l();
        hd.a(iterable, exVar.zzg);
    }

    static /* synthetic */ void d(ex exVar, Iterable iterable) {
        exVar.m();
        hd.a(iterable, exVar.zzh);
    }

    public static ew e() {
        return zza.am();
    }

    public static ex g() {
        return zza;
    }

    private final void l() {
        je<ef> jeVar = this.zzg;
        if (jeVar.c()) {
            return;
        }
        this.zzg = iw.a(jeVar);
    }

    private final void m() {
        je<ez> jeVar = this.zzh;
        if (jeVar.c()) {
            return;
        }
        this.zzh = iw.a(jeVar);
    }

    public final int a() {
        return this.zzg.size();
    }

    public final ef a(int i) {
        return this.zzg.get(i);
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", ef.class, "zzh", ez.class});
        }
        if (i2 == 3) {
            return new ex();
        }
        dy dyVar = null;
        if (i2 == 4) {
            return new ew(dyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int b() {
        return this.zzf.size();
    }

    public final ez b(int i) {
        return this.zzh.get(i);
    }

    public final int c() {
        return this.zzh.size();
    }

    public final int d() {
        return this.zze.size();
    }

    public final List<ef> h() {
        return this.zzg;
    }

    public final List<Long> i() {
        return this.zzf;
    }

    public final List<ez> j() {
        return this.zzh;
    }

    public final List<Long> k() {
        return this.zze;
    }
}
