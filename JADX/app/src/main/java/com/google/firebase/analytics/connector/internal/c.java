package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.a.a;

/* JADX INFO: loaded from: classes.dex */
final class c implements a.InterfaceC0146a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f9550a;

    public c(d dVar) {
        this.f9550a = dVar;
    }

    @Override // com.google.android.gms.measurement.internal.ga
    public final void a(String str, String str2, Bundle bundle, long j) {
        if (this.f9550a.f9551a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("events", b.a(str2));
            this.f9550a.f9552b.a(2, bundle2);
        }
    }
}
