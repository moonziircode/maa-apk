package com.google.firebase.crashlytics.a.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class f implements a {
    @Override // com.google.firebase.crashlytics.a.a.a
    public void logEvent(String str, Bundle bundle) {
        com.google.firebase.crashlytics.a.c.a().a("Skipping logging Crashlytics event to Firebase, no Firebase Analytics");
    }
}
