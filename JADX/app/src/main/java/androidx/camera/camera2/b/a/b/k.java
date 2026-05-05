package androidx.camera.camera2.b.a.b;

import android.os.Build;
import androidx.camera.a.a.as;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class k implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f1419a = new ArrayList(Arrays.asList("sunfish", "bramble", "redfin"));

    static boolean a() {
        return "Google".equals(Build.MANUFACTURER) && f1419a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
