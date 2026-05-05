package com.google.android.gms.f.j;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class cn extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f5905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f5906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ cv f5907c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cn(cv cvVar, Bundle bundle, Activity activity) {
        super(cvVar.f5922a, true);
        this.f5907c = cvVar;
        this.f5905a = bundle;
        this.f5906b = activity;
    }

    @Override // com.google.android.gms.f.j.cl
    final void a() throws RemoteException {
        Bundle bundle;
        if (this.f5905a != null) {
            bundle = new Bundle();
            if (this.f5905a.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.f5905a.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        ((bf) com.google.android.gms.common.internal.q.a(this.f5907c.f5922a.j)).onActivityCreated(com.google.android.gms.e.d.a(this.f5906b), bundle, this.i);
    }
}
