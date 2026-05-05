package com.google.firebase.crashlytics.a.c;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Float f9662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9663b;

    private d(Float f, boolean z) {
        this.f9663b = z;
        this.f9662a = f;
    }

    public Float a() {
        return this.f9662a;
    }

    public int b() {
        Float f;
        if (!this.f9663b || (f = this.f9662a) == null) {
            return 1;
        }
        return ((double) f.floatValue()) < 0.99d ? 2 : 3;
    }

    public static d a(Context context) {
        Float fB = null;
        boolean zA = false;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                zA = a(intentRegisterReceiver);
                fB = b(intentRegisterReceiver);
            }
        } catch (IllegalStateException e) {
            com.google.firebase.crashlytics.a.c.a().e("An error occurred getting battery state.", e);
        }
        return new d(fB, zA);
    }

    private static boolean a(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra == -1) {
            return false;
        }
        return intExtra == 2 || intExtra == 5;
    }

    private static Float b(Intent intent) {
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra == -1 || intExtra2 == -1) {
            return null;
        }
        return Float.valueOf(intExtra / intExtra2);
    }
}
