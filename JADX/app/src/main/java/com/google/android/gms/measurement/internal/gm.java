package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
final class gm implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f7888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hc f7889b;

    gm(hc hcVar, Bundle bundle) {
        this.f7889b = hcVar;
        this.f7888a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hc hcVar = this.f7889b;
        Bundle bundle = this.f7888a;
        hcVar.u_();
        hcVar.k();
        com.google.android.gms.common.internal.q.a(bundle);
        com.google.android.gms.common.internal.q.a(bundle.getString("name"));
        if (!hcVar.s.D()) {
            hcVar.s.y_().h().a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            hcVar.s.s().a(new c(bundle.getString("app_id"), hcVar.s.f().e(null, da.ap) ? BuildConfig.FLAVOR : bundle.getString("origin"), hcVar.s.f().e(null, da.ap) ? new jz(bundle.getString("name"), 0L, null, BuildConfig.FLAVOR) : new jz(bundle.getString("name"), 0L, null, null), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), hcVar.s.u().a(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), hcVar.s.f().e(null, da.ap) ? BuildConfig.FLAVOR : bundle.getString("origin"), bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
