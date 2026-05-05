package com.google.android.gms.f.d;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
final class df {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final df f5503a = new df();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dl f5504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, dk<?>> f5505c = new ConcurrentHashMap();

    private df() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        dl dlVarA = null;
        for (int i = 0; i <= 0; i++) {
            dlVarA = a(strArr[0]);
            if (dlVarA != null) {
                break;
            }
        }
        this.f5504b = dlVarA == null ? new ch() : dlVarA;
    }

    public static df a() {
        return f5503a;
    }

    private static dl a(String str) {
        try {
            return (dl) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final <T> dk<T> a(Class<T> cls) {
        bl.a(cls, "messageType");
        dk<T> dkVar = (dk) this.f5505c.get(cls);
        if (dkVar != null) {
            return dkVar;
        }
        dk<T> dkVarA = this.f5504b.a(cls);
        bl.a(cls, "messageType");
        bl.a(dkVarA, "schema");
        dk<T> dkVar2 = (dk) this.f5505c.putIfAbsent(cls, dkVarA);
        return dkVar2 != null ? dkVar2 : dkVarA;
    }

    public final <T> dk<T> a(T t) {
        return a((Class) t.getClass());
    }
}
