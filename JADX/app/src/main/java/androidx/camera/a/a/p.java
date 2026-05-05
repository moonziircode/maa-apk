package androidx.camera.a.a;

import androidx.camera.a.av;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface p extends av.c, androidx.camera.a.g {
    void a(Collection<androidx.camera.a.av> collection);

    void b(Collection<androidx.camera.a.av> collection);

    com.google.a.a.a.a<Void> c();

    ap<a> d();

    o e();

    l i();

    @Override // androidx.camera.a.g
    androidx.camera.a.i j();

    @Override // androidx.camera.a.g
    androidx.camera.a.l k();

    public enum a {
        PENDING_OPEN(false),
        OPENING(true),
        OPEN(true),
        CLOSING(true),
        CLOSED(false),
        RELEASING(true),
        RELEASED(false);

        private final boolean h;

        a(boolean z) {
            this.h = z;
        }

        boolean a() {
            return this.h;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.a.a.p$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
    }
}
