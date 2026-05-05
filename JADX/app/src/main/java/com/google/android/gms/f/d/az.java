package com.google.android.gms.f.d;

/* JADX INFO: loaded from: classes.dex */
final class az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final aw<?> f5408a = new ax();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final aw<?> f5409b = c();

    static aw<?> a() {
        return f5408a;
    }

    static aw<?> b() {
        aw<?> awVar = f5409b;
        if (awVar != null) {
            return awVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    private static aw<?> c() {
        try {
            return (aw) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
