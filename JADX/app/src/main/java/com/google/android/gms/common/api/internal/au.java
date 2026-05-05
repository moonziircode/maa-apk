package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* JADX INFO: loaded from: classes.dex */
final class au extends ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Dialog f4991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ as f4992b;

    au(as asVar, Dialog dialog) {
        this.f4992b = asVar;
        this.f4991a = dialog;
    }

    @Override // com.google.android.gms.common.api.internal.ab
    public final void a() {
        this.f4992b.f4987a.g();
        if (this.f4991a.isShowing()) {
            this.f4991a.dismiss();
        }
    }
}
