package androidx.camera.a.a;

import androidx.camera.a.a.a.e;
import androidx.camera.a.a.h;

/* JADX INFO: loaded from: classes.dex */
public interface i {
    h.b a();

    void a(e.a aVar);

    h.c b();

    h.a c();

    h.d d();

    h.e e();

    long f();

    ba g();

    /* JADX INFO: renamed from: androidx.camera.a.a.i$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$a(i _this, e.a aVar) {
            aVar.a(_this.e());
        }
    }

    public static final class a implements i {
        @Override // androidx.camera.a.a.i
        public /* synthetic */ void a(e.a aVar) {
            CC.$default$a(this, aVar);
        }

        @Override // androidx.camera.a.a.i
        public long f() {
            return -1L;
        }

        public static i h() {
            return new a();
        }

        @Override // androidx.camera.a.a.i
        public h.b a() {
            return h.b.UNKNOWN;
        }

        @Override // androidx.camera.a.a.i
        public h.c b() {
            return h.c.UNKNOWN;
        }

        @Override // androidx.camera.a.a.i
        public h.a c() {
            return h.a.UNKNOWN;
        }

        @Override // androidx.camera.a.a.i
        public h.d d() {
            return h.d.UNKNOWN;
        }

        @Override // androidx.camera.a.a.i
        public h.e e() {
            return h.e.UNKNOWN;
        }

        @Override // androidx.camera.a.a.i
        public ba g() {
            return ba.b();
        }
    }
}
