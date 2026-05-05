package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;

/* JADX INFO: loaded from: classes.dex */
final class bi implements cr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final bi f5432a = new bi();

    private bi() {
    }

    public static bi a() {
        return f5432a;
    }

    @Override // com.google.android.gms.f.d.cr
    public final boolean a(Class<?> cls) {
        return bj.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.f.d.cr
    public final cq b(Class<?> cls) {
        if (!bj.class.isAssignableFrom(cls)) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unsupported message type: ".concat(strValueOf) : new String("Unsupported message type: "));
        }
        try {
            return (cq) bj.a(cls.asSubclass(bj.class)).a(bj.g.f5447c, (Object) null, (Object) null);
        } catch (Exception e) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(strValueOf2.length() != 0 ? "Unable to get message info for ".concat(strValueOf2) : new String("Unable to get message info for "), e);
        }
    }
}
