package com.google.android.gms.f.j;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
final class ft extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fv f5961a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ft(fv fvVar, Handler handler) {
        super(null);
        this.f5961a = fvVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.f5961a.d();
    }
}
