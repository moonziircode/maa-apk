package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes.dex */
final class dv extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f7718a = "com.google.android.gms.measurement.internal.dv";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jw f7719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7721d;

    dv(jw jwVar) {
        com.google.android.gms.common.internal.q.a(jwVar);
        this.f7719b = jwVar;
    }

    public final void a() {
        this.f7719b.t();
        this.f7719b.z_().u_();
        if (this.f7720c) {
            return;
        }
        this.f7719b.O_().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f7721d = this.f7719b.i().M_();
        this.f7719b.y_().h().a("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f7721d));
        this.f7720c = true;
    }

    public final void b() {
        this.f7719b.t();
        this.f7719b.z_().u_();
        this.f7719b.z_().u_();
        if (this.f7720c) {
            this.f7719b.y_().h().a("Unregistering connectivity change receiver");
            this.f7720c = false;
            this.f7721d = false;
            try {
                this.f7719b.O_().unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                this.f7719b.y_().K_().a("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f7719b.t();
        String action = intent.getAction();
        this.f7719b.y_().h().a("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            this.f7719b.y_().i().a("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zM_ = this.f7719b.i().M_();
        if (this.f7721d != zM_) {
            this.f7721d = zM_;
            this.f7719b.z_().b(new du(this, zM_));
        }
    }
}
