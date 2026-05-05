package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.c;

/* JADX INFO: loaded from: classes.dex */
final class t implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ f f5054a;

    t(f fVar) {
        this.f5054a = fVar;
    }

    @Override // com.google.android.gms.common.api.internal.c.a
    public final void a(boolean z) {
        this.f5054a.q.sendMessage(this.f5054a.q.obtainMessage(1, Boolean.valueOf(z)));
    }
}
