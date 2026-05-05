package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.a.a;

/* JADX INFO: loaded from: classes.dex */
final class e implements a.InterfaceC0146a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f9555a;

    public e(f fVar) {
        this.f9555a = fVar;
    }

    @Override // com.google.android.gms.measurement.internal.ga
    public final void a(String str, String str2, Bundle bundle, long j) {
        if (str == null || str.equals("crash") || !b.b(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j);
        bundle2.putBundle("params", bundle);
        this.f9555a.f9556a.a(3, bundle2);
    }
}
