package com.google.android.gms.f.d;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
final class hb extends ContentObserver {
    hb(Handler handler) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        ha.e.set(true);
    }
}
