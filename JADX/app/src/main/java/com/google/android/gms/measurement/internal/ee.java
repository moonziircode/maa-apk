package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public final class ee implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ eg f7750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7751b;

    ee(eg egVar, String str) {
        this.f7750a = egVar;
        this.f7751b = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f7750a.f7753a.y_().i().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            com.google.android.gms.f.j.at atVarA = com.google.android.gms.f.j.as.a(iBinder);
            if (atVarA == null) {
                this.f7750a.f7753a.y_().i().a("Install Referrer Service implementation was not found");
            } else {
                this.f7750a.f7753a.y_().h().a("Install Referrer Service connected");
                this.f7750a.f7753a.z_().b(new ed(this, atVarA, this));
            }
        } catch (RuntimeException e) {
            this.f7750a.f7753a.y_().i().a("Exception occurred while calling Install Referrer API", e);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f7750a.f7753a.y_().h().a("Install Referrer Service disconnected");
    }
}
