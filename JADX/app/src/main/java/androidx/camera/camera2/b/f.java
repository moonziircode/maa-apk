package androidx.camera.camera2.b;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.c.a.b;
import androidx.camera.a.a.ap;
import androidx.camera.a.a.av;
import androidx.camera.a.a.bb;
import androidx.camera.a.a.l;
import androidx.camera.a.a.p;
import androidx.camera.a.a.r;
import androidx.camera.a.a.v;
import androidx.camera.a.a.z;
import androidx.camera.a.am;
import androidx.camera.camera2.b.ah;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
final class f implements androidx.camera.a.a.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile c f1521a = c.INITIALIZED;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final g f1522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    CameraDevice f1523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f1524d;
    v e;
    av f;
    final AtomicInteger g;
    com.google.a.a.a.a<Void> h;
    b.a<Void> i;
    final Map<v, com.google.a.a.a.a<Void>> j;
    final Set<v> k;
    private final bb l;
    private final androidx.camera.camera2.b.a.k m;
    private final Executor n;
    private final androidx.camera.a.a.ak<p.a> o;
    private final androidx.camera.camera2.b.d p;
    private final d q;
    private final a r;
    private final androidx.camera.a.a.r s;
    private ac t;
    private final w u;
    private final ah.a v;
    private final Set<String> w;

    enum c {
        INITIALIZED,
        PENDING_OPEN,
        OPENING,
        OPENED,
        CLOSING,
        REOPENING,
        RELEASING,
        RELEASED
    }

    static String a(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE" : "ERROR_CAMERA_DEVICE" : "ERROR_CAMERA_DISABLED" : "ERROR_MAX_CAMERAS_IN_USE" : "ERROR_CAMERA_IN_USE" : "ERROR_NONE";
    }

    @Override // androidx.camera.a.a.p, androidx.camera.a.g
    public /* synthetic */ androidx.camera.a.i j() {
        return i();
    }

    @Override // androidx.camera.a.a.p, androidx.camera.a.g
    public /* synthetic */ androidx.camera.a.l k() {
        return e();
    }

    f(androidx.camera.camera2.b.a.k kVar, String str, g gVar, androidx.camera.a.a.r rVar, Executor executor, Handler handler) throws androidx.camera.a.n {
        androidx.camera.a.a.ak<p.a> akVar = new androidx.camera.a.a.ak<>();
        this.o = akVar;
        this.f1524d = 0;
        this.f = av.a();
        this.g = new AtomicInteger(0);
        this.j = new LinkedHashMap();
        this.k = new HashSet();
        this.w = new HashSet();
        this.m = kVar;
        this.s = rVar;
        ScheduledExecutorService scheduledExecutorServiceA = androidx.camera.a.a.a.a.a.a(handler);
        Executor executorA = androidx.camera.a.a.a.a.a.a(executor);
        this.n = executorA;
        this.q = new d(executorA, scheduledExecutorServiceA);
        this.l = new bb(str);
        akVar.a(p.a.CLOSED);
        w wVar = new w(executorA);
        this.u = wVar;
        this.e = new v();
        try {
            androidx.camera.camera2.b.d dVar = new androidx.camera.camera2.b.d(kVar.a(str), scheduledExecutorServiceA, executorA, new b(), gVar.i());
            this.p = dVar;
            this.f1522b = gVar;
            gVar.a(dVar);
            this.v = new ah.a(executorA, scheduledExecutorServiceA, handler, wVar, gVar.e());
            a aVar = new a(str);
            this.r = aVar;
            rVar.a(this, executorA, aVar);
            kVar.a(executorA, aVar);
        } catch (androidx.camera.camera2.b.a.a e) {
            throw r.a(e);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.b.f$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1528a;

        static {
            int[] iArr = new int[c.values().length];
            f1528a = iArr;
            try {
                iArr[c.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1528a[c.PENDING_OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1528a[c.CLOSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1528a[c.OPENED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1528a[c.OPENING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1528a[c.REOPENING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1528a[c.RELEASING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1528a[c.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private void l() {
        int i = AnonymousClass3.f1528a[this.f1521a.ordinal()];
        if (i == 1 || i == 2) {
            f();
            return;
        }
        if (i == 3) {
            a(c.REOPENING);
            if (a() || this.f1524d != 0) {
                return;
            }
            androidx.core.f.f.a(this.f1523c != null, "Camera Device should be open if session close is not complete");
            a(c.OPENED);
            h();
            return;
        }
        a("open() ignored due to being in state: " + this.f1521a);
    }

    private void m() {
        a("Closing camera.");
        int i = AnonymousClass3.f1528a[this.f1521a.ordinal()];
        if (i == 2) {
            androidx.core.f.f.b(this.f1523c == null);
            a(c.INITIALIZED);
            return;
        }
        if (i == 4) {
            a(c.CLOSING);
            a(false);
            return;
        }
        if (i == 5 || i == 6) {
            boolean zB = this.q.b();
            a(c.CLOSING);
            if (zB) {
                androidx.core.f.f.b(a());
                b();
                return;
            }
            return;
        }
        a("close() ignored due to being in state: " + this.f1521a);
    }

    private void d(boolean z) {
        final v vVar = new v();
        this.k.add(vVar);
        c(z);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        final Surface surface = new Surface(surfaceTexture);
        final Runnable runnable = new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$f$BuMnu0qgBBaFGY0gF3lZIE7GN_Q
            @Override // java.lang.Runnable
            public final void run() {
                f.a(surface, surfaceTexture);
            }
        };
        av.b bVar = new av.b();
        bVar.b(new androidx.camera.a.a.ai(surface));
        bVar.a(1);
        a("Start configAndClose.");
        vVar.a(bVar.b(), (CameraDevice) androidx.core.f.f.a(this.f1523c), this.v.a()).a(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$f$FwoTLgZ5d6xln1Yc1jNvwRtYhgE
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(vVar, runnable);
            }
        }, this.n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(v vVar, Runnable runnable) {
        this.k.remove(vVar);
        a(vVar, false).a(runnable, androidx.camera.a.a.a.a.a.c());
    }

    boolean a() {
        return this.j.isEmpty() && this.k.isEmpty();
    }

    void b() {
        androidx.core.f.f.b(this.f1521a == c.RELEASING || this.f1521a == c.CLOSING);
        androidx.core.f.f.b(this.j.isEmpty());
        this.f1523c = null;
        if (this.f1521a == c.CLOSING) {
            a(c.INITIALIZED);
            return;
        }
        this.m.a(this.r);
        a(c.RELEASED);
        b.a<Void> aVar = this.i;
        if (aVar != null) {
            aVar.a((Void) null);
            this.i = null;
        }
    }

    void a(boolean z) {
        androidx.core.f.f.a(this.f1521a == c.CLOSING || this.f1521a == c.RELEASING || (this.f1521a == c.REOPENING && this.f1524d != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f1521a + " (error: " + a(this.f1524d) + ")");
        if (Build.VERSION.SDK_INT > 23 && Build.VERSION.SDK_INT < 29 && s() && this.f1524d == 0) {
            d(z);
        } else {
            c(z);
        }
        this.e.h();
    }

    @Override // androidx.camera.a.a.p
    public com.google.a.a.a.a<Void> c() {
        return androidx.c.a.b.a(new b.c() { // from class: androidx.camera.camera2.b.-$$Lambda$f$FJcZY8cqh1KuQ0w5vCTAxuBAiPY
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return this.f$0.b(aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object b(final b.a aVar) throws Exception {
        this.n.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$f$360QsPxrog3tM6aaVktd-n0L9yQ
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(aVar);
            }
        });
        return "Release[request=" + this.g.getAndIncrement() + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(b.a aVar) {
        androidx.camera.a.a.a.b.e.a(n(), aVar);
    }

    private com.google.a.a.a.a<Void> n() {
        com.google.a.a.a.a<Void> aVarO = o();
        switch (AnonymousClass3.f1528a[this.f1521a.ordinal()]) {
            case 1:
            case 2:
                androidx.core.f.f.b(this.f1523c == null);
                a(c.RELEASING);
                androidx.core.f.f.b(a());
                b();
                return aVarO;
            case 3:
            case 5:
            case 6:
            case 7:
                boolean zB = this.q.b();
                a(c.RELEASING);
                if (zB) {
                    androidx.core.f.f.b(a());
                    b();
                }
                return aVarO;
            case 4:
                a(c.RELEASING);
                a(false);
                return aVarO;
            default:
                a("release() ignored due to being in state: " + this.f1521a);
                return aVarO;
        }
    }

    private com.google.a.a.a.a<Void> o() {
        if (this.h == null) {
            if (this.f1521a != c.RELEASED) {
                this.h = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.camera2.b.-$$Lambda$f$rJi1HjVudZd1pmwMqM4eO0_e1BM
                    @Override // androidx.c.a.b.c
                    public final Object attachCompleter(b.a aVar) {
                        return this.f$0.a(aVar);
                    }
                });
            } else {
                this.h = androidx.camera.a.a.a.b.e.a((Object) null);
            }
        }
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(b.a aVar) throws Exception {
        androidx.core.f.f.a(this.i == null, "Camera can only be released once, so release completer should be null on creation.");
        this.i = aVar;
        return "Release[camera=" + this + "]";
    }

    com.google.a.a.a.a<Void> a(final v vVar, boolean z) {
        vVar.b();
        com.google.a.a.a.a<Void> aVarA = vVar.a(z);
        a("Releasing session in state " + this.f1521a.name());
        this.j.put(vVar, aVarA);
        androidx.camera.a.a.a.b.e.a(aVarA, new androidx.camera.a.a.a.b.c<Void>() { // from class: androidx.camera.camera2.b.f.1
            @Override // androidx.camera.a.a.a.b.c
            public void a(Throwable th) {
            }

            @Override // androidx.camera.a.a.a.b.c
            public void a(Void r2) {
                f.this.j.remove(vVar);
                int i = AnonymousClass3.f1528a[f.this.f1521a.ordinal()];
                if (i != 3) {
                    if (i != 6) {
                        if (i != 7) {
                            return;
                        }
                    } else if (f.this.f1524d == 0) {
                        return;
                    }
                }
                if (!f.this.a() || f.this.f1523c == null) {
                    return;
                }
                f.this.f1523c.close();
                f.this.f1523c = null;
            }
        }, androidx.camera.a.a.a.a.a.c());
        return aVarA;
    }

    @Override // androidx.camera.a.a.p
    public ap<p.a> d() {
        return this.o;
    }

    @Override // androidx.camera.a.av.c
    public void a(final androidx.camera.a.av avVar) {
        androidx.core.f.f.a(avVar);
        this.n.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$f$X3icn5jI9GHILBVBRK1BaodFvas
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.h(avVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(androidx.camera.a.av avVar) {
        a("Use case " + avVar + " ACTIVE");
        try {
            this.l.a(avVar.o() + avVar.hashCode(), avVar.h());
            this.l.c(avVar.o() + avVar.hashCode(), avVar.h());
            g();
        } catch (NullPointerException unused) {
            a("Failed to set already detached use case active");
        }
    }

    @Override // androidx.camera.a.av.c
    public void b(final androidx.camera.a.av avVar) {
        androidx.core.f.f.a(avVar);
        this.n.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$f$gxq54MWIHBDi__LodwtFGmUzz20
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.g(avVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(androidx.camera.a.av avVar) {
        a("Use case " + avVar + " INACTIVE");
        this.l.a(avVar.o() + avVar.hashCode());
        g();
    }

    @Override // androidx.camera.a.av.c
    public void c(final androidx.camera.a.av avVar) {
        androidx.core.f.f.a(avVar);
        this.n.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$f$l8d52c4771YW8DvJlVOodqLbc7M
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f(avVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(androidx.camera.a.av avVar) {
        a("Use case " + avVar + " UPDATED");
        this.l.c(avVar.o() + avVar.hashCode(), avVar.h());
        g();
    }

    @Override // androidx.camera.a.av.c
    public void d(final androidx.camera.a.av avVar) {
        androidx.core.f.f.a(avVar);
        this.n.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$f$7oZLDL1If8JiNjPIx95pzjhMtZk
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e(avVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(androidx.camera.a.av avVar) {
        a("Use case " + avVar + " RESET");
        this.l.c(avVar.o() + avVar.hashCode(), avVar.h());
        c(false);
        g();
        if (this.f1521a == c.OPENED) {
            h();
        }
    }

    @Override // androidx.camera.a.a.p
    public void a(final Collection<androidx.camera.a.av> collection) {
        if (collection.isEmpty()) {
            return;
        }
        this.p.a();
        b((List<androidx.camera.a.av>) new ArrayList(collection));
        try {
            this.n.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$f$hBHBgSk8WE7Zx7uk238ONWKk4-4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.h(collection);
                }
            });
        } catch (RejectedExecutionException e) {
            a("Unable to attach use cases.", e);
            this.p.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Collection collection) {
        try {
            c((Collection<androidx.camera.a.av>) collection);
        } finally {
            this.p.b();
        }
    }

    private void c(Collection<androidx.camera.a.av> collection) {
        boolean zIsEmpty = this.l.a().isEmpty();
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.a.av avVar : collection) {
            if (!this.l.c(avVar.o() + avVar.hashCode())) {
                try {
                    this.l.b(avVar.o() + avVar.hashCode(), avVar.h());
                    arrayList.add(avVar);
                } catch (NullPointerException unused) {
                    a("Failed to attach a detached use case");
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        a("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED");
        if (zIsEmpty) {
            this.p.a(true);
            this.p.a();
        }
        p();
        g();
        c(false);
        if (this.f1521a == c.OPENED) {
            h();
        } else {
            l();
        }
        d(arrayList);
    }

    private void b(List<androidx.camera.a.av> list) {
        for (androidx.camera.a.av avVar : list) {
            if (!this.w.contains(avVar.o() + avVar.hashCode())) {
                this.w.add(avVar.o() + avVar.hashCode());
                avVar.s();
            }
        }
    }

    private void c(List<androidx.camera.a.av> list) {
        for (androidx.camera.a.av avVar : list) {
            if (this.w.contains(avVar.o() + avVar.hashCode())) {
                avVar.f();
                this.w.remove(avVar.o() + avVar.hashCode());
            }
        }
    }

    private void d(Collection<androidx.camera.a.av> collection) {
        for (androidx.camera.a.av avVar : collection) {
            if (avVar instanceof am) {
                Size sizeR = avVar.r();
                if (sizeR != null) {
                    this.p.a(new Rational(sizeR.getWidth(), sizeR.getHeight()));
                    return;
                }
                return;
            }
        }
    }

    private void e(Collection<androidx.camera.a.av> collection) {
        Iterator<androidx.camera.a.av> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof am) {
                this.p.a((Rational) null);
                return;
            }
        }
    }

    @Override // androidx.camera.a.a.p
    public void b(final Collection<androidx.camera.a.av> collection) {
        if (collection.isEmpty()) {
            return;
        }
        c((List<androidx.camera.a.av>) new ArrayList(collection));
        this.n.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$f$U0VGRFMkyH7a0p1Nfc1oU01ri5w
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.g(collection);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(Collection collection) {
        f((Collection<androidx.camera.a.av>) collection);
    }

    private void f(Collection<androidx.camera.a.av> collection) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.a.av avVar : collection) {
            if (this.l.c(avVar.o() + avVar.hashCode())) {
                this.l.d(avVar.o() + avVar.hashCode());
                arrayList.add(avVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        a("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
        e(arrayList);
        p();
        if (this.l.a().isEmpty()) {
            this.p.b();
            c(false);
            this.p.a(false);
            this.e = new v();
            m();
            return;
        }
        g();
        c(false);
        if (this.f1521a == c.OPENED) {
            h();
        }
    }

    private void p() {
        av avVarB = this.l.d().b();
        androidx.camera.a.a.v vVarJ = avVarB.j();
        int size = vVarJ.b().size();
        int size2 = avVarB.b().size();
        if (avVarB.b().isEmpty()) {
            return;
        }
        if (vVarJ.b().isEmpty()) {
            if (this.t == null) {
                this.t = new ac(this.f1522b.b());
            }
            r();
        } else {
            if (size2 == 1 && size == 1) {
                q();
                return;
            }
            if (size >= 2) {
                q();
                return;
            }
            androidx.camera.a.ai.a("Camera2CameraImpl", "mMeteringRepeating is ATTACHED, SessionConfig Surfaces: " + size2 + ", CaptureConfig Surfaces: " + size);
        }
    }

    private void q() {
        if (this.t != null) {
            this.l.b(this.t.b() + this.t.hashCode());
            this.l.a(this.t.b() + this.t.hashCode());
            this.t.c();
            this.t = null;
        }
    }

    private void r() {
        if (this.t != null) {
            this.l.b(this.t.b() + this.t.hashCode(), this.t.a());
            this.l.a(this.t.b() + this.t.hashCode(), this.t.a());
        }
    }

    @Override // androidx.camera.a.a.p
    public androidx.camera.a.a.o e() {
        return this.f1522b;
    }

    void f() {
        a("Attempting to force open the camera.");
        if (!this.s.a(this)) {
            a("No cameras available. Waiting for available camera before opening camera.");
            a(c.PENDING_OPEN);
        } else {
            e(false);
        }
    }

    void b(boolean z) {
        a("Attempting to open the camera.");
        if (!(this.r.b() && this.s.a(this))) {
            a("No cameras available. Waiting for available camera before opening camera.");
            a(c.PENDING_OPEN);
        } else {
            e(z);
        }
    }

    private void e(boolean z) {
        if (!z) {
            this.q.c();
        }
        this.q.b();
        a("Opening camera.");
        a(c.OPENING);
        try {
            this.m.a(this.f1522b.a(), this.n, t());
        } catch (androidx.camera.camera2.b.a.a e) {
            a("Unable to open camera due to " + e.getMessage());
            if (e.a() != 10001) {
                return;
            }
            a(c.INITIALIZED);
        } catch (SecurityException e2) {
            a("Unable to open camera due to " + e2.getMessage());
            a(c.REOPENING);
            this.q.a();
        }
    }

    void g() {
        av.f fVarC = this.l.c();
        if (fVarC.a()) {
            fVarC.a(this.f);
            this.e.a(fVarC.b());
            return;
        }
        this.e.a(this.f);
    }

    void h() {
        androidx.core.f.f.b(this.f1521a == c.OPENED);
        av.f fVarD = this.l.d();
        if (!fVarD.a()) {
            a("Unable to create capture session due to conflicting configurations");
        } else {
            androidx.camera.a.a.a.b.e.a(this.e.a(fVarD.b(), (CameraDevice) androidx.core.f.f.a(this.f1523c), this.v.a()), new androidx.camera.a.a.a.b.c<Void>() { // from class: androidx.camera.camera2.b.f.2
                @Override // androidx.camera.a.a.a.b.c
                public void a(Void r1) {
                }

                @Override // androidx.camera.a.a.a.b.c
                public void a(Throwable th) {
                    if (th instanceof CameraAccessException) {
                        f.this.a("Unable to configure camera due to " + th.getMessage());
                        return;
                    }
                    if (th instanceof CancellationException) {
                        f.this.a("Unable to configure camera cancelled");
                        return;
                    }
                    if (th instanceof z.a) {
                        av avVarA = f.this.a(((z.a) th).a());
                        if (avVarA != null) {
                            f.this.a(avVarA);
                            return;
                        }
                        return;
                    }
                    if (th instanceof TimeoutException) {
                        androidx.camera.a.ai.d("Camera2CameraImpl", "Unable to configure camera " + f.this.f1522b.a() + ", timeout!");
                        return;
                    }
                    throw new RuntimeException(th);
                }
            }, this.n);
        }
    }

    private boolean s() {
        return ((g) e()).e() == 2;
    }

    av a(androidx.camera.a.a.z zVar) {
        for (av avVar : this.l.a()) {
            if (avVar.b().contains(zVar)) {
                return avVar;
            }
        }
        return null;
    }

    void a(final av avVar) {
        ScheduledExecutorService scheduledExecutorServiceA = androidx.camera.a.a.a.a.a.a();
        List<av.c> listH = avVar.h();
        if (listH.isEmpty()) {
            return;
        }
        final av.c cVar = listH.get(0);
        a("Posting surface closed", new Throwable());
        scheduledExecutorServiceA.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$f$RZI68Y-U15zPXKu7xMwkXeS0WkM
            @Override // java.lang.Runnable
            public final void run() {
                f.a(cVar, avVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(av.c cVar, av avVar) {
        cVar.onError(avVar, av.e.SESSION_ERROR_SURFACE_NEEDS_RESET);
    }

    void c(boolean z) {
        androidx.core.f.f.b(this.e != null);
        a("Resetting Capture Session");
        v vVar = this.e;
        av avVarA = vVar.a();
        List<androidx.camera.a.a.v> listD = vVar.d();
        v vVar2 = new v();
        this.e = vVar2;
        vVar2.a(avVarA);
        this.e.a(listD);
        a(vVar, z);
    }

    private CameraDevice.StateCallback t() {
        ArrayList arrayList = new ArrayList(this.l.d().b().e());
        arrayList.add(this.q);
        arrayList.add(this.u.a());
        return p.a(arrayList);
    }

    private boolean a(v.a aVar) {
        if (!aVar.b().isEmpty()) {
            androidx.camera.a.ai.c("Camera2CameraImpl", "The capture config builder already has surface inside.");
            return false;
        }
        Iterator<av> it = this.l.b().iterator();
        while (it.hasNext()) {
            List<androidx.camera.a.a.z> listB = it.next().j().b();
            if (!listB.isEmpty()) {
                Iterator<androidx.camera.a.a.z> it2 = listB.iterator();
                while (it2.hasNext()) {
                    aVar.a(it2.next());
                }
            }
        }
        if (!aVar.b().isEmpty()) {
            return true;
        }
        androidx.camera.a.ai.c("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
        return false;
    }

    @Override // androidx.camera.a.a.p
    public androidx.camera.a.a.l i() {
        return this.p;
    }

    void a(List<androidx.camera.a.a.v> list) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.a.a.v vVar : list) {
            v.a aVarA = v.a.a(vVar);
            if (!vVar.b().isEmpty() || !vVar.e() || a(aVarA)) {
                arrayList.add(aVarA.c());
            }
        }
        a("Issue capture request");
        this.e.a(arrayList);
    }

    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f1522b.a());
    }

    void a(String str) {
        a(str, (Throwable) null);
    }

    private void a(String str, Throwable th) {
        androidx.camera.a.ai.a("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th);
    }

    void a(c cVar) {
        a(cVar, true);
    }

    void a(c cVar, boolean z) {
        p.a aVar;
        a("Transitioning camera internal state: " + this.f1521a + " --> " + cVar);
        this.f1521a = cVar;
        switch (AnonymousClass3.f1528a[cVar.ordinal()]) {
            case 1:
                aVar = p.a.CLOSED;
                break;
            case 2:
                aVar = p.a.PENDING_OPEN;
                break;
            case 3:
                aVar = p.a.CLOSING;
                break;
            case 4:
                aVar = p.a.OPEN;
                break;
            case 5:
            case 6:
                aVar = p.a.OPENING;
                break;
            case 7:
                aVar = p.a.RELEASING;
                break;
            case 8:
                aVar = p.a.RELEASED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + cVar);
        }
        this.s.a(this, aVar, z);
        this.o.a(aVar);
    }

    final class d extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ScheduledFuture<?> f1537a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Executor f1539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ScheduledExecutorService f1540d;
        private b e;
        private final a f = new a();

        d(Executor executor, ScheduledExecutorService scheduledExecutorService) {
            this.f1539c = executor;
            this.f1540d = scheduledExecutorService;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            f.this.a("CameraDevice.onOpened()");
            f.this.f1523c = cameraDevice;
            f.this.a(cameraDevice);
            f.this.f1524d = 0;
            int i = AnonymousClass3.f1528a[f.this.f1521a.ordinal()];
            if (i != 3) {
                if (i == 5 || i == 6) {
                    f.this.a(c.OPENED);
                    f.this.h();
                    return;
                } else if (i != 7) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + f.this.f1521a);
                }
            }
            androidx.core.f.f.b(f.this.a());
            f.this.f1523c.close();
            f.this.f1523c = null;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            f.this.a("CameraDevice.onClosed()");
            androidx.core.f.f.a(f.this.f1523c == null, "Unexpected onClose callback on camera device: " + cameraDevice);
            int i = AnonymousClass3.f1528a[f.this.f1521a.ordinal()];
            if (i != 3) {
                if (i == 6) {
                    if (f.this.f1524d != 0) {
                        f.this.a("Camera closed due to error: " + f.a(f.this.f1524d));
                        a();
                        return;
                    }
                    f.this.b(false);
                    return;
                }
                if (i != 7) {
                    throw new IllegalStateException("Camera closed while in state: " + f.this.f1521a);
                }
            }
            androidx.core.f.f.b(f.this.a());
            f.this.b();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            f.this.a("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            f.this.f1523c = cameraDevice;
            f.this.f1524d = i;
            int i2 = AnonymousClass3.f1528a[f.this.f1521a.ordinal()];
            if (i2 != 3) {
                if (i2 == 4 || i2 == 5 || i2 == 6) {
                    androidx.camera.a.ai.a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), f.a(i), f.this.f1521a.name()));
                    a(cameraDevice, i);
                    return;
                } else if (i2 != 7) {
                    throw new IllegalStateException("onError() should not be possible from state: " + f.this.f1521a);
                }
            }
            androidx.camera.a.ai.d("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), f.a(i), f.this.f1521a.name()));
            f.this.a(false);
        }

        private void a(CameraDevice cameraDevice, int i) {
            androidx.core.f.f.a(f.this.f1521a == c.OPENING || f.this.f1521a == c.OPENED || f.this.f1521a == c.REOPENING, "Attempt to handle open error from non open state: " + f.this.f1521a);
            if (i == 1 || i == 2 || i == 4) {
                androidx.camera.a.ai.a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), f.a(i)));
                d();
                return;
            }
            androidx.camera.a.ai.d("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + f.a(i) + " closing camera.");
            f.this.a(c.CLOSING);
            f.this.a(false);
        }

        private void d() {
            androidx.core.f.f.a(f.this.f1524d != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
            f.this.a(c.REOPENING);
            f.this.a(false);
        }

        void a() {
            androidx.core.f.f.b(this.e == null);
            androidx.core.f.f.b(this.f1537a == null);
            if (this.f.a()) {
                this.e = new b(this.f1539c);
                f.this.a("Attempting camera re-open in 700ms: " + this.e);
                this.f1537a = this.f1540d.schedule(this.e, 700L, TimeUnit.MILLISECONDS);
                return;
            }
            androidx.camera.a.ai.d("Camera2CameraImpl", "Camera reopening attempted for 10000ms without success.");
            f.this.a(c.PENDING_OPEN, false);
        }

        boolean b() {
            if (this.f1537a == null) {
                return false;
            }
            f.this.a("Cancelling scheduled re-open: " + this.e);
            this.e.a();
            this.e = null;
            this.f1537a.cancel(false);
            this.f1537a = null;
            return true;
        }

        void c() {
            this.f.b();
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Executor f1544b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f1545c = false;

            b(Executor executor) {
                this.f1544b = executor;
            }

            void a() {
                this.f1545c = true;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f1544b.execute(new Runnable() { // from class: androidx.camera.camera2.b.-$$Lambda$f$d$b$bB7Z3QjZpj3TGeB2Y57yvtWszEA
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b();
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void b() {
                if (this.f1545c) {
                    return;
                }
                androidx.core.f.f.b(f.this.f1521a == c.REOPENING);
                f.this.b(true);
            }
        }

        class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f1542b = -1;

            a() {
            }

            boolean a() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j = this.f1542b;
                if (j == -1) {
                    this.f1542b = jUptimeMillis;
                    return true;
                }
                if (!(jUptimeMillis - j >= 10000)) {
                    return true;
                }
                b();
                return false;
            }

            void b() {
                this.f1542b = -1L;
            }
        }
    }

    void a(CameraDevice cameraDevice) {
        try {
            this.p.a(cameraDevice.createCaptureRequest(this.p.j()));
        } catch (CameraAccessException e) {
            androidx.camera.a.ai.d("Camera2CameraImpl", "fail to create capture request.", e);
        }
    }

    final class a extends CameraManager.AvailabilityCallback implements r.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f1530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1531c = true;

        a(String str) {
            this.f1530b = str;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) {
            if (this.f1530b.equals(str)) {
                this.f1531c = true;
                if (f.this.f1521a == c.PENDING_OPEN) {
                    f.this.b(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            if (this.f1530b.equals(str)) {
                this.f1531c = false;
            }
        }

        @Override // androidx.camera.a.a.r.b
        public void a() {
            if (f.this.f1521a == c.PENDING_OPEN) {
                f.this.b(false);
            }
        }

        boolean b() {
            return this.f1531c;
        }
    }

    final class b implements l.b {
        b() {
        }

        @Override // androidx.camera.a.a.l.b
        public void a(av avVar) {
            f.this.f = (av) androidx.core.f.f.a(avVar);
            f.this.g();
        }

        @Override // androidx.camera.a.a.l.b
        public void a(List<androidx.camera.a.a.v> list) {
            f.this.a((List<androidx.camera.a.a.v>) androidx.core.f.f.a(list));
        }
    }
}
