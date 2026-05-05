package com.google.android.gms.measurement;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.measurement.internal.eh;

/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementReceiver extends androidx.h.a.a implements eh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private eh f7577a;

    @Override // com.google.android.gms.measurement.internal.eh.a
    public void b(Context context, Intent intent) {
        a(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f7577a == null) {
            this.f7577a = new eh(this);
        }
        this.f7577a.a(context, intent);
    }
}
