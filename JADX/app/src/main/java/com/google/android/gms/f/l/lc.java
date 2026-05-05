package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
public final class lc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static lc f6891a;

    private lc() {
    }

    public static synchronized lc a() {
        if (f6891a == null) {
            f6891a = new lc();
        }
        return f6891a;
    }
}
