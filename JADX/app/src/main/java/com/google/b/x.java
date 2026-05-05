package com.google.b;

/* JADX INFO: loaded from: classes.dex */
class x implements aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x f9120a = new x();

    private x() {
    }

    public static x a() {
        return f9120a;
    }

    @Override // com.google.b.aq
    public boolean a(Class<?> cls) {
        return y.class.isAssignableFrom(cls);
    }

    @Override // com.google.b.aq
    public ap b(Class<?> cls) {
        if (!y.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (ap) y.a(cls.asSubclass(y.class)).I();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e);
        }
    }
}
