package com.google.android.gms.f.j;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z extends x {
    public z() {
        this.f6298a.add(an.EQUALS);
        this.f6298a.add(an.GREATER_THAN);
        this.f6298a.add(an.GREATER_THAN_EQUALS);
        this.f6298a.add(an.IDENTITY_EQUALS);
        this.f6298a.add(an.IDENTITY_NOT_EQUALS);
        this.f6298a.add(an.LESS_THAN);
        this.f6298a.add(an.LESS_THAN_EQUALS);
        this.f6298a.add(an.NOT_EQUALS);
    }

    private static boolean a(q qVar, q qVar2) {
        if (qVar.getClass().equals(qVar2.getClass())) {
            if ((qVar instanceof v) || (qVar instanceof o)) {
                return true;
            }
            if (!(qVar instanceof i)) {
                return qVar instanceof u ? qVar.f().equals(qVar2.f()) : qVar instanceof g ? qVar.d().equals(qVar2.d()) : qVar == qVar2;
            }
            if (Double.isNaN(qVar.e().doubleValue()) || Double.isNaN(qVar2.e().doubleValue())) {
                return false;
            }
            return qVar.e().equals(qVar2.e());
        }
        if (((qVar instanceof v) || (qVar instanceof o)) && ((qVar2 instanceof v) || (qVar2 instanceof o))) {
            return true;
        }
        boolean z = qVar instanceof i;
        if (z && (qVar2 instanceof u)) {
            return a(qVar, new i(qVar2.e()));
        }
        boolean z2 = qVar instanceof u;
        if (z2 && (qVar2 instanceof i)) {
            return a(new i(qVar.e()), qVar2);
        }
        if (qVar instanceof g) {
            return a(new i(qVar.e()), qVar2);
        }
        if (qVar2 instanceof g) {
            return a(qVar, new i(qVar2.e()));
        }
        if ((z2 || z) && (qVar2 instanceof m)) {
            return a(qVar, new u(qVar2.f()));
        }
        if ((qVar instanceof m) && ((qVar2 instanceof u) || (qVar2 instanceof i))) {
            return a(new u(qVar.f()), qVar2);
        }
        return false;
    }

    private static boolean b(q qVar, q qVar2) {
        if (qVar instanceof m) {
            qVar = new u(qVar.f());
        }
        if (qVar2 instanceof m) {
            qVar2 = new u(qVar2.f());
        }
        if ((qVar instanceof u) && (qVar2 instanceof u)) {
            return qVar.f().compareTo(qVar2.f()) < 0;
        }
        double dDoubleValue = qVar.e().doubleValue();
        double dDoubleValue2 = qVar2.e().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || Double.compare(dDoubleValue, dDoubleValue2) >= 0) ? false : true;
    }

    private static boolean c(q qVar, q qVar2) {
        if (qVar instanceof m) {
            qVar = new u(qVar.f());
        }
        if (qVar2 instanceof m) {
            qVar2 = new u(qVar2.f());
        }
        return (((qVar instanceof u) && (qVar2 instanceof u)) || !(Double.isNaN(qVar.e().doubleValue()) || Double.isNaN(qVar2.e().doubleValue()))) && !b(qVar2, qVar);
    }

    @Override // com.google.android.gms.f.j.x
    public final q a(String str, et etVar, List<q> list) {
        boolean zA;
        boolean zA2;
        fu.a(fu.a(str).name(), 2, list);
        q qVarA = etVar.a(list.get(0));
        q qVarA2 = etVar.a(list.get(1));
        int iOrdinal = fu.a(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal == 48) {
                zA2 = a(qVarA, qVarA2);
            } else if (iOrdinal == 42) {
                zA = b(qVarA, qVarA2);
            } else if (iOrdinal != 43) {
                switch (iOrdinal) {
                    case 37:
                        zA = b(qVarA2, qVarA);
                        break;
                    case 38:
                        zA = c(qVarA2, qVarA);
                        break;
                    case 39:
                        zA = fu.a(qVarA, qVarA2);
                        break;
                    case 40:
                        zA2 = fu.a(qVarA, qVarA2);
                        break;
                    default:
                        return super.a(str);
                }
            } else {
                zA = c(qVarA, qVarA2);
            }
            zA = !zA2;
        } else {
            zA = a(qVarA, qVarA2);
        }
        return zA ? q.k : q.l;
    }
}
