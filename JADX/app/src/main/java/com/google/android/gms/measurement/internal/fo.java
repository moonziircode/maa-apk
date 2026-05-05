package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class fo implements Callable<List<kb>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f7837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ fr f7838b;

    fo(fr frVar, String str) {
        this.f7838b = frVar;
        this.f7837a = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<kb> call() throws Exception {
        this.f7838b.f7845a.s();
        return this.f7838b.f7845a.g().d(this.f7837a);
    }
}
