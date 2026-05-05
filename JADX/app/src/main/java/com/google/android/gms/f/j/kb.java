package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
final class kb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ka f6092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ka f6093b;

    static {
        ka kaVar;
        try {
            kaVar = (ka) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            kaVar = null;
        }
        f6092a = kaVar;
        f6093b = new ka();
    }

    static ka a() {
        return f6092a;
    }

    static ka b() {
        return f6093b;
    }
}
