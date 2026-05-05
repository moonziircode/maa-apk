package com.google.firebase.crashlytics;

import android.os.Bundle;
import com.google.firebase.analytics.connector.a;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class b implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.crashlytics.a.a.b f10074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.firebase.crashlytics.a.a.b f10075b;

    b() {
    }

    public void a(com.google.firebase.crashlytics.a.a.b bVar) {
        this.f10074a = bVar;
    }

    public void b(com.google.firebase.crashlytics.a.a.b bVar) {
        this.f10075b = bVar;
    }

    @Override // com.google.firebase.analytics.connector.a.b
    public void a(int i, Bundle bundle) {
        String string;
        com.google.firebase.crashlytics.a.c.a().b(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        a(string, bundle2);
    }

    private void a(String str, Bundle bundle) {
        com.google.firebase.crashlytics.a.a.b bVar;
        if ("clx".equals(bundle.getString("_o"))) {
            bVar = this.f10074a;
        } else {
            bVar = this.f10075b;
        }
        a(bVar, str, bundle);
    }

    private static void a(com.google.firebase.crashlytics.a.a.b bVar, String str, Bundle bundle) {
        if (bVar == null) {
            return;
        }
        bVar.a(str, bundle);
    }
}
