package androidx.camera.a.b.a.a;

import android.os.Build;
import androidx.camera.a.a.as;
import androidx.camera.a.a.v;
import androidx.camera.a.a.y;

/* JADX INFO: loaded from: classes.dex */
public final class c implements as {
    static boolean a() {
        return b() || c();
    }

    private static boolean b() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "SNE-LX1".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean c() {
        return "HONOR".equalsIgnoreCase(Build.BRAND) && "STK-LX1".equalsIgnoreCase(Build.MODEL);
    }

    public boolean a(y.a<?> aVar) {
        return aVar != v.f1069a;
    }
}
