package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class oh implements og {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp<Boolean> f6238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gp<Long> f6239b;

    static {
        gm gmVar = new gm(gf.a("com.google.android.gms.measurement"));
        f6238a = gmVar.a("measurement.validation.internal_limits_internal_event_params", false);
        f6239b = gmVar.a("measurement.id.validation.internal_limits_internal_event_params", 0L);
    }

    @Override // com.google.android.gms.f.j.og
    public final boolean a() {
        return f6238a.a().booleanValue();
    }
}
