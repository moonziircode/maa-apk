package androidx.camera.camera2.b.a.b;

import android.os.Build;
import androidx.camera.a.a.as;

/* JADX INFO: loaded from: classes.dex */
public class d implements as {
    static boolean a() {
        return "SAMSUNG".equals(Build.MANUFACTURER.toUpperCase()) && Build.MODEL.toUpperCase().startsWith("SM-A300");
    }
}
