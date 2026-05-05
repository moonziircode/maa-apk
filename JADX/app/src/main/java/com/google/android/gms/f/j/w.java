package com.google.android.gms.f.j;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w extends x {
    public w() {
        this.f6298a.add(an.BITWISE_AND);
        this.f6298a.add(an.BITWISE_LEFT_SHIFT);
        this.f6298a.add(an.BITWISE_NOT);
        this.f6298a.add(an.BITWISE_OR);
        this.f6298a.add(an.BITWISE_RIGHT_SHIFT);
        this.f6298a.add(an.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.f6298a.add(an.BITWISE_XOR);
    }

    @Override // com.google.android.gms.f.j.x
    public final q a(String str, et etVar, List<q> list) {
        an anVar = an.ADD;
        switch (fu.a(str).ordinal()) {
            case 4:
                fu.a(an.BITWISE_AND.name(), 2, list);
                return new i(Double.valueOf(fu.b(etVar.a(list.get(0)).e().doubleValue()) & fu.b(etVar.a(list.get(1)).e().doubleValue())));
            case 5:
                fu.a(an.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new i(Double.valueOf(fu.b(etVar.a(list.get(0)).e().doubleValue()) << ((int) (fu.c(etVar.a(list.get(1)).e().doubleValue()) & 31))));
            case 6:
                fu.a(an.BITWISE_NOT.name(), 1, list);
                return new i(Double.valueOf(~fu.b(etVar.a(list.get(0)).e().doubleValue())));
            case 7:
                fu.a(an.BITWISE_OR.name(), 2, list);
                return new i(Double.valueOf(fu.b(etVar.a(list.get(0)).e().doubleValue()) | fu.b(etVar.a(list.get(1)).e().doubleValue())));
            case 8:
                fu.a(an.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new i(Double.valueOf(fu.b(etVar.a(list.get(0)).e().doubleValue()) >> ((int) (fu.c(etVar.a(list.get(1)).e().doubleValue()) & 31))));
            case 9:
                fu.a(an.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new i(Double.valueOf(fu.c(etVar.a(list.get(0)).e().doubleValue()) >>> ((int) (fu.c(etVar.a(list.get(1)).e().doubleValue()) & 31))));
            case 10:
                fu.a(an.BITWISE_XOR.name(), 2, list);
                return new i(Double.valueOf(fu.b(etVar.a(list.get(0)).e().doubleValue()) ^ fu.b(etVar.a(list.get(1)).e().doubleValue())));
            default:
                return super.a(str);
        }
    }
}
