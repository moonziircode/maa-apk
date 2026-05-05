package com.google.b;

/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f9043a = a("libcore.io.Memory");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f9044b;

    static {
        f9044b = a("org.robolectric.Robolectric") != null;
    }

    static boolean a() {
        return (f9043a == null || f9044b) ? false : true;
    }

    static Class<?> b() {
        return f9043a;
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
