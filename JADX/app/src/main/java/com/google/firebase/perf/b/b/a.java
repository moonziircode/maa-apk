package com.google.firebase.perf.b.b;

import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.remoteconfig.i;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.b f10359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.installations.d f10360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.e.b<i> f10361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.e.b<com.google.android.datatransport.g> f10362d;

    public a(com.google.firebase.b bVar, com.google.firebase.installations.d dVar, com.google.firebase.e.b<i> bVar2, com.google.firebase.e.b<com.google.android.datatransport.g> bVar3) {
        this.f10359a = bVar;
        this.f10360b = dVar;
        this.f10361c = bVar2;
        this.f10362d = bVar3;
    }

    com.google.firebase.b a() {
        return this.f10359a;
    }

    com.google.firebase.installations.d b() {
        return this.f10360b;
    }

    com.google.firebase.e.b<i> c() {
        return this.f10361c;
    }

    com.google.firebase.e.b<com.google.android.datatransport.g> d() {
        return this.f10362d;
    }

    RemoteConfigManager e() {
        return RemoteConfigManager.getInstance();
    }

    com.google.firebase.perf.config.a f() {
        return com.google.firebase.perf.config.a.a();
    }

    GaugeManager g() {
        return GaugeManager.getInstance();
    }
}
