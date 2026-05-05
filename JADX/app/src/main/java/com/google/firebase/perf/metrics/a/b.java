package com.google.firebase.perf.metrics.a;

import com.google.firebase.perf.f.l;

/* JADX INFO: loaded from: classes2.dex */
final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f10501a;

    b(l lVar) {
        this.f10501a = lVar;
    }

    @Override // com.google.firebase.perf.metrics.a.e
    public boolean a() {
        return this.f10501a.a() && (this.f10501a.d() > 0 || this.f10501a.e() > 0 || (this.f10501a.b() && this.f10501a.c().a()));
    }
}
