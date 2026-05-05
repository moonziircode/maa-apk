package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class fu {
    public static double a(double d2) {
        if (Double.isNaN(d2)) {
            return 0.0d;
        }
        if (Double.isInfinite(d2) || d2 == 0.0d || d2 == 0.0d) {
            return d2;
        }
        return ((double) (d2 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d2));
    }

    public static int a(et etVar) {
        int iB = b(etVar.a("runtime.counter").e().doubleValue() + 1.0d);
        if (iB > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        etVar.c("runtime.counter", new i(Double.valueOf(iB)));
        return iB;
    }

    public static an a(String str) {
        an anVarA = null;
        if (str != null && !str.isEmpty()) {
            anVarA = an.a(Integer.parseInt(str));
        }
        if (anVarA != null) {
            return anVarA;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    public static Object a(q qVar) {
        if (q.g.equals(qVar)) {
            return null;
        }
        if (q.f.equals(qVar)) {
            return BuildConfig.FLAVOR;
        }
        if (qVar instanceof n) {
            return a((n) qVar);
        }
        if (!(qVar instanceof f)) {
            return !qVar.e().isNaN() ? qVar.e() : qVar.f();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<q> it = ((f) qVar).iterator();
        while (it.hasNext()) {
            Object objA = a(it.next());
            if (objA != null) {
                arrayList.add(objA);
            }
        }
        return arrayList;
    }

    public static Map<String, Object> a(n nVar) {
        HashMap map = new HashMap();
        for (String str : nVar.a()) {
            Object objA = a(nVar.a(str));
            if (objA != null) {
                map.put(str, objA);
            }
        }
        return map;
    }

    public static void a(String str, int i, List<q> list) {
        if (list.size() != i) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    public static boolean a(q qVar, q qVar2) {
        if (!qVar.getClass().equals(qVar2.getClass())) {
            return false;
        }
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

    public static int b(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2) || d2 == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d2 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d2))) % 4.294967296E9d);
    }

    public static void b(String str, int i, List<q> list) {
        if (list.size() < i) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    public static boolean b(q qVar) {
        if (qVar == null) {
            return false;
        }
        Double dE = qVar.e();
        return !dE.isNaN() && dE.doubleValue() >= 0.0d && dE.equals(Double.valueOf(Math.floor(dE.doubleValue())));
    }

    public static long c(double d2) {
        return ((long) b(d2)) & 4294967295L;
    }

    public static void c(String str, int i, List<q> list) {
        if (list.size() > i) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }
}
