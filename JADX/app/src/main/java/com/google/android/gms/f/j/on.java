package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class on implements om {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp<Boolean> f6245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gp<Double> f6246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gp<Long> f6247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final gp<Long> f6248d;
    public static final gp<String> e;

    static {
        gm gmVar = new gm(gf.a("com.google.android.gms.measurement"));
        f6245a = gmVar.a("measurement.test.boolean_flag", false);
        f6246b = gmVar.a("measurement.test.double_flag", -3.0d);
        f6247c = gmVar.a("measurement.test.int_flag", -2L);
        f6248d = gmVar.a("measurement.test.long_flag", -1L);
        e = gmVar.a("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.f.j.om
    public final double a() {
        return f6246b.a().doubleValue();
    }

    @Override // com.google.android.gms.f.j.om
    public final long b() {
        return f6247c.a().longValue();
    }

    @Override // com.google.android.gms.f.j.om
    public final long c() {
        return f6248d.a().longValue();
    }

    @Override // com.google.android.gms.f.j.om
    public final String d() {
        return e.a();
    }

    @Override // com.google.android.gms.f.j.om
    public final boolean e() {
        return f6245a.a().booleanValue();
    }
}
