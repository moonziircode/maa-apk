package androidx.core.app;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Method f1875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static boolean f1876b;

        public static IBinder a(Bundle bundle, String str) {
            if (!f1876b) {
                try {
                    Method method = Bundle.class.getMethod("getIBinder", String.class);
                    f1875a = method;
                    method.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i("BundleCompatBaseImpl", "Failed to retrieve getIBinder method", e);
                }
                f1876b = true;
            }
            Method method2 = f1875a;
            if (method2 != null) {
                try {
                    return (IBinder) method2.invoke(bundle, str);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
                    Log.i("BundleCompatBaseImpl", "Failed to invoke getIBinder via reflection", e2);
                    f1875a = null;
                }
            }
            return null;
        }
    }

    public static IBinder a(Bundle bundle, String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            return bundle.getBinder(str);
        }
        return a.a(bundle, str);
    }
}
