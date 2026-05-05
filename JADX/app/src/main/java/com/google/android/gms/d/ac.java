package com.google.android.gms.d;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
final class ac extends com.google.android.gms.f.e.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ d f5267a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ac(d dVar, Looper looper) {
        super(looper);
        this.f5267a = dVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.f5267a.a(message);
    }
}
