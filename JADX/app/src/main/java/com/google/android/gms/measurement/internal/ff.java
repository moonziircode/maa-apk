package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class ff implements Callable<List<c>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f7811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f7812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f7813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ fr f7814d;

    ff(fr frVar, String str, String str2, String str3) {
        this.f7814d = frVar;
        this.f7811a = str;
        this.f7812b = str2;
        this.f7813c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<c> call() throws Exception {
        this.f7814d.f7845a.s();
        return this.f7814d.f7845a.g().a(this.f7811a, this.f7812b, this.f7813c);
    }
}
