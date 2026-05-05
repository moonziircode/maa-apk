package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class ni implements nh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp<Boolean> f6201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gp<Boolean> f6202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gp<Boolean> f6203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final gp<Boolean> f6204d;

    static {
        gm gmVar = new gm(gf.a("com.google.android.gms.measurement"));
        f6201a = gmVar.a("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f6202b = gmVar.a("measurement.audience.refresh_event_count_filters_timestamp", false);
        f6203c = gmVar.a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f6204d = gmVar.a("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.f.j.nh
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.f.j.nh
    public final boolean b() {
        return f6202b.a().booleanValue();
    }

    @Override // com.google.android.gms.f.j.nh
    public final boolean c() {
        return f6203c.a().booleanValue();
    }

    @Override // com.google.android.gms.f.j.nh
    public final boolean d() {
        return f6204d.a().booleanValue();
    }
}
