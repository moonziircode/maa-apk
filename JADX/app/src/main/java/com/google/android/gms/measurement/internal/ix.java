package com.google.android.gms.measurement.internal;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.measurement.internal.iw;

/* JADX INFO: loaded from: classes.dex */
public final class ix<T extends Context & iw> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f8060a;

    public ix(T t) {
        com.google.android.gms.common.internal.q.a(t);
        this.f8060a = t;
    }

    private final dn c() {
        return ey.a(this.f8060a, null, null).y_();
    }

    public final int a(final Intent intent, int i, final int i2) {
        ey eyVarA = ey.a(this.f8060a, null, null);
        final dn dnVarY_ = eyVarA.y_();
        if (intent == null) {
            dnVarY_.i().a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        eyVarA.D_();
        dnVarY_.h().a("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            a(new Runnable() { // from class: com.google.android.gms.measurement.internal.it
                @Override // java.lang.Runnable
                public final void run() {
                    this.f8051a.a(i2, dnVarY_, intent);
                }
            });
        }
        return 2;
    }

    public final IBinder a(Intent intent) {
        if (intent == null) {
            c().K_().a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new fr(jw.a(this.f8060a), null);
        }
        c().i().a("onBind received unknown action", action);
        return null;
    }

    public final void a() {
        ey eyVarA = ey.a(this.f8060a, null, null);
        dn dnVarY_ = eyVarA.y_();
        eyVarA.D_();
        dnVarY_.h().a("Local AppMeasurementService is starting up");
    }

    public final /* synthetic */ void a(int i, dn dnVar, Intent intent) {
        if (this.f8060a.a(i)) {
            dnVar.h().a("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            c().h().a("Completed wakeful intent.");
            this.f8060a.a(intent);
        }
    }

    public final /* synthetic */ void a(dn dnVar, JobParameters jobParameters) {
        dnVar.h().a("AppMeasurementJobService processed last upload request.");
        this.f8060a.a(jobParameters, false);
    }

    public final void a(Runnable runnable) {
        jw jwVarA = jw.a(this.f8060a);
        jwVarA.z_().b(new iv(this, jwVarA, runnable));
    }

    public final boolean a(final JobParameters jobParameters) {
        ey eyVarA = ey.a(this.f8060a, null, null);
        final dn dnVarY_ = eyVarA.y_();
        String string = jobParameters.getExtras().getString("action");
        eyVarA.D_();
        dnVarY_.h().a("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        a(new Runnable() { // from class: com.google.android.gms.measurement.internal.iu
            @Override // java.lang.Runnable
            public final void run() {
                this.f8055a.a(dnVarY_, jobParameters);
            }
        });
        return true;
    }

    public final void b() {
        ey eyVarA = ey.a(this.f8060a, null, null);
        dn dnVarY_ = eyVarA.y_();
        eyVarA.D_();
        dnVarY_.h().a("Local AppMeasurementService is shutting down");
    }

    public final void b(Intent intent) {
        if (intent == null) {
            c().K_().a("onRebind called with null intent");
        } else {
            c().h().a("onRebind called. action", intent.getAction());
        }
    }

    public final boolean c(Intent intent) {
        if (intent == null) {
            c().K_().a("onUnbind called with null intent");
            return true;
        }
        c().h().a("onUnbind called for intent. action", intent.getAction());
        return true;
    }
}
