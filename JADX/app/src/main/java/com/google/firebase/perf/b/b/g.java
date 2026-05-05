package com.google.firebase.perf.b.b;

import com.google.firebase.perf.config.RemoteConfigManager;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements a.b.b<RemoteConfigManager> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10368a;

    public g(a aVar) {
        this.f10368a = aVar;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManager d() {
        return b(this.f10368a);
    }

    public static g a(a aVar) {
        return new g(aVar);
    }

    public static RemoteConfigManager b(a aVar) {
        return (RemoteConfigManager) a.b.d.a(aVar.e(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
