package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.f;
import com.google.android.gms.common.internal.c;

/* JADX INFO: loaded from: classes.dex */
final class w implements c.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f.a f5058a;

    w(f.a aVar) {
        this.f5058a = aVar;
    }

    @Override // com.google.android.gms.common.internal.c.e
    public final void a() {
        f.this.q.post(new x(this));
    }
}
