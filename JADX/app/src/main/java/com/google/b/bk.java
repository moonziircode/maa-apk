package com.google.b;

import com.google.b.aa;
import com.google.b.u;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f8982a = d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final bp<?, ?> f8983b = a(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final bp<?, ?> f8984c = a(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final bp<?, ?> f8985d = new br();

    public static void a(Class<?> cls) {
        Class<?> cls2;
        if (!y.class.isAssignableFrom(cls) && (cls2 = f8982a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void a(int i, List<Double> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.g(i, list, z);
    }

    public static void b(int i, List<Float> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.f(i, list, z);
    }

    public static void c(int i, List<Long> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.c(i, list, z);
    }

    public static void d(int i, List<Long> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.d(i, list, z);
    }

    public static void e(int i, List<Long> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.n(i, list, z);
    }

    public static void f(int i, List<Long> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.e(i, list, z);
    }

    public static void g(int i, List<Long> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.l(i, list, z);
    }

    public static void h(int i, List<Integer> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.a(i, list, z);
    }

    public static void i(int i, List<Integer> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.j(i, list, z);
    }

    public static void j(int i, List<Integer> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.m(i, list, z);
    }

    public static void k(int i, List<Integer> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.b(i, list, z);
    }

    public static void l(int i, List<Integer> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.k(i, list, z);
    }

    public static void m(int i, List<Integer> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.h(i, list, z);
    }

    public static void n(int i, List<Boolean> list, bw bwVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.i(i, list, z);
    }

    public static void a(int i, List<String> list, bw bwVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.a(i, list);
    }

    public static void b(int i, List<h> list, bw bwVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.b(i, list);
    }

    public static void a(int i, List<?> list, bw bwVar, bi biVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.a(i, list, biVar);
    }

    public static void b(int i, List<?> list, bw bwVar, bi biVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        bwVar.b(i, list, biVar);
    }

    static int a(List<Long> list) {
        int iF;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ai) {
            ai aiVar = (ai) list;
            iF = 0;
            while (i < size) {
                iF += k.f(aiVar.c(i));
                i++;
            }
        } else {
            iF = 0;
            while (i < size) {
                iF += k.f(list.get(i).longValue());
                i++;
            }
        }
        return iF;
    }

    static int a(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        int iA = a(list);
        if (z) {
            return k.g(i) + k.n(iA);
        }
        return iA + (list.size() * k.g(i));
    }

    static int b(List<Long> list) {
        int iG;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ai) {
            ai aiVar = (ai) list;
            iG = 0;
            while (i < size) {
                iG += k.g(aiVar.c(i));
                i++;
            }
        } else {
            iG = 0;
            while (i < size) {
                iG += k.g(list.get(i).longValue());
                i++;
            }
        }
        return iG;
    }

    static int b(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iB = b(list);
        if (z) {
            return k.g(i) + k.n(iB);
        }
        return iB + (size * k.g(i));
    }

    static int c(List<Long> list) {
        int iH;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ai) {
            ai aiVar = (ai) list;
            iH = 0;
            while (i < size) {
                iH += k.h(aiVar.c(i));
                i++;
            }
        } else {
            iH = 0;
            while (i < size) {
                iH += k.h(list.get(i).longValue());
                i++;
            }
        }
        return iH;
    }

    static int c(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = c(list);
        if (z) {
            return k.g(i) + k.n(iC);
        }
        return iC + (size * k.g(i));
    }

    static int d(List<Integer> list) {
        int iM;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof z) {
            z zVar = (z) list;
            iM = 0;
            while (i < size) {
                iM += k.m(zVar.c(i));
                i++;
            }
        } else {
            iM = 0;
            while (i < size) {
                iM += k.m(list.get(i).intValue());
                i++;
            }
        }
        return iM;
    }

    static int d(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = d(list);
        if (z) {
            return k.g(i) + k.n(iD);
        }
        return iD + (size * k.g(i));
    }

    static int e(List<Integer> list) {
        int iH;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof z) {
            z zVar = (z) list;
            iH = 0;
            while (i < size) {
                iH += k.h(zVar.c(i));
                i++;
            }
        } else {
            iH = 0;
            while (i < size) {
                iH += k.h(list.get(i).intValue());
                i++;
            }
        }
        return iH;
    }

    static int e(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        if (z) {
            return k.g(i) + k.n(iE);
        }
        return iE + (size * k.g(i));
    }

    static int f(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof z) {
            z zVar = (z) list;
            i = 0;
            while (i2 < size) {
                i += k.i(zVar.c(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += k.i(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    static int f(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iF = f(list);
        if (z) {
            return k.g(i) + k.n(iF);
        }
        return iF + (size * k.g(i));
    }

    static int g(List<Integer> list) {
        int iJ;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof z) {
            z zVar = (z) list;
            iJ = 0;
            while (i < size) {
                iJ += k.j(zVar.c(i));
                i++;
            }
        } else {
            iJ = 0;
            while (i < size) {
                iJ += k.j(list.get(i).intValue());
                i++;
            }
        }
        return iJ;
    }

    static int g(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iG = g(list);
        if (z) {
            return k.g(i) + k.n(iG);
        }
        return iG + (size * k.g(i));
    }

    static int h(List<?> list) {
        return list.size() * 4;
    }

    static int h(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (z) {
            return k.g(i) + k.n(size * 4);
        }
        return size * k.k(i, 0);
    }

    static int i(List<?> list) {
        return list.size() * 8;
    }

    static int i(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (z) {
            return k.g(i) + k.n(size * 8);
        }
        return size * k.i(i, 0L);
    }

    static int j(List<?> list) {
        return list.size();
    }

    static int j(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (z) {
            return k.g(i) + k.n(size);
        }
        return size * k.b(i, true);
    }

    static int a(int i, List<?> list) {
        int iB;
        int iB2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iG = k.g(i) * size;
        if (list instanceof ag) {
            ag agVar = (ag) list;
            while (i2 < size) {
                Object objD = agVar.d(i2);
                if (objD instanceof h) {
                    iB2 = k.b((h) objD);
                } else {
                    iB2 = k.b((String) objD);
                }
                iG += iB2;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof h) {
                    iB = k.b((h) obj);
                } else {
                    iB = k.b((String) obj);
                }
                iG += iB;
                i2++;
            }
        }
        return iG;
    }

    static int a(int i, Object obj, bi biVar) {
        if (obj instanceof ae) {
            return k.a(i, (ae) obj);
        }
        return k.b(i, (ar) obj, biVar);
    }

    static int a(int i, List<?> list, bi biVar) {
        int iA;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iG = k.g(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof ae) {
                iA = k.a((ae) obj);
            } else {
                iA = k.a((ar) obj, biVar);
            }
            iG += iA;
        }
        return iG;
    }

    static int b(int i, List<h> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iG = size * k.g(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iG += k.b(list.get(i2));
        }
        return iG;
    }

    static int b(int i, List<ar> list, bi biVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iD += k.d(i, list.get(i2), biVar);
        }
        return iD;
    }

    public static bp<?, ?> a() {
        return f8983b;
    }

    public static bp<?, ?> b() {
        return f8984c;
    }

    public static bp<?, ?> c() {
        return f8985d;
    }

    private static bp<?, ?> a(boolean z) {
        try {
            Class<?> clsE = e();
            if (clsE == null) {
                return null;
            }
            return (bp) clsE.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> d() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> e() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    static <T> void a(am amVar, T t, T t2, long j) {
        bt.a(t, j, amVar.a(bt.f(t, j), bt.f(t2, j)));
    }

    static <T, FT extends u.a<FT>> void a(q<FT> qVar, T t, T t2) {
        u<T> uVarA = qVar.a(t2);
        if (uVarA.c()) {
            return;
        }
        qVar.b(t).a((u) uVarA);
    }

    static <T, UT, UB> void a(bp<UT, UB> bpVar, T t, T t2) {
        bpVar.a(t, bpVar.c(bpVar.b(t), bpVar.b(t2)));
    }

    static <UT, UB> UB a(int i, List<Integer> list, aa.d<?> dVar, UB ub, bp<UT, UB> bpVar) {
        if (dVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (dVar.b(iIntValue) != null) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) a(i, iIntValue, ub, bpVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (dVar.b(iIntValue2) == null) {
                    ub = (UB) a(i, iIntValue2, ub, bpVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    static <UT, UB> UB a(int i, List<Integer> list, aa.e eVar, UB ub, bp<UT, UB> bpVar) {
        if (eVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (eVar.a(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) a(i, iIntValue, ub, bpVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!eVar.a(iIntValue2)) {
                    ub = (UB) a(i, iIntValue2, ub, bpVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    static <UT, UB> UB a(int i, int i2, UB ub, bp<UT, UB> bpVar) {
        if (ub == null) {
            ub = bpVar.a();
        }
        bpVar.a(ub, i, i2);
        return ub;
    }
}
