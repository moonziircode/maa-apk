package androidx.camera.a.a;

import android.util.Log;
import android.view.Surface;
import androidx.c.a.b;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f1082a = androidx.camera.a.ai.a("DeferrableSurface");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicInteger f1083b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicInteger f1084c = new AtomicInteger(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f1085d = new Object();
    private int e = 0;
    private boolean f = false;
    private b.a<Void> g;
    private final com.google.a.a.a.a<Void> h;

    protected abstract com.google.a.a.a.a<Surface> a();

    public static final class b extends Exception {
        public b(String str) {
            super(str);
        }
    }

    public static final class a extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        z f1086a;

        public a(String str, z zVar) {
            super(str);
            this.f1086a = zVar;
        }

        public z a() {
            return this.f1086a;
        }
    }

    public z() {
        com.google.a.a.a.a<Void> aVarA = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.a.-$$Lambda$z$dFsZobFM1C1QCNzNANuPOBuMRK8
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return this.f$0.a(aVar);
            }
        });
        this.h = aVarA;
        if (androidx.camera.a.ai.a("DeferrableSurface")) {
            a("Surface created", f1084c.incrementAndGet(), f1083b.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            aVarA.a(new Runnable() { // from class: androidx.camera.a.a.-$$Lambda$z$aeqoN0yhYWrWCB5n1wPz5hy26ec
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(stackTraceString);
                }
            }, androidx.camera.a.a.a.a.a.c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(b.a aVar) throws Exception {
        synchronized (this.f1085d) {
            this.g = aVar;
        }
        return "DeferrableSurface-termination(" + this + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        try {
            this.h.get();
            a("Surface terminated", f1084c.decrementAndGet(), f1083b.get());
        } catch (Exception e) {
            androidx.camera.a.ai.d("DeferrableSurface", "Unexpected surface termination for " + this + "\nStack Trace:\n" + str);
            synchronized (this.f1085d) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", this, Boolean.valueOf(this.f), Integer.valueOf(this.e)), e);
            }
        }
    }

    private void a(String str, int i, int i2) {
        if (!f1082a && androidx.camera.a.ai.a("DeferrableSurface")) {
            androidx.camera.a.ai.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        androidx.camera.a.ai.a("DeferrableSurface", str + "[total_surfaces=" + i + ", used_surfaces=" + i2 + "](" + this + "}");
    }

    public final com.google.a.a.a.a<Surface> c() {
        synchronized (this.f1085d) {
            if (this.f) {
                return androidx.camera.a.a.a.b.e.a((Throwable) new a("DeferrableSurface already closed.", this));
            }
            return a();
        }
    }

    public com.google.a.a.a.a<Void> d() {
        return androidx.camera.a.a.a.b.e.a((com.google.a.a.a.a) this.h);
    }

    public void e() throws a {
        synchronized (this.f1085d) {
            int i = this.e;
            if (i == 0 && this.f) {
                throw new a("Cannot begin use on a closed surface.", this);
            }
            this.e = i + 1;
            if (androidx.camera.a.ai.a("DeferrableSurface")) {
                if (this.e == 1) {
                    a("New surface in use", f1084c.get(), f1083b.incrementAndGet());
                }
                androidx.camera.a.ai.a("DeferrableSurface", "use count+1, useCount=" + this.e + " " + this);
            }
        }
    }

    public final void f() {
        b.a<Void> aVar;
        synchronized (this.f1085d) {
            if (this.f) {
                aVar = null;
            } else {
                this.f = true;
                if (this.e == 0) {
                    aVar = this.g;
                    this.g = null;
                } else {
                    aVar = null;
                }
                if (androidx.camera.a.ai.a("DeferrableSurface")) {
                    androidx.camera.a.ai.a("DeferrableSurface", "surface closed,  useCount=" + this.e + " closed=true " + this);
                }
            }
        }
        if (aVar != null) {
            aVar.a((Void) null);
        }
    }

    public void g() {
        b.a<Void> aVar;
        synchronized (this.f1085d) {
            int i = this.e;
            if (i == 0) {
                throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
            }
            int i2 = i - 1;
            this.e = i2;
            if (i2 == 0 && this.f) {
                aVar = this.g;
                this.g = null;
            } else {
                aVar = null;
            }
            if (androidx.camera.a.ai.a("DeferrableSurface")) {
                androidx.camera.a.ai.a("DeferrableSurface", "use count-1,  useCount=" + this.e + " closed=" + this.f + " " + this);
                if (this.e == 0) {
                    a("Surface no longer in use", f1084c.get(), f1083b.decrementAndGet());
                }
            }
        }
        if (aVar != null) {
            aVar.a((Void) null);
        }
    }
}
