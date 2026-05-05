package com.google.android.gms.f.d;

/* JADX INFO: loaded from: classes.dex */
final class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f5402a = b();

    public static av a() {
        Class<?> cls = f5402a;
        if (cls != null) {
            try {
                return (av) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception unused) {
            }
        }
        return av.f5403a;
    }

    private static Class<?> b() {
        try {
            return Class.forName("com.google.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
