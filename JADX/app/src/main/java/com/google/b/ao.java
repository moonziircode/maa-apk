package com.google.b;

/* JADX INFO: loaded from: classes.dex */
final class ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final am f8954a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final am f8955b = new an();

    static am a() {
        return f8954a;
    }

    static am b() {
        return f8955b;
    }

    private static am c() {
        try {
            return (am) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
