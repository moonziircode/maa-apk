package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class mv implements mu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp<Boolean> f6187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gp<Boolean> f6188b;

    static {
        gm gmVar = new gm(gf.a("com.google.android.gms.measurement"));
        f6187a = gmVar.a("measurement.euid.client.dev", false);
        f6188b = gmVar.a("measurement.euid.service", false);
    }

    @Override // com.google.android.gms.f.j.mu
    public final boolean a() {
        return f6187a.a().booleanValue();
    }

    @Override // com.google.android.gms.f.j.mu
    public final boolean b() {
        return f6188b.a().booleanValue();
    }
}
