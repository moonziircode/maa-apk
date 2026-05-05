package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class nl implements nk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp<Boolean> f6207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gp<Boolean> f6208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gp<Boolean> f6209c;

    static {
        gm gmVar = new gm(gf.a("com.google.android.gms.measurement"));
        f6207a = gmVar.a("measurement.client.sessions.check_on_reset_and_enable2", true);
        f6208b = gmVar.a("measurement.client.sessions.check_on_startup", true);
        f6209c = gmVar.a("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // com.google.android.gms.f.j.nk
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.f.j.nk
    public final boolean b() {
        return f6207a.a().booleanValue();
    }
}
