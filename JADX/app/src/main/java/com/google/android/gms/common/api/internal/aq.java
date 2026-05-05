package com.google.android.gms.common.api.internal;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.b.a<b<?>, com.google.android.gms.common.b> f4980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.b.a<b<?>, String> f4981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.j.m<Map<b<?>, String>> f4982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4983d;
    private boolean e;

    public final Set<b<?>> a() {
        return this.f4980a.keySet();
    }

    public final void a(b<?> bVar, com.google.android.gms.common.b bVar2, String str) {
        this.f4980a.put(bVar, bVar2);
        this.f4981b.put(bVar, str);
        this.f4983d--;
        if (!bVar2.b()) {
            this.e = true;
        }
        if (this.f4983d == 0) {
            if (this.e) {
                this.f4982c.a(new com.google.android.gms.common.api.c(this.f4980a));
            } else {
                this.f4982c.a(this.f4981b);
            }
        }
    }
}
