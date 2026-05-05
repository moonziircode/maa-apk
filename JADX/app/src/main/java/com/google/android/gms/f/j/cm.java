package com.google.android.gms.f.j;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class cm extends bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.ga f5904a;

    cm(com.google.android.gms.measurement.internal.ga gaVar) {
        this.f5904a = gaVar;
    }

    @Override // com.google.android.gms.f.j.bl
    public final void a(String str, String str2, Bundle bundle, long j) {
        this.f5904a.a(str, str2, bundle, j);
    }

    @Override // com.google.android.gms.f.j.bl
    public final int b() {
        return System.identityHashCode(this.f5904a);
    }
}
