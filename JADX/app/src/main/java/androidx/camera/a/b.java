package androidx.camera.a;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import androidx.camera.a.a.ah;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class b implements androidx.camera.a.a.ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageReader f1188a;

    b(ImageReader imageReader) {
        this.f1188a = imageReader;
    }

    @Override // androidx.camera.a.a.ah
    public synchronized ac a() {
        Image imageAcquireLatestImage;
        try {
            imageAcquireLatestImage = this.f1188a.acquireLatestImage();
        } catch (RuntimeException e) {
            if (!a(e)) {
                throw e;
            }
            imageAcquireLatestImage = null;
        }
        if (imageAcquireLatestImage == null) {
            return null;
        }
        return new a(imageAcquireLatestImage);
    }

    @Override // androidx.camera.a.a.ah
    public synchronized ac b() {
        Image imageAcquireNextImage;
        try {
            imageAcquireNextImage = this.f1188a.acquireNextImage();
        } catch (RuntimeException e) {
            if (!a(e)) {
                throw e;
            }
            imageAcquireNextImage = null;
        }
        if (imageAcquireNextImage == null) {
            return null;
        }
        return new a(imageAcquireNextImage);
    }

    private boolean a(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }

    @Override // androidx.camera.a.a.ah
    public synchronized void c() {
        this.f1188a.close();
    }

    @Override // androidx.camera.a.a.ah
    public synchronized int d() {
        return this.f1188a.getHeight();
    }

    @Override // androidx.camera.a.a.ah
    public synchronized int e() {
        return this.f1188a.getWidth();
    }

    @Override // androidx.camera.a.a.ah
    public synchronized int f() {
        return this.f1188a.getMaxImages();
    }

    @Override // androidx.camera.a.a.ah
    public synchronized Surface g() {
        return this.f1188a.getSurface();
    }

    @Override // androidx.camera.a.a.ah
    public synchronized void a(final ah.a aVar, final Executor executor) {
        this.f1188a.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.camera.a.-$$Lambda$b$qMnJzmul5yy2kxfiVTIsPmi7GoY
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                this.f$0.a(executor, aVar, imageReader);
            }
        }, androidx.camera.a.a.a.i.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ah.a aVar) {
        aVar.onImageAvailable(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Executor executor, final ah.a aVar, ImageReader imageReader) {
        executor.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$b$QjZnfI6U6T5cVts8BBbWjPkztPY
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(aVar);
            }
        });
    }

    @Override // androidx.camera.a.a.ah
    public synchronized void h() {
        this.f1188a.setOnImageAvailableListener(null, null);
    }
}
