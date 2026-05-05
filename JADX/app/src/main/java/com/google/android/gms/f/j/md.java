package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class md implements mc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp<Boolean> f6161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gp<Boolean> f6162b;

    static {
        gm gmVarA = new gm(gf.a("com.google.android.gms.measurement")).a();
        f6161a = gmVarA.a("measurement.adid_zero.service", false);
        f6162b = gmVarA.a("measurement.adid_zero.remove_lair_if_adidzero_false", true);
    }

    @Override // com.google.android.gms.f.j.mc
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.f.j.mc
    public final boolean b() {
        return f6161a.a().booleanValue();
    }

    @Override // com.google.android.gms.f.j.mc
    public final boolean c() {
        return f6162b.a().booleanValue();
    }
}
