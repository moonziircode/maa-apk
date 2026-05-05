package com.google.android.gms.f.j;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class kz extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ nb f6123c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    kz(ma maVar, String str, nb nbVar) {
        super("getValue");
        this.f6123c = nbVar;
    }

    @Override // com.google.android.gms.f.j.j
    public final q a(et etVar, List<q> list) {
        fu.a("getValue", 2, list);
        q qVarA = etVar.a(list.get(0));
        q qVarA2 = etVar.a(list.get(1));
        String strA = this.f6123c.a(qVarA.f());
        return strA != null ? new u(strA) : qVarA2;
    }
}
