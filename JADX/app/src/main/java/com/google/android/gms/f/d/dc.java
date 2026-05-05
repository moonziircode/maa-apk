package com.google.android.gms.f.d;

/* JADX INFO: loaded from: classes.dex */
final class dc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final da f5501a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final da f5502b = new db();

    static da a() {
        return f5501a;
    }

    static da b() {
        return f5502b;
    }

    private static da c() {
        try {
            return (da) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
