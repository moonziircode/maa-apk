package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;

/* JADX INFO: loaded from: classes.dex */
final class ch implements dl {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final cr f5480b = new ci();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cr f5481a;

    public ch() {
        this(new cj(bi.a(), a()));
    }

    private ch(cr crVar) {
        this.f5481a = (cr) bl.a(crVar, "messageInfoFactory");
    }

    private static cr a() {
        try {
            return (cr) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f5480b;
        }
    }

    private static boolean a(cq cqVar) {
        return cqVar.a() == bj.g.h;
    }

    @Override // com.google.android.gms.f.d.dl
    public final <T> dk<T> a(Class<T> cls) {
        dm.a((Class<?>) cls);
        cq cqVarB = this.f5481a.b(cls);
        if (cqVarB.b()) {
            return bj.class.isAssignableFrom(cls) ? cy.a(dm.c(), az.a(), cqVarB.c()) : cy.a(dm.a(), az.b(), cqVarB.c());
        }
        if (!bj.class.isAssignableFrom(cls)) {
            boolean zA = a(cqVarB);
            da daVarA = dc.a();
            cb cbVarA = cb.a();
            return zA ? cw.a(cls, cqVarB, daVarA, cbVarA, dm.a(), az.b(), cp.a()) : cw.a(cls, cqVarB, daVarA, cbVarA, dm.b(), (aw<?>) null, cp.a());
        }
        boolean zA2 = a(cqVarB);
        da daVarB = dc.b();
        cb cbVarB = cb.b();
        ec<?, ?> ecVarC = dm.c();
        return zA2 ? cw.a(cls, cqVarB, daVarB, cbVarB, ecVarC, az.a(), cp.b()) : cw.a(cls, cqVarB, daVarB, cbVarB, ecVarC, (aw<?>) null, cp.b());
    }
}
