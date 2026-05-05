package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class eh extends iw<eh, eg> implements kg {
    private static final eh zza;
    private int zze;
    private je<el> zzf = aq();
    private String zzg = BuildConfig.FLAVOR;
    private long zzh;
    private long zzi;
    private int zzj;

    static {
        eh ehVar = new eh();
        zza = ehVar;
        iw.a((Class<eh>) eh.class, ehVar);
    }

    private eh() {
    }

    static /* synthetic */ void a(eh ehVar, int i) {
        ehVar.l();
        ehVar.zzf.remove(i);
    }

    static /* synthetic */ void a(eh ehVar, int i, el elVar) {
        elVar.getClass();
        ehVar.l();
        ehVar.zzf.set(i, elVar);
    }

    static /* synthetic */ void a(eh ehVar, long j) {
        ehVar.zze |= 2;
        ehVar.zzh = j;
    }

    static /* synthetic */ void a(eh ehVar, el elVar) {
        elVar.getClass();
        ehVar.l();
        ehVar.zzf.add(elVar);
    }

    static /* synthetic */ void a(eh ehVar, Iterable iterable) {
        ehVar.l();
        hd.a(iterable, ehVar.zzf);
    }

    static /* synthetic */ void a(eh ehVar, String str) {
        str.getClass();
        ehVar.zze |= 1;
        ehVar.zzg = str;
    }

    static /* synthetic */ void b(eh ehVar, long j) {
        ehVar.zze |= 4;
        ehVar.zzi = j;
    }

    public static eg e() {
        return zza.am();
    }

    private final void l() {
        je<el> jeVar = this.zzf;
        if (jeVar.c()) {
            return;
        }
        this.zzf = iw.a(jeVar);
    }

    public final int a() {
        return this.zzj;
    }

    public final el a(int i) {
        return this.zzf.get(i);
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", el.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new eh();
        }
        dy dyVar = null;
        if (i2 == 4) {
            return new eg(dyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int b() {
        return this.zzf.size();
    }

    public final long c() {
        return this.zzi;
    }

    public final long d() {
        return this.zzh;
    }

    public final String g() {
        return this.zzg;
    }

    public final List<el> h() {
        return this.zzf;
    }

    public final boolean i() {
        return (this.zze & 8) != 0;
    }

    public final boolean j() {
        return (this.zze & 4) != 0;
    }

    public final boolean k() {
        return (this.zze & 2) != 0;
    }
}
