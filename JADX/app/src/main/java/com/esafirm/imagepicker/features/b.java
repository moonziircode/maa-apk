package com.esafirm.imagepicker.features;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f4509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f4510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.esafirm.imagepicker.features.e.b f4511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.esafirm.imagepicker.features.e.b f4512d;

    public static b a() {
        if (f4509a == null) {
            f4509a = new b();
        }
        return f4509a;
    }

    public void a(Context context) {
        this.f4510b = context;
    }

    public com.esafirm.imagepicker.features.e.b b() {
        com.esafirm.imagepicker.features.e.b bVar = this.f4511c;
        return bVar == null ? c() : bVar;
    }

    public com.esafirm.imagepicker.features.e.b c() {
        if (this.f4512d == null) {
            this.f4512d = new com.esafirm.imagepicker.features.e.a();
        }
        return this.f4512d;
    }
}
