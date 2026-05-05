package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
final class jt implements kc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jw f8102a;

    jt(jw jwVar) {
        this.f8102a = jwVar;
    }

    @Override // com.google.android.gms.measurement.internal.kc
    public final void a(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.f8102a.z_().b(new js(this, str, "_err", bundle));
        } else if (this.f8102a.n != null) {
            this.f8102a.n.y_().K_().a("AppId not known when logging event", "_err");
        }
    }
}
