package androidx.camera.a;

import android.util.Size;
import androidx.camera.a.a.af;
import androidx.camera.a.a.av;
import androidx.camera.a.a.bc;
import androidx.camera.a.a.bd;
import androidx.camera.a.a.y;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class v extends av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f1259a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final w f1260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f1261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f1262d;
    private androidx.camera.a.a.z e;

    public interface a {
        void analyze(ac acVar);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    v(androidx.camera.a.a.ab abVar) {
        super(abVar);
        this.f1261c = new Object();
        if (((androidx.camera.a.a.ab) p()).a(0) == 1) {
            this.f1260b = new x();
        } else {
            this.f1260b = new y(abVar.a(androidx.camera.a.a.a.a.a.d()));
        }
    }

    av.b a(final String str, final androidx.camera.a.a.ab abVar, final Size size) {
        aq aqVar;
        androidx.camera.a.a.a.j.b();
        Executor executor = (Executor) androidx.core.f.f.a(abVar.a(androidx.camera.a.a.a.a.a.d()));
        int iC = b() == 1 ? c() : 4;
        if (abVar.b() != null) {
            aqVar = new aq(abVar.b().a(size.getWidth(), size.getHeight(), v(), iC, 0L));
        } else {
            aqVar = new aq(ae.a(size.getWidth(), size.getHeight(), v(), iC));
        }
        w();
        aqVar.a(this.f1260b, executor);
        av.b bVarA = av.b.a((bc<?>) abVar);
        androidx.camera.a.a.z zVar = this.e;
        if (zVar != null) {
            zVar.f();
        }
        androidx.camera.a.a.ai aiVar = new androidx.camera.a.a.ai(aqVar.g());
        this.e = aiVar;
        com.google.a.a.a.a<Void> aVarD = aiVar.d();
        Objects.requireNonNull(aqVar);
        aVarD.a(new $$Lambda$kV6ZQ9LatC_i3tIa0O5i4uh8ag(aqVar), androidx.camera.a.a.a.a.a.a());
        bVarA.a(this.e);
        bVarA.a(new av.c() { // from class: androidx.camera.a.-$$Lambda$v$wd4SqDh7ahuE-WgXgaWfiKGYikg
            @Override // androidx.camera.a.a.av.c
            public final void onError(androidx.camera.a.a.av avVar, av.e eVar) {
                this.f$0.a(str, abVar, size, avVar, eVar);
            }
        });
        return bVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, androidx.camera.a.a.ab abVar, Size size, androidx.camera.a.a.av avVar, av.e eVar) {
        a();
        this.f1260b.a();
        if (a(str)) {
            a(a(str, abVar, size).b());
            l();
        }
    }

    void a() {
        androidx.camera.a.a.a.j.b();
        androidx.camera.a.a.z zVar = this.e;
        if (zVar != null) {
            zVar.f();
            this.e = null;
        }
    }

    public void a(Executor executor, final a aVar) {
        synchronized (this.f1261c) {
            this.f1260b.a(executor, new a() { // from class: androidx.camera.a.-$$Lambda$v$XSIL3WaO23NCX5YM8f4gWJ7T7zA
                @Override // androidx.camera.a.v.a
                public final void analyze(ac acVar) {
                    this.f$0.a(aVar, acVar);
                }
            });
            if (this.f1262d == null) {
                i();
            }
            this.f1262d = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(a aVar, ac acVar) {
        if (u() != null) {
            acVar.a(u());
        }
        aVar.analyze(acVar);
    }

    public int b() {
        return ((androidx.camera.a.a.ab) p()).a(0);
    }

    public int c() {
        return ((androidx.camera.a.a.ab) p()).b(6);
    }

    public String toString() {
        return "ImageAnalysis:" + o();
    }

    @Override // androidx.camera.a.av
    public void d() {
        a();
        this.f1260b.c();
    }

    @Override // androidx.camera.a.av
    public bc<?> a(boolean z, bd bdVar) {
        androidx.camera.a.a.y yVarA = bdVar.a(bd.a.IMAGE_ANALYSIS);
        if (z) {
            yVarA = y.CC.a(yVarA, f1259a.a());
        }
        if (yVarA == null) {
            return null;
        }
        return a(yVarA).d();
    }

    @Override // androidx.camera.a.av
    public void e() {
        this.f1260b.b();
    }

    @Override // androidx.camera.a.av
    public bc.a<?, ?, ?> a(androidx.camera.a.a.y yVar) {
        return c.a(yVar);
    }

    @Override // androidx.camera.a.av
    protected Size a(Size size) {
        a(a(n(), (androidx.camera.a.a.ab) p(), size).b());
        return size;
    }

    private void w() {
        androidx.camera.a.a.p pVarQ = q();
        if (pVarQ != null) {
            this.f1260b.a(a(pVarQ));
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Size f1264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Size f1265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final androidx.camera.a.a.ab f1266c;

        static {
            Size size = new Size(640, 480);
            f1264a = size;
            Size size2 = new Size(1920, 1080);
            f1265b = size2;
            f1266c = new c().b(size).c(size2).c(1).a(0).d();
        }

        public androidx.camera.a.a.ab a() {
            return f1266c;
        }
    }

    public static final class c implements af.a<c>, bc.a<v, androidx.camera.a.a.ab, c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.a.a.an f1263a;

        public c() {
            this(androidx.camera.a.a.an.a());
        }

        private c(androidx.camera.a.a.an anVar) {
            this.f1263a = anVar;
            Class cls = (Class) anVar.a(androidx.camera.a.b.f.q, (Object) null);
            if (cls != null && !cls.equals(v.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            a(v.class);
        }

        static c a(androidx.camera.a.a.y yVar) {
            return new c(androidx.camera.a.a.an.a(yVar));
        }

        @Override // androidx.camera.a.r
        public androidx.camera.a.a.am a() {
            return this.f1263a;
        }

        @Override // androidx.camera.a.a.bc.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.camera.a.a.ab d() {
            return new androidx.camera.a.a.ab(androidx.camera.a.a.aq.b(this.f1263a));
        }

        public v c() {
            if (a().a(androidx.camera.a.a.af.h_, (Object) null) != null && a().a(androidx.camera.a.a.af.j_, (Object) null) != null) {
                throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
            }
            return new v(d());
        }

        public c a(Class<v> cls) {
            a().b(bc.q, cls);
            if (a().a(bc.a_, (Object) null) == null) {
                a(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public c a(String str) {
            a().b(bc.a_, str);
            return this;
        }

        public c a(int i) {
            a().b(androidx.camera.a.a.af.h_, Integer.valueOf(i));
            return this;
        }

        @Override // androidx.camera.a.a.af.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c d(int i) {
            a().b(androidx.camera.a.a.af.i_, Integer.valueOf(i));
            return this;
        }

        @Override // androidx.camera.a.a.af.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c d(Size size) {
            a().b(androidx.camera.a.a.af.j_, size);
            return this;
        }

        public c b(Size size) {
            a().b(androidx.camera.a.a.af.l, size);
            return this;
        }

        public c c(Size size) {
            a().b(androidx.camera.a.a.af.k_, size);
            return this;
        }

        public c c(int i) {
            a().b(bc.f_, Integer.valueOf(i));
            return this;
        }
    }
}
