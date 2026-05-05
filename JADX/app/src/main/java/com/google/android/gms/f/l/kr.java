package com.google.android.gms.f.l;

import android.content.Context;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class kr implements ko {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.common.internal.j f6879a = new com.google.android.gms.common.internal.j("ClearcutTransport", BuildConfig.FLAVOR);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.c.a f6880b;

    public kr(Context context) {
        this.f6880b = com.google.android.gms.c.a.a(context, "FIREBASE_ML_SDK");
    }

    @Override // com.google.android.gms.f.l.ko
    public final void a(kq kqVar) {
        com.google.android.gms.common.internal.j jVar = f6879a;
        String strValueOf = String.valueOf(kqVar);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 30);
        sb.append("Logging FirebaseMlSdkLogEvent ");
        sb.append(strValueOf);
        jVar.a("ClearcutTransport", sb.toString());
        try {
            this.f6880b.a(kqVar.a(1, true)).a();
        } catch (SecurityException e) {
            f6879a.a("ClearcutTransport", "Exception thrown from the logging side", e);
        }
    }
}
