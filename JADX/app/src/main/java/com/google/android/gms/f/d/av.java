package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class av {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f5404b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Object, bj.f<?, ?>> f5406d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f5405c = b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final av f5403a = new av(true);

    av() {
        this.f5406d = new HashMap();
    }

    private av(boolean z) {
        this.f5406d = Collections.emptyMap();
    }

    public static av a() {
        return au.a();
    }

    private static Class<?> b() {
        try {
            return Class.forName("com.google.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
