package com.google.android.gms.measurement.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;

/* JADX INFO: loaded from: classes.dex */
public final class jk extends jm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AlarmManager f8087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f8088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f8089c;

    protected jk(jw jwVar) {
        super(jwVar);
        this.f8087a = (AlarmManager) this.s.O_().getSystemService("alarm");
    }

    private final int f() {
        if (this.f8089c == null) {
            String strValueOf = String.valueOf(this.s.O_().getPackageName());
            this.f8089c = Integer.valueOf((strValueOf.length() != 0 ? "measurement".concat(strValueOf) : new String("measurement")).hashCode());
        }
        return this.f8089c.intValue();
    }

    private final PendingIntent g() {
        Context contextO_ = this.s.O_();
        return com.google.android.gms.f.j.au.a(contextO_, 0, new Intent().setClassName(contextO_, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), com.google.android.gms.f.j.au.f5828a);
    }

    private final n h() {
        if (this.f8088b == null) {
            this.f8088b = new jj(this, this.f.m());
        }
        return this.f8088b;
    }

    private final void i() {
        JobScheduler jobScheduler = (JobScheduler) this.s.O_().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(f());
        }
    }

    public final void a(long j) {
        v();
        this.s.D_();
        Context contextO_ = this.s.O_();
        if (!kd.a(contextO_)) {
            this.s.y_().J_().a("Receiver not registered/enabled");
        }
        if (!kd.a(contextO_, false)) {
            this.s.y_().J_().a("Service not registered/enabled");
        }
        d();
        this.s.y_().h().a("Scheduling upload, millis", Long.valueOf(j));
        long jB = this.s.c().b() + j;
        this.s.f();
        if (j < Math.max(0L, da.w.a(null).longValue()) && !h().c()) {
            h().a(j);
        }
        this.s.D_();
        if (Build.VERSION.SDK_INT < 24) {
            AlarmManager alarmManager = this.f8087a;
            if (alarmManager != null) {
                this.s.f();
                alarmManager.setInexactRepeating(2, jB, Math.max(da.r.a(null).longValue(), j), g());
                return;
            }
            return;
        }
        Context contextO_2 = this.s.O_();
        ComponentName componentName = new ComponentName(contextO_2, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iF = f();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        com.google.android.gms.f.j.av.a(contextO_2, new JobInfo.Builder(iF, componentName).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }

    public final void d() {
        v();
        this.s.y_().h().a("Unscheduling upload");
        AlarmManager alarmManager = this.f8087a;
        if (alarmManager != null) {
            alarmManager.cancel(g());
        }
        h().a();
        if (Build.VERSION.SDK_INT >= 24) {
            i();
        }
    }

    @Override // com.google.android.gms.measurement.internal.jm
    protected final boolean m() {
        AlarmManager alarmManager = this.f8087a;
        if (alarmManager != null) {
            alarmManager.cancel(g());
        }
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        i();
        return false;
    }
}
