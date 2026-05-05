package com.google.firebase.crashlytics.a.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.analytics.connector.a f9637a;

    public e(com.google.firebase.analytics.connector.a aVar) {
        this.f9637a = aVar;
    }

    @Override // com.google.firebase.crashlytics.a.a.a
    public void logEvent(String str, Bundle bundle) {
        this.f9637a.a("clx", str, bundle);
    }
}
