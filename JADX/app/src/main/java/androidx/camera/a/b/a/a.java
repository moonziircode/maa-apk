package androidx.camera.a.b.a;

import android.media.ImageWriter;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static ImageWriter a(Surface surface, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 26) {
            return b.a(surface, i, i2);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return c.a(surface, i, i2);
        }
        throw new RuntimeException("Unable to call newInstance(Surface, int, int) on API " + Build.VERSION.SDK_INT + ". Version 26 or higher required.");
    }
}
