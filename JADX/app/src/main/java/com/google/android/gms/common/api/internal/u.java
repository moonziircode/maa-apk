package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.f;

/* JADX INFO: loaded from: classes.dex */
final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ int f5055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ f.a f5056b;

    u(f.a aVar, int i) {
        this.f5056b = aVar;
        this.f5055a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5056b.b(this.f5055a);
    }
}
