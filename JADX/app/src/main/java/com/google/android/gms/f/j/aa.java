package com.google.android.gms.f.j;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class aa extends x {
    protected aa() {
        this.f6298a.add(an.APPLY);
        this.f6298a.add(an.BLOCK);
        this.f6298a.add(an.BREAK);
        this.f6298a.add(an.CASE);
        this.f6298a.add(an.DEFAULT);
        this.f6298a.add(an.CONTINUE);
        this.f6298a.add(an.DEFINE_FUNCTION);
        this.f6298a.add(an.FN);
        this.f6298a.add(an.IF);
        this.f6298a.add(an.QUOTE);
        this.f6298a.add(an.RETURN);
        this.f6298a.add(an.SWITCH);
        this.f6298a.add(an.TERNARY);
    }

    private static q a(et etVar, List<q> list) {
        fu.b(an.FN.name(), 2, list);
        q qVarA = etVar.a(list.get(0));
        q qVarA2 = etVar.a(list.get(1));
        if (!(qVarA2 instanceof f)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", qVarA2.getClass().getCanonicalName()));
        }
        List<q> listI = ((f) qVarA2).i();
        List<q> arrayList = new ArrayList<>();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new p(qVarA.f(), listI, arrayList, etVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0129, code lost:
    
        if (r8.equals("continue") == false) goto L64;
     */
    @Override // com.google.android.gms.f.j.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.f.j.q a(java.lang.String r8, com.google.android.gms.f.j.et r9, java.util.List<com.google.android.gms.f.j.q> r10) {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.j.aa.a(java.lang.String, com.google.android.gms.f.j.et, java.util.List):com.google.android.gms.f.j.q");
    }
}
