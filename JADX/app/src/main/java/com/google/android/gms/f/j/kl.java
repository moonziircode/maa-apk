package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
final class kl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final kk f6102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final kk f6103b;

    static {
        kk kkVar;
        try {
            kkVar = (kk) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            kkVar = null;
        }
        f6102a = kkVar;
        f6103b = new kk();
    }

    static kk a() {
        return f6102a;
    }

    static kk b() {
        return f6103b;
    }
}
