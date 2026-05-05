package com.google.android.gms.f.m;

/* JADX INFO: loaded from: classes.dex */
public final class hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static hj f7338a;

    private hj() {
    }

    public static synchronized hj a() {
        if (f7338a == null) {
            f7338a = new hj();
        }
        return f7338a;
    }
}
