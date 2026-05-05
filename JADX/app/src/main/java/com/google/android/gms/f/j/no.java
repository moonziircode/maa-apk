package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class no implements nn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp<Boolean> f6212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gp<Boolean> f6213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gp<Long> f6214c;

    static {
        gm gmVar = new gm(gf.a("com.google.android.gms.measurement"));
        f6212a = gmVar.a("measurement.collection.efficient_engagement_reporting_enabled_2", true);
        f6213b = gmVar.a("measurement.collection.redundant_engagement_removal_enabled", false);
        f6214c = gmVar.a("measurement.id.collection.redundant_engagement_removal_enabled", 0L);
    }

    @Override // com.google.android.gms.f.j.nn
    public final boolean a() {
        return f6213b.a().booleanValue();
    }
}
