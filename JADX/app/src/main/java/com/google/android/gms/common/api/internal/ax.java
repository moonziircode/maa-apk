package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.g;

/* JADX INFO: loaded from: classes.dex */
final class ax implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ BasePendingResult f4993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ ay f4994b;

    ax(ay ayVar, BasePendingResult basePendingResult) {
        this.f4994b = ayVar;
        this.f4993a = basePendingResult;
    }

    @Override // com.google.android.gms.common.api.g.a
    public final void a(Status status) {
        this.f4994b.f4995a.remove(this.f4993a);
    }
}
