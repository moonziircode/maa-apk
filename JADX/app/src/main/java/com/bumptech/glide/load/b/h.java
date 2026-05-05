package com.bumptech.glide.load.b;

import android.os.Build;
import android.util.Log;
import androidx.core.f.e;
import com.bumptech.glide.h;
import com.bumptech.glide.h.a.a;
import com.bumptech.glide.load.b.f;
import com.bumptech.glide.load.b.i;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class h<R> implements a.c, f.a, Comparable<h<?>>, Runnable {
    private com.bumptech.glide.load.a A;
    private com.bumptech.glide.load.a.d<?> B;
    private volatile com.bumptech.glide.load.b.f C;
    private volatile boolean D;
    private volatile boolean E;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f4077d;
    private final e.a<h<?>> e;
    private com.bumptech.glide.d h;
    private com.bumptech.glide.load.g i;
    private com.bumptech.glide.f j;
    private n k;
    private int l;
    private int m;
    private j n;
    private com.bumptech.glide.load.i o;
    private a<R> p;
    private int q;
    private g r;
    private f s;
    private long t;
    private boolean u;
    private Object v;
    private Thread w;
    private com.bumptech.glide.load.g x;
    private com.bumptech.glide.load.g y;
    private Object z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.b.g<R> f4074a = new com.bumptech.glide.load.b.g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Throwable> f4075b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.h.a.c f4076c = com.bumptech.glide.h.a.c.a();
    private final c<?> f = new c<>();
    private final e g = new e();

    interface a<R> {
        void a(h<?> hVar);

        void a(q qVar);

        void a(v<R> vVar, com.bumptech.glide.load.a aVar);
    }

    interface d {
        com.bumptech.glide.load.b.b.a a();
    }

    private enum f {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    private enum g {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    h(d dVar, e.a<h<?>> aVar) {
        this.f4077d = dVar;
        this.e = aVar;
    }

    h<R> a(com.bumptech.glide.d dVar, Object obj, n nVar, com.bumptech.glide.load.g gVar, int i, int i2, Class<?> cls, Class<R> cls2, com.bumptech.glide.f fVar, j jVar, Map<Class<?>, com.bumptech.glide.load.m<?>> map, boolean z, boolean z2, boolean z3, com.bumptech.glide.load.i iVar, a<R> aVar, int i3) {
        this.f4074a.a(dVar, obj, gVar, i, i2, jVar, cls, cls2, fVar, iVar, map, z, z2, this.f4077d);
        this.h = dVar;
        this.i = gVar;
        this.j = fVar;
        this.k = nVar;
        this.l = i;
        this.m = i2;
        this.n = jVar;
        this.u = z3;
        this.o = iVar;
        this.p = aVar;
        this.q = i3;
        this.s = f.INITIALIZE;
        this.v = obj;
        return this;
    }

    boolean a() {
        g gVarA = a(g.INITIALIZE);
        return gVarA == g.RESOURCE_CACHE || gVarA == g.DATA_CACHE;
    }

    void a(boolean z) {
        if (this.g.a(z)) {
            g();
        }
    }

    private void e() {
        if (this.g.a()) {
            g();
        }
    }

    private void f() {
        if (this.g.b()) {
            g();
        }
    }

    private void g() {
        this.g.c();
        this.f.b();
        this.f4074a.a();
        this.D = false;
        this.h = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.k = null;
        this.p = null;
        this.r = null;
        this.C = null;
        this.w = null;
        this.x = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.t = 0L;
        this.E = false;
        this.v = null;
        this.f4075b.clear();
        this.e.a(this);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(h<?> hVar) {
        int iH = h() - hVar.h();
        return iH == 0 ? this.q - hVar.q : iH;
    }

    private int h() {
        return this.j.ordinal();
    }

    public void b() {
        this.E = true;
        com.bumptech.glide.load.b.f fVar = this.C;
        if (fVar != null) {
            fVar.b();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        com.bumptech.glide.h.a.b.a("DecodeJob#run(model=%s)", this.v);
        com.bumptech.glide.load.a.d<?> dVar = this.B;
        try {
            try {
                try {
                    if (this.E) {
                        l();
                        if (dVar != null) {
                            dVar.b();
                        }
                        com.bumptech.glide.h.a.b.a();
                        return;
                    }
                    i();
                    if (dVar != null) {
                        dVar.b();
                    }
                    com.bumptech.glide.h.a.b.a();
                } catch (com.bumptech.glide.load.b.b e2) {
                    throw e2;
                }
            } catch (Throwable th) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.E + ", stage: " + this.r, th);
                }
                if (this.r != g.ENCODE) {
                    this.f4075b.add(th);
                    l();
                }
                if (!this.E) {
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (dVar != null) {
                dVar.b();
            }
            com.bumptech.glide.h.a.b.a();
            throw th2;
        }
    }

    private void i() {
        int i = AnonymousClass1.f4078a[this.s.ordinal()];
        if (i == 1) {
            this.r = a(g.INITIALIZE);
            this.C = j();
            k();
        } else if (i == 2) {
            k();
        } else {
            if (i == 3) {
                n();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.s);
        }
    }

    private com.bumptech.glide.load.b.f j() {
        int i = AnonymousClass1.f4079b[this.r.ordinal()];
        if (i == 1) {
            return new w(this.f4074a, this);
        }
        if (i == 2) {
            return new com.bumptech.glide.load.b.c(this.f4074a, this);
        }
        if (i == 3) {
            return new z(this.f4074a, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.r);
    }

    private void k() {
        this.w = Thread.currentThread();
        this.t = com.bumptech.glide.h.f.a();
        boolean zA = false;
        while (!this.E && this.C != null && !(zA = this.C.a())) {
            this.r = a(this.r);
            this.C = j();
            if (this.r == g.SOURCE) {
                c();
                return;
            }
        }
        if ((this.r == g.FINISHED || this.E) && !zA) {
            l();
        }
    }

    private void l() {
        m();
        this.p.a(new q("Failed to load resource", new ArrayList(this.f4075b)));
        f();
    }

    private void a(v<R> vVar, com.bumptech.glide.load.a aVar) {
        m();
        this.p.a(vVar, aVar);
    }

    private void m() {
        Throwable th;
        this.f4076c.b();
        if (this.D) {
            if (this.f4075b.isEmpty()) {
                th = null;
            } else {
                List<Throwable> list = this.f4075b;
                th = list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.D = true;
    }

    private g a(g gVar) {
        int i = AnonymousClass1.f4079b[gVar.ordinal()];
        if (i == 1) {
            if (this.n.b()) {
                return g.DATA_CACHE;
            }
            return a(g.DATA_CACHE);
        }
        if (i == 2) {
            return this.u ? g.FINISHED : g.SOURCE;
        }
        if (i == 3 || i == 4) {
            return g.FINISHED;
        }
        if (i == 5) {
            if (this.n.a()) {
                return g.RESOURCE_CACHE;
            }
            return a(g.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + gVar);
    }

    @Override // com.bumptech.glide.load.b.f.a
    public void c() {
        this.s = f.SWITCH_TO_SOURCE_SERVICE;
        this.p.a((h<?>) this);
    }

    @Override // com.bumptech.glide.load.b.f.a
    public void a(com.bumptech.glide.load.g gVar, Object obj, com.bumptech.glide.load.a.d<?> dVar, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.g gVar2) {
        this.x = gVar;
        this.z = obj;
        this.B = dVar;
        this.A = aVar;
        this.y = gVar2;
        if (Thread.currentThread() != this.w) {
            this.s = f.DECODE_DATA;
            this.p.a((h<?>) this);
        } else {
            com.bumptech.glide.h.a.b.a("DecodeJob.decodeFromRetrievedData");
            try {
                n();
            } finally {
                com.bumptech.glide.h.a.b.a();
            }
        }
    }

    @Override // com.bumptech.glide.load.b.f.a
    public void a(com.bumptech.glide.load.g gVar, Exception exc, com.bumptech.glide.load.a.d<?> dVar, com.bumptech.glide.load.a aVar) {
        dVar.b();
        q qVar = new q("Fetching data failed", exc);
        qVar.a(gVar, aVar, dVar.a());
        this.f4075b.add(qVar);
        if (Thread.currentThread() != this.w) {
            this.s = f.SWITCH_TO_SOURCE_SERVICE;
            this.p.a((h<?>) this);
        } else {
            k();
        }
    }

    private void n() {
        if (Log.isLoggable("DecodeJob", 2)) {
            a("Retrieved data", this.t, "data: " + this.z + ", cache key: " + this.x + ", fetcher: " + this.B);
        }
        v<R> vVarA = null;
        try {
            vVarA = a(this.B, this.z, this.A);
        } catch (q e2) {
            e2.a(this.y, this.A);
            this.f4075b.add(e2);
        }
        if (vVarA != null) {
            b(vVarA, this.A);
        } else {
            k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(v<R> vVar, com.bumptech.glide.load.a aVar) {
        if (vVar instanceof r) {
            ((r) vVar).a();
        }
        u uVar = 0;
        if (this.f.a()) {
            vVar = u.a(vVar);
            uVar = vVar;
        }
        a((v) vVar, aVar);
        this.r = g.ENCODE;
        try {
            if (this.f.a()) {
                this.f.a(this.f4077d, this.o);
            }
            e();
        } finally {
            if (uVar != 0) {
                uVar.a();
            }
        }
    }

    private <Data> v<R> a(com.bumptech.glide.load.a.d<?> dVar, Data data, com.bumptech.glide.load.a aVar) throws q {
        if (data != null) {
            try {
                long jA = com.bumptech.glide.h.f.a();
                v<R> vVarA = a(data, aVar);
                if (Log.isLoggable("DecodeJob", 2)) {
                    a("Decoded result " + vVarA, jA);
                }
                return vVarA;
            } finally {
                dVar.b();
            }
        }
        return null;
    }

    private <Data> v<R> a(Data data, com.bumptech.glide.load.a aVar) throws q {
        return a(data, aVar, this.f4074a.b(data.getClass()));
    }

    private com.bumptech.glide.load.i a(com.bumptech.glide.load.a aVar) {
        com.bumptech.glide.load.i iVar = this.o;
        if (Build.VERSION.SDK_INT < 26) {
            return iVar;
        }
        boolean z = aVar == com.bumptech.glide.load.a.RESOURCE_DISK_CACHE || this.f4074a.m();
        Boolean bool = (Boolean) iVar.a(com.bumptech.glide.load.d.a.m.e);
        if (bool != null && (!bool.booleanValue() || z)) {
            return iVar;
        }
        com.bumptech.glide.load.i iVar2 = new com.bumptech.glide.load.i();
        iVar2.a(this.o);
        iVar2.a(com.bumptech.glide.load.d.a.m.e, Boolean.valueOf(z));
        return iVar2;
    }

    private <Data, ResourceType> v<R> a(Data data, com.bumptech.glide.load.a aVar, t<Data, ResourceType, R> tVar) throws q {
        com.bumptech.glide.load.i iVarA = a(aVar);
        com.bumptech.glide.load.a.e<Data> eVarB = this.h.d().b(data);
        try {
            return tVar.a(eVarB, iVarA, this.l, this.m, new b(aVar));
        } finally {
            eVarB.b();
        }
    }

    private void a(String str, long j) {
        a(str, j, (String) null);
    }

    private void a(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(com.bumptech.glide.h.f.a(j));
        sb.append(", load key: ");
        sb.append(this.k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = BuildConfig.FLAVOR;
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    @Override // com.bumptech.glide.h.a.a.c
    public com.bumptech.glide.h.a.c e_() {
        return this.f4076c;
    }

    <Z> v<Z> a(com.bumptech.glide.load.a aVar, v<Z> vVar) {
        v<Z> vVarA;
        com.bumptech.glide.load.m<Z> mVar;
        com.bumptech.glide.load.c cVarA;
        com.bumptech.glide.load.g dVar;
        Class<?> cls = vVar.d().getClass();
        com.bumptech.glide.load.l<Z> lVarB = null;
        if (aVar != com.bumptech.glide.load.a.RESOURCE_DISK_CACHE) {
            com.bumptech.glide.load.m<Z> mVarC = this.f4074a.c(cls);
            mVar = mVarC;
            vVarA = mVarC.a(this.h, vVar, this.l, this.m);
        } else {
            vVarA = vVar;
            mVar = null;
        }
        if (!vVar.equals(vVarA)) {
            vVar.f();
        }
        if (this.f4074a.a((v<?>) vVarA)) {
            lVarB = this.f4074a.b(vVarA);
            cVarA = lVarB.a(this.o);
        } else {
            cVarA = com.bumptech.glide.load.c.NONE;
        }
        com.bumptech.glide.load.l lVar = lVarB;
        if (!this.n.a(!this.f4074a.a(this.x), aVar, cVarA)) {
            return vVarA;
        }
        if (lVar == null) {
            throw new h.d(vVarA.d().getClass());
        }
        int i = AnonymousClass1.f4080c[cVarA.ordinal()];
        if (i == 1) {
            dVar = new com.bumptech.glide.load.b.d(this.x, this.i);
        } else if (i == 2) {
            dVar = new x(this.f4074a.i(), this.x, this.i, this.l, this.m, mVar, cls, this.o);
        } else {
            throw new IllegalArgumentException("Unknown strategy: " + cVarA);
        }
        u uVarA = u.a(vVarA);
        this.f.a(dVar, lVar, uVarA);
        return uVarA;
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.b.h$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f4079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f4080c;

        static {
            int[] iArr = new int[com.bumptech.glide.load.c.values().length];
            f4080c = iArr;
            try {
                iArr[com.bumptech.glide.load.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4080c[com.bumptech.glide.load.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[g.values().length];
            f4079b = iArr2;
            try {
                iArr2[g.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4079b[g.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4079b[g.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4079b[g.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4079b[g.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[f.values().length];
            f4078a = iArr3;
            try {
                iArr3[f.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4078a[f.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4078a[f.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private final class b<Z> implements i.a<Z> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.load.a f4082b;

        b(com.bumptech.glide.load.a aVar) {
            this.f4082b = aVar;
        }

        @Override // com.bumptech.glide.load.b.i.a
        public v<Z> a(v<Z> vVar) {
            return h.this.a(this.f4082b, vVar);
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f4086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4088c;

        e() {
        }

        synchronized boolean a(boolean z) {
            this.f4086a = true;
            return b(z);
        }

        synchronized boolean a() {
            this.f4087b = true;
            return b(false);
        }

        synchronized boolean b() {
            this.f4088c = true;
            return b(false);
        }

        synchronized void c() {
            this.f4087b = false;
            this.f4086a = false;
            this.f4088c = false;
        }

        private boolean b(boolean z) {
            return (this.f4088c || z || this.f4087b) && this.f4086a;
        }
    }

    private static class c<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.bumptech.glide.load.g f4083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.bumptech.glide.load.l<Z> f4084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private u<Z> f4085c;

        c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void a(com.bumptech.glide.load.g gVar, com.bumptech.glide.load.l<X> lVar, u<X> uVar) {
            this.f4083a = gVar;
            this.f4084b = lVar;
            this.f4085c = uVar;
        }

        void a(d dVar, com.bumptech.glide.load.i iVar) {
            com.bumptech.glide.h.a.b.a("DecodeJob.encode");
            try {
                dVar.a().a(this.f4083a, new com.bumptech.glide.load.b.e(this.f4084b, this.f4085c, iVar));
            } finally {
                this.f4085c.a();
                com.bumptech.glide.h.a.b.a();
            }
        }

        boolean a() {
            return this.f4085c != null;
        }

        void b() {
            this.f4083a = null;
            this.f4084b = null;
            this.f4085c = null;
        }
    }
}
