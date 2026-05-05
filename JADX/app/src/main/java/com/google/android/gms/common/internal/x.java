package com.google.android.gms.common.internal;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
final class x extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Intent f5202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.common.api.internal.h f5203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ int f5204c = 2;

    x(Intent intent, com.google.android.gms.common.api.internal.h hVar, int i) {
        this.f5202a = intent;
        this.f5203b = hVar;
    }

    @Override // com.google.android.gms.common.internal.u
    public final void a() {
        Intent intent = this.f5202a;
        if (intent != null) {
            this.f5203b.startActivityForResult(intent, this.f5204c);
        }
    }
}
