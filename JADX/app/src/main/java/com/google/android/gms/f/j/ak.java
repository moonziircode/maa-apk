package com.google.android.gms.f.j;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ak extends x {
    protected ak() {
        this.f6298a.add(an.ADD);
        this.f6298a.add(an.DIVIDE);
        this.f6298a.add(an.MODULUS);
        this.f6298a.add(an.MULTIPLY);
        this.f6298a.add(an.NEGATE);
        this.f6298a.add(an.POST_DECREMENT);
        this.f6298a.add(an.POST_INCREMENT);
        this.f6298a.add(an.PRE_DECREMENT);
        this.f6298a.add(an.PRE_INCREMENT);
        this.f6298a.add(an.SUBTRACT);
    }

    @Override // com.google.android.gms.f.j.x
    public final q a(String str, et etVar, List<q> list) {
        an anVar = an.ADD;
        int iOrdinal = fu.a(str).ordinal();
        if (iOrdinal == 0) {
            fu.a(an.ADD.name(), 2, list);
            q qVarA = etVar.a(list.get(0));
            q qVarA2 = etVar.a(list.get(1));
            if (!(qVarA instanceof m) && !(qVarA instanceof u) && !(qVarA2 instanceof m) && !(qVarA2 instanceof u)) {
                return new i(Double.valueOf(qVarA.e().doubleValue() + qVarA2.e().doubleValue()));
            }
            String strValueOf = String.valueOf(qVarA.f());
            String strValueOf2 = String.valueOf(qVarA2.f());
            return new u(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
        }
        if (iOrdinal == 21) {
            fu.a(an.DIVIDE.name(), 2, list);
            return new i(Double.valueOf(etVar.a(list.get(0)).e().doubleValue() / etVar.a(list.get(1)).e().doubleValue()));
        }
        if (iOrdinal == 59) {
            fu.a(an.SUBTRACT.name(), 2, list);
            return new i(Double.valueOf(etVar.a(list.get(0)).e().doubleValue() + new i(Double.valueOf(-etVar.a(list.get(1)).e().doubleValue())).e().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            fu.a(str, 2, list);
            q qVarA3 = etVar.a(list.get(0));
            etVar.a(list.get(1));
            return qVarA3;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            fu.a(str, 1, list);
            return etVar.a(list.get(0));
        }
        switch (iOrdinal) {
            case 44:
                fu.a(an.MODULUS.name(), 2, list);
                return new i(Double.valueOf(etVar.a(list.get(0)).e().doubleValue() % etVar.a(list.get(1)).e().doubleValue()));
            case 45:
                fu.a(an.MULTIPLY.name(), 2, list);
                return new i(Double.valueOf(etVar.a(list.get(0)).e().doubleValue() * etVar.a(list.get(1)).e().doubleValue()));
            case 46:
                fu.a(an.NEGATE.name(), 1, list);
                return new i(Double.valueOf(-etVar.a(list.get(0)).e().doubleValue()));
            default:
                return super.a(str);
        }
    }
}
