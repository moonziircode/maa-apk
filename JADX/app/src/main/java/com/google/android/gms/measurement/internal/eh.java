package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f7754a;

    public interface a {
        void b(Context context, Intent intent);
    }

    public eh(a aVar) {
        com.google.android.gms.common.internal.q.a(aVar);
        this.f7754a = aVar;
    }

    public final void a(Context context, Intent intent) {
        ey eyVarA = ey.a(context, null, null);
        dn dnVarY_ = eyVarA.y_();
        if (intent == null) {
            dnVarY_.i().a("Receiver called with null intent");
            return;
        }
        eyVarA.D_();
        String action = intent.getAction();
        dnVarY_.h().a("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                dnVarY_.i().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            dnVarY_.h().a("Starting wakeful intent.");
            this.f7754a.b(context, className);
        }
    }
}
