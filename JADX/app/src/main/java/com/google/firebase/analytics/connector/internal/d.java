package com.google.firebase.analytics.connector.internal;

import com.google.firebase.analytics.connector.a;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set<String> f9551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.b f9552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.measurement.a.a f9553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f9554d;

    public d(com.google.android.gms.measurement.a.a aVar, a.b bVar) {
        this.f9552b = bVar;
        this.f9553c = aVar;
        c cVar = new c(this);
        this.f9554d = cVar;
        aVar.a(cVar);
        this.f9551a = new HashSet();
    }
}
