package com.google.android.gms.measurement;

import android.os.Bundle;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.measurement.internal.ey;
import com.google.android.gms.measurement.internal.hc;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ey f7579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final hc f7580b;

    public a(ey eyVar) {
        super(null);
        q.a(eyVar);
        this.f7579a = eyVar;
        this.f7580b = eyVar.p();
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final int a(String str) {
        this.f7580b.a(str);
        return 25;
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final long a() {
        return this.f7579a.u().g();
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final List<Bundle> a(String str, String str2) {
        return this.f7580b.a(str, str2);
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final Map<String, Object> a(String str, String str2, boolean z) {
        return this.f7580b.a(str, str2, z);
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final void a(Bundle bundle) {
        this.f7580b.b(bundle);
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final void a(String str, String str2, Bundle bundle) {
        this.f7579a.p().a(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final String b() {
        return this.f7580b.o();
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final void b(String str) {
        this.f7579a.d().a(str, this.f7579a.c().b());
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final void b(String str, String str2, Bundle bundle) {
        this.f7580b.b(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final String c() {
        return this.f7580b.p();
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final void c(String str) {
        this.f7579a.d().b(str, this.f7579a.c().b());
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final String d() {
        return this.f7580b.q();
    }

    @Override // com.google.android.gms.measurement.internal.hd
    public final String e() {
        return this.f7580b.o();
    }
}
