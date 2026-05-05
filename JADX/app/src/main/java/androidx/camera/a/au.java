package androidx.camera.a;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.c.a.b;
import androidx.camera.a.a.z;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.a.a.a.a<Surface> f1143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f1144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.camera.a.a.p f1146d;
    private final b.a<Surface> e;
    private final com.google.a.a.a.a<Void> f;
    private final b.a<Void> g;
    private final androidx.camera.a.a.z h;
    private c i;
    private d j;
    private Executor k;

    public interface d {
        void onTransformationInfoUpdate(c cVar);
    }

    public au(Size size, androidx.camera.a.a.p pVar, boolean z) {
        this.f1144b = size;
        this.f1146d = pVar;
        this.f1145c = z;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        final com.google.a.a.a.a aVarA = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.-$$Lambda$au$-G-Qao7QAJoQBZdZwtXXxknoDU4
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar) {
                return au.c(atomicReference, str, aVar);
            }
        });
        final b.a<Void> aVar = (b.a) androidx.core.f.f.a((b.a) atomicReference.get());
        this.g = aVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        com.google.a.a.a.a<Void> aVarA2 = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.-$$Lambda$au$L0L1jPLB5R6jE0jJKWarF5xs78U
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar2) {
                return au.b(atomicReference2, str, aVar2);
            }
        });
        this.f = aVarA2;
        androidx.camera.a.a.a.b.e.a(aVarA2, new androidx.camera.a.a.a.b.c<Void>() { // from class: androidx.camera.a.au.1
            @Override // androidx.camera.a.a.a.b.c
            public void a(Void r2) {
                androidx.core.f.f.b(aVar.a((Object) null));
            }

            @Override // androidx.camera.a.a.a.b.c
            public void a(Throwable th) {
                if (th instanceof a) {
                    androidx.core.f.f.b(aVarA.cancel(false));
                } else {
                    androidx.core.f.f.b(aVar.a((Object) null));
                }
            }
        }, androidx.camera.a.a.a.a.a.c());
        final b.a aVar2 = (b.a) androidx.core.f.f.a((b.a) atomicReference2.get());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        com.google.a.a.a.a<Surface> aVarA3 = androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.-$$Lambda$au$bVZfpjqosIHs2giFy4TTCw5T-Q0
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar3) {
                return au.a(atomicReference3, str, aVar3);
            }
        });
        this.f1143a = aVarA3;
        this.e = (b.a) androidx.core.f.f.a((b.a) atomicReference3.get());
        androidx.camera.a.a.z zVar = new androidx.camera.a.a.z() { // from class: androidx.camera.a.au.2
            @Override // androidx.camera.a.a.z
            protected com.google.a.a.a.a<Surface> a() {
                return au.this.f1143a;
            }
        };
        this.h = zVar;
        final com.google.a.a.a.a<Void> aVarD = zVar.d();
        androidx.camera.a.a.a.b.e.a(aVarA3, new androidx.camera.a.a.a.b.c<Surface>() { // from class: androidx.camera.a.au.3
            @Override // androidx.camera.a.a.a.b.c
            public void a(Surface surface) {
                androidx.camera.a.a.a.b.e.a(aVarD, aVar2);
            }

            @Override // androidx.camera.a.a.a.b.c
            public void a(Throwable th) {
                if (th instanceof CancellationException) {
                    androidx.core.f.f.b(aVar2.a((Throwable) new a(str + " cancelled.", th)));
                    return;
                }
                aVar2.a((Object) null);
            }
        }, androidx.camera.a.a.a.a.a.c());
        aVarD.a(new Runnable() { // from class: androidx.camera.a.-$$Lambda$au$Nbg0DgR0k30Ke4_M_etZoPVMcnM
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f();
            }
        }, androidx.camera.a.a.a.a.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object c(AtomicReference atomicReference, String str, b.a aVar) throws Exception {
        atomicReference.set(aVar);
        return str + "-cancellation";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object b(AtomicReference atomicReference, String str, b.a aVar) throws Exception {
        atomicReference.set(aVar);
        return str + "-status";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a(AtomicReference atomicReference, String str, b.a aVar) throws Exception {
        atomicReference.set(aVar);
        return str + "-Surface";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        this.f1143a.cancel(true);
    }

    public androidx.camera.a.a.z a() {
        return this.h;
    }

    public Size b() {
        return this.f1144b;
    }

    public androidx.camera.a.a.p c() {
        return this.f1146d;
    }

    public boolean d() {
        return this.f1145c;
    }

    public void a(final Surface surface, Executor executor, final androidx.core.f.a<b> aVar) {
        if (this.e.a(surface) || this.f1143a.isCancelled()) {
            androidx.camera.a.a.a.b.e.a(this.f, new androidx.camera.a.a.a.b.c<Void>() { // from class: androidx.camera.a.au.4
                @Override // androidx.camera.a.a.a.b.c
                public void a(Void r3) {
                    aVar.accept(b.a(0, surface));
                }

                @Override // androidx.camera.a.a.a.b.c
                public void a(Throwable th) {
                    androidx.core.f.f.a(th instanceof a, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th);
                    aVar.accept(b.a(1, surface));
                }
            }, executor);
            return;
        }
        androidx.core.f.f.b(this.f1143a.isDone());
        try {
            this.f1143a.get();
            executor.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$au$hRPCR09a2UtBYHshDceM__dbQec
                @Override // java.lang.Runnable
                public final void run() {
                    au.b(aVar, surface);
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$au$lvzZhYTX-cIGcoPhl0LsDViwH04
                @Override // java.lang.Runnable
                public final void run() {
                    au.a(aVar, surface);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(androidx.core.f.a aVar, Surface surface) {
        aVar.accept(b.a(3, surface));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(androidx.core.f.a aVar, Surface surface) {
        aVar.accept(b.a(4, surface));
    }

    public boolean e() {
        return this.e.a(new z.b("Surface request will not complete."));
    }

    public void a(Executor executor, Runnable runnable) {
        this.g.a(runnable, executor);
    }

    public void a(final c cVar) {
        this.i = cVar;
        final d dVar = this.j;
        if (dVar != null) {
            this.k.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$au$WJlwS8_mJeMqVxyU_M6LwP3-zm8
                @Override // java.lang.Runnable
                public final void run() {
                    dVar.onTransformationInfoUpdate(cVar);
                }
            });
        }
    }

    public void a(Executor executor, final d dVar) {
        this.j = dVar;
        this.k = executor;
        final c cVar = this.i;
        if (cVar != null) {
            executor.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$au$Lg22V0F0eBfN5B36y3RyASKc-Y8
                @Override // java.lang.Runnable
                public final void run() {
                    dVar.onTransformationInfoUpdate(cVar);
                }
            });
        }
    }

    private static final class a extends RuntimeException {
        a(String str, Throwable th) {
            super(str, th);
        }
    }

    public static abstract class b {
        public abstract int a();

        public abstract Surface b();

        static b a(int i, Surface surface) {
            return new e(i, surface);
        }

        b() {
        }
    }

    public static abstract class c {
        public abstract Rect a();

        public abstract int b();

        public abstract int c();

        public static c a(Rect rect, int i, int i2) {
            return new f(rect, i, i2);
        }

        c() {
        }
    }
}
