package com.google.android.gms.f.m;

import android.content.Context;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class gw implements gt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.common.internal.j f7320a = new com.google.android.gms.common.internal.j("ClearcutTransport", BuildConfig.FLAVOR);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.c.a f7321b;

    public gw(Context context) {
        this.f7321b = com.google.android.gms.c.a.a(context, "FIREBASE_ML_SDK");
    }

    @Override // com.google.android.gms.f.m.gt
    public final void a(gv gvVar) {
        com.google.android.gms.common.internal.j jVar = f7320a;
        String strValueOf = String.valueOf(gvVar);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 30);
        sb.append("Logging FirebaseMlSdkLogEvent ");
        sb.append(strValueOf);
        jVar.a("ClearcutTransport", sb.toString());
        try {
            this.f7321b.a(gvVar.a(1, true)).a();
        } catch (SecurityException e) {
            f7320a.a("ClearcutTransport", "Exception thrown from the logging side", e);
        }
    }
}
