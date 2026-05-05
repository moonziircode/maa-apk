package com.google.android.gms.d;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class w extends u<Bundle> {
    w(int i, int i2, Bundle bundle) {
        super(i, 1, bundle);
    }

    @Override // com.google.android.gms.d.u
    final boolean a() {
        return false;
    }

    @Override // com.google.android.gms.d.u
    final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        a(bundle2);
    }
}
