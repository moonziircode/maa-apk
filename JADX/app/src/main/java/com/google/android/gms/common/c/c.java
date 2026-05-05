package com.google.android.gms.common.c;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c f5081b = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f5082a = null;

    private final synchronized b b(Context context) {
        if (this.f5082a == null) {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.f5082a = new b(context);
        }
        return this.f5082a;
    }

    public static b a(Context context) {
        return f5081b.b(context);
    }
}
