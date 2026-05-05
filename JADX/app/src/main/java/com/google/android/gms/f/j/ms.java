package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class ms implements mr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp<Boolean> f6181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gp<Boolean> f6182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gp<Boolean> f6183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final gp<Long> f6184d;
    public static final gp<Long> e;

    static {
        gm gmVar = new gm(gf.a("com.google.android.gms.measurement"));
        f6181a = gmVar.a("measurement.client.consent_state_v1", true);
        f6182b = gmVar.a("measurement.client.3p_consent_state_v1", true);
        f6183c = gmVar.a("measurement.service.consent_state_v1_W36", true);
        f6184d = gmVar.a("measurement.id.service.consent_state_v1_W36", 0L);
        e = gmVar.a("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.f.j.mr
    public final long a() {
        return e.a().longValue();
    }
}
