package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ad {
    private static f a(f fVar, et etVar, j jVar, Boolean bool, Boolean bool2) {
        f fVar2 = new f();
        Iterator<Integer> itG = fVar.g();
        while (itG.hasNext()) {
            int iIntValue = itG.next().intValue();
            if (fVar.c(iIntValue)) {
                q qVarA = jVar.a(etVar, Arrays.asList(fVar.a(iIntValue), new i(Double.valueOf(iIntValue)), fVar));
                if (qVarA.d().equals(bool)) {
                    return fVar2;
                }
                if (bool2 == null || qVarA.d().equals(bool2)) {
                    fVar2.b(iIntValue, qVarA);
                }
            }
        }
        return fVar2;
    }

    private static q a(f fVar, et etVar, List<q> list, boolean z) {
        q qVarA;
        fu.b("reduce", 1, list);
        fu.c("reduce", 2, list);
        q qVarA2 = etVar.a(list.get(0));
        if (!(qVarA2 instanceof j)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            qVarA = etVar.a(list.get(1));
            if (qVarA instanceof h) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (fVar.b() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            qVarA = null;
        }
        j jVar = (j) qVarA2;
        int iB = fVar.b();
        int i = z ? 0 : iB - 1;
        int i2 = z ? iB - 1 : 0;
        int i3 = true == z ? 1 : -1;
        if (qVarA == null) {
            qVarA = fVar.a(i);
            i += i3;
        }
        while ((i2 - i) * i3 >= 0) {
            if (fVar.c(i)) {
                qVarA = jVar.a(etVar, Arrays.asList(qVarA, fVar.a(i), new i(Double.valueOf(i)), fVar));
                if (qVarA instanceof h) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i += i3;
            } else {
                i += i3;
            }
        }
        return qVarA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static q a(String str, f fVar, et etVar, List<q> list) {
        String str2;
        String str3;
        byte b2;
        String strF;
        j jVar;
        switch (str.hashCode()) {
            case -1776922004:
                str2 = "toString";
                str3 = "filter";
                b2 = str.equals(str2) ? (byte) 18 : (byte) -1;
                break;
            case -1354795244:
                str3 = "filter";
                if (str.equals("concat")) {
                    str2 = "toString";
                    b2 = 0;
                }
                str2 = "toString";
                break;
            case -1274492040:
                str3 = "filter";
                if (str.equals(str3)) {
                    str2 = "toString";
                    b2 = 2;
                }
                str2 = "toString";
                break;
            case -934873754:
                if (str.equals("reduce")) {
                    b2 = 10;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case -895859076:
                if (str.equals("splice")) {
                    b2 = 17;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case -678635926:
                if (str.equals("forEach")) {
                    b2 = 3;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b2 = 6;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case -277637751:
                if (str.equals("unshift")) {
                    b2 = 19;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case 107868:
                if (str.equals("map")) {
                    b2 = 7;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case 111185:
                if (str.equals("pop")) {
                    b2 = 8;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case 3267882:
                if (str.equals("join")) {
                    b2 = 5;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case 3452698:
                if (str.equals("push")) {
                    b2 = 9;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case 3536116:
                if (str.equals("some")) {
                    b2 = 15;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case 3536286:
                if (str.equals("sort")) {
                    b2 = 16;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case 96891675:
                if (str.equals("every")) {
                    str2 = "toString";
                    str3 = "filter";
                    b2 = 1;
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case 109407362:
                if (str.equals("shift")) {
                    b2 = 13;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b2 = 14;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case 965561430:
                if (str.equals("reduceRight")) {
                    b2 = 11;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case 1099846370:
                if (str.equals("reverse")) {
                    b2 = 12;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b2 = 4;
                    str2 = "toString";
                    str3 = "filter";
                }
                str2 = "toString";
                str3 = "filter";
                break;
            default:
                str2 = "toString";
                str3 = "filter";
                break;
        }
        String str4 = str2;
        String str5 = str3;
        double dB = 0.0d;
        switch (b2) {
            case 0:
                q qVarC = fVar.c();
                if (!list.isEmpty()) {
                    Iterator<q> it = list.iterator();
                    while (it.hasNext()) {
                        q qVarA = etVar.a(it.next());
                        if (qVarA instanceof h) {
                            throw new IllegalStateException("Failed evaluation of arguments");
                        }
                        f fVar2 = (f) qVarC;
                        int iB = fVar2.b();
                        if (qVarA instanceof f) {
                            f fVar3 = (f) qVarA;
                            Iterator<Integer> itG = fVar3.g();
                            while (itG.hasNext()) {
                                Integer next = itG.next();
                                fVar2.b(next.intValue() + iB, fVar3.a(next.intValue()));
                            }
                        } else {
                            fVar2.b(iB, qVarA);
                        }
                    }
                }
                return qVarC;
            case 1:
                fu.a("every", 1, list);
                q qVarA2 = etVar.a(list.get(0));
                if (!(qVarA2 instanceof p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (fVar.b() != 0 && a(fVar, etVar, (p) qVarA2, false, true).b() != fVar.b()) {
                    return q.l;
                }
                return q.k;
            case 2:
                fu.a(str5, 1, list);
                q qVarA3 = etVar.a(list.get(0));
                if (!(qVarA3 instanceof p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (fVar.a() == 0) {
                    return new f();
                }
                q qVarC2 = fVar.c();
                f fVarA = a(fVar, etVar, (p) qVarA3, null, true);
                f fVar4 = new f();
                Iterator<Integer> itG2 = fVarA.g();
                while (itG2.hasNext()) {
                    fVar4.b(fVar4.b(), ((f) qVarC2).a(itG2.next().intValue()));
                }
                return fVar4;
            case 3:
                fu.a("forEach", 1, list);
                q qVarA4 = etVar.a(list.get(0));
                if (!(qVarA4 instanceof p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (fVar.a() == 0) {
                    return q.f;
                }
                a(fVar, etVar, (p) qVarA4, null, null);
                return q.f;
            case 4:
                fu.c("indexOf", 2, list);
                q qVarA5 = q.f;
                if (!list.isEmpty()) {
                    qVarA5 = etVar.a(list.get(0));
                }
                if (list.size() > 1) {
                    double dA = fu.a(etVar.a(list.get(1)).e().doubleValue());
                    if (dA >= fVar.b()) {
                        return new i(Double.valueOf(-1.0d));
                    }
                    dB = dA < 0.0d ? ((double) fVar.b()) + dA : dA;
                }
                Iterator<Integer> itG3 = fVar.g();
                while (itG3.hasNext()) {
                    int iIntValue = itG3.next().intValue();
                    double d2 = iIntValue;
                    if (d2 >= dB && fu.a(fVar.a(iIntValue), qVarA5)) {
                        return new i(Double.valueOf(d2));
                    }
                }
                return new i(Double.valueOf(-1.0d));
            case 5:
                fu.c("join", 1, list);
                if (fVar.b() == 0) {
                    return q.m;
                }
                if (list.size() > 0) {
                    q qVarA6 = etVar.a(list.get(0));
                    strF = ((qVarA6 instanceof o) || (qVarA6 instanceof v)) ? BuildConfig.FLAVOR : qVarA6.f();
                } else {
                    strF = ",";
                }
                return new u(fVar.b(strF));
            case 6:
                fu.c("lastIndexOf", 2, list);
                q qVarA7 = q.f;
                if (!list.isEmpty()) {
                    qVarA7 = etVar.a(list.get(0));
                }
                double dB2 = fVar.b() - 1;
                if (list.size() > 1) {
                    q qVarA8 = etVar.a(list.get(1));
                    dB2 = Double.isNaN(qVarA8.e().doubleValue()) ? fVar.b() - 1 : fu.a(qVarA8.e().doubleValue());
                    if (dB2 < 0.0d) {
                        dB2 += (double) fVar.b();
                    }
                }
                if (dB2 < 0.0d) {
                    return new i(Double.valueOf(-1.0d));
                }
                for (int iMin = (int) Math.min(fVar.b(), dB2); iMin >= 0; iMin--) {
                    if (fVar.c(iMin) && fu.a(fVar.a(iMin), qVarA7)) {
                        return new i(Double.valueOf(iMin));
                    }
                }
                return new i(Double.valueOf(-1.0d));
            case 7:
                fu.a("map", 1, list);
                q qVarA9 = etVar.a(list.get(0));
                if (qVarA9 instanceof p) {
                    return fVar.b() == 0 ? new f() : a(fVar, etVar, (p) qVarA9, null, null);
                }
                throw new IllegalArgumentException("Callback should be a method");
            case 8:
                fu.a("pop", 0, list);
                int iB2 = fVar.b();
                if (iB2 == 0) {
                    return q.f;
                }
                int i = iB2 - 1;
                q qVarA10 = fVar.a(i);
                fVar.b(i);
                return qVarA10;
            case 9:
                if (!list.isEmpty()) {
                    Iterator<q> it2 = list.iterator();
                    while (it2.hasNext()) {
                        fVar.b(fVar.b(), etVar.a(it2.next()));
                    }
                }
                return new i(Double.valueOf(fVar.b()));
            case 10:
                return a(fVar, etVar, list, true);
            case 11:
                return a(fVar, etVar, list, false);
            case 12:
                fu.a("reverse", 0, list);
                int iB3 = fVar.b();
                if (iB3 != 0) {
                    for (int i2 = 0; i2 < iB3 / 2; i2++) {
                        if (fVar.c(i2)) {
                            q qVarA11 = fVar.a(i2);
                            fVar.b(i2, null);
                            int i3 = (iB3 - 1) - i2;
                            if (fVar.c(i3)) {
                                fVar.b(i2, fVar.a(i3));
                            }
                            fVar.b(i3, qVarA11);
                        }
                    }
                }
                return fVar;
            case 13:
                fu.a("shift", 0, list);
                if (fVar.b() == 0) {
                    return q.f;
                }
                q qVarA12 = fVar.a(0);
                fVar.b(0);
                return qVarA12;
            case 14:
                fu.c("slice", 2, list);
                if (list.isEmpty()) {
                    return fVar.c();
                }
                double dB3 = fVar.b();
                double dA2 = fu.a(etVar.a(list.get(0)).e().doubleValue());
                double dMax = dA2 < 0.0d ? Math.max(dA2 + dB3, 0.0d) : Math.min(dA2, dB3);
                if (list.size() == 2) {
                    double dA3 = fu.a(etVar.a(list.get(1)).e().doubleValue());
                    dB3 = dA3 < 0.0d ? Math.max(dB3 + dA3, 0.0d) : Math.min(dB3, dA3);
                }
                f fVar5 = new f();
                for (int i4 = (int) dMax; i4 < dB3; i4++) {
                    fVar5.b(fVar5.b(), fVar.a(i4));
                }
                return fVar5;
            case 15:
                fu.a("some", 1, list);
                q qVarA13 = etVar.a(list.get(0));
                if (!(qVarA13 instanceof j)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (fVar.b() == 0) {
                    return q.l;
                }
                j jVar2 = (j) qVarA13;
                Iterator<Integer> itG4 = fVar.g();
                while (itG4.hasNext()) {
                    int iIntValue2 = itG4.next().intValue();
                    if (fVar.c(iIntValue2) && jVar2.a(etVar, Arrays.asList(fVar.a(iIntValue2), new i(Double.valueOf(iIntValue2)), fVar)).d().booleanValue()) {
                        return q.k;
                    }
                }
                return q.l;
            case 16:
                fu.c("sort", 1, list);
                if (fVar.b() >= 2) {
                    List<q> listI = fVar.i();
                    if (list.isEmpty()) {
                        jVar = null;
                    } else {
                        q qVarA14 = etVar.a(list.get(0));
                        if (!(qVarA14 instanceof j)) {
                            throw new IllegalArgumentException("Comparator should be a method");
                        }
                        jVar = (j) qVarA14;
                    }
                    Collections.sort(listI, new ac(jVar, etVar));
                    fVar.j();
                    Iterator<q> it3 = listI.iterator();
                    int i5 = 0;
                    while (it3.hasNext()) {
                        fVar.b(i5, it3.next());
                        i5++;
                    }
                }
                return fVar;
            case 17:
                if (list.isEmpty()) {
                    return new f();
                }
                int iA = (int) fu.a(etVar.a(list.get(0)).e().doubleValue());
                if (iA < 0) {
                    iA = Math.max(0, iA + fVar.b());
                } else if (iA > fVar.b()) {
                    iA = fVar.b();
                }
                int iB4 = fVar.b();
                f fVar6 = new f();
                if (list.size() > 1) {
                    int iMax = Math.max(0, (int) fu.a(etVar.a(list.get(1)).e().doubleValue()));
                    if (iMax > 0) {
                        for (int i6 = iA; i6 < Math.min(iB4, iA + iMax); i6++) {
                            fVar6.b(fVar6.b(), fVar.a(iA));
                            fVar.b(iA);
                        }
                    }
                    if (list.size() > 2) {
                        for (int i7 = 2; i7 < list.size(); i7++) {
                            q qVarA15 = etVar.a(list.get(i7));
                            if (qVarA15 instanceof h) {
                                throw new IllegalArgumentException("Failed to parse elements to add");
                            }
                            fVar.a((iA + i7) - 2, qVarA15);
                        }
                    }
                } else {
                    while (iA < iB4) {
                        fVar6.b(fVar6.b(), fVar.a(iA));
                        fVar.b(iA, null);
                        iA++;
                    }
                }
                return fVar6;
            case 18:
                fu.a(str4, 0, list);
                return new u(fVar.b(","));
            case 19:
                if (!list.isEmpty()) {
                    f fVar7 = new f();
                    Iterator<q> it4 = list.iterator();
                    while (it4.hasNext()) {
                        q qVarA16 = etVar.a(it4.next());
                        if (qVarA16 instanceof h) {
                            throw new IllegalStateException("Argument evaluation failed");
                        }
                        fVar7.b(fVar7.b(), qVarA16);
                    }
                    int iB5 = fVar7.b();
                    Iterator<Integer> itG5 = fVar.g();
                    while (itG5.hasNext()) {
                        Integer next2 = itG5.next();
                        fVar7.b(next2.intValue() + iB5, fVar.a(next2.intValue()));
                    }
                    fVar.j();
                    Iterator<Integer> itG6 = fVar7.g();
                    while (itG6.hasNext()) {
                        Integer next3 = itG6.next();
                        fVar.b(next3.intValue(), fVar7.a(next3.intValue()));
                    }
                }
                return new i(Double.valueOf(fVar.b()));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }
}
