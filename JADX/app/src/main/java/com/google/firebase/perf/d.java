package com.google.firebase.perf;

import com.google.android.datatransport.g;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.remoteconfig.i;

/* JADX INFO: loaded from: classes.dex */
public final class d implements a.b.b<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.a.a<com.google.firebase.b> f10401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final javax.a.a<com.google.firebase.e.b<i>> f10402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final javax.a.a<com.google.firebase.installations.d> f10403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final javax.a.a<com.google.firebase.e.b<g>> f10404d;
    private final javax.a.a<RemoteConfigManager> e;
    private final javax.a.a<com.google.firebase.perf.config.a> f;
    private final javax.a.a<GaugeManager> g;

    public d(javax.a.a<com.google.firebase.b> aVar, javax.a.a<com.google.firebase.e.b<i>> aVar2, javax.a.a<com.google.firebase.installations.d> aVar3, javax.a.a<com.google.firebase.e.b<g>> aVar4, javax.a.a<RemoteConfigManager> aVar5, javax.a.a<com.google.firebase.perf.config.a> aVar6, javax.a.a<GaugeManager> aVar7) {
        this.f10401a = aVar;
        this.f10402b = aVar2;
        this.f10403c = aVar3;
        this.f10404d = aVar4;
        this.e = aVar5;
        this.f = aVar6;
        this.g = aVar7;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b d() {
        return a(this.f10401a.d(), this.f10402b.d(), this.f10403c.d(), this.f10404d.d(), this.e.d(), this.f.d(), this.g.d());
    }

    public static d a(javax.a.a<com.google.firebase.b> aVar, javax.a.a<com.google.firebase.e.b<i>> aVar2, javax.a.a<com.google.firebase.installations.d> aVar3, javax.a.a<com.google.firebase.e.b<g>> aVar4, javax.a.a<RemoteConfigManager> aVar5, javax.a.a<com.google.firebase.perf.config.a> aVar6, javax.a.a<GaugeManager> aVar7) {
        return new d(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    public static b a(com.google.firebase.b bVar, com.google.firebase.e.b<i> bVar2, com.google.firebase.installations.d dVar, com.google.firebase.e.b<g> bVar3, RemoteConfigManager remoteConfigManager, com.google.firebase.perf.config.a aVar, GaugeManager gaugeManager) {
        return new b(bVar, bVar2, dVar, bVar3, remoteConfigManager, aVar, gaugeManager);
    }
}
