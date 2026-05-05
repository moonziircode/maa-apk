package com.google.android.gms.f.d;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class dm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f5517a = d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ec<?, ?> f5518b = a(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ec<?, ?> f5519c = a(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ec<?, ?> f5520d = new ee();

    static int a(int i, Object obj, dk dkVar) {
        return obj instanceof by ? ap.a(i, (by) obj) : ap.b(i, (cs) obj, dkVar);
    }

    static int a(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iE = ap.e(i) * size;
        if (list instanceof ca) {
            ca caVar = (ca) list;
            while (i2 < size) {
                Object objB = caVar.b(i2);
                iE += objB instanceof ad ? ap.b((ad) objB) : ap.b((String) objB);
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iE += obj instanceof ad ? ap.b((ad) obj) : ap.b((String) obj);
                i2++;
            }
        }
        return iE;
    }

    static int a(int i, List<?> list, dk dkVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = ap.e(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iE += obj instanceof by ? ap.a((by) obj) : ap.b((cs) obj, dkVar);
        }
        return iE;
    }

    static int a(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return a(list) + (list.size() * ap.e(i));
    }

    static int a(List<Long> list) {
        int iD;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof cg) {
            cg cgVar = (cg) list;
            iD = 0;
            while (i < size) {
                iD += ap.d(cgVar.b(i));
                i++;
            }
        } else {
            iD = 0;
            while (i < size) {
                iD += ap.d(list.get(i).longValue());
                i++;
            }
        }
        return iD;
    }

    public static ec<?, ?> a() {
        return f5518b;
    }

    private static ec<?, ?> a(boolean z) {
        try {
            Class<?> clsE = e();
            if (clsE == null) {
                return null;
            }
            return (ec) clsE.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static <UT, UB> UB a(int i, int i2, UB ub, ec<UT, UB> ecVar) {
        if (ub == null) {
            ub = ecVar.a();
        }
        ecVar.a(ub, i, i2);
        return ub;
    }

    static <UT, UB> UB a(int i, List<Integer> list, bn<?> bnVar, UB ub, ec<UT, UB> ecVar) {
        if (bnVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (bnVar.a(iIntValue) != null) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) a(i, iIntValue, ub, ecVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (bnVar.a(iIntValue2) == null) {
                    ub = (UB) a(i, iIntValue2, ub, ecVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    public static void a(int i, List<String> list, ex exVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.a(i, list);
    }

    public static void a(int i, List<?> list, ex exVar, dk dkVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.a(i, list, dkVar);
    }

    public static void a(int i, List<Double> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.g(i, list, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <T, FT extends bd<FT>> void a(aw<FT> awVar, T t, T t2) {
        ba<T> baVarA = awVar.a(t2);
        if (baVarA.b()) {
            return;
        }
        awVar.b(t).a((ba) baVarA);
    }

    static <T> void a(cn cnVar, T t, T t2, long j) {
        ej.a(t, j, cnVar.a(ej.f(t, j), ej.f(t2, j)));
    }

    static <T, UT, UB> void a(ec<UT, UB> ecVar, T t, T t2) {
        ecVar.a(t, ecVar.c(ecVar.a(t), ecVar.a(t2)));
    }

    public static void a(Class<?> cls) {
        Class<?> cls2;
        if (!bj.class.isAssignableFrom(cls) && (cls2 = f5517a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static boolean a(int i, int i2, int i3) {
        if (i2 < 40) {
            return true;
        }
        long j = i3;
        return ((((long) i2) - ((long) i)) + 1) + 9 <= ((2 * j) + 3) + ((j + 3) * 3);
    }

    static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int b(int i, List<ad> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = size * ap.e(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iE += ap.b(list.get(i2));
        }
        return iE;
    }

    static int b(int i, List<cs> list, dk dkVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iC += ap.c(i, list.get(i2), dkVar);
        }
        return iC;
    }

    static int b(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return b(list) + (size * ap.e(i));
    }

    static int b(List<Long> list) {
        int iE;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof cg) {
            cg cgVar = (cg) list;
            iE = 0;
            while (i < size) {
                iE += ap.e(cgVar.b(i));
                i++;
            }
        } else {
            iE = 0;
            while (i < size) {
                iE += ap.e(list.get(i).longValue());
                i++;
            }
        }
        return iE;
    }

    public static ec<?, ?> b() {
        return f5519c;
    }

    public static void b(int i, List<ad> list, ex exVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.b(i, list);
    }

    public static void b(int i, List<?> list, ex exVar, dk dkVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.b(i, list, dkVar);
    }

    public static void b(int i, List<Float> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.f(i, list, z);
    }

    static int c(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return c(list) + (size * ap.e(i));
    }

    static int c(List<Long> list) {
        int iF;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof cg) {
            cg cgVar = (cg) list;
            iF = 0;
            while (i < size) {
                iF += ap.f(cgVar.b(i));
                i++;
            }
        } else {
            iF = 0;
            while (i < size) {
                iF += ap.f(list.get(i).longValue());
                i++;
            }
        }
        return iF;
    }

    public static ec<?, ?> c() {
        return f5520d;
    }

    public static void c(int i, List<Long> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.c(i, list, z);
    }

    static int d(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return d(list) + (size * ap.e(i));
    }

    static int d(List<Integer> list) {
        int iK;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof bk) {
            bk bkVar = (bk) list;
            iK = 0;
            while (i < size) {
                iK += ap.k(bkVar.b(i));
                i++;
            }
        } else {
            iK = 0;
            while (i < size) {
                iK += ap.k(list.get(i).intValue());
                i++;
            }
        }
        return iK;
    }

    private static Class<?> d() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void d(int i, List<Long> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.d(i, list, z);
    }

    static int e(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return e(list) + (size * ap.e(i));
    }

    static int e(List<Integer> list) {
        int iF;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof bk) {
            bk bkVar = (bk) list;
            iF = 0;
            while (i < size) {
                iF += ap.f(bkVar.b(i));
                i++;
            }
        } else {
            iF = 0;
            while (i < size) {
                iF += ap.f(list.get(i).intValue());
                i++;
            }
        }
        return iF;
    }

    private static Class<?> e() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void e(int i, List<Long> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.n(i, list, z);
    }

    static int f(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return f(list) + (size * ap.e(i));
    }

    static int f(List<Integer> list) {
        int iG;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof bk) {
            bk bkVar = (bk) list;
            iG = 0;
            while (i < size) {
                iG += ap.g(bkVar.b(i));
                i++;
            }
        } else {
            iG = 0;
            while (i < size) {
                iG += ap.g(list.get(i).intValue());
                i++;
            }
        }
        return iG;
    }

    public static void f(int i, List<Long> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.e(i, list, z);
    }

    static int g(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return g(list) + (size * ap.e(i));
    }

    static int g(List<Integer> list) {
        int iH;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof bk) {
            bk bkVar = (bk) list;
            iH = 0;
            while (i < size) {
                iH += ap.h(bkVar.b(i));
                i++;
            }
        } else {
            iH = 0;
            while (i < size) {
                iH += ap.h(list.get(i).intValue());
                i++;
            }
        }
        return iH;
    }

    public static void g(int i, List<Long> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.l(i, list, z);
    }

    static int h(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * ap.i(i, 0);
    }

    static int h(List<?> list) {
        return list.size() << 2;
    }

    public static void h(int i, List<Integer> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.a(i, list, z);
    }

    static int i(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * ap.g(i, 0L);
    }

    static int i(List<?> list) {
        return list.size() << 3;
    }

    public static void i(int i, List<Integer> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.j(i, list, z);
    }

    static int j(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * ap.b(i, true);
    }

    static int j(List<?> list) {
        return list.size();
    }

    public static void j(int i, List<Integer> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.m(i, list, z);
    }

    public static void k(int i, List<Integer> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.b(i, list, z);
    }

    public static void l(int i, List<Integer> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.k(i, list, z);
    }

    public static void m(int i, List<Integer> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.h(i, list, z);
    }

    public static void n(int i, List<Boolean> list, ex exVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        exVar.i(i, list, z);
    }
}
