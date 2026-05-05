package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class gl implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f7886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hc f7887b;

    gl(hc hcVar, Bundle bundle) {
        this.f7887b = hcVar;
        this.f7886a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hc hcVar = this.f7887b;
        Bundle bundle = this.f7886a;
        hcVar.u_();
        hcVar.k();
        com.google.android.gms.common.internal.q.a(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        com.google.android.gms.common.internal.q.a(string);
        com.google.android.gms.common.internal.q.a(string2);
        com.google.android.gms.common.internal.q.a(bundle.get("value"));
        if (!hcVar.s.D()) {
            hcVar.s.y_().h().a("Conditional property not set since app measurement is disabled");
            return;
        }
        jz jzVar = new jz(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            u uVarA = hcVar.s.u().a(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            hcVar.s.s().a(new c(bundle.getString("app_id"), string2, jzVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), hcVar.s.u().a(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), uVarA, bundle.getLong("time_to_live"), hcVar.s.u().a(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
