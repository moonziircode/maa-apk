package androidx.camera.camera2.b.a.b;

import android.os.Build;
import androidx.camera.a.a.as;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class j implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f1418a = Arrays.asList("NEXUS 4");

    public int b() {
        return 2;
    }

    static boolean a() {
        return "GOOGLE".equals(Build.BRAND.toUpperCase()) && Build.VERSION.SDK_INT < 23 && f1418a.contains(Build.MODEL.toUpperCase());
    }
}
