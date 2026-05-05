package androidx.camera.a;

import android.os.Handler;
import androidx.camera.a.a.bd;
import androidx.camera.a.a.m;
import androidx.camera.a.a.n;
import androidx.camera.a.a.y;
import androidx.camera.a.b.f;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class p implements androidx.camera.a.b.f<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final y.a<n.a> f1242a = y.a.a("camerax.core.appConfig.cameraFactoryProvider", n.a.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final y.a<m.a> f1243b = y.a.a("camerax.core.appConfig.deviceSurfaceManagerProvider", m.a.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final y.a<bd.b> f1244c = y.a.a("camerax.core.appConfig.useCaseConfigFactoryProvider", bd.b.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final y.a<Executor> f1245d = y.a.a("camerax.core.appConfig.cameraExecutor", Executor.class);
    static final y.a<Handler> e = y.a.a("camerax.core.appConfig.schedulerHandler", Handler.class);
    static final y.a<Integer> f = y.a.a("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);
    static final y.a<m> g = y.a.a("camerax.core.appConfig.availableCamerasLimiter", m.class);
    private final androidx.camera.a.a.aq h;

    public interface b {
        p getCameraXConfig();
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ Object a(y.a aVar, y.c cVar) {
        return b_().a(aVar, cVar);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ Object a(y.a aVar, Object obj) {
        return b_().a((y.a<Object>) aVar, obj);
    }

    @Override // androidx.camera.a.b.f
    public /* synthetic */ String a(String str) {
        return f.CC.$default$a(this, str);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ void a(String str, y.b bVar) {
        b_().a(str, bVar);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ boolean a(y.a aVar) {
        return b_().a(aVar);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ Object b(y.a aVar) {
        return b_().b(aVar);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ y.c c(y.a aVar) {
        return b_().c(aVar);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ Set c() {
        return b_().c();
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ Set d(y.a aVar) {
        return b_().d(aVar);
    }

    p(androidx.camera.a.a.aq aqVar) {
        this.h = aqVar;
    }

    public n.a a(n.a aVar) {
        return (n.a) this.h.a(f1242a, aVar);
    }

    public m.a a(m.a aVar) {
        return (m.a) this.h.a(f1243b, aVar);
    }

    public bd.b a(bd.b bVar) {
        return (bd.b) this.h.a(f1244c, bVar);
    }

    public Executor a(Executor executor) {
        return (Executor) this.h.a(f1245d, executor);
    }

    public Handler a(Handler handler) {
        return (Handler) this.h.a(e, handler);
    }

    public m a(m mVar) {
        return (m) this.h.a(g, mVar);
    }

    @Override // androidx.camera.a.a.au
    public androidx.camera.a.a.y b_() {
        return this.h;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.a.a.an f1246a;

        public a() {
            this(androidx.camera.a.a.an.a());
        }

        private a(androidx.camera.a.a.an anVar) {
            this.f1246a = anVar;
            Class cls = (Class) anVar.a(androidx.camera.a.b.f.q, (Object) null);
            if (cls != null && !cls.equals(o.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            a(o.class);
        }

        public a a(n.a aVar) {
            b().b(p.f1242a, aVar);
            return this;
        }

        public a a(m.a aVar) {
            b().b(p.f1243b, aVar);
            return this;
        }

        public a a(bd.b bVar) {
            b().b(p.f1244c, bVar);
            return this;
        }

        private androidx.camera.a.a.am b() {
            return this.f1246a;
        }

        public p a() {
            return new p(androidx.camera.a.a.aq.b(this.f1246a));
        }

        public a a(Class<o> cls) {
            b().b(androidx.camera.a.b.f.q, cls);
            if (b().a(androidx.camera.a.b.f.a_, (Object) null) == null) {
                a(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a a(String str) {
            b().b(androidx.camera.a.b.f.a_, str);
            return this;
        }
    }
}
