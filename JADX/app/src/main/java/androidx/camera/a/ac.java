package androidx.camera.a;

import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface ac extends AutoCloseable {

    public interface a {
        int a();

        int b();

        ByteBuffer c();
    }

    Rect a();

    void a(Rect rect);

    int b();

    int c();

    @Override // java.lang.AutoCloseable
    void close();

    int d();

    a[] e();

    ab f();

    Image g();
}
