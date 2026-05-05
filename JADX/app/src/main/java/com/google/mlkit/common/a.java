package com.google.mlkit.common;

import com.google.android.gms.common.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public class a extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10804a;

    public a(String str, int i) {
        super(q.a(str, (Object) "Provided message must not be empty."));
        this.f10804a = i;
    }

    public int a() {
        return this.f10804a;
    }

    public a(String str, int i, Throwable th) {
        super(q.a(str, (Object) "Provided message must not be empty."), th);
        this.f10804a = i;
    }
}
