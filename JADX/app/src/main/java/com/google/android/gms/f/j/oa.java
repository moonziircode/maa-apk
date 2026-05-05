package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class oa implements nz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp<Long> f6229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gp<Boolean> f6230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gp<Boolean> f6231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final gp<Boolean> f6232d;
    public static final gp<Long> e;

    static {
        gm gmVar = new gm(gf.a("com.google.android.gms.measurement"));
        f6229a = gmVar.a("measurement.id.lifecycle.app_in_background_parameter", 0L);
        f6230b = gmVar.a("measurement.lifecycle.app_backgrounded_engagement", false);
        f6231c = gmVar.a("measurement.lifecycle.app_backgrounded_tracking", true);
        f6232d = gmVar.a("measurement.lifecycle.app_in_background_parameter", false);
        e = gmVar.a("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override // com.google.android.gms.f.j.nz
    public final boolean a() {
        return f6230b.a().booleanValue();
    }

    @Override // com.google.android.gms.f.j.nz
    public final boolean b() {
        return f6232d.a().booleanValue();
    }
}
