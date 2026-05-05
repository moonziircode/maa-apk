package androidx.camera.a.a;

import android.graphics.Rect;
import androidx.camera.a.a.i;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface l extends androidx.camera.a.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f1052d = new l() { // from class: androidx.camera.a.a.l.1
        @Override // androidx.camera.a.a.l
        public void a(int i) {
        }

        @Override // androidx.camera.a.a.l
        public void a(y yVar) {
        }

        @Override // androidx.camera.a.a.l
        public void a(List<v> list) {
        }

        @Override // androidx.camera.a.a.l
        public void a(boolean z, boolean z2) {
        }

        @Override // androidx.camera.a.a.l
        public void f() {
        }

        @Override // androidx.camera.a.a.l
        public y g() {
            return null;
        }

        @Override // androidx.camera.a.a.l
        public com.google.a.a.a.a<i> h() {
            return androidx.camera.a.a.a.b.e.a(i.a.h());
        }

        @Override // androidx.camera.a.a.l
        public com.google.a.a.a.a<i> i() {
            return androidx.camera.a.a.a.b.e.a(i.a.h());
        }

        @Override // androidx.camera.a.a.l
        public Rect n() {
            return new Rect();
        }

        @Override // androidx.camera.a.i
        public com.google.a.a.a.a<androidx.camera.a.t> a(androidx.camera.a.s sVar) {
            return androidx.camera.a.a.a.b.e.a(androidx.camera.a.t.a());
        }

        @Override // androidx.camera.a.i
        public com.google.a.a.a.a<Void> a(float f) {
            return androidx.camera.a.a.a.b.e.a((Object) null);
        }
    };

    public interface b {
        void a(av avVar);

        void a(List<v> list);
    }

    void a(int i);

    void a(y yVar);

    void a(List<v> list);

    void a(boolean z, boolean z2);

    void f();

    y g();

    com.google.a.a.a.a<i> h();

    com.google.a.a.a.a<i> i();

    Rect n();

    public static final class a extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g f1053a;

        public a(g gVar) {
            this.f1053a = gVar;
        }
    }
}
