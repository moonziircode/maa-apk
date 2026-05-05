package com.google.android.gms.f.j;

import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class er extends iw<er, eq> implements kg {
    public static final /* synthetic */ int zza = 0;
    private static final er zze;
    private boolean zzA;
    private long zzC;
    private int zzD;
    private boolean zzG;
    private int zzJ;
    private int zzK;
    private int zzL;
    private long zzN;
    private long zzO;
    private int zzR;
    private ev zzT;
    private long zzV;
    private long zzW;
    private int zzZ;
    private boolean zzaa;
    private boolean zzac;
    private en zzad;
    private int zzf;
    private int zzg;
    private int zzh;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private int zzt;
    private long zzx;
    private long zzy;
    private je<eh> zzi = aq();
    private je<fb> zzj = aq();
    private String zzp = BuildConfig.FLAVOR;
    private String zzq = BuildConfig.FLAVOR;
    private String zzr = BuildConfig.FLAVOR;
    private String zzs = BuildConfig.FLAVOR;
    private String zzu = BuildConfig.FLAVOR;
    private String zzv = BuildConfig.FLAVOR;
    private String zzw = BuildConfig.FLAVOR;
    private String zzz = BuildConfig.FLAVOR;
    private String zzB = BuildConfig.FLAVOR;
    private String zzE = BuildConfig.FLAVOR;
    private String zzF = BuildConfig.FLAVOR;
    private je<ed> zzH = aq();
    private String zzI = BuildConfig.FLAVOR;
    private String zzM = BuildConfig.FLAVOR;
    private String zzP = BuildConfig.FLAVOR;
    private String zzQ = BuildConfig.FLAVOR;
    private String zzS = BuildConfig.FLAVOR;
    private jc zzU = ao();
    private String zzX = BuildConfig.FLAVOR;
    private String zzY = BuildConfig.FLAVOR;
    private String zzab = BuildConfig.FLAVOR;

    static {
        er erVar = new er();
        zze = erVar;
        iw.a((Class<er>) er.class, erVar);
    }

    private er() {
    }

    static /* synthetic */ void a(er erVar) {
        erVar.zzf &= Reader.READ_DONE;
        erVar.zzP = zze.zzP;
    }

    static /* synthetic */ void a(er erVar, int i) {
        erVar.zzg |= 2;
        erVar.zzR = i;
    }

    static /* synthetic */ void a(er erVar, int i, eh ehVar) {
        ehVar.getClass();
        erVar.at();
        erVar.zzi.set(i, ehVar);
    }

    static /* synthetic */ void a(er erVar, int i, fb fbVar) {
        fbVar.getClass();
        erVar.au();
        erVar.zzj.set(i, fbVar);
    }

    static /* synthetic */ void a(er erVar, long j) {
        erVar.zzf |= 1073741824;
        erVar.zzO = j;
    }

    static /* synthetic */ void a(er erVar, eh ehVar) {
        ehVar.getClass();
        erVar.at();
        erVar.zzi.add(ehVar);
    }

    static /* synthetic */ void a(er erVar, ev evVar) {
        evVar.getClass();
        erVar.zzT = evVar;
        erVar.zzg |= 8;
    }

    static /* synthetic */ void a(er erVar, fb fbVar) {
        fbVar.getClass();
        erVar.au();
        erVar.zzj.add(fbVar);
    }

    static /* synthetic */ void a(er erVar, Iterable iterable) {
        jc jcVar = erVar.zzU;
        if (!jcVar.c()) {
            int size = jcVar.size();
            erVar.zzU = jcVar.a(size == 0 ? 10 : size + size);
        }
        hd.a(iterable, erVar.zzU);
    }

    static /* synthetic */ void a(er erVar, String str) {
        str.getClass();
        erVar.zzg |= 4;
        erVar.zzS = str;
    }

    static /* synthetic */ void a(er erVar, boolean z) {
        erVar.zzf |= 131072;
        erVar.zzA = z;
    }

    private final void at() {
        je<eh> jeVar = this.zzi;
        if (jeVar.c()) {
            return;
        }
        this.zzi = iw.a(jeVar);
    }

    private final void au() {
        je<fb> jeVar = this.zzj;
        if (jeVar.c()) {
            return;
        }
        this.zzj = iw.a(jeVar);
    }

    static /* synthetic */ void b(er erVar, int i) {
        erVar.at();
        erVar.zzi.remove(i);
    }

    static /* synthetic */ void b(er erVar, long j) {
        erVar.zzg |= 16;
        erVar.zzV = j;
    }

    static /* synthetic */ void b(er erVar, Iterable iterable) {
        erVar.at();
        hd.a(iterable, erVar.zzi);
    }

    static /* synthetic */ void b(er erVar, String str) {
        str.getClass();
        erVar.zzg |= 64;
        erVar.zzX = str;
    }

    static /* synthetic */ void b(er erVar, boolean z) {
        erVar.zzf |= 8388608;
        erVar.zzG = z;
    }

    static /* synthetic */ void c(er erVar) {
        erVar.zzf &= -17;
        erVar.zzn = 0L;
    }

    static /* synthetic */ void c(er erVar, int i) {
        erVar.au();
        erVar.zzj.remove(i);
    }

    static /* synthetic */ void c(er erVar, long j) {
        erVar.zzg |= 32;
        erVar.zzW = j;
    }

    static /* synthetic */ void c(er erVar, Iterable iterable) {
        erVar.au();
        hd.a(iterable, erVar.zzj);
    }

    static /* synthetic */ void c(er erVar, String str) {
        str.getClass();
        erVar.zzg |= 128;
        erVar.zzY = str;
    }

    static /* synthetic */ void d(er erVar) {
        erVar.zzf &= -33;
        erVar.zzo = 0L;
    }

    static /* synthetic */ void d(er erVar, int i) {
        erVar.zzf |= 1024;
        erVar.zzt = i;
    }

    static /* synthetic */ void d(er erVar, long j) {
        erVar.zzf |= 2;
        erVar.zzk = j;
    }

    static /* synthetic */ void d(er erVar, Iterable iterable) {
        je<ed> jeVar = erVar.zzH;
        if (!jeVar.c()) {
            erVar.zzH = iw.a(jeVar);
        }
        hd.a(iterable, erVar.zzH);
    }

    static /* synthetic */ void d(er erVar, String str) {
        erVar.zzf |= 64;
        erVar.zzp = "android";
    }

    static /* synthetic */ void e(er erVar) {
        erVar.zzf &= -65537;
        erVar.zzz = zze.zzz;
    }

    static /* synthetic */ void e(er erVar, int i) {
        erVar.zzf |= 1048576;
        erVar.zzD = i;
    }

    static /* synthetic */ void e(er erVar, long j) {
        erVar.zzf |= 4;
        erVar.zzl = j;
    }

    static /* synthetic */ void e(er erVar, String str) {
        str.getClass();
        erVar.zzf |= 128;
        erVar.zzq = str;
    }

    static /* synthetic */ void f(er erVar) {
        erVar.zzf &= -131073;
        erVar.zzA = false;
    }

    static /* synthetic */ void f(er erVar, int i) {
        erVar.zzf |= 33554432;
        erVar.zzJ = i;
    }

    static /* synthetic */ void f(er erVar, long j) {
        erVar.zzf |= 8;
        erVar.zzm = j;
    }

    static /* synthetic */ void f(er erVar, String str) {
        str.getClass();
        erVar.zzf |= 256;
        erVar.zzr = str;
    }

    static /* synthetic */ void g(er erVar) {
        erVar.zzf &= -262145;
        erVar.zzB = zze.zzB;
    }

    static /* synthetic */ void g(er erVar, int i) {
        erVar.zzf |= 1;
        erVar.zzh = 1;
    }

    static /* synthetic */ void g(er erVar, long j) {
        erVar.zzf |= 16;
        erVar.zzn = j;
    }

    static /* synthetic */ void g(er erVar, String str) {
        str.getClass();
        erVar.zzf |= 512;
        erVar.zzs = str;
    }

    static /* synthetic */ void h(er erVar) {
        erVar.zzf &= -2097153;
        erVar.zzE = zze.zzE;
    }

    static /* synthetic */ void h(er erVar, long j) {
        erVar.zzf |= 32;
        erVar.zzo = j;
    }

    static /* synthetic */ void h(er erVar, String str) {
        str.getClass();
        erVar.zzf |= RecyclerView.f.FLAG_MOVED;
        erVar.zzu = str;
    }

    static /* synthetic */ void i(er erVar, long j) {
        erVar.zzf |= 16384;
        erVar.zzx = j;
    }

    static /* synthetic */ void i(er erVar, String str) {
        str.getClass();
        erVar.zzf |= 4096;
        erVar.zzv = str;
    }

    static /* synthetic */ void j(er erVar) {
        erVar.zzf &= -268435457;
        erVar.zzM = zze.zzM;
    }

    static /* synthetic */ void j(er erVar, long j) {
        erVar.zzf |= 32768;
        erVar.zzy = 42097L;
    }

    static /* synthetic */ void j(er erVar, String str) {
        str.getClass();
        erVar.zzf |= 8192;
        erVar.zzw = str;
    }

    static /* synthetic */ void k(er erVar, long j) {
        erVar.zzf |= 524288;
        erVar.zzC = j;
    }

    static /* synthetic */ void k(er erVar, String str) {
        str.getClass();
        erVar.zzf |= 65536;
        erVar.zzz = str;
    }

    static /* synthetic */ void l(er erVar, long j) {
        erVar.zzf |= 536870912;
        erVar.zzN = j;
    }

    static /* synthetic */ void l(er erVar, String str) {
        str.getClass();
        erVar.zzf |= 262144;
        erVar.zzB = str;
    }

    static /* synthetic */ void m(er erVar, String str) {
        erVar.zzf |= 2097152;
        erVar.zzE = str;
    }

    static /* synthetic */ void n(er erVar, String str) {
        str.getClass();
        erVar.zzf |= 4194304;
        erVar.zzF = str;
    }

    static /* synthetic */ void o(er erVar, String str) {
        str.getClass();
        erVar.zzf |= 16777216;
        erVar.zzI = str;
    }

    public static eq s() {
        return zze.am();
    }

    public final String A() {
        return this.zzr;
    }

    public final String B() {
        return this.zzP;
    }

    public final String C() {
        return this.zzI;
    }

    public final String D() {
        return this.zzX;
    }

    public final String E() {
        return this.zzF;
    }

    public final String F() {
        return this.zzE;
    }

    public final String G() {
        return this.zzq;
    }

    public final String H() {
        return this.zzp;
    }

    public final String I() {
        return this.zzz;
    }

    public final String J() {
        return this.zzs;
    }

    public final List<ed> K() {
        return this.zzH;
    }

    public final List<eh> L() {
        return this.zzi;
    }

    public final List<fb> M() {
        return this.zzj;
    }

    public final boolean N() {
        return this.zzA;
    }

    public final boolean O() {
        return this.zzG;
    }

    public final boolean P() {
        return (this.zzf & 1073741824) != 0;
    }

    public final boolean Q() {
        return (this.zzf & 33554432) != 0;
    }

    public final boolean R() {
        return (this.zzf & 1048576) != 0;
    }

    public final boolean S() {
        return (this.zzf & 536870912) != 0;
    }

    public final boolean T() {
        return (this.zzg & 128) != 0;
    }

    public final boolean U() {
        return (this.zzf & 524288) != 0;
    }

    public final boolean V() {
        return (this.zzg & 16) != 0;
    }

    public final boolean W() {
        return (this.zzf & 8) != 0;
    }

    public final boolean X() {
        return (this.zzf & 16384) != 0;
    }

    public final boolean Y() {
        return (this.zzf & 131072) != 0;
    }

    public final boolean Z() {
        return (this.zzf & 32) != 0;
    }

    public final int a() {
        return this.zzJ;
    }

    public final eh a(int i) {
        return this.zzi.get(i);
    }

    @Override // com.google.android.gms.f.j.iw
    protected final Object a(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return a(zze, "\u00011\u0000\u0002\u0001;1\u0000\u0004\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5ဌ(7ဇ)9ဈ*:ဇ+;ဉ,", new Object[]{"zzf", "zzg", "zzh", "zzi", eh.class, "zzj", fb.class, "zzk", "zzl", "zzm", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzn", "zzG", "zzH", ed.class, "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", "zzY", "zzZ", dz.f5940a, "zzaa", "zzab", "zzac", "zzad"});
        }
        if (i2 == 3) {
            return new er();
        }
        dy dyVar = null;
        if (i2 == 4) {
            return new eq(dyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final boolean aa() {
        return (this.zzf & 16) != 0;
    }

    public final boolean ab() {
        return (this.zzf & 1) != 0;
    }

    public final boolean ac() {
        return (this.zzg & 2) != 0;
    }

    public final boolean ad() {
        return (this.zzf & 8388608) != 0;
    }

    public final boolean ae() {
        return (this.zzf & 4) != 0;
    }

    public final boolean af() {
        return (this.zzf & 1024) != 0;
    }

    public final boolean ag() {
        return (this.zzf & 2) != 0;
    }

    public final boolean ah() {
        return (this.zzf & 32768) != 0;
    }

    public final int b() {
        return this.zzD;
    }

    public final fb b(int i) {
        return this.zzj.get(i);
    }

    public final int c() {
        return this.zzi.size();
    }

    public final int d() {
        return this.zzh;
    }

    public final int e() {
        return this.zzR;
    }

    public final int f() {
        return this.zzt;
    }

    public final int g() {
        return this.zzj.size();
    }

    public final long h() {
        return this.zzO;
    }

    public final long i() {
        return this.zzN;
    }

    public final long j() {
        return this.zzC;
    }

    public final long k() {
        return this.zzV;
    }

    public final long l() {
        return this.zzm;
    }

    public final long m() {
        return this.zzx;
    }

    public final long n() {
        return this.zzo;
    }

    public final long o() {
        return this.zzn;
    }

    public final long p() {
        return this.zzl;
    }

    public final long q() {
        return this.zzk;
    }

    public final long r() {
        return this.zzy;
    }

    public final String u() {
        return this.zzS;
    }

    public final String v() {
        return this.zzv;
    }

    public final String w() {
        return this.zzB;
    }

    public final String x() {
        return this.zzu;
    }

    public final String y() {
        return this.zzw;
    }

    public final String z() {
        return this.zzY;
    }
}
