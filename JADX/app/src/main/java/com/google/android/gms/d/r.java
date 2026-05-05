package com.google.android.gms.d;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class r extends u<Void> {
    r(int i, int i2, Bundle bundle) {
        super(i, 2, bundle);
    }

    @Override // com.google.android.gms.d.u
    final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.d.u
    final void a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            a((Object) null);
        } else {
            a(new t(4, "Invalid response to one way request"));
        }
    }
}
