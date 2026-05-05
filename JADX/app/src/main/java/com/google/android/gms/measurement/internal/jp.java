package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class jp implements dp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f8093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ jw f8094b;

    jp(jw jwVar, String str) {
        this.f8094b = jwVar;
        this.f8093a = str;
    }

    @Override // com.google.android.gms.measurement.internal.dp
    public final void a(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        this.f8094b.a(i, th, bArr, this.f8093a);
    }
}
