package com.google.mlkit.common.b.a;

import com.google.android.gms.common.internal.j;
import com.google.mlkit.common.b.i;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private final i e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final j f10821d = new j("ModelFileHelper", BuildConfig.FLAVOR);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10818a = String.format("com.google.mlkit.%s.models", "translate");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f10819b = String.format("com.google.mlkit.%s.models", "custom");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f10820c = String.format("com.google.mlkit.%s.models", "base");

    public b(i iVar) {
        this.e = iVar;
    }
}
