package androidx.camera.view;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.a.au;

/* JADX INFO: loaded from: classes.dex */
abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Size f1658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    FrameLayout f1659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f1660c;

    interface a {
        void onSurfaceNotInUse();
    }

    abstract void a();

    abstract void a(au auVar, a aVar);

    abstract View b();

    abstract void e();

    abstract void f();

    abstract com.google.a.a.a.a<Void> g();

    abstract Bitmap i();

    f(FrameLayout frameLayout, e eVar) {
        this.f1659b = frameLayout;
        this.f1660c = eVar;
    }

    void c() {
        View viewB = b();
        if (viewB == null) {
            return;
        }
        this.f1660c.a(new Size(this.f1659b.getWidth(), this.f1659b.getHeight()), this.f1659b.getLayoutDirection(), viewB);
    }

    void d() {
        c();
    }

    Bitmap h() {
        Bitmap bitmapI = i();
        if (bitmapI == null) {
            return null;
        }
        return this.f1660c.a(bitmapI, new Size(this.f1659b.getWidth(), this.f1659b.getHeight()), this.f1659b.getLayoutDirection());
    }
}
