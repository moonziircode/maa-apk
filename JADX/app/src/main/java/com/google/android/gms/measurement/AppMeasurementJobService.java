package com.google.android.gms.measurement;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.google.android.gms.measurement.internal.iw;
import com.google.android.gms.measurement.internal.ix;

/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementJobService extends JobService implements iw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ix<AppMeasurementJobService> f7576a;

    private final ix<AppMeasurementJobService> a() {
        if (this.f7576a == null) {
            this.f7576a = new ix<>(this);
        }
        return this.f7576a;
    }

    @Override // com.google.android.gms.measurement.internal.iw
    public final void a(JobParameters jobParameters, boolean z) {
        jobFinished(jobParameters, false);
    }

    @Override // com.google.android.gms.measurement.internal.iw
    public final void a(Intent intent) {
    }

    @Override // com.google.android.gms.measurement.internal.iw
    public final boolean a(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        a().a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        a().b();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        a().b(intent);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        a().a(jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        a().c(intent);
        return true;
    }
}
