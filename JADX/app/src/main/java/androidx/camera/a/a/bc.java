package androidx.camera.a.a;

import androidx.camera.a.a.av;
import androidx.camera.a.a.v;
import androidx.camera.a.a.y;
import androidx.camera.a.av;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface bc<T extends androidx.camera.a.av> extends ae, androidx.camera.a.b.f<T>, androidx.camera.a.b.h {
    public static final y.a<av> j = y.a.a("camerax.core.useCase.defaultSessionConfig", av.class);
    public static final y.a<v> k = y.a.a("camerax.core.useCase.defaultCaptureConfig", v.class);
    public static final y.a<av.d> c_ = y.a.a("camerax.core.useCase.sessionConfigUnpacker", av.d.class);
    public static final y.a<v.b> m = y.a.a("camerax.core.useCase.captureConfigUnpacker", v.b.class);
    public static final y.a<Integer> f_ = y.a.a("camerax.core.useCase.surfaceOccupancyPriority", Integer.TYPE);
    public static final y.a<androidx.camera.a.m> o = y.a.a("camerax.core.useCase.cameraSelector", androidx.camera.a.m.class);
    public static final y.a<androidx.core.f.a<Collection<androidx.camera.a.av>>> p = y.a.a("camerax.core.useCase.attachedUseCasesUpdateListener", androidx.core.f.a.class);

    public interface a<T extends androidx.camera.a.av, C extends bc<T>, B> extends androidx.camera.a.r<T> {
        C d();
    }

    av.d a(av.d dVar);

    av a(av avVar);

    v.b a(v.b bVar);

    v a(v vVar);

    androidx.camera.a.m a(androidx.camera.a.m mVar);

    androidx.core.f.a<Collection<androidx.camera.a.av>> a(androidx.core.f.a<Collection<androidx.camera.a.av>> aVar);

    int c(int i);

    /* JADX INFO: renamed from: androidx.camera.a.a.bc$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static av $default$a(bc _this, av avVar) {
            return (av) _this.a(bc.j, avVar);
        }

        public static v $default$a(bc _this, v vVar) {
            return (v) _this.a(bc.k, vVar);
        }

        public static av.d $default$a(bc _this, av.d dVar) {
            return (av.d) _this.a(bc.c_, dVar);
        }

        public static v.b $default$a(bc _this, v.b bVar) {
            return (v.b) _this.a(bc.m, bVar);
        }

        public static androidx.camera.a.m $default$a(bc _this, androidx.camera.a.m mVar) {
            return (androidx.camera.a.m) _this.a(bc.o, mVar);
        }

        public static androidx.core.f.a $default$a(bc _this, androidx.core.f.a aVar) {
            return (androidx.core.f.a) _this.a(bc.p, aVar);
        }
    }
}
