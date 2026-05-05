package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
final class jw implements kr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final kd f6087a = new ju();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kd f6088b;

    public jw() {
        kd kdVar;
        kd[] kdVarArr = new kd[2];
        kdVarArr[0] = ir.a();
        try {
            kdVar = (kd) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            kdVar = f6087a;
        }
        kdVarArr[1] = kdVar;
        jv jvVar = new jv(kdVarArr);
        jf.a(jvVar, "messageInfoFactory");
        this.f6088b = jvVar;
    }

    private static boolean a(kc kcVar) {
        return kcVar.c() == 1;
    }

    @Override // com.google.android.gms.f.j.kr
    public final <T> kq<T> a(Class<T> cls) {
        ks.a((Class<?>) cls);
        kc kcVarA = this.f6088b.a(cls);
        return kcVarA.b() ? iw.class.isAssignableFrom(cls) ? kj.a(ks.c(), il.b(), kcVarA.a()) : kj.a(ks.a(), il.a(), kcVarA.a()) : iw.class.isAssignableFrom(cls) ? a(kcVarA) ? ki.a(cls, kcVarA, kl.b(), js.b(), ks.c(), il.b(), kb.b()) : ki.a(cls, kcVarA, kl.b(), js.b(), ks.c(), (ij<?>) null, kb.b()) : a(kcVarA) ? ki.a(cls, kcVarA, kl.a(), js.a(), ks.a(), il.a(), kb.a()) : ki.a(cls, kcVarA, kl.a(), js.a(), ks.b(), (ij<?>) null, kb.a());
    }
}
