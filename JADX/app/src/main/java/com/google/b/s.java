package com.google.b;

/* JADX INFO: loaded from: classes.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q<?> f9094a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final q<?> f9095b = c();

    private static q<?> c() {
        try {
            return (q) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static q<?> a() {
        return f9094a;
    }

    static q<?> b() {
        q<?> qVar = f9095b;
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
