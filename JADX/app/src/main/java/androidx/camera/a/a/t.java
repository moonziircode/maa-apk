package androidx.camera.a.a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    public static void a(Context context, q qVar) throws a {
        PackageManager packageManager = context.getPackageManager();
        androidx.camera.a.ai.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE);
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera")) {
                androidx.camera.a.m.f1227b.a(qVar.b());
            }
            if (packageManager.hasSystemFeature("android.hardware.camera.front")) {
                androidx.camera.a.m.f1226a.a(qVar.b());
            }
        } catch (IllegalArgumentException e) {
            androidx.camera.a.ai.d("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + qVar.b());
            throw new a("Expected camera missing from device.", e);
        }
    }

    public static class a extends Exception {
        public a(String str, Throwable th) {
            super(str, th);
        }
    }
}
