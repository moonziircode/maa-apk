package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class oq implements op {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp<Boolean> f6251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gp<Long> f6252b;

    static {
        gm gmVar = new gm(gf.a("com.google.android.gms.measurement"));
        f6251a = gmVar.a("measurement.module.pixie.ees", false);
        f6252b = gmVar.a("measurement.id.module.pixie.ees", 0L);
    }

    @Override // com.google.android.gms.f.j.op
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.f.j.op
    public final boolean b() {
        return f6251a.a().booleanValue();
    }
}
