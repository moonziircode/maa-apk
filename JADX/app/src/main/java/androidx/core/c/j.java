package androidx.core.c;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f1925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f1926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f1927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f1928d;
    private static Method e;

    static {
        if (Build.VERSION.SDK_INT < 18 || Build.VERSION.SDK_INT >= 29) {
            return;
        }
        try {
            f1925a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
            f1926b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            f1927c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            f1928d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            e = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
        } catch (Exception e2) {
            Log.i("TraceCompat", "Unable to initialize via reflection.", e2);
        }
    }

    public static void a(String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.beginSection(str);
        }
    }

    public static void a() {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.endSection();
        }
    }
}
