package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
final class il {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ij<?> f6041a = new ik();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ij<?> f6042b;

    static {
        ij<?> ijVar;
        try {
            ijVar = (ij) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            ijVar = null;
        }
        f6042b = ijVar;
    }

    static ij<?> a() {
        ij<?> ijVar = f6042b;
        if (ijVar != null) {
            return ijVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static ij<?> b() {
        return f6041a;
    }
}
