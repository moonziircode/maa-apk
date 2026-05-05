package com.google.firebase.perf.b.b;

import com.google.firebase.perf.session.gauges.GaugeManager;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements a.b.b<GaugeManager> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10366a;

    public e(a aVar) {
        this.f10366a = aVar;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public GaugeManager d() {
        return b(this.f10366a);
    }

    public static e a(a aVar) {
        return new e(aVar);
    }

    public static GaugeManager b(a aVar) {
        return (GaugeManager) a.b.d.a(aVar.g(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
