package com.google.android.gms.f.j;

import com.karumi.dexter.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class am extends x {
    protected am() {
        this.f6298a.add(an.ASSIGN);
        this.f6298a.add(an.CONST);
        this.f6298a.add(an.CREATE_ARRAY);
        this.f6298a.add(an.CREATE_OBJECT);
        this.f6298a.add(an.EXPRESSION_LIST);
        this.f6298a.add(an.GET);
        this.f6298a.add(an.GET_INDEX);
        this.f6298a.add(an.GET_PROPERTY);
        this.f6298a.add(an.NULL);
        this.f6298a.add(an.SET_PROPERTY);
        this.f6298a.add(an.TYPEOF);
        this.f6298a.add(an.UNDEFINED);
        this.f6298a.add(an.VAR);
    }

    @Override // com.google.android.gms.f.j.x
    public final q a(String str, et etVar, List<q> list) {
        String str2;
        an anVar = an.ADD;
        int iOrdinal = fu.a(str).ordinal();
        int i = 0;
        if (iOrdinal == 3) {
            fu.a(an.ASSIGN.name(), 2, list);
            q qVarA = etVar.a(list.get(0));
            if (!(qVarA instanceof u)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", qVarA.getClass().getCanonicalName()));
            }
            if (!etVar.b(qVarA.f())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", qVarA.f()));
            }
            q qVarA2 = etVar.a(list.get(1));
            etVar.c(qVarA.f(), qVarA2);
            return qVarA2;
        }
        if (iOrdinal == 14) {
            fu.b(an.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            for (int i2 = 0; i2 < list.size() - 1; i2 += 2) {
                q qVarA3 = etVar.a(list.get(i2));
                if (!(qVarA3 instanceof u)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", qVarA3.getClass().getCanonicalName()));
                }
                etVar.b(qVarA3.f(), etVar.a(list.get(i2 + 1)));
            }
            return q.f;
        }
        if (iOrdinal == 24) {
            fu.b(an.EXPRESSION_LIST.name(), 1, list);
            q qVarA4 = q.f;
            while (i < list.size()) {
                qVarA4 = etVar.a(list.get(i));
                if (qVarA4 instanceof h) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i++;
            }
            return qVarA4;
        }
        if (iOrdinal == 33) {
            fu.a(an.GET.name(), 1, list);
            q qVarA5 = etVar.a(list.get(0));
            if (qVarA5 instanceof u) {
                return etVar.a(qVarA5.f());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", qVarA5.getClass().getCanonicalName()));
        }
        if (iOrdinal == 49) {
            fu.a(an.NULL.name(), 0, list);
            return q.g;
        }
        if (iOrdinal == 58) {
            fu.a(an.SET_PROPERTY.name(), 3, list);
            q qVarA6 = etVar.a(list.get(0));
            q qVarA7 = etVar.a(list.get(1));
            q qVarA8 = etVar.a(list.get(2));
            if (qVarA6 == q.f || qVarA6 == q.g) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", qVarA7.f(), qVarA6.f()));
            }
            if ((qVarA6 instanceof f) && (qVarA7 instanceof i)) {
                ((f) qVarA6).b(qVarA7.e().intValue(), qVarA8);
            } else if (qVarA6 instanceof m) {
                ((m) qVarA6).a(qVarA7.f(), qVarA8);
            }
            return qVarA8;
        }
        if (iOrdinal == 17) {
            if (list.isEmpty()) {
                return new f();
            }
            f fVar = new f();
            Iterator<q> it = list.iterator();
            while (it.hasNext()) {
                q qVarA9 = etVar.a(it.next());
                if (qVarA9 instanceof h) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                fVar.b(i, qVarA9);
                i++;
            }
            return fVar;
        }
        if (iOrdinal == 18) {
            if (list.isEmpty()) {
                return new n();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            n nVar = new n();
            while (i < list.size() - 1) {
                q qVarA10 = etVar.a(list.get(i));
                q qVarA11 = etVar.a(list.get(i + 1));
                if ((qVarA10 instanceof h) || (qVarA11 instanceof h)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                nVar.a(qVarA10.f(), qVarA11);
                i += 2;
            }
            return nVar;
        }
        if (iOrdinal == 35 || iOrdinal == 36) {
            fu.a(an.GET_PROPERTY.name(), 2, list);
            q qVarA12 = etVar.a(list.get(0));
            q qVarA13 = etVar.a(list.get(1));
            if ((qVarA12 instanceof f) && fu.b(qVarA13)) {
                return ((f) qVarA12).a(qVarA13.e().intValue());
            }
            if (qVarA12 instanceof m) {
                return ((m) qVarA12).a(qVarA13.f());
            }
            if (qVarA12 instanceof u) {
                if ("length".equals(qVarA13.f())) {
                    return new i(Double.valueOf(qVarA12.f().length()));
                }
                if (fu.b(qVarA13) && qVarA13.e().doubleValue() < qVarA12.f().length()) {
                    return new u(String.valueOf(qVarA12.f().charAt(qVarA13.e().intValue())));
                }
            }
            return q.f;
        }
        switch (iOrdinal) {
            case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
                fu.a(an.TYPEOF.name(), 1, list);
                q qVarA14 = etVar.a(list.get(0));
                if (qVarA14 instanceof v) {
                    str2 = "undefined";
                } else if (qVarA14 instanceof g) {
                    str2 = "boolean";
                } else if (qVarA14 instanceof i) {
                    str2 = "number";
                } else if (qVarA14 instanceof u) {
                    str2 = "string";
                } else if (qVarA14 instanceof p) {
                    str2 = "function";
                } else {
                    if ((qVarA14 instanceof r) || (qVarA14 instanceof h)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", qVarA14));
                    }
                    str2 = "object";
                }
                return new u(str2);
            case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
                fu.a(an.UNDEFINED.name(), 0, list);
                return q.f;
            case 64:
                fu.b(an.VAR.name(), 1, list);
                Iterator<q> it2 = list.iterator();
                while (it2.hasNext()) {
                    q qVarA15 = etVar.a(it2.next());
                    if (!(qVarA15 instanceof u)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", qVarA15.getClass().getCanonicalName()));
                    }
                    etVar.a(qVarA15.f(), q.f);
                }
                return q.f;
            default:
                return super.a(str);
        }
    }
}
