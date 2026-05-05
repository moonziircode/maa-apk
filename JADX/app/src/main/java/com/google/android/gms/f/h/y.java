package com.google.android.gms.f.h;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class y {
    public static Looper a() {
        com.google.android.gms.common.internal.q.a(Looper.myLooper() != null, "Can't create handler inside thread that has not called Looper.prepare()");
        return Looper.myLooper();
    }

    public static Looper a(Looper looper) {
        return looper != null ? looper : a();
    }
}
