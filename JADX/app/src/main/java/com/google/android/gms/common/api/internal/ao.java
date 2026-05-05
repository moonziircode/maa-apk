package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.f;
import com.google.android.gms.common.api.internal.i;

/* JADX INFO: loaded from: classes.dex */
public final class ao extends am<Void> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ad f4978c;

    public ao(ad adVar, com.google.android.gms.j.m<Void> mVar) {
        super(3, mVar);
        this.f4978c = adVar;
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
    @Override // com.google.android.gms.common.api.internal.am
    public final void d(f.a<?> aVar) throws RemoteException {
        this.f4978c.f4962a.a(aVar.b(), this.f4974b);
        i.a<?> aVarA = this.f4978c.f4962a.a();
        if (aVarA != null) {
            aVar.c().put(aVarA, this.f4978c);
        }
    }

    @Override // com.google.android.gms.common.api.internal.s
    public final com.google.android.gms.common.d[] a(f.a<?> aVar) {
        return this.f4978c.f4962a.c();
    }

    @Override // com.google.android.gms.common.api.internal.s
    public final boolean b(f.a<?> aVar) {
        return this.f4978c.f4962a.d();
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
