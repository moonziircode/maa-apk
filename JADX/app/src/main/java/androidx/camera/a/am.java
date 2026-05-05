package androidx.camera.a;

import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import androidx.camera.a.a.af;
import androidx.camera.a.a.av;
import androidx.camera.a.a.bc;
import androidx.camera.a.a.bd;
import androidx.camera.a.a.x;
import androidx.camera.a.a.y;
import androidx.camera.a.au;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class am extends av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f1108a = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Executor f1109c = androidx.camera.a.a.a.a.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    au f1110b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f1111d;
    private Executor e;
    private androidx.camera.a.a.z f;
    private boolean g;
    private Size h;

    public interface c {
        void a(au auVar);
    }

    am(androidx.camera.a.a.ar arVar) {
        super(arVar);
        this.e = f1109c;
        this.g = false;
    }

    av.b a(final String str, final androidx.camera.a.a.ar arVar, final Size size) {
        androidx.camera.a.a.a.j.b();
        av.b bVarA = av.b.a((bc<?>) arVar);
        androidx.camera.a.a.w wVarA = arVar.a((androidx.camera.a.a.w) null);
        androidx.camera.a.a.z zVar = this.f;
        if (zVar != null) {
            zVar.f();
        }
        au auVar = new au(size, q(), wVarA != null);
        this.f1110b = auVar;
        if (w()) {
            c();
        } else {
            this.g = true;
        }
        if (wVarA != null) {
            x.a aVar = new x.a();
            final HandlerThread handlerThread = new HandlerThread("CameraX-preview_processing");
            handlerThread.start();
            String string = Integer.toString(aVar.hashCode());
            ao aoVar = new ao(size.getWidth(), size.getHeight(), arVar.d(), new Handler(handlerThread.getLooper()), aVar, wVarA, auVar.a(), string);
            bVarA.b(aoVar.b());
            aoVar.d().a(new Runnable() { // from class: androidx.camera.a.-$$Lambda$9fivo9ldn_tYa06As_pqQ23Mr10
                @Override // java.lang.Runnable
                public final void run() {
                    handlerThread.quitSafely();
                }
            }, androidx.camera.a.a.a.a.a.c());
            this.f = aoVar;
            bVarA.a(string, Integer.valueOf(aVar.a()));
        } else {
            final androidx.camera.a.a.ad adVarA = arVar.a((androidx.camera.a.a.ad) null);
            if (adVarA != null) {
                bVarA.b(new androidx.camera.a.a.e() { // from class: androidx.camera.a.am.1
                    @Override // androidx.camera.a.a.e
                    public void a(androidx.camera.a.a.i iVar) {
                        super.a(iVar);
                        if (adVarA.a(new androidx.camera.a.b.b(iVar))) {
                            am.this.k();
                        }
                    }
                });
            }
            this.f = auVar.a();
        }
        bVarA.a(this.f);
        bVarA.a(new av.c() { // from class: androidx.camera.a.-$$Lambda$am$qekSPsNxNmOd7JfE6s4u-3Ynf6s
            @Override // androidx.camera.a.a.av.c
            public final void onError(androidx.camera.a.a.av avVar, av.e eVar) {
                this.f$0.a(str, arVar, size, avVar, eVar);
            }
        });
        return bVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, androidx.camera.a.a.ar arVar, Size size, androidx.camera.a.a.av avVar, av.e eVar) {
        if (a(str)) {
            a(a(str, arVar, size).b());
            l();
        }
    }

    public void a(int i) {
        if (b(i)) {
            c();
        }
    }

    private void c() {
        androidx.camera.a.a.p pVarQ = q();
        c cVar = this.f1111d;
        Rect rectC = c(this.h);
        au auVar = this.f1110b;
        if (pVarQ == null || cVar == null || rectC == null) {
            return;
        }
        auVar.a(au.c.a(rectC, a(pVarQ), a()));
    }

    private Rect c(Size size) {
        if (u() != null) {
            return u();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    public void a(Executor executor, c cVar) {
        androidx.camera.a.a.a.j.b();
        if (cVar == null) {
            this.f1111d = null;
            j();
            return;
        }
        this.f1111d = cVar;
        this.e = executor;
        i();
        if (this.g) {
            if (w()) {
                c();
                this.g = false;
                return;
            }
            return;
        }
        if (r() != null) {
            b(n(), (androidx.camera.a.a.ar) p(), r());
            l();
        }
    }

    private boolean w() {
        final au auVar = this.f1110b;
        final c cVar = this.f1111d;
        if (cVar == null || auVar == null) {
            return false;
        }
        this.e.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$am$rJw1mBII3B3OGVNKyyn_JagbZn8
            @Override // java.lang.Runnable
            public final void run() {
                cVar.a(auVar);
            }
        });
        return true;
    }

    public void a(c cVar) {
        a(f1109c, cVar);
    }

    private void b(String str, androidx.camera.a.a.ar arVar, Size size) {
        a(a(str, arVar, size).b());
    }

    public int a() {
        return g();
    }

    public String toString() {
        return "Preview:" + o();
    }

    @Override // androidx.camera.a.av
    public bc<?> a(boolean z, bd bdVar) {
        androidx.camera.a.a.y yVarA = bdVar.a(bd.a.PREVIEW);
        if (z) {
            yVarA = y.CC.a(yVarA, f1108a.a());
        }
        if (yVarA == null) {
            return null;
        }
        return a(yVarA).d();
    }

    @Override // androidx.camera.a.av
    bc<?> a(androidx.camera.a.a.o oVar, bc.a<?, ?, ?> aVar) {
        if (aVar.a().a(androidx.camera.a.a.ar.f975b, (Object) null) != null) {
            aVar.a().b(androidx.camera.a.a.ae.g_, 35);
        } else {
            aVar.a().b(androidx.camera.a.a.ae.g_, 34);
        }
        return aVar.d();
    }

    @Override // androidx.camera.a.av
    public bc.a<?, ?, ?> a(androidx.camera.a.a.y yVar) {
        return a.a(yVar);
    }

    @Override // androidx.camera.a.av
    public void d() {
        androidx.camera.a.a.z zVar = this.f;
        if (zVar != null) {
            zVar.f();
        }
        this.f1110b = null;
    }

    @Override // androidx.camera.a.av
    protected Size a(Size size) {
        this.h = size;
        b(n(), (androidx.camera.a.a.ar) p(), this.h);
        return size;
    }

    @Override // androidx.camera.a.av
    public void a(Rect rect) {
        super.a(rect);
        c();
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final androidx.camera.a.a.ar f1115a = new a().c(2).a(0).d();

        public androidx.camera.a.a.ar a() {
            return f1115a;
        }
    }

    public static final class a implements af.a<a>, bc.a<am, androidx.camera.a.a.ar, a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.a.a.an f1114a;

        public a() {
            this(androidx.camera.a.a.an.a());
        }

        private a(androidx.camera.a.a.an anVar) {
            this.f1114a = anVar;
            Class cls = (Class) anVar.a(androidx.camera.a.b.f.q, (Object) null);
            if (cls != null && !cls.equals(am.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            a(am.class);
        }

        static a a(androidx.camera.a.a.y yVar) {
            return new a(androidx.camera.a.a.an.a(yVar));
        }

        @Override // androidx.camera.a.r
        public androidx.camera.a.a.am a() {
            return this.f1114a;
        }

        @Override // androidx.camera.a.a.bc.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.camera.a.a.ar d() {
            return new androidx.camera.a.a.ar(androidx.camera.a.a.aq.b(this.f1114a));
        }

        public am c() {
            if (a().a(androidx.camera.a.a.ar.h_, (Object) null) != null && a().a(androidx.camera.a.a.ar.j_, (Object) null) != null) {
                throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
            }
            return new am(d());
        }

        public a a(Class<am> cls) {
            a().b(androidx.camera.a.a.ar.q, cls);
            if (a().a(androidx.camera.a.a.ar.a_, (Object) null) == null) {
                a(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a a(String str) {
            a().b(androidx.camera.a.a.ar.a_, str);
            return this;
        }

        public a a(int i) {
            a().b(androidx.camera.a.a.ar.h_, Integer.valueOf(i));
            return this;
        }

        @Override // androidx.camera.a.a.af.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a d(int i) {
            a().b(androidx.camera.a.a.ar.i_, Integer.valueOf(i));
            return this;
        }

        @Override // androidx.camera.a.a.af.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a d(Size size) {
            a().b(androidx.camera.a.a.af.j_, size);
            return this;
        }

        public a c(int i) {
            a().b(androidx.camera.a.a.ar.f_, Integer.valueOf(i));
            return this;
        }
    }
}
