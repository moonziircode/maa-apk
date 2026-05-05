package com.google.android.gms.f.j;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
final class kn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final kn f6104a = new kn();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, kq<?>> f6106c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kr f6105b = new jw();

    private kn() {
    }

    public static kn a() {
        return f6104a;
    }

    public final <T> kq<T> a(Class<T> cls) {
        jf.a(cls, "messageType");
        kq<T> kqVarA = (kq) this.f6106c.get(cls);
        if (kqVarA == null) {
            kqVarA = this.f6105b.a(cls);
            jf.a(cls, "messageType");
            jf.a(kqVarA, "schema");
            kq<T> kqVar = (kq) this.f6106c.putIfAbsent(cls, kqVarA);
            if (kqVar != null) {
                return kqVar;
            }
        }
        return kqVarA;
    }
}
