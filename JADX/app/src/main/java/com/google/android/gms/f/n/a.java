package com.google.android.gms.f.n;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f7382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7383b;

    protected a(IBinder iBinder, String str) {
        this.f7382a = iBinder;
        this.f7383b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f7382a;
    }
}
