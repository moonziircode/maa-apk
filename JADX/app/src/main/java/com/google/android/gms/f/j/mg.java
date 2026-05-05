package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class mg implements mf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp<Boolean> f6165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gp<Boolean> f6166b;

    static {
        gm gmVar = new gm(gf.a("com.google.android.gms.measurement"));
        f6165a = gmVar.a("measurement.androidId.delete_feature", true);
        f6166b = gmVar.a("measurement.log_androidId_enabled", false);
    }

    @Override // com.google.android.gms.f.j.mf
    public final boolean a() {
        return f6165a.a().booleanValue();
    }
}
