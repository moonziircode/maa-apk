package com.google.android.gms.f.j;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ae extends x {
    protected ae() {
        this.f6298a.add(an.AND);
        this.f6298a.add(an.NOT);
        this.f6298a.add(an.OR);
    }

    @Override // com.google.android.gms.f.j.x
    public final q a(String str, et etVar, List<q> list) {
        an anVar = an.ADD;
        int iOrdinal = fu.a(str).ordinal();
        if (iOrdinal == 1) {
            fu.a(an.AND.name(), 2, list);
            q qVarA = etVar.a(list.get(0));
            return !qVarA.d().booleanValue() ? qVarA : etVar.a(list.get(1));
        }
        if (iOrdinal == 47) {
            fu.a(an.NOT.name(), 1, list);
            return new g(Boolean.valueOf(!etVar.a(list.get(0)).d().booleanValue()));
        }
        if (iOrdinal != 50) {
            return super.a(str);
        }
        fu.a(an.OR.name(), 2, list);
        q qVarA2 = etVar.a(list.get(0));
        return qVarA2.d().booleanValue() ? qVarA2 : etVar.a(list.get(1));
    }
}
