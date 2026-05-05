package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
final class gq implements kc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ hc f7900a;

    gq(hc hcVar) {
        this.f7900a = hcVar;
    }

    @Override // com.google.android.gms.measurement.internal.kc
    public final void a(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.f7900a.b("auto", "_err", bundle);
        } else {
            this.f7900a.a("auto", "_err", bundle, str);
        }
    }
}
