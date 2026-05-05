package com.google.android.gms.f.d;

/* JADX INFO: loaded from: classes.dex */
final class cp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final cn f5489a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final cn f5490b = new co();

    static cn a() {
        return f5489a;
    }

    static cn b() {
        return f5490b;
    }

    private static cn c() {
        try {
            return (cn) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
