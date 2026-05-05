package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: classes.dex */
final class as implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ar f4987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final at f4988b;

    as(ar arVar, at atVar) {
        this.f4987a = arVar;
        this.f4988b = atVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f4987a.f4984b) {
            com.google.android.gms.common.b bVarB = this.f4988b.b();
            if (bVarB.a()) {
                this.f4987a.f4957a.startActivityForResult(GoogleApiActivity.a(this.f4987a.a(), (PendingIntent) com.google.android.gms.common.internal.q.a(bVarB.d()), this.f4988b.a(), false), 1);
                return;
            }
            if (this.f4987a.f4986d.a(this.f4987a.a(), bVarB.c(), (String) null) != null) {
                this.f4987a.f4986d.a(this.f4987a.a(), this.f4987a.f4957a, bVarB.c(), 2, this.f4987a);
            } else if (bVarB.c() == 18) {
                this.f4987a.f4986d.a(this.f4987a.a().getApplicationContext(), new au(this, com.google.android.gms.common.e.a(this.f4987a.a(), this.f4987a)));
            } else {
                this.f4987a.a(bVarB, this.f4988b.a());
            }
        }
    }
}
