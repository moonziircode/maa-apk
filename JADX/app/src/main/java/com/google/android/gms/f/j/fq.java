package com.google.android.gms.f.j;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class fq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f5957a = !a();

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
