package androidx.camera.a;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.Rational;
import android.util.Size;
import androidx.c.a.b;
import androidx.camera.a.a.af;
import androidx.camera.a.a.ah;
import androidx.camera.a.a.av;
import androidx.camera.a.a.bc;
import androidx.camera.a.a.bd;
import androidx.camera.a.a.h;
import androidx.camera.a.a.i;
import androidx.camera.a.a.v;
import androidx.camera.a.a.y;
import androidx.camera.a.af;
import androidx.camera.a.u;
import androidx.camera.a.z;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class z extends av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f1279a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f1280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    av.b f1281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    aq f1282d;
    an e;
    final Executor f;
    private final b g;
    private final ah.a h;
    private final int i;
    private final boolean j;
    private final AtomicReference<Integer> k;
    private int l;
    private Rational m;
    private ExecutorService n;
    private androidx.camera.a.a.v o;
    private androidx.camera.a.a.u p;
    private int q;
    private androidx.camera.a.a.w r;
    private boolean s;
    private androidx.camera.a.a.e t;
    private androidx.camera.a.a.z u;
    private f v;

    public static abstract class h {
        public void a(aa aaVar) {
        }

        public void a(ac acVar) {
        }
    }

    public interface i {
        void a(aa aaVar);

        void a(k kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void a(Boolean bool) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void a(List list) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(androidx.camera.a.a.ah ahVar) {
        try {
            ac acVarA = ahVar.a();
            try {
                Log.d("ImageCapture", "Discarding ImageProxy which was inadvertently acquired: " + acVarA);
                if (acVarA != null) {
                    acVarA.close();
                }
            } finally {
            }
        } catch (IllegalStateException e2) {
            Log.e("ImageCapture", "Failed to acquire latest image.", e2);
        }
    }

    z(androidx.camera.a.a.ac acVar) {
        super(acVar);
        this.g = new b();
        this.h = new ah.a() { // from class: androidx.camera.a.-$$Lambda$z$1WbLDnSpJqoG6IX5aD2rbUCczZI
            @Override // androidx.camera.a.a.ah.a
            public final void onImageAvailable(androidx.camera.a.a.ah ahVar) {
                z.a(ahVar);
            }
        };
        this.k = new AtomicReference<>(null);
        this.l = -1;
        this.m = null;
        this.s = false;
        androidx.camera.a.a.ac acVar2 = (androidx.camera.a.a.ac) p();
        if (acVar2.a(androidx.camera.a.a.ac.f949a)) {
            this.i = acVar2.e();
        } else {
            this.i = 1;
        }
        Executor executor = (Executor) androidx.core.f.f.a(acVar2.a(androidx.camera.a.a.a.a.a.b()));
        this.f1280b = executor;
        this.f = androidx.camera.a.a.a.a.a.a(executor);
        if (this.i == 0) {
            this.j = true;
        } else {
            this.j = false;
        }
    }

    av.b a(final String str, final androidx.camera.a.a.ac acVar, final Size size) {
        androidx.camera.a.a.w wVar;
        int i2;
        androidx.camera.a.a.a.j.b();
        av.b bVarA = av.b.a((bc<?>) acVar);
        bVarA.a(this.g);
        if (acVar.f() != null) {
            this.f1282d = new aq(acVar.f().a(size.getWidth(), size.getHeight(), v(), 2, 0L));
            this.t = new androidx.camera.a.a.e() { // from class: androidx.camera.a.z.1
            };
        } else {
            androidx.camera.a.a.w wVar2 = this.r;
            if (wVar2 != null || this.s) {
                final androidx.camera.a.b.j jVar = null;
                int iV = v();
                int iV2 = v();
                if (this.s) {
                    androidx.core.f.f.a(this.r == null, "CaptureProcessor should not be set if software JPEG is to be used.");
                    if (Build.VERSION.SDK_INT >= 26) {
                        ai.b("ImageCapture", "Using software JPEG encoder.");
                        jVar = new androidx.camera.a.b.j(A(), this.q);
                        wVar = jVar;
                        i2 = 256;
                    } else {
                        throw new IllegalStateException("Software JPEG only supported on API 26+");
                    }
                } else {
                    wVar = wVar2;
                    i2 = iV2;
                }
                an anVar = new an(size.getWidth(), size.getHeight(), iV, this.q, this.n, a(q.a()), wVar, i2);
                this.e = anVar;
                this.t = anVar.k();
                this.f1282d = new aq(this.e);
                if (jVar != null) {
                    this.e.i().a(new Runnable() { // from class: androidx.camera.a.-$$Lambda$z$1XTI69ZdiZ8Ij-BOICMM2nfLaxw
                        @Override // java.lang.Runnable
                        public final void run() {
                            z.a(jVar);
                        }
                    }, androidx.camera.a.a.a.a.a.c());
                }
            } else {
                aj ajVar = new aj(size.getWidth(), size.getHeight(), v(), 2);
                this.t = ajVar.i();
                this.f1282d = new aq(ajVar);
            }
        }
        this.v = new f(2, new f.a() { // from class: androidx.camera.a.-$$Lambda$z$lBzbDVrlizx2szJGs9tY4rsgXuM
            @Override // androidx.camera.a.z.f.a
            public final com.google.a.a.a.a capture(z.e eVar) {
                return this.f$0.c(eVar);
            }
        });
        this.f1282d.a(this.h, androidx.camera.a.a.a.a.a.a());
        aq aqVar = this.f1282d;
        androidx.camera.a.a.z zVar = this.u;
        if (zVar != null) {
            zVar.f();
        }
        androidx.camera.a.a.ai aiVar = new androidx.camera.a.a.ai(this.f1282d.g());
        this.u = aiVar;
        com.google.a.a.a.a<Void> aVarD = aiVar.d();
        Objects.requireNonNull(aqVar);
        aVarD.a(new $$Lambda$kV6ZQ9LatC_i3tIa0O5i4uh8ag(aqVar), androidx.camera.a.a.a.a.a.a());
        bVarA.b(this.u);
        bVarA.a(new av.c() { // from class: androidx.camera.a.-$$Lambda$z$SqZuYp4SBlChWJk14IkEWREl45Q
            @Override // androidx.camera.a.a.av.c
            public final void onError(androidx.camera.a.a.av avVar, av.e eVar) {
                this.f$0.a(str, acVar, size, avVar, eVar);
            }
        });
        return bVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(androidx.camera.a.b.j jVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            jVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, androidx.camera.a.a.ac acVar, Size size, androidx.camera.a.a.av avVar, av.e eVar) {
        a();
        if (a(str)) {
            av.b bVarA = a(str, acVar, size);
            this.f1281c = bVarA;
            a(bVarA.b());
            l();
        }
    }

    void a() {
        androidx.camera.a.a.a.j.b();
        androidx.camera.a.a.z zVar = this.u;
        this.u = null;
        this.f1282d = null;
        this.e = null;
        if (zVar != null) {
            zVar.f();
        }
    }

    @Override // androidx.camera.a.av
    public bc<?> a(boolean z, bd bdVar) {
        androidx.camera.a.a.y yVarA = bdVar.a(bd.a.IMAGE_CAPTURE);
        if (z) {
            yVarA = y.CC.a(yVarA, f1279a.a());
        }
        if (yVarA == null) {
            return null;
        }
        return a(yVarA).d();
    }

    @Override // androidx.camera.a.av
    public bc.a<?, ?, ?> a(androidx.camera.a.a.y yVar) {
        return a.a(yVar);
    }

    @Override // androidx.camera.a.av
    bc<?> a(androidx.camera.a.a.o oVar, bc.a<?, ?, ?> aVar) {
        if (oVar.i().b(androidx.camera.a.b.a.a.e.class)) {
            if (!((Boolean) aVar.a().a((y.a<boolean>) androidx.camera.a.a.ac.h, true)).booleanValue()) {
                ai.c("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                ai.b("ImageCapture", "Requesting software JPEG due to device quirk.");
                aVar.a().b(androidx.camera.a.a.ac.h, true);
            }
        }
        boolean zA = a(aVar.a());
        Integer num = (Integer) aVar.a().a(androidx.camera.a.a.ac.e, (Object) null);
        if (num != null) {
            androidx.core.f.f.a(aVar.a().a(androidx.camera.a.a.ac.f952d, (Object) null) == null, (Object) "Cannot set buffer format with CaptureProcessor defined.");
            aVar.a().b(androidx.camera.a.a.ae.g_, Integer.valueOf(zA ? 35 : num.intValue()));
        } else if (aVar.a().a(androidx.camera.a.a.ac.f952d, (Object) null) != null || zA) {
            aVar.a().b(androidx.camera.a.a.ae.g_, 35);
        } else {
            aVar.a().b(androidx.camera.a.a.ae.g_, 256);
        }
        androidx.core.f.f.a(((Integer) aVar.a().a((y.a<int>) androidx.camera.a.a.ac.f, 2)).intValue() >= 1, (Object) "Maximum outstanding image count must be at least 1");
        return aVar.d();
    }

    @Override // androidx.camera.a.av
    protected void c_() {
        z();
    }

    public int c() {
        int iA;
        synchronized (this.k) {
            iA = this.l;
            if (iA == -1) {
                iA = ((androidx.camera.a.a.ac) p()).a(2);
            }
        }
        return iA;
    }

    public void a(Rational rational) {
        this.m = rational;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(final j jVar, final Executor executor, final i iVar) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            androidx.camera.a.a.a.a.a.a().execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$z$TNuHbHXIDoLAakZwFpKa_c204TY
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(jVar, executor, iVar);
                }
            });
            return;
        }
        final af.a aVar = new af.a() { // from class: androidx.camera.a.z.2
            @Override // androidx.camera.a.af.a
            public void a(k kVar) {
                iVar.a(kVar);
            }

            @Override // androidx.camera.a.af.a
            public void a(af.b bVar, String str, Throwable th) {
                iVar.a(new aa(AnonymousClass9.f1299a[bVar.ordinal()] != 1 ? 0 : 1, str, th));
            }
        };
        a(androidx.camera.a.a.a.a.a.a(), new h() { // from class: androidx.camera.a.z.3
            @Override // androidx.camera.a.z.h
            public void a(ac acVar) {
                z.this.f1280b.execute(new af(acVar, jVar, acVar.f().c(), executor, z.this.f, aVar));
            }

            @Override // androidx.camera.a.z.h
            public void a(aa aaVar) {
                iVar.a(aaVar);
            }
        });
    }

    /* JADX INFO: renamed from: androidx.camera.a.z$9, reason: invalid class name */
    static /* synthetic */ class AnonymousClass9 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1299a;

        static {
            int[] iArr = new int[af.b.values().length];
            f1299a = iArr;
            try {
                iArr[af.b.FILE_IO_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Override // androidx.camera.a.av
    public void f() {
        w();
    }

    private void w() {
        this.v.a(new androidx.camera.a.h("Camera is closed."));
    }

    private void a(Executor executor, final h hVar) {
        androidx.camera.a.a.p pVarQ = q();
        if (pVarQ == null) {
            executor.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$z$mzujiSN8bGhujyklS6lSuo8hPNE
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(hVar);
                }
            });
        } else {
            this.v.a(new e(a(pVarQ), A(), this.m, u(), executor, hVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h hVar) {
        hVar.a(new aa(4, "Not bound to a valid Camera [" + this + "]", null));
    }

    private void x() {
        synchronized (this.k) {
            if (this.k.get() != null) {
                return;
            }
            this.k.set(Integer.valueOf(c()));
        }
    }

    private void y() {
        synchronized (this.k) {
            Integer andSet = this.k.getAndSet(null);
            if (andSet == null) {
                return;
            }
            if (andSet.intValue() != c()) {
                z();
            }
        }
    }

    private void z() {
        synchronized (this.k) {
            if (this.k.get() != null) {
                return;
            }
            t().a(c());
        }
    }

    private int A() {
        int i2 = this.i;
        if (i2 == 0) {
            return 100;
        }
        if (i2 == 1) {
            return 95;
        }
        throw new IllegalStateException("CaptureMode " + this.i + " is invalid");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.google.a.a.a.a<ac> c(final e eVar) {
        return androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.-$$Lambda$z$RDr-4vgg_GURYFzJGm4Hs2YXNec
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return this.f$0.a(eVar, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(final e eVar, final b.a aVar) throws Exception {
        this.f1282d.a(new ah.a() { // from class: androidx.camera.a.-$$Lambda$z$rWkbqrHrZTyj8ObKX-kKoL6tHOo
            @Override // androidx.camera.a.a.ah.a
            public final void onImageAvailable(androidx.camera.a.a.ah ahVar) {
                z.a(aVar, ahVar);
            }
        }, androidx.camera.a.a.a.a.a.a());
        final l lVar = new l();
        final androidx.camera.a.a.a.b.d dVarA = androidx.camera.a.a.a.b.d.a((com.google.a.a.a.a) g(lVar)).a(new androidx.camera.a.a.a.b.a() { // from class: androidx.camera.a.-$$Lambda$z$PBNJUZmcl768hSvRglUf25BQx0g
            @Override // androidx.camera.a.a.a.b.a
            public final com.google.a.a.a.a apply(Object obj) {
                return this.f$0.a(eVar, (Void) obj);
            }
        }, this.n);
        androidx.camera.a.a.a.b.e.a(dVarA, new androidx.camera.a.a.a.b.c<Void>() { // from class: androidx.camera.a.z.4
            @Override // androidx.camera.a.a.a.b.c
            public void a(Void r2) {
                z.this.a(lVar);
            }

            @Override // androidx.camera.a.a.a.b.c
            public void a(Throwable th) {
                z.this.a(lVar);
                aVar.a(th);
            }
        }, this.n);
        aVar.a(new Runnable() { // from class: androidx.camera.a.-$$Lambda$z$IT6oMz-vGpA7ClpyKDZ2zmX6Ifc
            @Override // java.lang.Runnable
            public final void run() {
                dVarA.cancel(true);
            }
        }, androidx.camera.a.a.a.a.a.c());
        return "takePictureInternal";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(b.a aVar, androidx.camera.a.a.ah ahVar) {
        try {
            ac acVarA = ahVar.a();
            if (acVarA != null) {
                if (!aVar.a(acVarA)) {
                    acVarA.close();
                }
            } else {
                aVar.a((Throwable) new IllegalStateException("Unable to acquire image"));
            }
        } catch (IllegalStateException e2) {
            aVar.a((Throwable) e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.a.a.a.a a(e eVar, Void r2) throws Exception {
        return a(eVar);
    }

    static class f implements u.a {
        private final a f;
        private final int g;
        private final Deque<e> e = new ArrayDeque();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e f1311a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        com.google.a.a.a.a<ac> f1312b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1313c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Object f1314d = new Object();

        interface a {
            com.google.a.a.a.a<ac> capture(e eVar);
        }

        f(int i, a aVar) {
            this.g = i;
            this.f = aVar;
        }

        public void a(e eVar) {
            synchronized (this.f1314d) {
                this.e.offer(eVar);
                Locale locale = Locale.US;
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(this.f1311a != null ? 1 : 0);
                objArr[1] = Integer.valueOf(this.e.size());
                ai.a("ImageCapture", String.format(locale, "Send image capture request [current, pending] = [%d, %d]", objArr));
                a();
            }
        }

        public void a(Throwable th) {
            e eVar;
            com.google.a.a.a.a<ac> aVar;
            ArrayList arrayList;
            synchronized (this.f1314d) {
                eVar = this.f1311a;
                this.f1311a = null;
                aVar = this.f1312b;
                this.f1312b = null;
                arrayList = new ArrayList(this.e);
                this.e.clear();
            }
            if (eVar != null && aVar != null) {
                eVar.a(z.a(th), th.getMessage(), th);
                aVar.cancel(true);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(z.a(th), th.getMessage(), th);
            }
        }

        @Override // androidx.camera.a.u.a
        public void onImageClose(ac acVar) {
            synchronized (this.f1314d) {
                this.f1313c--;
                a();
            }
        }

        void a() {
            synchronized (this.f1314d) {
                if (this.f1311a != null) {
                    return;
                }
                if (this.f1313c >= this.g) {
                    ai.c("ImageCapture", "Too many acquire images. Close image to be able to process next.");
                    return;
                }
                final e eVarPoll = this.e.poll();
                if (eVarPoll == null) {
                    return;
                }
                this.f1311a = eVarPoll;
                com.google.a.a.a.a<ac> aVarCapture = this.f.capture(eVarPoll);
                this.f1312b = aVarCapture;
                androidx.camera.a.a.a.b.e.a(aVarCapture, new androidx.camera.a.a.a.b.c<ac>() { // from class: androidx.camera.a.z.f.1
                    @Override // androidx.camera.a.a.a.b.c
                    public void a(ac acVar) {
                        synchronized (f.this.f1314d) {
                            androidx.core.f.f.a(acVar);
                            at atVar = new at(acVar);
                            atVar.a(f.this);
                            f.this.f1313c++;
                            eVarPoll.a(atVar);
                            f.this.f1311a = null;
                            f.this.f1312b = null;
                            f.this.a();
                        }
                    }

                    @Override // androidx.camera.a.a.a.b.c
                    public void a(Throwable th) {
                        synchronized (f.this.f1314d) {
                            if (!(th instanceof CancellationException)) {
                                eVarPoll.a(z.a(th), th != null ? th.getMessage() : "Unknown error", th);
                            }
                            f.this.f1311a = null;
                            f.this.f1312b = null;
                            f.this.a();
                        }
                    }
                }, androidx.camera.a.a.a.a.a.c());
            }
        }
    }

    public String toString() {
        return "ImageCapture:" + o();
    }

    static int a(Throwable th) {
        if (th instanceof androidx.camera.a.h) {
            return 3;
        }
        return th instanceof c ? 2 : 0;
    }

    static boolean a(androidx.camera.a.a.am amVar) {
        boolean z = false;
        if (((Boolean) amVar.a((y.a<boolean>) androidx.camera.a.a.ac.h, false)).booleanValue()) {
            boolean z2 = true;
            if (Build.VERSION.SDK_INT < 26) {
                ai.c("ImageCapture", "Software JPEG only supported on API 26+, but current API level is " + Build.VERSION.SDK_INT);
                z2 = false;
            }
            Integer num = (Integer) amVar.a(androidx.camera.a.a.ac.e, (Object) null);
            if (num != null && num.intValue() != 256) {
                ai.c("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
                z2 = false;
            }
            if (amVar.a(androidx.camera.a.a.ac.f952d, (Object) null) != null) {
                ai.c("ImageCapture", "CaptureProcessor is set, unable to use software JPEG.");
            } else {
                z = z2;
            }
            if (!z) {
                ai.c("ImageCapture", "Unable to support software JPEG. Disabling.");
                amVar.b(androidx.camera.a.a.ac.h, false);
            }
        }
        return z;
    }

    @Override // androidx.camera.a.av
    public void d() {
        w();
        a();
        this.s = false;
        this.n.shutdown();
    }

    @Override // androidx.camera.a.av
    public void e() {
        androidx.camera.a.a.ac acVar = (androidx.camera.a.a.ac) p();
        this.o = v.a.a((bc<?>) acVar).c();
        this.r = acVar.a((androidx.camera.a.a.w) null);
        this.q = acVar.b(2);
        this.p = acVar.a(q.a());
        this.s = acVar.g();
        this.n = Executors.newFixedThreadPool(1, new ThreadFactory() { // from class: androidx.camera.a.z.5

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final AtomicInteger f1294b = new AtomicInteger(0);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "CameraX-image_capture_" + this.f1294b.getAndIncrement());
            }
        });
    }

    @Override // androidx.camera.a.av
    protected Size a(Size size) {
        av.b bVarA = a(n(), (androidx.camera.a.a.ac) p(), size);
        this.f1281c = bVarA;
        a(bVarA.b());
        i();
        return size;
    }

    private com.google.a.a.a.a<Void> g(final l lVar) {
        x();
        return androidx.camera.a.a.a.b.d.a((com.google.a.a.a.a) B()).a(new androidx.camera.a.a.a.b.a() { // from class: androidx.camera.a.-$$Lambda$z$H03RyfjlZ0LeFeMTwpPvmNRaBn4
            @Override // androidx.camera.a.a.a.b.a
            public final com.google.a.a.a.a apply(Object obj) {
                return this.f$0.b(lVar, (androidx.camera.a.a.i) obj);
            }
        }, this.n).a(new androidx.camera.a.a.a.b.a() { // from class: androidx.camera.a.-$$Lambda$z$gLsX5mCk9JBVDlc_M7Aql8UoyyI
            @Override // androidx.camera.a.a.a.b.a
            public final com.google.a.a.a.a apply(Object obj) {
                return this.f$0.a(lVar, (androidx.camera.a.a.i) obj);
            }
        }, this.n).a(new androidx.a.a.c.a() { // from class: androidx.camera.a.-$$Lambda$z$DOvjOCamld0JxViDOs9xmifXiuw
            @Override // androidx.a.a.c.a
            public final Object apply(Object obj) {
                return z.a((Boolean) obj);
            }
        }, this.n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.a.a.a.a b(l lVar, androidx.camera.a.a.i iVar) throws Exception {
        lVar.f1330a = iVar;
        d(lVar);
        if (b(lVar)) {
            return e(lVar);
        }
        return androidx.camera.a.a.a.b.e.a((Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.a.a.a.a a(l lVar, androidx.camera.a.a.i iVar) throws Exception {
        return c(lVar);
    }

    void a(l lVar) {
        f(lVar);
        y();
    }

    private com.google.a.a.a.a<androidx.camera.a.a.i> B() {
        if (this.j || c() == 0) {
            return this.g.a(new b.a<androidx.camera.a.a.i>() { // from class: androidx.camera.a.z.6
                @Override // androidx.camera.a.z.b.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public androidx.camera.a.a.i b(androidx.camera.a.a.i iVar) {
                    if (ai.a("ImageCapture")) {
                        ai.a("ImageCapture", "preCaptureState, AE=" + iVar.c() + " AF =" + iVar.b() + " AWB=" + iVar.d());
                    }
                    return iVar;
                }
            });
        }
        return androidx.camera.a.a.a.b.e.a((Object) null);
    }

    boolean b(l lVar) {
        int iC = c();
        if (iC == 0) {
            return lVar.f1330a.c() == h.a.FLASH_REQUIRED;
        }
        if (iC == 1) {
            return true;
        }
        if (iC == 2) {
            return false;
        }
        throw new AssertionError(c());
    }

    com.google.a.a.a.a<Boolean> c(l lVar) {
        if (!this.j && !lVar.f1332c) {
            return androidx.camera.a.a.a.b.e.a(false);
        }
        return this.g.a(new b.a<Boolean>() { // from class: androidx.camera.a.z.7
            @Override // androidx.camera.a.z.b.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b(androidx.camera.a.a.i iVar) {
                if (ai.a("ImageCapture")) {
                    ai.a("ImageCapture", "checkCaptureResult, AE=" + iVar.c() + " AF =" + iVar.b() + " AWB=" + iVar.d());
                }
                return z.this.a(iVar) ? true : null;
            }
        }, 1000L, false);
    }

    boolean a(androidx.camera.a.a.i iVar) {
        if (iVar == null) {
            return false;
        }
        return (iVar.a() == h.b.ON_CONTINUOUS_AUTO || iVar.a() == h.b.OFF || iVar.a() == h.b.UNKNOWN || iVar.b() == h.c.FOCUSED || iVar.b() == h.c.LOCKED_FOCUSED || iVar.b() == h.c.LOCKED_NOT_FOCUSED) && (iVar.c() == h.a.CONVERGED || iVar.c() == h.a.FLASH_REQUIRED || iVar.c() == h.a.UNKNOWN) && (iVar.d() == h.d.CONVERGED || iVar.d() == h.d.UNKNOWN);
    }

    void d(l lVar) {
        if (this.j && lVar.f1330a.a() == h.b.ON_MANUAL_AUTO && lVar.f1330a.b() == h.c.INACTIVE) {
            h(lVar);
        }
    }

    private void h(l lVar) {
        ai.a("ImageCapture", "triggerAf");
        lVar.f1331b = true;
        t().h().a(new Runnable() { // from class: androidx.camera.a.-$$Lambda$z$_LwaP7n_fUnNFvZD9G-b3JS1y8s
            @Override // java.lang.Runnable
            public final void run() {
                z.C();
            }
        }, androidx.camera.a.a.a.a.a.c());
    }

    com.google.a.a.a.a<androidx.camera.a.a.i> e(l lVar) {
        ai.a("ImageCapture", "triggerAePrecapture");
        lVar.f1332c = true;
        return t().i();
    }

    void f(l lVar) {
        if (lVar.f1331b || lVar.f1332c) {
            t().a(lVar.f1331b, lVar.f1332c);
            lVar.f1331b = false;
            lVar.f1332c = false;
        }
    }

    com.google.a.a.a.a<Void> a(e eVar) {
        androidx.camera.a.a.u uVarA;
        ai.a("ImageCapture", "issueTakePicture");
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        String strJ = null;
        if (this.e != null) {
            if (this.s) {
                uVarA = a(q.a());
                if (uVarA.a().size() > 1) {
                    return androidx.camera.a.a.a.b.e.a((Throwable) new IllegalArgumentException("Software JPEG not supported with CaptureBundle size > 1."));
                }
            } else {
                uVarA = a((androidx.camera.a.a.u) null);
            }
            if (uVarA == null) {
                return androidx.camera.a.a.a.b.e.a((Throwable) new IllegalArgumentException("ImageCapture cannot set empty CaptureBundle."));
            }
            if (uVarA.a().size() > this.q) {
                return androidx.camera.a.a.a.b.e.a((Throwable) new IllegalArgumentException("ImageCapture has CaptureStages > Max CaptureStage size"));
            }
            this.e.a(uVarA);
            strJ = this.e.j();
        } else {
            uVarA = a(q.a());
            if (uVarA.a().size() > 1) {
                return androidx.camera.a.a.a.b.e.a((Throwable) new IllegalArgumentException("ImageCapture have no CaptureProcess set with CaptureBundle size > 1."));
            }
        }
        for (final androidx.camera.a.a.x xVar : uVarA.a()) {
            final v.a aVar = new v.a();
            aVar.a(this.o.d());
            aVar.b(this.o.c());
            aVar.a(this.f1281c.a());
            aVar.a(this.u);
            if (new androidx.camera.a.b.a.b.a().a()) {
                aVar.a(androidx.camera.a.a.v.f1069a, Integer.valueOf(eVar.f1307a));
            }
            aVar.a(androidx.camera.a.a.v.f1070b, Integer.valueOf(eVar.f1308b));
            aVar.b(xVar.b().c());
            if (strJ != null) {
                aVar.a(strJ, Integer.valueOf(xVar.a()));
            }
            aVar.a(this.t);
            arrayList.add(androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.-$$Lambda$z$DiWWIsCd8E3SXQXaa_V0Fx7Z6z8
                @Override // androidx.c.a.b.c
                public final Object attachCompleter(b.a aVar2) {
                    return this.f$0.a(aVar, arrayList2, xVar, aVar2);
                }
            }));
        }
        t().a(arrayList2);
        return androidx.camera.a.a.a.b.e.a(androidx.camera.a.a.a.b.e.b(arrayList), new androidx.a.a.c.a() { // from class: androidx.camera.a.-$$Lambda$z$Pwlq8NwvlBCyUcv9wfYwqx6fzXU
            @Override // androidx.a.a.c.a
            public final Object apply(Object obj) {
                return z.a((List) obj);
            }
        }, androidx.camera.a.a.a.a.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(v.a aVar, List list, androidx.camera.a.a.x xVar, final b.a aVar2) throws Exception {
        aVar.a(new androidx.camera.a.a.e() { // from class: androidx.camera.a.z.8
            @Override // androidx.camera.a.a.e
            public void a(androidx.camera.a.a.i iVar) {
                aVar2.a((Object) null);
            }

            @Override // androidx.camera.a.a.e
            public void a(androidx.camera.a.a.g gVar) {
                aVar2.a((Throwable) new c("Capture request failed with reason " + gVar.a()));
            }

            @Override // androidx.camera.a.a.e
            public void a() {
                aVar2.a((Throwable) new androidx.camera.a.h("Capture request is cancelled because camera is closed"));
            }
        });
        list.add(aVar.c());
        return "issueTakePicture[stage=" + xVar.a() + "]";
    }

    static final class c extends RuntimeException {
        c(String str) {
            super(str);
        }
    }

    private androidx.camera.a.a.u a(androidx.camera.a.a.u uVar) {
        List<androidx.camera.a.a.x> listA = this.p.a();
        return (listA == null || listA.isEmpty()) ? uVar : q.a(listA);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final androidx.camera.a.a.ac f1306a = new a().e(4).b(0).d();

        public androidx.camera.a.a.ac a() {
            return f1306a;
        }
    }

    public static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f1321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ContentResolver f1322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f1323c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ContentValues f1324d;
        private final OutputStream e;
        private final g f;

        j(File file, ContentResolver contentResolver, Uri uri, ContentValues contentValues, OutputStream outputStream, g gVar) {
            this.f1321a = file;
            this.f1322b = contentResolver;
            this.f1323c = uri;
            this.f1324d = contentValues;
            this.e = outputStream;
            this.f = gVar == null ? new g() : gVar;
        }

        File a() {
            return this.f1321a;
        }

        ContentResolver b() {
            return this.f1322b;
        }

        Uri c() {
            return this.f1323c;
        }

        ContentValues d() {
            return this.f1324d;
        }

        OutputStream e() {
            return this.e;
        }

        public g f() {
            return this.f;
        }

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private File f1325a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private ContentResolver f1326b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Uri f1327c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private ContentValues f1328d;
            private OutputStream e;
            private g f;

            public a(File file) {
                this.f1325a = file;
            }

            public j a() {
                return new j(this.f1325a, this.f1326b, this.f1327c, this.f1328d, this.e, this.f);
            }
        }
    }

    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f1329a;

        k(Uri uri) {
            this.f1329a = uri;
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f1318b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Location f1320d;

        public boolean a() {
            return this.f1317a;
        }

        public boolean b() {
            return this.f1319c;
        }

        public Location c() {
            return this.f1320d;
        }
    }

    static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.camera.a.a.i f1330a = i.a.h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f1331b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f1332c = false;

        l() {
        }
    }

    static final class b extends androidx.camera.a.a.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<InterfaceC0027b> f1301a = new HashSet();

        public interface a<T> {
            T b(androidx.camera.a.a.i iVar);
        }

        /* JADX INFO: renamed from: androidx.camera.a.z$b$b, reason: collision with other inner class name */
        private interface InterfaceC0027b {
            boolean a(androidx.camera.a.a.i iVar);
        }

        b() {
        }

        @Override // androidx.camera.a.a.e
        public void a(androidx.camera.a.a.i iVar) {
            b(iVar);
        }

        <T> com.google.a.a.a.a<T> a(a<T> aVar) {
            return a(aVar, 0L, null);
        }

        <T> com.google.a.a.a.a<T> a(final a<T> aVar, final long j, final T t) {
            if (j < 0) {
                throw new IllegalArgumentException("Invalid timeout value: " + j);
            }
            final long jElapsedRealtime = j != 0 ? SystemClock.elapsedRealtime() : 0L;
            return androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.-$$Lambda$z$b$yUiLgXl_NizeCEdIuTS4530MUlY
                @Override // androidx.c.a.b.c
                public final Object attachCompleter(b.a aVar2) {
                    return this.f$0.a(aVar, jElapsedRealtime, j, t, aVar2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object a(final a aVar, final long j, final long j2, final Object obj, final b.a aVar2) throws Exception {
            a(new InterfaceC0027b() { // from class: androidx.camera.a.z.b.1
                @Override // androidx.camera.a.z.b.InterfaceC0027b
                public boolean a(androidx.camera.a.a.i iVar) {
                    Object objB = aVar.b(iVar);
                    if (objB != null) {
                        aVar2.a(objB);
                        return true;
                    }
                    if (j <= 0 || SystemClock.elapsedRealtime() - j <= j2) {
                        return false;
                    }
                    aVar2.a(obj);
                    return true;
                }
            });
            return "checkCaptureResult";
        }

        private void b(androidx.camera.a.a.i iVar) {
            synchronized (this.f1301a) {
                HashSet hashSet = null;
                for (InterfaceC0027b interfaceC0027b : new HashSet(this.f1301a)) {
                    if (interfaceC0027b.a(iVar)) {
                        if (hashSet == null) {
                            hashSet = new HashSet();
                        }
                        hashSet.add(interfaceC0027b);
                    }
                }
                if (hashSet != null) {
                    this.f1301a.removeAll(hashSet);
                }
            }
        }

        void a(InterfaceC0027b interfaceC0027b) {
            synchronized (this.f1301a) {
                this.f1301a.add(interfaceC0027b);
            }
        }
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f1307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f1308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        AtomicBoolean f1309c = new AtomicBoolean(false);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rational f1310d;
        private final Executor e;
        private final h f;
        private final Rect g;

        e(int i, int i2, Rational rational, Rect rect, Executor executor, h hVar) {
            this.f1307a = i;
            this.f1308b = i2;
            if (rational != null) {
                androidx.core.f.f.a(!rational.isZero(), (Object) "Target ratio cannot be zero");
                androidx.core.f.f.a(rational.floatValue() > 0.0f, (Object) "Target ratio must be positive");
            }
            this.f1310d = rational;
            this.g = rect;
            this.e = executor;
            this.f = hVar;
        }

        void a(ac acVar) {
            Size size;
            int iF;
            if (!this.f1309c.compareAndSet(false, true)) {
                acVar.close();
                return;
            }
            if (new androidx.camera.a.b.a.b.a().a(acVar)) {
                try {
                    ByteBuffer byteBufferC = acVar.e()[0].c();
                    byteBufferC.rewind();
                    byte[] bArr = new byte[byteBufferC.capacity()];
                    byteBufferC.get(bArr);
                    androidx.camera.a.a.a.c cVarA = androidx.camera.a.a.a.c.a(new ByteArrayInputStream(bArr));
                    byteBufferC.rewind();
                    size = new Size(cVarA.c(), cVarA.d());
                    iF = cVarA.f();
                } catch (IOException e) {
                    a(1, "Unable to parse JPEG exif", e);
                    acVar.close();
                    return;
                }
            } else {
                size = new Size(acVar.d(), acVar.c());
                iF = this.f1307a;
            }
            final ar arVar = new ar(acVar, size, ag.a(acVar.f().a(), acVar.f().b(), iF));
            Rect rect = this.g;
            if (rect != null) {
                arVar.a(a(rect, this.f1307a, size, iF));
            } else {
                Rational rational = this.f1310d;
                if (rational != null) {
                    if (iF % 180 != 0) {
                        rational = new Rational(this.f1310d.getDenominator(), this.f1310d.getNumerator());
                    }
                    Size size2 = new Size(arVar.d(), arVar.c());
                    if (androidx.camera.a.b.b.a.a(size2, rational)) {
                        arVar.a(androidx.camera.a.b.b.a.b(size2, rational));
                    }
                }
            }
            try {
                this.e.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$z$e$gNVcVJRcJheHxBxyoI47Wk_avWQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(arVar);
                    }
                });
            } catch (RejectedExecutionException unused) {
                ai.d("ImageCapture", "Unable to post to the supplied executor.");
                acVar.close();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(ac acVar) {
            this.f.a(acVar);
        }

        static Rect a(Rect rect, int i, Size size, int i2) {
            Matrix matrix = new Matrix();
            matrix.setRotate(i2 - i);
            float[] fArrA = androidx.camera.a.b.b.a.a(size);
            matrix.mapPoints(fArrA);
            matrix.postTranslate(-androidx.camera.a.b.b.a.a(fArrA[0], fArrA[2], fArrA[4], fArrA[6]), -androidx.camera.a.b.b.a.a(fArrA[1], fArrA[3], fArrA[5], fArrA[7]));
            matrix.invert(matrix);
            RectF rectF = new RectF();
            matrix.mapRect(rectF, new RectF(rect));
            rectF.sort();
            Rect rect2 = new Rect();
            rectF.round(rect2);
            return rect2;
        }

        void a(final int i, final String str, final Throwable th) {
            if (this.f1309c.compareAndSet(false, true)) {
                try {
                    this.e.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$z$e$SlKKM_3v18TgRsLDdkLcIq7eQh4
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.b(i, str, th);
                        }
                    });
                } catch (RejectedExecutionException unused) {
                    ai.d("ImageCapture", "Unable to post to the supplied executor.");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i, String str, Throwable th) {
            this.f.a(new aa(i, str, th));
        }
    }

    public static final class a implements af.a<a>, bc.a<z, androidx.camera.a.a.ac, a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.a.a.an f1300a;

        public a() {
            this(androidx.camera.a.a.an.a());
        }

        private a(androidx.camera.a.a.an anVar) {
            this.f1300a = anVar;
            Class cls = (Class) anVar.a(androidx.camera.a.b.f.q, (Object) null);
            if (cls != null && !cls.equals(z.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            a(z.class);
        }

        public static a a(androidx.camera.a.a.y yVar) {
            return new a(androidx.camera.a.a.an.a(yVar));
        }

        @Override // androidx.camera.a.r
        public androidx.camera.a.a.am a() {
            return this.f1300a;
        }

        @Override // androidx.camera.a.a.bc.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.camera.a.a.ac d() {
            return new androidx.camera.a.a.ac(androidx.camera.a.a.aq.b(this.f1300a));
        }

        public z c() {
            int iIntValue;
            if (a().a(androidx.camera.a.a.ac.h_, (Object) null) != null && a().a(androidx.camera.a.a.ac.j_, (Object) null) != null) {
                throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
            }
            Integer num = (Integer) a().a(androidx.camera.a.a.ac.e, (Object) null);
            if (num != null) {
                androidx.core.f.f.a(a().a(androidx.camera.a.a.ac.f952d, (Object) null) == null, (Object) "Cannot set buffer format with CaptureProcessor defined.");
                a().b(androidx.camera.a.a.ae.g_, num);
            } else if (a().a(androidx.camera.a.a.ac.f952d, (Object) null) != null) {
                a().b(androidx.camera.a.a.ae.g_, 35);
            } else {
                a().b(androidx.camera.a.a.ae.g_, 256);
            }
            z zVar = new z(d());
            Size size = (Size) a().a(androidx.camera.a.a.ac.j_, (Object) null);
            if (size != null) {
                zVar.a(new Rational(size.getWidth(), size.getHeight()));
            }
            androidx.core.f.f.a(((Integer) a().a((y.a<int>) androidx.camera.a.a.ac.f, 2)).intValue() >= 1, (Object) "Maximum outstanding image count must be at least 1");
            androidx.core.f.f.a((Executor) a().a(androidx.camera.a.a.ac.i, androidx.camera.a.a.a.a.a.b()), "The IO executor can't be null");
            if (!a().a(androidx.camera.a.a.ac.f950b) || (iIntValue = ((Integer) a().b(androidx.camera.a.a.ac.f950b)).intValue()) == 0 || iIntValue == 1 || iIntValue == 2) {
                return zVar;
            }
            throw new IllegalArgumentException("The flash mode is not allowed to set: " + iIntValue);
        }

        public a a(int i) {
            a().b(androidx.camera.a.a.ac.f949a, Integer.valueOf(i));
            return this;
        }

        public a a(Class<z> cls) {
            a().b(androidx.camera.a.a.ac.q, cls);
            if (a().a(androidx.camera.a.a.ac.a_, (Object) null) == null) {
                a(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a a(String str) {
            a().b(androidx.camera.a.a.ac.a_, str);
            return this;
        }

        public a b(int i) {
            a().b(androidx.camera.a.a.ac.h_, Integer.valueOf(i));
            return this;
        }

        @Override // androidx.camera.a.a.af.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a d(int i) {
            a().b(androidx.camera.a.a.ac.i_, Integer.valueOf(i));
            return this;
        }

        @Override // androidx.camera.a.a.af.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a d(Size size) {
            a().b(androidx.camera.a.a.ac.j_, size);
            return this;
        }

        public a e(int i) {
            a().b(androidx.camera.a.a.ac.f_, Integer.valueOf(i));
            return this;
        }
    }
}
