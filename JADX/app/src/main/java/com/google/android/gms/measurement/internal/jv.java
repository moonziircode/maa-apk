package com.google.android.gms.measurement.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class jv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.gms.f.j.er f8103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List<Long> f8104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    List<com.google.android.gms.f.j.eh> f8105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f8106d;
    final /* synthetic */ jw e;

    /* synthetic */ jv(jw jwVar, ju juVar) {
        this.e = jwVar;
    }

    private static final long a(com.google.android.gms.f.j.eh ehVar) {
        return ((ehVar.d() / 1000) / 60) / 60;
    }

    public final boolean a(long j, com.google.android.gms.f.j.eh ehVar) {
        com.google.android.gms.common.internal.q.a(ehVar);
        if (this.f8105c == null) {
            this.f8105c = new ArrayList();
        }
        if (this.f8104b == null) {
            this.f8104b = new ArrayList();
        }
        if (this.f8105c.size() > 0 && a(this.f8105c.get(0)) != a(ehVar)) {
            return false;
        }
        long jAl = this.f8106d + ((long) ehVar.al());
        this.e.f();
        if (jAl >= Math.max(0, da.h.a(null).intValue())) {
            return false;
        }
        this.f8106d = jAl;
        this.f8105c.add(ehVar);
        this.f8104b.add(Long.valueOf(j));
        int size = this.f8105c.size();
        this.e.f();
        return size < Math.max(1, da.i.a(null).intValue());
    }
}
