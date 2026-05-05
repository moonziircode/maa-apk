package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.f;

/* JADX INFO: loaded from: classes.dex */
final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ f.a f5057a;

    v(f.a aVar) {
        this.f5057a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5057a.m();
    }
}
