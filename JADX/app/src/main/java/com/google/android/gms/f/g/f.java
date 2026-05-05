package com.google.android.gms.f.g;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.e<?>> f5751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.g<?>> f5752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.b.e<Object> f5753c;

    f(Map<Class<?>, com.google.firebase.b.e<?>> map, Map<Class<?>, com.google.firebase.b.g<?>> map2, com.google.firebase.b.e<Object> eVar) {
        this.f5751a = map;
        this.f5752b = map2;
        this.f5753c = eVar;
    }

    public final void a(Object obj, OutputStream outputStream) throws IOException {
        new c(outputStream, this.f5751a, this.f5752b, this.f5753c).a(obj);
    }
}
