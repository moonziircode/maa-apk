package com.google.android.gms.f.d;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ c f5500a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d(c cVar, Handler handler) {
        super(null);
        this.f5500a = cVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.f5500a.b();
        this.f5500a.d();
    }
}
