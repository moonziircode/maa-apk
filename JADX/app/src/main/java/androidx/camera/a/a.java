package androidx.camera.a;

import android.graphics.Rect;
import android.media.Image;
import androidx.camera.a.a.ba;
import androidx.camera.a.ac;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class a implements ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Image f837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0021a[] f838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ab f839c;

    a(Image image) {
        this.f837a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f838b = new C0021a[planes.length];
            for (int i = 0; i < planes.length; i++) {
                this.f838b[i] = new C0021a(planes[i]);
            }
        } else {
            this.f838b = new C0021a[0];
        }
        this.f839c = ag.a(ba.b(), image.getTimestamp(), 0);
    }

    @Override // androidx.camera.a.ac, java.lang.AutoCloseable
    public synchronized void close() {
        this.f837a.close();
    }

    @Override // androidx.camera.a.ac
    public synchronized Rect a() {
        return this.f837a.getCropRect();
    }

    @Override // androidx.camera.a.ac
    public synchronized void a(Rect rect) {
        this.f837a.setCropRect(rect);
    }

    @Override // androidx.camera.a.ac
    public synchronized int b() {
        return this.f837a.getFormat();
    }

    @Override // androidx.camera.a.ac
    public synchronized int c() {
        return this.f837a.getHeight();
    }

    @Override // androidx.camera.a.ac
    public synchronized int d() {
        return this.f837a.getWidth();
    }

    @Override // androidx.camera.a.ac
    public synchronized ac.a[] e() {
        return this.f838b;
    }

    /* JADX INFO: renamed from: androidx.camera.a.a$a, reason: collision with other inner class name */
    private static final class C0021a implements ac.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Image.Plane f840a;

        C0021a(Image.Plane plane) {
            this.f840a = plane;
        }

        @Override // androidx.camera.a.ac.a
        public synchronized int a() {
            return this.f840a.getRowStride();
        }

        @Override // androidx.camera.a.ac.a
        public synchronized int b() {
            return this.f840a.getPixelStride();
        }

        @Override // androidx.camera.a.ac.a
        public synchronized ByteBuffer c() {
            return this.f840a.getBuffer();
        }
    }

    @Override // androidx.camera.a.ac
    public ab f() {
        return this.f839c;
    }

    @Override // androidx.camera.a.ac
    public synchronized Image g() {
        return this.f837a;
    }
}
