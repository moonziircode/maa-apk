package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
final class w extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Intent f5199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Activity f5200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ int f5201c;

    w(Intent intent, Activity activity, int i) {
        this.f5199a = intent;
        this.f5200b = activity;
        this.f5201c = i;
    }

    @Override // com.google.android.gms.common.internal.u
    public final void a() {
        Intent intent = this.f5199a;
        if (intent != null) {
            this.f5200b.startActivityForResult(intent, this.f5201c);
        }
    }
}
