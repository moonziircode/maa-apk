package com.google.android.gms.f.j;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
abstract class cl implements Runnable {
    final long h;
    final long i;
    final boolean j;
    final /* synthetic */ cw k;

    cl(cw cwVar, boolean z) {
        this.k = cwVar;
        this.h = cwVar.f5924a.a();
        this.i = cwVar.f5924a.b();
        this.j = z;
    }

    abstract void a() throws RemoteException;

    protected void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.k.h) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e) {
            this.k.a(e, false, this.j);
            b();
        }
    }
}
