package androidx.camera.camera2.b.a.b;

import android.os.Build;
import androidx.camera.a.a.ar;
import androidx.camera.a.a.as;
import androidx.camera.a.a.y;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f1420a = Arrays.asList("SM-J710MN", "SM-T580");

    static boolean a() {
        return "SAMSUNG".equals(Build.BRAND.toUpperCase()) && f1420a.contains(Build.MODEL.toUpperCase());
    }

    public boolean a(y yVar) {
        return yVar instanceof ar;
    }
}
