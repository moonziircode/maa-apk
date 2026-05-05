package com.google.android.gms.f.j;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
final class fo extends ContentObserver {
    fo(Handler handler) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        fp.k.set(true);
    }
}
