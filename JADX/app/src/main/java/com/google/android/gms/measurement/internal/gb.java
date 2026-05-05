package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class gb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f7862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f7863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f7864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f7865d;
    Boolean e;
    long f;
    com.google.android.gms.f.j.bo g;
    boolean h;
    final Long i;
    String j;

    public gb(Context context, com.google.android.gms.f.j.bo boVar, Long l) {
        this.h = true;
        com.google.android.gms.common.internal.q.a(context);
        Context applicationContext = context.getApplicationContext();
        com.google.android.gms.common.internal.q.a(applicationContext);
        this.f7862a = applicationContext;
        this.i = l;
        if (boVar != null) {
            this.g = boVar;
            this.f7863b = boVar.f;
            this.f7864c = boVar.e;
            this.f7865d = boVar.f5845d;
            this.h = boVar.f5844c;
            this.f = boVar.f5843b;
            this.j = boVar.h;
            Bundle bundle = boVar.g;
            if (bundle != null) {
                this.e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
