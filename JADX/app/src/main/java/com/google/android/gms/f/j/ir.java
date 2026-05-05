package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
final class ir implements kd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ir f6056a = new ir();

    private ir() {
    }

    public static ir a() {
        return f6056a;
    }

    @Override // com.google.android.gms.f.j.kd
    public final kc a(Class<?> cls) {
        if (!iw.class.isAssignableFrom(cls)) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unsupported message type: ".concat(strValueOf) : new String("Unsupported message type: "));
        }
        try {
            return (kc) iw.a(cls.asSubclass(iw.class)).a(3, (Object) null, (Object) null);
        } catch (Exception e) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(strValueOf2.length() != 0 ? "Unable to get message info for ".concat(strValueOf2) : new String("Unable to get message info for "), e);
        }
    }

    @Override // com.google.android.gms.f.j.kd
    public final boolean b(Class<?> cls) {
        return iw.class.isAssignableFrom(cls);
    }
}
