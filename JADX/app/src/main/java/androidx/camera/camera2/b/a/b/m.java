package androidx.camera.camera2.b.a.b;

import android.os.Build;
import androidx.camera.a.a.as;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class m implements as {
    static boolean a() {
        return "SAMSUNG".equals(Build.MANUFACTURER.toUpperCase(Locale.US)) && Build.MODEL.toUpperCase(Locale.US).startsWith("SM-A716");
    }
}
