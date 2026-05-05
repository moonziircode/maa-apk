package androidx.camera.a.a;

import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public abstract class az {
    public abstract Size a();

    public abstract Size b();

    public abstract Size c();

    az() {
    }

    public static az a(Size size, Size size2, Size size3) {
        return new d(size, size2, size3);
    }
}
