package com.a.a;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f3655a = "Volley";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f3656b = Log.isLoggable("Volley", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3657c = v.class.getName();

    public static void a(String str, Object... objArr) {
        if (f3656b) {
            Log.v(f3655a, e(str, objArr));
        }
    }

    public static void b(String str, Object... objArr) {
        Log.d(f3655a, e(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        Log.e(f3655a, e(str, objArr));
    }

    public static void a(Throwable th, String str, Object... objArr) {
        Log.e(f3655a, e(str, objArr), th);
    }

    public static void d(String str, Object... objArr) {
        Log.wtf(f3655a, e(str, objArr));
    }

    private static String e(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i = 2;
        while (true) {
            if (i >= stackTrace.length) {
                str2 = "<unknown>";
                break;
            }
            if (!stackTrace[i].getClassName().equals(f3657c)) {
                String className = stackTrace[i].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                str2 = strSubstring.substring(strSubstring.lastIndexOf(36) + 1) + "." + stackTrace[i].getMethodName();
                break;
            }
            i++;
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final boolean f3658a = v.f3656b;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<C0088a> f3659b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f3660c = false;

        a() {
        }

        /* JADX INFO: renamed from: com.a.a.v$a$a, reason: collision with other inner class name */
        private static class C0088a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f3661a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final long f3662b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final long f3663c;

            public C0088a(String str, long j, long j2) {
                this.f3661a = str;
                this.f3662b = j;
                this.f3663c = j2;
            }
        }

        public synchronized void a(String str, long j) {
            if (this.f3660c) {
                throw new IllegalStateException("Marker added to finished log");
            }
            this.f3659b.add(new C0088a(str, j, SystemClock.elapsedRealtime()));
        }

        public synchronized void a(String str) {
            this.f3660c = true;
            long jA = a();
            if (jA <= 0) {
                return;
            }
            long j = this.f3659b.get(0).f3663c;
            v.b("(%-4d ms) %s", Long.valueOf(jA), str);
            for (C0088a c0088a : this.f3659b) {
                long j2 = c0088a.f3663c;
                v.b("(+%-4d) [%2d] %s", Long.valueOf(j2 - j), Long.valueOf(c0088a.f3662b), c0088a.f3661a);
                j = j2;
            }
        }

        protected void finalize() throws Throwable {
            if (this.f3660c) {
                return;
            }
            a("Request on the loose");
            v.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }

        private long a() {
            if (this.f3659b.size() == 0) {
                return 0L;
            }
            return this.f3659b.get(r2.size() - 1).f3663c - this.f3659b.get(0).f3663c;
        }
    }
}
