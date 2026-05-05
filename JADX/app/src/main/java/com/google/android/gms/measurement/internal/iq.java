package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.internal.c;

/* JADX INFO: loaded from: classes.dex */
public final class iq implements ServiceConnection, c.a, c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ir f8040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f8041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile dj f8042c;

    protected iq(ir irVar) {
        this.f8040a = irVar;
    }

    public final void a() {
        this.f8040a.u_();
        Context contextO_ = this.f8040a.s.O_();
        synchronized (this) {
            if (this.f8041b) {
                this.f8040a.s.y_().h().a("Connection attempt already in progress");
                return;
            }
            if (this.f8042c != null && (this.f8042c.c() || this.f8042c.b())) {
                this.f8040a.s.y_().h().a("Already awaiting connection attempt");
                return;
            }
            this.f8042c = new dj(contextO_, Looper.getMainLooper(), this, this);
            this.f8040a.s.y_().h().a("Connecting to remote service");
            this.f8041b = true;
            com.google.android.gms.common.internal.q.a(this.f8042c);
            this.f8042c.o();
        }
    }

    @Override // com.google.android.gms.common.internal.c.a
    public final void a(int i) {
        com.google.android.gms.common.internal.q.b("MeasurementServiceConnection.onConnectionSuspended");
        this.f8040a.s.y_().J_().a("Service connection suspended");
        this.f8040a.s.z_().b(new io(this));
    }

    public final void a(Intent intent) {
        this.f8040a.u_();
        Context contextO_ = this.f8040a.s.O_();
        com.google.android.gms.common.b.a aVarA = com.google.android.gms.common.b.a.a();
        synchronized (this) {
            if (this.f8041b) {
                this.f8040a.s.y_().h().a("Connection attempt already in progress");
                return;
            }
            this.f8040a.s.y_().h().a("Using local app measurement service");
            this.f8041b = true;
            aVarA.a(contextO_, intent, this.f8040a.f8043a, 129);
        }
    }

    @Override // com.google.android.gms.common.internal.c.a
    public final void a(Bundle bundle) {
        com.google.android.gms.common.internal.q.b("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                com.google.android.gms.common.internal.q.a(this.f8042c);
                this.f8040a.s.z_().b(new in(this, this.f8042c.v()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f8042c = null;
                this.f8041b = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.c.b
    public final void a(com.google.android.gms.common.b bVar) {
        com.google.android.gms.common.internal.q.b("MeasurementServiceConnection.onConnectionFailed");
        dn dnVarL = this.f8040a.s.l();
        if (dnVarL != null) {
            dnVarL.i().a("Service connection failed", bVar);
        }
        synchronized (this) {
            this.f8041b = false;
            this.f8042c = null;
        }
        this.f8040a.s.z_().b(new ip(this));
    }

    public final void b() {
        if (this.f8042c != null && (this.f8042c.b() || this.f8042c.c())) {
            this.f8042c.a();
        }
        this.f8042c = null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.common.internal.q.b("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f8041b = false;
                this.f8040a.s.y_().K_().a("Service connected with null binder");
                return;
            }
            dd dbVar = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    dbVar = iInterfaceQueryLocalInterface instanceof dd ? (dd) iInterfaceQueryLocalInterface : new db(iBinder);
                    this.f8040a.s.y_().h().a("Bound to IMeasurementService interface");
                } else {
                    this.f8040a.s.y_().K_().a("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f8040a.s.y_().K_().a("Service connect failed to get IMeasurementService");
            }
            if (dbVar == null) {
                this.f8041b = false;
                try {
                    com.google.android.gms.common.b.a.a().a(this.f8040a.s.O_(), this.f8040a.f8043a);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f8040a.s.z_().b(new il(this, dbVar));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.common.internal.q.b("MeasurementServiceConnection.onServiceDisconnected");
        this.f8040a.s.y_().J_().a("Service disconnected");
        this.f8040a.s.z_().b(new im(this, componentName));
    }
}
