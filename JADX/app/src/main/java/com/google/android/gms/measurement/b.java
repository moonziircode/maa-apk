package com.google.android.gms.measurement;

import android.os.Bundle;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.measurement.internal.hd;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hd f7582a;

    public b(hd hdVar) {
        super(null);
        q.a(hdVar);
        this.f7582a = hdVar;
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final int a(String str) {
        return this.f7582a.a(str);
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final long a() {
        return this.f7582a.a();
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final List<Bundle> a(String str, String str2) {
        return this.f7582a.a(str, str2);
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final Map<String, Object> a(String str, String str2, boolean z) {
        return this.f7582a.a(str, str2, z);
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final void a(Bundle bundle) {
        this.f7582a.a(bundle);
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final void a(String str, String str2, Bundle bundle) {
        this.f7582a.a(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final String b() {
        return this.f7582a.b();
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final void b(String str) {
        this.f7582a.b(str);
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final void b(String str, String str2, Bundle bundle) {
        this.f7582a.b(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final String c() {
        return this.f7582a.c();
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final void c(String str) {
        this.f7582a.c(str);
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final String d() {
        return this.f7582a.d();
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final String e() {
        return this.f7582a.e();
    }
}
