package androidx.camera.a.a;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    public static final class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<e> f1023a;

        @Override // androidx.camera.a.a.e
        public void a(i iVar) {
            Iterator<e> it = this.f1023a.iterator();
            while (it.hasNext()) {
                it.next().a(iVar);
            }
        }

        @Override // androidx.camera.a.a.e
        public void a(g gVar) {
            Iterator<e> it = this.f1023a.iterator();
            while (it.hasNext()) {
                it.next().a(gVar);
            }
        }

        @Override // androidx.camera.a.a.e
        public void a() {
            Iterator<e> it = this.f1023a.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }

        public List<e> b() {
            return this.f1023a;
        }
    }
}
