package com.google.android.gms.common.api.internal;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public class az extends ar {
    private final androidx.b.b<b<?>> e;
    private final f f;

    public static void a(Activity activity, f fVar, b<?> bVar) {
        h hVarA = a(activity);
        az azVar = (az) hVarA.a("ConnectionlessLifecycleHelper", az.class);
        if (azVar == null) {
            azVar = new az(hVarA, fVar);
        }
        com.google.android.gms.common.internal.q.a(bVar, "ApiKey cannot be null");
        azVar.e.add(bVar);
        fVar.a(azVar);
    }

    private az(h hVar, f fVar) {
        this(hVar, fVar, com.google.android.gms.common.e.a());
    }

    private az(h hVar, f fVar, com.google.android.gms.common.e eVar) {
        super(hVar, eVar);
        this.e = new androidx.b.b<>();
        this.f = fVar;
        this.f4957a.a("ConnectionlessLifecycleHelper", this);
    }

    @Override // com.google.android.gms.common.api.internal.ar, com.google.android.gms.common.api.internal.LifecycleCallback
    public void b() {
        super.b();
        i();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void c() {
        super.c();
        i();
    }

    @Override // com.google.android.gms.common.api.internal.ar, com.google.android.gms.common.api.internal.LifecycleCallback
    public void d() {
        super.d();
        this.f.b(this);
    }

    @Override // com.google.android.gms.common.api.internal.ar
    protected final void a(com.google.android.gms.common.b bVar, int i) {
        this.f.b(bVar, i);
    }

    @Override // com.google.android.gms.common.api.internal.ar
    protected final void f() {
        this.f.b();
    }

    final androidx.b.b<b<?>> h() {
        return this.e;
    }

    private final void i() {
        if (this.e.isEmpty()) {
            return;
        }
        this.f.a(this);
    }
}
