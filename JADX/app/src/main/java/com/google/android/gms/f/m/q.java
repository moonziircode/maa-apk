package com.google.android.gms.f.m;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.e<?>> f7376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.g<?>> f7377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.b.e<Object> f7378c;

    q(Map<Class<?>, com.google.firebase.b.e<?>> map, Map<Class<?>, com.google.firebase.b.g<?>> map2, com.google.firebase.b.e<Object> eVar) {
        this.f7376a = map;
        this.f7377b = map2;
        this.f7378c = eVar;
    }

    public final byte[] a(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new n(byteArrayOutputStream, this.f7376a, this.f7377b, this.f7378c).a(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
