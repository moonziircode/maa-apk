package androidx.camera.camera2.b.a.b;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i implements androidx.camera.a.b.a.a.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f1416a = new HashSet(Arrays.asList("heroqltevzw", "heroqltetmo"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<Integer> f1417b;

    static {
        HashSet hashSet = new HashSet();
        f1417b = hashSet;
        hashSet.add(1);
        if (Build.VERSION.SDK_INT >= 24) {
            hashSet.add(3);
        }
    }

    static boolean a(androidx.camera.camera2.b.a.e eVar) {
        return f1416a.contains(Build.DEVICE.toLowerCase(Locale.US)) && f1417b.contains(Integer.valueOf(((Integer) androidx.core.f.f.a((Integer) eVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL))).intValue()));
    }
}
