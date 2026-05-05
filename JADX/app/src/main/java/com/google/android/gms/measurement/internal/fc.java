package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class fc implements Callable<List<kb>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f7799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f7800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f7801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ fr f7802d;

    fc(fr frVar, String str, String str2, String str3) {
        this.f7802d = frVar;
        this.f7799a = str;
        this.f7800b = str2;
        this.f7801c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<kb> call() throws Exception {
        this.f7802d.f7845a.s();
        return this.f7802d.f7845a.g().b(this.f7799a, this.f7800b, this.f7801c);
    }
}
