package com.google.android.gms.f.j;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class aj extends x {
    protected aj() {
        this.f6298a.add(an.FOR_IN);
        this.f6298a.add(an.FOR_IN_CONST);
        this.f6298a.add(an.FOR_IN_LET);
        this.f6298a.add(an.FOR_LET);
        this.f6298a.add(an.FOR_OF);
        this.f6298a.add(an.FOR_OF_CONST);
        this.f6298a.add(an.FOR_OF_LET);
        this.f6298a.add(an.WHILE);
    }

    private static q a(ah ahVar, q qVar, q qVar2) {
        return a(ahVar, qVar.h(), qVar2);
    }

    private static q a(ah ahVar, Iterator<q> it, q qVar) {
        if (it != null) {
            while (it.hasNext()) {
                q qVarA = ahVar.a(it.next()).a((f) qVar);
                if (qVarA instanceof h) {
                    h hVar = (h) qVarA;
                    if ("break".equals(hVar.b())) {
                        return q.f;
                    }
                    if ("return".equals(hVar.b())) {
                        return hVar;
                    }
                }
            }
        }
        return q.f;
    }

    private static q b(ah ahVar, q qVar, q qVar2) {
        if (qVar instanceof Iterable) {
            return a(ahVar, (Iterator<q>) ((Iterable) qVar).iterator(), qVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    @Override // com.google.android.gms.f.j.x
    public final q a(String str, et etVar, List<q> list) {
        an anVar = an.ADD;
        int iOrdinal = fu.a(str).ordinal();
        if (iOrdinal == 65) {
            fu.a(an.WHILE.name(), 4, list);
            q qVar = list.get(0);
            q qVar2 = list.get(1);
            q qVar3 = list.get(2);
            q qVarA = etVar.a(list.get(3));
            if (etVar.a(qVar3).d().booleanValue()) {
                q qVarA2 = etVar.a((f) qVarA);
                if (qVarA2 instanceof h) {
                    h hVar = (h) qVarA2;
                    if ("break".equals(hVar.b())) {
                        return q.f;
                    }
                    if ("return".equals(hVar.b())) {
                        return hVar;
                    }
                }
            }
            while (etVar.a(qVar).d().booleanValue()) {
                q qVarA3 = etVar.a((f) qVarA);
                if (qVarA3 instanceof h) {
                    h hVar2 = (h) qVarA3;
                    if ("break".equals(hVar2.b())) {
                        return q.f;
                    }
                    if ("return".equals(hVar2.b())) {
                        return hVar2;
                    }
                }
                etVar.a(qVar2);
            }
            return q.f;
        }
        switch (iOrdinal) {
            case 26:
                fu.a(an.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                String strF = list.get(0).f();
                return a(new ai(etVar, strF), etVar.a(list.get(1)), etVar.a(list.get(2)));
            case 27:
                fu.a(an.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                String strF2 = list.get(0).f();
                return a(new af(etVar, strF2), etVar.a(list.get(1)), etVar.a(list.get(2)));
            case 28:
                fu.a(an.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                String strF3 = list.get(0).f();
                return a(new ag(etVar, strF3), etVar.a(list.get(1)), etVar.a(list.get(2)));
            case 29:
                fu.a(an.FOR_LET.name(), 4, list);
                q qVarA4 = etVar.a(list.get(0));
                if (!(qVarA4 instanceof f)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                f fVar = (f) qVarA4;
                q qVar4 = list.get(1);
                q qVar5 = list.get(2);
                q qVarA5 = etVar.a(list.get(3));
                et etVarA = etVar.a();
                for (int i = 0; i < fVar.b(); i++) {
                    String strF4 = fVar.a(i).f();
                    etVarA.c(strF4, etVar.a(strF4));
                }
                while (etVar.a(qVar4).d().booleanValue()) {
                    q qVarA6 = etVar.a((f) qVarA5);
                    if (qVarA6 instanceof h) {
                        h hVar3 = (h) qVarA6;
                        if ("break".equals(hVar3.b())) {
                            return q.f;
                        }
                        if ("return".equals(hVar3.b())) {
                            return hVar3;
                        }
                    }
                    et etVarA2 = etVar.a();
                    for (int i2 = 0; i2 < fVar.b(); i2++) {
                        String strF5 = fVar.a(i2).f();
                        etVarA2.c(strF5, etVarA.a(strF5));
                    }
                    etVarA2.a(qVar5);
                    etVarA = etVarA2;
                }
                return q.f;
            case 30:
                fu.a(an.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                String strF6 = list.get(0).f();
                return b(new ai(etVar, strF6), etVar.a(list.get(1)), etVar.a(list.get(2)));
            case 31:
                fu.a(an.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                String strF7 = list.get(0).f();
                return b(new af(etVar, strF7), etVar.a(list.get(1)), etVar.a(list.get(2)));
            case 32:
                fu.a(an.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                String strF8 = list.get(0).f();
                return b(new ag(etVar, strF8), etVar.a(list.get(1)), etVar.a(list.get(2)));
            default:
                return super.a(str);
        }
    }
}
