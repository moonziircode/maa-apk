package androidx.camera.camera2.b.a.b;

import android.os.Build;
import androidx.camera.a.a.as;

/* JADX INFO: loaded from: classes.dex */
public class h implements as {
    static boolean a() {
        return (b() || c()) && Build.VERSION.SDK_INT >= 26;
    }

    private static boolean b() {
        return "Google".equals(Build.MANUFACTURER) && "Pixel 2".equals(Build.MODEL);
    }

    private static boolean c() {
        return "Google".equals(Build.MANUFACTURER) && "Pixel 3".equals(Build.MODEL);
    }
}
