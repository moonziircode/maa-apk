package com.bumptech.glide.load.d;

import android.content.Context;
import com.bumptech.glide.load.b.v;
import com.bumptech.glide.load.m;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class c<T> implements m<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m<?> f4359b = new c();

    @Override // com.bumptech.glide.load.m
    public v<T> a(Context context, v<T> vVar, int i, int i2) {
        return vVar;
    }

    @Override // com.bumptech.glide.load.g
    public void a(MessageDigest messageDigest) {
    }

    public static <T> c<T> a() {
        return (c) f4359b;
    }

    private c() {
    }
}
