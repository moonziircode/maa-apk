package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class nx implements nw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp<Boolean> f6223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gp<Boolean> f6224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gp<Boolean> f6225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final gp<Long> f6226d;

    static {
        gm gmVar = new gm(gf.a("com.google.android.gms.measurement"));
        f6223a = gmVar.a("measurement.sdk.collection.enable_extend_user_property_size", true);
        f6224b = gmVar.a("measurement.sdk.collection.last_deep_link_referrer2", true);
        f6225c = gmVar.a("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        f6226d = gmVar.a("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.f.j.nw
    public final boolean a() {
        return f6223a.a().booleanValue();
    }

    @Override // com.google.android.gms.f.j.nw
    public final boolean b() {
        return f6225c.a().booleanValue();
    }
}
