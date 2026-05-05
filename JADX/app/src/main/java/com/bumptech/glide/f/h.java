package com.bumptech.glide.f;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.load.b.k;
import com.bumptech.glide.load.b.q;
import com.bumptech.glide.load.b.v;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class h<R> implements com.bumptech.glide.f.a.g, c, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f3861a = Log.isLoggable("Request", 2);
    private int A;
    private int B;
    private boolean C;
    private RuntimeException D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.h.a.c f3863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f3864d;
    private final e<R> e;
    private final d f;
    private final Context g;
    private final com.bumptech.glide.d h;
    private final Object i;
    private final Class<R> j;
    private final com.bumptech.glide.f.a<?> k;
    private final int l;
    private final int m;
    private final com.bumptech.glide.f n;
    private final com.bumptech.glide.f.a.h<R> o;
    private final List<e<R>> p;
    private final com.bumptech.glide.f.b.e<? super R> q;
    private final Executor r;
    private v<R> s;
    private k.d t;
    private long u;
    private volatile k v;
    private a w;
    private Drawable x;
    private Drawable y;
    private Drawable z;

    private enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public static <R> h<R> a(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class<R> cls, com.bumptech.glide.f.a<?> aVar, int i, int i2, com.bumptech.glide.f fVar, com.bumptech.glide.f.a.h<R> hVar, e<R> eVar, List<e<R>> list, d dVar2, k kVar, com.bumptech.glide.f.b.e<? super R> eVar2, Executor executor) {
        return new h<>(context, dVar, obj, obj2, cls, aVar, i, i2, fVar, hVar, eVar, list, dVar2, kVar, eVar2, executor);
    }

    private h(Context context, com.bumptech.glide.d dVar, Object obj, Object obj2, Class<R> cls, com.bumptech.glide.f.a<?> aVar, int i, int i2, com.bumptech.glide.f fVar, com.bumptech.glide.f.a.h<R> hVar, e<R> eVar, List<e<R>> list, d dVar2, k kVar, com.bumptech.glide.f.b.e<? super R> eVar2, Executor executor) {
        this.f3862b = f3861a ? String.valueOf(super.hashCode()) : null;
        this.f3863c = com.bumptech.glide.h.a.c.a();
        this.f3864d = obj;
        this.g = context;
        this.h = dVar;
        this.i = obj2;
        this.j = cls;
        this.k = aVar;
        this.l = i;
        this.m = i2;
        this.n = fVar;
        this.o = hVar;
        this.e = eVar;
        this.p = list;
        this.f = dVar2;
        this.v = kVar;
        this.q = eVar2;
        this.r = executor;
        this.w = a.PENDING;
        if (this.D == null && dVar.g()) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // com.bumptech.glide.f.c
    public void a() {
        synchronized (this.f3864d) {
            j();
            this.f3863c.b();
            this.u = com.bumptech.glide.h.f.a();
            if (this.i == null) {
                if (com.bumptech.glide.h.k.a(this.l, this.m)) {
                    this.A = this.l;
                    this.B = this.m;
                }
                a(new q("Received null model"), m() == null ? 5 : 3);
                return;
            }
            if (this.w == a.RUNNING) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (this.w == a.COMPLETE) {
                a((v<?>) this.s, com.bumptech.glide.load.a.MEMORY_CACHE);
                return;
            }
            this.w = a.WAITING_FOR_SIZE;
            if (com.bumptech.glide.h.k.a(this.l, this.m)) {
                a(this.l, this.m);
            } else {
                this.o.a((com.bumptech.glide.f.a.g) this);
            }
            if ((this.w == a.RUNNING || this.w == a.WAITING_FOR_SIZE) && q()) {
                this.o.b(l());
            }
            if (f3861a) {
                a("finished run method in " + com.bumptech.glide.h.f.a(this.u));
            }
        }
    }

    private void i() {
        j();
        this.f3863c.b();
        this.o.b(this);
        k.d dVar = this.t;
        if (dVar != null) {
            dVar.a();
            this.t = null;
        }
    }

    private void j() {
        if (this.C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // com.bumptech.glide.f.c
    public void b() {
        synchronized (this.f3864d) {
            j();
            this.f3863c.b();
            if (this.w == a.CLEARED) {
                return;
            }
            i();
            v<R> vVar = this.s;
            if (vVar != null) {
                this.s = null;
            } else {
                vVar = null;
            }
            if (p()) {
                this.o.a(l());
            }
            this.w = a.CLEARED;
            if (vVar != null) {
                this.v.a((v<?>) vVar);
            }
        }
    }

    @Override // com.bumptech.glide.f.c
    public void c() {
        synchronized (this.f3864d) {
            if (d()) {
                b();
            }
        }
    }

    @Override // com.bumptech.glide.f.c
    public boolean d() {
        boolean z;
        synchronized (this.f3864d) {
            z = this.w == a.RUNNING || this.w == a.WAITING_FOR_SIZE;
        }
        return z;
    }

    @Override // com.bumptech.glide.f.c
    public boolean e() {
        boolean z;
        synchronized (this.f3864d) {
            z = this.w == a.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.f.c
    public boolean f() {
        boolean z;
        synchronized (this.f3864d) {
            z = this.w == a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.f.c, com.bumptech.glide.f.d
    public boolean g() {
        boolean z;
        synchronized (this.f3864d) {
            z = this.w == a.COMPLETE;
        }
        return z;
    }

    private Drawable k() {
        if (this.x == null) {
            Drawable drawableR = this.k.r();
            this.x = drawableR;
            if (drawableR == null && this.k.s() > 0) {
                this.x = a(this.k.s());
            }
        }
        return this.x;
    }

    private Drawable l() {
        if (this.y == null) {
            Drawable drawableU = this.k.u();
            this.y = drawableU;
            if (drawableU == null && this.k.t() > 0) {
                this.y = a(this.k.t());
            }
        }
        return this.y;
    }

    private Drawable m() {
        if (this.z == null) {
            Drawable drawableW = this.k.w();
            this.z = drawableW;
            if (drawableW == null && this.k.v() > 0) {
                this.z = a(this.k.v());
            }
        }
        return this.z;
    }

    private Drawable a(int i) {
        return com.bumptech.glide.load.d.c.a.a(this.h, i, this.k.x() != null ? this.k.x() : this.g.getTheme());
    }

    private void n() {
        if (q()) {
            Drawable drawableM = this.i == null ? m() : null;
            if (drawableM == null) {
                drawableM = k();
            }
            if (drawableM == null) {
                drawableM = l();
            }
            this.o.c(drawableM);
        }
    }

    @Override // com.bumptech.glide.f.a.g
    public void a(int i, int i2) throws Throwable {
        Object obj;
        this.f3863c.b();
        Object obj2 = this.f3864d;
        synchronized (obj2) {
            try {
                try {
                    boolean z = f3861a;
                    if (z) {
                        a("Got onSizeReady in " + com.bumptech.glide.h.f.a(this.u));
                    }
                    if (this.w == a.WAITING_FOR_SIZE) {
                        this.w = a.RUNNING;
                        float F = this.k.F();
                        this.A = a(i, F);
                        this.B = a(i2, F);
                        if (z) {
                            a("finished setup for calling load in " + com.bumptech.glide.h.f.a(this.u));
                        }
                        obj = obj2;
                        try {
                            this.t = this.v.a(this.h, this.i, this.k.z(), this.A, this.B, this.k.p(), this.j, this.n, this.k.q(), this.k.m(), this.k.n(), this.k.G(), this.k.o(), this.k.y(), this.k.H(), this.k.I(), this.k.J(), this, this.r);
                            if (this.w != a.RUNNING) {
                                this.t = null;
                            }
                            if (z) {
                                a("finished onSizeReady in " + com.bumptech.glide.h.f.a(this.u));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = obj2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    private static int a(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    private boolean o() {
        d dVar = this.f;
        return dVar == null || dVar.b(this);
    }

    private boolean p() {
        d dVar = this.f;
        return dVar == null || dVar.d(this);
    }

    private boolean q() {
        d dVar = this.f;
        return dVar == null || dVar.c(this);
    }

    private boolean r() {
        d dVar = this.f;
        return dVar == null || !dVar.h().g();
    }

    private void s() {
        d dVar = this.f;
        if (dVar != null) {
            dVar.e(this);
        }
    }

    private void t() {
        d dVar = this.f;
        if (dVar != null) {
            dVar.f(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        if (r6 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        r5.v.a(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
    
        if (r6 == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ac, code lost:
    
        r5.v.a(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b1, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.f.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.bumptech.glide.load.b.v<?> r6, com.bumptech.glide.load.a r7) {
        /*
            r5 = this;
            com.bumptech.glide.h.a.c r0 = r5.f3863c
            r0.b()
            r0 = 0
            java.lang.Object r1 = r5.f3864d     // Catch: java.lang.Throwable -> Lb9
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Lb9
            r5.t = r0     // Catch: java.lang.Throwable -> Lb6
            if (r6 != 0) goto L2f
            com.bumptech.glide.load.b.q r6 = new com.bumptech.glide.load.b.q     // Catch: java.lang.Throwable -> Lb6
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb6
            r7.<init>()     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r2 = "Expected to receive a Resource<R> with an object of "
            r7.append(r2)     // Catch: java.lang.Throwable -> Lb6
            java.lang.Class<R> r2 = r5.j     // Catch: java.lang.Throwable -> Lb6
            r7.append(r2)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r2 = " inside, but instead got null."
            r7.append(r2)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lb6
            r6.<init>(r7)     // Catch: java.lang.Throwable -> Lb6
            r5.a(r6)     // Catch: java.lang.Throwable -> Lb6
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb6
            return
        L2f:
            java.lang.Object r2 = r6.d()     // Catch: java.lang.Throwable -> Lb6
            if (r2 == 0) goto L5c
            java.lang.Class<R> r3 = r5.j     // Catch: java.lang.Throwable -> Lb6
            java.lang.Class r4 = r2.getClass()     // Catch: java.lang.Throwable -> Lb6
            boolean r3 = r3.isAssignableFrom(r4)     // Catch: java.lang.Throwable -> Lb6
            if (r3 != 0) goto L42
            goto L5c
        L42:
            boolean r3 = r5.o()     // Catch: java.lang.Throwable -> Lb6
            if (r3 != 0) goto L57
            r5.s = r0     // Catch: java.lang.Throwable -> Lb2
            com.bumptech.glide.f.h$a r7 = com.bumptech.glide.f.h.a.COMPLETE     // Catch: java.lang.Throwable -> Lb2
            r5.w = r7     // Catch: java.lang.Throwable -> Lb2
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb2
            if (r6 == 0) goto L56
            com.bumptech.glide.load.b.k r7 = r5.v
            r7.a(r6)
        L56:
            return
        L57:
            r5.a(r6, r2, r7)     // Catch: java.lang.Throwable -> Lb6
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb6
            return
        L5c:
            r5.s = r0     // Catch: java.lang.Throwable -> Lb2
            com.bumptech.glide.load.b.q r7 = new com.bumptech.glide.load.b.q     // Catch: java.lang.Throwable -> Lb2
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb2
            r0.<init>()     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r3 = "Expected to receive an object of "
            r0.append(r3)     // Catch: java.lang.Throwable -> Lb2
            java.lang.Class<R> r3 = r5.j     // Catch: java.lang.Throwable -> Lb2
            r0.append(r3)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r3 = " but instead got "
            r0.append(r3)     // Catch: java.lang.Throwable -> Lb2
            if (r2 == 0) goto L7b
            java.lang.Class r3 = r2.getClass()     // Catch: java.lang.Throwable -> Lb2
            goto L7d
        L7b:
            java.lang.String r3 = ""
        L7d:
            r0.append(r3)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r3 = "{"
            r0.append(r3)     // Catch: java.lang.Throwable -> Lb2
            r0.append(r2)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r3 = "} inside Resource{"
            r0.append(r3)     // Catch: java.lang.Throwable -> Lb2
            r0.append(r6)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r3 = "}."
            r0.append(r3)     // Catch: java.lang.Throwable -> Lb2
            if (r2 == 0) goto L9a
            java.lang.String r2 = ""
            goto L9c
        L9a:
            java.lang.String r2 = " To indicate failure return a null Resource object, rather than a Resource object containing null data."
        L9c:
            r0.append(r2)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lb2
            r7.<init>(r0)     // Catch: java.lang.Throwable -> Lb2
            r5.a(r7)     // Catch: java.lang.Throwable -> Lb2
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb2
            if (r6 == 0) goto Lb1
            com.bumptech.glide.load.b.k r7 = r5.v
            r7.a(r6)
        Lb1:
            return
        Lb2:
            r7 = move-exception
            r0 = r6
            r6 = r7
            goto Lb7
        Lb6:
            r6 = move-exception
        Lb7:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb6
            throw r6     // Catch: java.lang.Throwable -> Lb9
        Lb9:
            r6 = move-exception
            if (r0 == 0) goto Lc1
            com.bumptech.glide.load.b.k r7 = r5.v
            r7.a(r0)
        Lc1:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.f.h.a(com.bumptech.glide.load.b.v, com.bumptech.glide.load.a):void");
    }

    private void a(v<R> vVar, R r, com.bumptech.glide.load.a aVar) {
        boolean zA;
        boolean zR = r();
        this.w = a.COMPLETE;
        this.s = vVar;
        if (this.h.e() <= 3) {
            Log.d("Glide", "Finished loading " + r.getClass().getSimpleName() + " from " + aVar + " for " + this.i + " with size [" + this.A + "x" + this.B + "] in " + com.bumptech.glide.h.f.a(this.u) + " ms");
        }
        boolean z = true;
        this.C = true;
        try {
            List<e<R>> list = this.p;
            if (list != null) {
                Iterator<e<R>> it = list.iterator();
                zA = false;
                while (it.hasNext()) {
                    zA |= it.next().a(r, this.i, this.o, aVar, zR);
                }
            } else {
                zA = false;
            }
            e<R> eVar = this.e;
            if (eVar == null || !eVar.a(r, this.i, this.o, aVar, zR)) {
                z = false;
            }
            if (!(z | zA)) {
                this.o.a(r, this.q.a(aVar, zR));
            }
            this.C = false;
            s();
        } catch (Throwable th) {
            this.C = false;
            throw th;
        }
    }

    @Override // com.bumptech.glide.f.g
    public void a(q qVar) {
        a(qVar, 5);
    }

    @Override // com.bumptech.glide.f.g
    public Object h() {
        this.f3863c.b();
        return this.f3864d;
    }

    private void a(q qVar, int i) {
        boolean zA;
        this.f3863c.b();
        synchronized (this.f3864d) {
            qVar.a(this.D);
            int iE = this.h.e();
            if (iE <= i) {
                Log.w("Glide", "Load failed for " + this.i + " with size [" + this.A + "x" + this.B + "]", qVar);
                if (iE <= 4) {
                    qVar.a("Glide");
                }
            }
            this.t = null;
            this.w = a.FAILED;
            boolean z = true;
            this.C = true;
            try {
                List<e<R>> list = this.p;
                if (list != null) {
                    Iterator<e<R>> it = list.iterator();
                    zA = false;
                    while (it.hasNext()) {
                        zA |= it.next().a(qVar, this.i, this.o, r());
                    }
                } else {
                    zA = false;
                }
                e<R> eVar = this.e;
                if (eVar == null || !eVar.a(qVar, this.i, this.o, r())) {
                    z = false;
                }
                if (!(zA | z)) {
                    n();
                }
                this.C = false;
                t();
            } catch (Throwable th) {
                this.C = false;
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.f.c
    public boolean a(c cVar) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        com.bumptech.glide.f.a<?> aVar;
        com.bumptech.glide.f fVar;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        com.bumptech.glide.f.a<?> aVar2;
        com.bumptech.glide.f fVar2;
        int size2;
        if (!(cVar instanceof h)) {
            return false;
        }
        synchronized (this.f3864d) {
            i = this.l;
            i2 = this.m;
            obj = this.i;
            cls = this.j;
            aVar = this.k;
            fVar = this.n;
            List<e<R>> list = this.p;
            size = list != null ? list.size() : 0;
        }
        h hVar = (h) cVar;
        synchronized (hVar.f3864d) {
            i3 = hVar.l;
            i4 = hVar.m;
            obj2 = hVar.i;
            cls2 = hVar.j;
            aVar2 = hVar.k;
            fVar2 = hVar.n;
            List<e<R>> list2 = hVar.p;
            size2 = list2 != null ? list2.size() : 0;
        }
        return i == i3 && i2 == i4 && com.bumptech.glide.h.k.b(obj, obj2) && cls.equals(cls2) && aVar.equals(aVar2) && fVar == fVar2 && size == size2;
    }

    private void a(String str) {
        Log.v("Request", str + " this: " + this.f3862b);
    }
}
