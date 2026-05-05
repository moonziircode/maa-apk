package com.google.b;

/* JADX INFO: loaded from: classes.dex */
final class ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final aw f8964a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final aw f8965b = new ax();

    static aw a() {
        return f8964a;
    }

    static aw b() {
        return f8965b;
    }

    private static aw c() {
        try {
            return (aw) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
