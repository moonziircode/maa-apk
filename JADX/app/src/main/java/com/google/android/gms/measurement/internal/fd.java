package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class fd implements Callable<List<kb>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f7803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f7804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f7805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ fr f7806d;

    fd(fr frVar, String str, String str2, String str3) {
        this.f7806d = frVar;
        this.f7803a = str;
        this.f7804b = str2;
        this.f7805c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<kb> call() throws Exception {
        this.f7806d.f7845a.s();
        return this.f7806d.f7845a.g().b(this.f7803a, this.f7804b, this.f7805c);
    }
}
