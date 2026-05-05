package com.google.android.gms.f.j;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
final class gb extends ContentObserver {
    gb(gc gcVar, Handler handler) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        gp.c();
    }
}
