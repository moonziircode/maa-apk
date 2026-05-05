package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class fe implements Callable<List<c>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f7807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f7808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f7809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ fr f7810d;

    fe(fr frVar, String str, String str2, String str3) {
        this.f7810d = frVar;
        this.f7807a = str;
        this.f7808b = str2;
        this.f7809c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<c> call() throws Exception {
        this.f7810d.f7845a.s();
        return this.f7810d.f7845a.g().a(this.f7807a, this.f7808b, this.f7809c);
    }
}
