package androidx.camera.a;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import androidx.c.a.b;
import androidx.camera.a.a.bd;
import androidx.camera.a.a.m;
import androidx.camera.a.a.n;
import androidx.camera.a.a.t;
import androidx.camera.a.ap;
import androidx.camera.a.p;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static o f1232b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static p.b f1233d;
    private final p h;
    private final Executor i;
    private final Handler j;
    private final HandlerThread k;
    private androidx.camera.a.a.n l;
    private androidx.camera.a.a.m m;
    private bd n;
    private Context o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Object f1231a = new Object();
    private static com.google.a.a.a.a<Void> e = androidx.camera.a.a.a.b.e.a((Throwable) new IllegalStateException("CameraX is not initialized."));
    private static com.google.a.a.a.a<Void> f = androidx.camera.a.a.a.b.e.a((Object) null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final androidx.camera.a.a.q f1234c = new androidx.camera.a.a.q();
    private final Object g = new Object();
    private a p = a.UNINITIALIZED;
    private com.google.a.a.a.a<Void> q = androidx.camera.a.a.a.b.e.a((Object) null);

    private enum a {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZED,
        SHUTDOWN
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ o a(o oVar, Void r1) {
        return oVar;
    }

    o(p pVar) {
        this.h = (p) androidx.core.f.f.a(pVar);
        Executor executorA = pVar.a((Executor) null);
        Handler handlerA = pVar.a((Handler) null);
        this.i = executorA == null ? new j() : executorA;
        if (handlerA == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.k = handlerThread;
            handlerThread.start();
            this.j = androidx.core.c.d.a(handlerThread.getLooper());
            return;
        }
        this.k = null;
        this.j = handlerA;
    }

    private static void a(p.b bVar) {
        androidx.core.f.f.a(bVar);
        androidx.core.f.f.a(f1233d == null, "CameraX has already been configured. To use a different configuration, shutdown() must be called.");
        f1233d = bVar;
        Integer num = (Integer) bVar.getCameraXConfig().a(p.f, (Object) null);
        if (num != null) {
            ai.a(num.intValue());
        }
    }

    private static void b(final Context context) {
        androidx.core.f.f.a(context);
        androidx.core.f.f.a(f1232b == null, "CameraX already initialized.");
        androidx.core.f.f.a(f1233d);
        final o oVar = new o(f1233d.getCameraXConfig());
        f1232b = oVar;
        e = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.-$$Lambda$o$DLZxsuDwfWy723jZlM9B-2EBYvU
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return o.a(this.f$0, context, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a(final o oVar, final Context context, final b.a aVar) throws Exception {
        synchronized (f1231a) {
            androidx.camera.a.a.a.b.e.a(androidx.camera.a.a.a.b.d.a((com.google.a.a.a.a) f).a(new androidx.camera.a.a.a.b.a() { // from class: androidx.camera.a.-$$Lambda$o$3Ll-d9Hpq39N7vvhbN0FGvLt14A
                @Override // androidx.camera.a.a.a.b.a
                public final com.google.a.a.a.a apply(Object obj) {
                    return o.a(this.f$0, context, (Void) obj);
                }
            }, androidx.camera.a.a.a.a.a.c()), new androidx.camera.a.a.a.b.c<Void>() { // from class: androidx.camera.a.o.1
                @Override // androidx.camera.a.a.a.b.c
                public void a(Void r2) {
                    aVar.a((Object) null);
                }

                @Override // androidx.camera.a.a.a.b.c
                public void a(Throwable th) {
                    ai.c("CameraX", "CameraX initialize() failed", th);
                    synchronized (o.f1231a) {
                        if (o.f1232b == oVar) {
                            o.a();
                        }
                    }
                    aVar.a(th);
                }
            }, androidx.camera.a.a.a.a.a.c());
        }
        return "CameraX-initialize";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.google.a.a.a.a a(o oVar, Context context, Void r2) throws Exception {
        return oVar.e(context);
    }

    static com.google.a.a.a.a<Void> a() {
        final o oVar = f1232b;
        if (oVar == null) {
            return f;
        }
        f1232b = null;
        com.google.a.a.a.a<Void> aVarA = androidx.camera.a.a.a.b.e.a(androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.-$$Lambda$o$s4UxnKGji4Ccjb0tQUeVH-4pmcs
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return o.a(this.f$0, aVar);
            }
        }));
        f = aVarA;
        return aVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a(final o oVar, final b.a aVar) throws Exception {
        synchronized (f1231a) {
            e.a(new Runnable() { // from class: androidx.camera.a.-$$Lambda$o$IJZsN-xDPVaO3HiQtzJ2RpFnmes
                @Override // java.lang.Runnable
                public final void run() {
                    o.b(this.f$0, aVar);
                }
            }, androidx.camera.a.a.a.a.a.c());
        }
        return "CameraX shutdown";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(o oVar, b.a aVar) {
        androidx.camera.a.a.a.b.e.a(oVar.g(), aVar);
    }

    public static com.google.a.a.a.a<o> a(Context context) {
        com.google.a.a.a.a<o> aVarE;
        androidx.core.f.f.a(context, "Context must not be null.");
        synchronized (f1231a) {
            boolean z = f1233d != null;
            aVarE = e();
            if (aVarE.isDone()) {
                try {
                    aVarE.get();
                } catch (InterruptedException e2) {
                    throw new RuntimeException("Unexpected thread interrupt. Should not be possible since future is already complete.", e2);
                } catch (ExecutionException unused) {
                    a();
                    aVarE = null;
                }
            }
            if (aVarE == null) {
                if (!z) {
                    p.b bVarC = c(context);
                    if (bVarC == null) {
                        throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
                    }
                    a(bVarC);
                }
                b(context);
                aVarE = e();
            }
        }
        return aVarE;
    }

    private static p.b c(Context context) {
        ComponentCallbacks2 componentCallbacks2D = d(context);
        if (componentCallbacks2D instanceof p.b) {
            return (p.b) componentCallbacks2D;
        }
        try {
            return (p.b) Class.forName(context.getApplicationContext().getResources().getString(ap.a.f1128a)).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Resources.NotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e2) {
            ai.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from resources", e2);
            return null;
        }
    }

    private static Application d(Context context) {
        for (Context applicationContext = context.getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                return (Application) applicationContext;
            }
        }
        return null;
    }

    private static com.google.a.a.a.a<o> e() {
        final o oVar = f1232b;
        if (oVar == null) {
            return androidx.camera.a.a.a.b.e.a((Throwable) new IllegalStateException("Must call CameraX.initialize() first"));
        }
        return androidx.camera.a.a.a.b.e.a(e, new androidx.a.a.c.a() { // from class: androidx.camera.a.-$$Lambda$o$vnrISH7ftQfIYCMKm4N1DqGZmtw
            @Override // androidx.a.a.c.a
            public final Object apply(Object obj) {
                return o.a(this.f$0, (Void) obj);
            }
        }, androidx.camera.a.a.a.a.a.c());
    }

    public androidx.camera.a.a.m b() {
        androidx.camera.a.a.m mVar = this.m;
        if (mVar != null) {
            return mVar;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public androidx.camera.a.a.q c() {
        return this.f1234c;
    }

    public bd d() {
        bd bdVar = this.n;
        if (bdVar != null) {
            return bdVar;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    private com.google.a.a.a.a<Void> e(final Context context) {
        com.google.a.a.a.a<Void> aVarA;
        synchronized (this.g) {
            androidx.core.f.f.a(this.p == a.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.p = a.INITIALIZING;
            aVarA = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.-$$Lambda$o$kcI-Enres5bMKIYhlJ4idzmgHrc
                @Override // androidx.c.a.b.c
                public final Object attachCompleter(b.a aVar) {
                    return this.f$0.a(context, aVar);
                }
            });
        }
        return aVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(Context context, b.a aVar) throws Exception {
        a(this.i, SystemClock.elapsedRealtime(), context, (b.a<Void>) aVar);
        return "CameraX initInternal";
    }

    private void a(final Executor executor, final long j, final Context context, final b.a<Void> aVar) {
        executor.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$o$6A1CLe8cVphHx5bjTDxxr73nJzc
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(context, executor, aVar, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context, final Executor executor, final b.a aVar, final long j) {
        try {
            Application applicationD = d(context);
            this.o = applicationD;
            if (applicationD == null) {
                this.o = context.getApplicationContext();
            }
            n.a aVarA = this.h.a((n.a) null);
            if (aVarA == null) {
                throw new ah(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
            }
            this.l = aVarA.newInstance(this.o, androidx.camera.a.a.s.a(this.i, this.j), this.h.a((m) null));
            m.a aVarA2 = this.h.a((m.a) null);
            if (aVarA2 == null) {
                throw new ah(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
            }
            this.m = aVarA2.newInstance(this.o, this.l.c(), this.l.a());
            bd.b bVarA = this.h.a((bd.b) null);
            if (bVarA == null) {
                throw new ah(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
            }
            this.n = bVarA.newInstance(this.o);
            if (executor instanceof j) {
                ((j) executor).a(this.l);
            }
            this.f1234c.a(this.l);
            if (androidx.camera.a.b.a.a.a.a(androidx.camera.a.b.a.a.d.class) != null) {
                androidx.camera.a.a.t.a(this.o, this.f1234c);
            }
            f();
            aVar.a((Object) null);
        } catch (t.a | ah | RuntimeException e2) {
            if (SystemClock.elapsedRealtime() - j < 2500) {
                ai.c("CameraX", "Retry init. Start time " + j + " current time " + SystemClock.elapsedRealtime(), e2);
                androidx.core.c.d.a(this.j, new Runnable() { // from class: androidx.camera.a.-$$Lambda$o$xlinpd5Yn33NKgwacWrQ7YBK8qA
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(executor, j, aVar);
                    }
                }, "retry_token", 500L);
                return;
            }
            f();
            if (e2 instanceof t.a) {
                ai.d("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                aVar.a((Object) null);
            } else if (e2 instanceof ah) {
                aVar.a(e2);
            } else {
                aVar.a((Throwable) new ah(e2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Executor executor, long j, b.a aVar) {
        a(executor, j, this.o, (b.a<Void>) aVar);
    }

    private void f() {
        synchronized (this.g) {
            this.p = a.INITIALIZED;
        }
    }

    private com.google.a.a.a.a<Void> g() {
        synchronized (this.g) {
            this.j.removeCallbacksAndMessages("retry_token");
            int i = AnonymousClass2.f1237a[this.p.ordinal()];
            if (i == 1) {
                this.p = a.SHUTDOWN;
                return androidx.camera.a.a.a.b.e.a((Object) null);
            }
            if (i == 2) {
                throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
            }
            if (i == 3) {
                this.p = a.SHUTDOWN;
                this.q = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.-$$Lambda$o$VRnTsqq7FkGDXRHsrnoxAQK1_IY
                    @Override // androidx.c.a.b.c
                    public final Object attachCompleter(b.a aVar) {
                        return this.f$0.a(aVar);
                    }
                });
            }
            return this.q;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.a.o$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1237a;

        static {
            int[] iArr = new int[a.values().length];
            f1237a = iArr;
            try {
                iArr[a.UNINITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1237a[a.INITIALIZING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1237a[a.INITIALIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1237a[a.SHUTDOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(final b.a aVar) throws Exception {
        this.f1234c.a().a(new Runnable() { // from class: androidx.camera.a.-$$Lambda$o$rKTe9Ti0uorzFjKEaeT6nSJdUAw
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(aVar);
            }
        }, this.i);
        return "CameraX shutdownInternal";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(b.a aVar) {
        if (this.k != null) {
            Executor executor = this.i;
            if (executor instanceof j) {
                ((j) executor).a();
            }
            this.k.quit();
            aVar.a((Object) null);
        }
    }
}
