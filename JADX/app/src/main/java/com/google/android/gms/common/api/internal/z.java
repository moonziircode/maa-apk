package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class z extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f5062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ab f5063b;

    public z(ab abVar) {
        this.f5063b = abVar;
    }

    public final void a(Context context) {
        this.f5062a = context;
    }

    public final synchronized void a() {
        Context context = this.f5062a;
        if (context != null) {
            context.unregisterReceiver(this);
        }
        this.f5062a = null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f5063b.a();
            a();
        }
    }
}
