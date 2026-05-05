package androidx.camera.a;

import android.media.ImageReader;
import android.util.Size;
import android.view.Surface;
import androidx.c.a.b;
import androidx.camera.a.a.ah;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class an implements androidx.camera.a.a.ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f1116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f1117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f1118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final aj f1119d;
    final androidx.camera.a.a.ah e;
    ah.a f;
    Executor g;
    b.a<Void> h;
    final Executor i;
    final androidx.camera.a.a.w j;
    as k;
    private ah.a l;
    private ah.a m;
    private androidx.camera.a.a.a.b.c<List<ac>> n;
    private com.google.a.a.a.a<Void> o;
    private String p;
    private final List<Integer> q;

    /* JADX INFO: renamed from: androidx.camera.a.an$2, reason: invalid class name */
    class AnonymousClass2 implements ah.a {
        AnonymousClass2() {
        }

        @Override // androidx.camera.a.a.ah.a
        public void onImageAvailable(androidx.camera.a.a.ah ahVar) {
            final ah.a aVar;
            Executor executor;
            synchronized (an.this.f1116a) {
                aVar = an.this.f;
                executor = an.this.g;
                an.this.k.c();
                an.this.l();
            }
            if (aVar != null) {
                if (executor != null) {
                    executor.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$an$2$-yqp0ApDgLwttVIlGzkkceB9kQc
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.a(aVar);
                        }
                    });
                } else {
                    aVar.onImageAvailable(an.this);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(ah.a aVar) {
            aVar.onImageAvailable(an.this);
        }
    }

    an(int i, int i2, int i3, int i4, Executor executor, androidx.camera.a.a.u uVar, androidx.camera.a.a.w wVar, int i5) {
        this(new aj(i, i2, i3, i4), executor, uVar, wVar, i5);
    }

    an(aj ajVar, Executor executor, androidx.camera.a.a.u uVar, androidx.camera.a.a.w wVar, int i) {
        this.f1116a = new Object();
        this.l = new ah.a() { // from class: androidx.camera.a.an.1
            @Override // androidx.camera.a.a.ah.a
            public void onImageAvailable(androidx.camera.a.a.ah ahVar) {
                an.this.a(ahVar);
            }
        };
        this.m = new AnonymousClass2();
        this.n = new androidx.camera.a.a.a.b.c<List<ac>>() { // from class: androidx.camera.a.an.3
            @Override // androidx.camera.a.a.a.b.c
            public void a(Throwable th) {
            }

            @Override // androidx.camera.a.a.a.b.c
            public void a(List<ac> list) {
                synchronized (an.this.f1116a) {
                    if (an.this.f1117b) {
                        return;
                    }
                    an.this.f1118c = true;
                    an.this.j.a(an.this.k);
                    synchronized (an.this.f1116a) {
                        an.this.f1118c = false;
                        if (an.this.f1117b) {
                            an.this.f1119d.c();
                            an.this.k.b();
                            an.this.e.c();
                            if (an.this.h != null) {
                                an.this.h.a((Void) null);
                            }
                        }
                    }
                }
            }
        };
        this.f1117b = false;
        this.f1118c = false;
        this.p = new String();
        this.k = new as(Collections.emptyList(), this.p);
        this.q = new ArrayList();
        if (ajVar.f() < uVar.a().size()) {
            throw new IllegalArgumentException("MetadataImageReader is smaller than CaptureBundle.");
        }
        this.f1119d = ajVar;
        int iE = ajVar.e();
        int iD = ajVar.d();
        if (i == 256) {
            iE = ajVar.e() * ajVar.d();
            iD = 1;
        }
        b bVar = new b(ImageReader.newInstance(iE, iD, i, ajVar.f()));
        this.e = bVar;
        this.i = executor;
        this.j = wVar;
        wVar.a(bVar.g(), i);
        wVar.a(new Size(ajVar.e(), ajVar.d()));
        a(uVar);
    }

    @Override // androidx.camera.a.a.ah
    public ac a() {
        ac acVarA;
        synchronized (this.f1116a) {
            acVarA = this.e.a();
        }
        return acVarA;
    }

    @Override // androidx.camera.a.a.ah
    public ac b() {
        ac acVarB;
        synchronized (this.f1116a) {
            acVarB = this.e.b();
        }
        return acVarB;
    }

    @Override // androidx.camera.a.a.ah
    public void c() {
        synchronized (this.f1116a) {
            if (this.f1117b) {
                return;
            }
            this.e.h();
            if (!this.f1118c) {
                this.f1119d.c();
                this.k.b();
                this.e.c();
                b.a<Void> aVar = this.h;
                if (aVar != null) {
                    aVar.a((Void) null);
                }
            }
            this.f1117b = true;
        }
    }

    com.google.a.a.a.a<Void> i() {
        com.google.a.a.a.a<Void> aVarA;
        synchronized (this.f1116a) {
            if (this.f1117b && !this.f1118c) {
                aVarA = androidx.camera.a.a.a.b.e.a((Object) null);
            } else {
                if (this.o == null) {
                    this.o = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.-$$Lambda$an$EJleNyIRPCBtCJ3GcH2UyFak0Ds
                        @Override // androidx.c.a.b.c
                        public final Object attachCompleter(b.a aVar) {
                            return this.f$0.a(aVar);
                        }
                    });
                }
                aVarA = androidx.camera.a.a.a.b.e.a((com.google.a.a.a.a) this.o);
            }
        }
        return aVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(b.a aVar) throws Exception {
        synchronized (this.f1116a) {
            this.h = aVar;
        }
        return "ProcessingImageReader-close";
    }

    @Override // androidx.camera.a.a.ah
    public int d() {
        int iD;
        synchronized (this.f1116a) {
            iD = this.f1119d.d();
        }
        return iD;
    }

    @Override // androidx.camera.a.a.ah
    public int e() {
        int iE;
        synchronized (this.f1116a) {
            iE = this.f1119d.e();
        }
        return iE;
    }

    @Override // androidx.camera.a.a.ah
    public int f() {
        int iF;
        synchronized (this.f1116a) {
            iF = this.f1119d.f();
        }
        return iF;
    }

    @Override // androidx.camera.a.a.ah
    public Surface g() {
        Surface surfaceG;
        synchronized (this.f1116a) {
            surfaceG = this.f1119d.g();
        }
        return surfaceG;
    }

    @Override // androidx.camera.a.a.ah
    public void a(ah.a aVar, Executor executor) {
        synchronized (this.f1116a) {
            this.f = (ah.a) androidx.core.f.f.a(aVar);
            this.g = (Executor) androidx.core.f.f.a(executor);
            this.f1119d.a(this.l, executor);
            this.e.a(this.m, executor);
        }
    }

    @Override // androidx.camera.a.a.ah
    public void h() {
        synchronized (this.f1116a) {
            this.f = null;
            this.g = null;
            this.f1119d.h();
            this.e.h();
            if (!this.f1118c) {
                this.k.b();
            }
        }
    }

    public void a(androidx.camera.a.a.u uVar) {
        synchronized (this.f1116a) {
            if (uVar.a() != null) {
                if (this.f1119d.f() < uVar.a().size()) {
                    throw new IllegalArgumentException("CaptureBundle is larger than InputImageReader.");
                }
                this.q.clear();
                for (androidx.camera.a.a.x xVar : uVar.a()) {
                    if (xVar != null) {
                        this.q.add(Integer.valueOf(xVar.a()));
                    }
                }
            }
            String string = Integer.toString(uVar.hashCode());
            this.p = string;
            this.k = new as(this.q, string);
            l();
        }
    }

    public String j() {
        return this.p;
    }

    androidx.camera.a.a.e k() {
        androidx.camera.a.a.e eVarI;
        synchronized (this.f1116a) {
            eVarI = this.f1119d.i();
        }
        return eVarI;
    }

    void l() {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = this.q.iterator();
        while (it.hasNext()) {
            arrayList.add(this.k.a(it.next().intValue()));
        }
        androidx.camera.a.a.a.b.e.a(androidx.camera.a.a.a.b.e.b(arrayList), this.n, this.i);
    }

    void a(androidx.camera.a.a.ah ahVar) {
        synchronized (this.f1116a) {
            if (this.f1117b) {
                return;
            }
            try {
                ac acVarB = ahVar.b();
                if (acVarB != null) {
                    Integer numA = acVarB.f().a().a(this.p);
                    if (!this.q.contains(numA)) {
                        ai.c("ProcessingImageReader", "ImageProxyBundle does not contain this id: " + numA);
                        acVarB.close();
                    } else {
                        this.k.a(acVarB);
                    }
                }
            } catch (IllegalStateException e) {
                ai.d("ProcessingImageReader", "Failed to acquire latest image.", e);
            }
        }
    }
}
