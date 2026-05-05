package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.f;
import com.google.android.gms.common.api.internal.i;

/* JADX INFO: loaded from: classes.dex */
public final class ap extends am<Boolean> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i.a<?> f4979c;

    public ap(i.a<?> aVar, com.google.android.gms.j.m<Boolean> mVar) {
        super(4, mVar);
        this.f4979c = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.am, com.google.android.gms.common.api.internal.ae
    public final /* bridge */ /* synthetic */ void a(ay ayVar, boolean z) {
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v5 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    @Override // com.google.android.gms.common.api.internal.am
    public final void d(com.google.android.gms.common.api.internal.f.a<?> r4) throws android.os.RemoteException {
        /*
            r3 = this;
            java.util.Map r0 = r4.c()
            com.google.android.gms.common.api.internal.i$a<?> r1 = r3.f4979c
            java.lang.Object r0 = r0.remove(r1)
            com.google.android.gms.common.api.internal.ad r0 = (com.google.android.gms.common.api.internal.ad) r0
            if (r0 == 0) goto L1f
            com.google.android.gms.common.api.internal.q<com.google.android.gms.common.api.a$b, ?> r1 = r0.f4963b
            com.google.android.gms.common.api.a$f r4 = r4.b()
            com.google.android.gms.j.m<T> r2 = r3.f4974b
            r1.a(r4, r2)
            com.google.android.gms.common.api.internal.l<com.google.android.gms.common.api.a$b, ?> r4 = r0.f4962a
            r4.b()
            return
        L1f:
            com.google.android.gms.j.m<T> r4 = r3.f4974b
            r0 = 0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r4.b(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.ap.d(com.google.android.gms.common.api.internal.f$a):void");
    }

    @Override // com.google.android.gms.common.api.internal.s
    public final com.google.android.gms.common.d[] a(f.a<?> aVar) {
        ad adVar = aVar.c().get(this.f4979c);
        if (adVar == null) {
            return null;
        }
        return adVar.f4962a.c();
    }

    @Override // com.google.android.gms.common.api.internal.s
    public final boolean b(f.a<?> aVar) {
        ad adVar = aVar.c().get(this.f4979c);
        return adVar != null && adVar.f4962a.d();
    }

    @Override // com.google.android.gms.common.api.internal.am, com.google.android.gms.common.api.internal.ae
    public final /* bridge */ /* synthetic */ void a(Exception exc) {
        super.a(exc);
    }

    @Override // com.google.android.gms.common.api.internal.am, com.google.android.gms.common.api.internal.ae
    public final /* bridge */ /* synthetic */ void a(Status status) {
        super.a(status);
    }
}
