package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.api.internal.f;

/* JADX INFO: loaded from: classes.dex */
final class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.common.b f5060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ f.c f5061b;

    y(f.c cVar, com.google.android.gms.common.b bVar) {
        this.f5061b = cVar;
        this.f5060a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a aVar = (f.a) f.this.m.get(this.f5061b.f5036c);
        if (aVar == null) {
            return;
        }
        if (!this.f5060a.b()) {
            aVar.b(this.f5060a);
            return;
        }
        f.c.a(this.f5061b, true);
        if (this.f5061b.f5035b.d()) {
            this.f5061b.a();
            return;
        }
        try {
            this.f5061b.f5035b.a(null, this.f5061b.f5035b.i());
        } catch (SecurityException e) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
            this.f5061b.f5035b.a("Failed to get service from broker.");
            aVar.b(new com.google.android.gms.common.b(10));
        }
    }
}
