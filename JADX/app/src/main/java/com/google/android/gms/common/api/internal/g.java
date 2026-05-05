package com.google.android.gms.common.api.internal;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5038a;

    public g(Activity activity) {
        this.f5038a = com.google.android.gms.common.internal.q.a(activity, "Activity must not be null");
    }

    public boolean a() {
        return this.f5038a instanceof androidx.fragment.app.f;
    }

    public final boolean b() {
        return this.f5038a instanceof Activity;
    }

    public Activity c() {
        return (Activity) this.f5038a;
    }

    public androidx.fragment.app.f d() {
        return (androidx.fragment.app.f) this.f5038a;
    }
}
