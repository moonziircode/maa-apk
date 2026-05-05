package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
final class io implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ iq f8038a;

    io(iq iqVar) {
        this.f8038a = iqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ir irVar = this.f8038a.f8040a;
        Context contextO_ = irVar.s.O_();
        this.f8038a.f8040a.s.D_();
        ir.a(irVar, new ComponentName(contextO_, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
