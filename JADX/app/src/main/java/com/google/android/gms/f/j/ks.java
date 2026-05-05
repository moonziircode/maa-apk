package com.google.android.gms.f.j;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class ks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f6114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final li<?, ?> f6115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final li<?, ?> f6116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final li<?, ?> f6117d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f6114a = cls;
        f6115b = a(false);
        f6116c = a(true);
        f6117d = new lk();
    }

    static int a(int i, Object obj, kq kqVar) {
        if (!(obj instanceof jk)) {
            return id.f(i << 3) + id.a((kf) obj, kqVar);
        }
        int iF = id.f(i << 3);
        int iA = ((jk) obj).a();
        return iF + id.f(iA) + iA;
    }

    static int a(int i, List<hu> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = size * id.e(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iE += id.a(list.get(i2));
        }
        return iE;
    }

    static int a(int i, List<kf> list, kq kqVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iA = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iA += id.a(i, list.get(i2), kqVar);
        }
        return iA;
    }

    static int a(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (id.f(i << 3) + 1);
    }

    static int a(List<?> list) {
        return list.size();
    }

    public static li<?, ?> a() {
        return f6115b;
    }

    private static li<?, ?> a(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (li) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    static <UT, UB> UB a(int i, int i2, UB ub, li<UT, UB> liVar) {
        if (ub == null) {
            ub = liVar.a();
        }
        liVar.a(ub, i, i2);
        return ub;
    }

    static <UT, UB> UB a(int i, List<Integer> list, jb jbVar, UB ub, li<UT, UB> liVar) {
        if (jbVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (jbVar.a(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) a(i, iIntValue, ub, liVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
                return ub;
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!jbVar.a(iIntValue2)) {
                    ub = (UB) a(i, iIntValue2, ub, liVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    public static void a(int i, List<hu> list, ie ieVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.a(i, list);
    }

    public static void a(int i, List<?> list, ie ieVar, kq kqVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ieVar.a(i, list.get(i2), kqVar);
        }
    }

    public static void a(int i, List<Boolean> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.a(i, list, z);
    }

    static <T, FT extends im<FT>> void a(ij<FT> ijVar, T t, T t2) {
        ijVar.a(t2);
        throw null;
    }

    static <T> void a(ka kaVar, T t, T t2, long j) {
        ls.a(t, j, ka.a(ls.e(t, j), ls.e(t2, j)));
    }

    static <T, UT, UB> void a(li<UT, UB> liVar, T t, T t2) {
        liVar.b(t, liVar.a(liVar.c(t), liVar.c(t2)));
    }

    public static void a(Class<?> cls) {
        Class<?> cls2;
        if (!iw.class.isAssignableFrom(cls) && (cls2 = f6114a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    static int b(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iE = id.e(i) * size;
        if (list instanceof jm) {
            jm jmVar = (jm) list;
            while (i2 < size) {
                Object objB = jmVar.b(i2);
                iE += objB instanceof hu ? id.a((hu) objB) : id.b((String) objB);
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iE += obj instanceof hu ? id.a((hu) obj) : id.b((String) obj);
                i2++;
            }
        }
        return iE;
    }

    static int b(int i, List<?> list, kq kqVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = id.e(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iE += obj instanceof jk ? id.a((jk) obj) : id.a((kf) obj, kqVar);
        }
        return iE;
    }

    static int b(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return b(list) + (size * id.e(i));
    }

    static int b(List<Integer> list) {
        int iD;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof iy) {
            iy iyVar = (iy) list;
            iD = 0;
            while (i < size) {
                iD += id.d(iyVar.b(i));
                i++;
            }
        } else {
            iD = 0;
            while (i < size) {
                iD += id.d(list.get(i).intValue());
                i++;
            }
        }
        return iD;
    }

    public static li<?, ?> b() {
        return f6116c;
    }

    public static void b(int i, List<String> list, ie ieVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.b(i, list);
    }

    public static void b(int i, List<?> list, ie ieVar, kq kqVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ieVar.b(i, list.get(i2), kqVar);
        }
    }

    public static void b(int i, List<Double> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.b(i, list, z);
    }

    static int c(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (id.f(i << 3) + 4);
    }

    static int c(List<?> list) {
        return list.size() * 4;
    }

    public static li<?, ?> c() {
        return f6117d;
    }

    public static void c(int i, List<Integer> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.c(i, list, z);
    }

    static int d(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (id.f(i << 3) + 8);
    }

    static int d(List<?> list) {
        return list.size() * 8;
    }

    public static void d(int i, List<Integer> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.d(i, list, z);
    }

    static int e(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return e(list) + (size * id.e(i));
    }

    static int e(List<Integer> list) {
        int iD;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof iy) {
            iy iyVar = (iy) list;
            iD = 0;
            while (i < size) {
                iD += id.d(iyVar.b(i));
                i++;
            }
        } else {
            iD = 0;
            while (i < size) {
                iD += id.d(list.get(i).intValue());
                i++;
            }
        }
        return iD;
    }

    public static void e(int i, List<Long> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.e(i, list, z);
    }

    static int f(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return f(list) + (list.size() * id.e(i));
    }

    static int f(List<Long> list) {
        int iC;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof jt) {
            jt jtVar = (jt) list;
            iC = 0;
            while (i < size) {
                iC += id.c(jtVar.b(i));
                i++;
            }
        } else {
            iC = 0;
            while (i < size) {
                iC += id.c(list.get(i).longValue());
                i++;
            }
        }
        return iC;
    }

    public static void f(int i, List<Float> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.f(i, list, z);
    }

    static int g(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return g(list) + (size * id.e(i));
    }

    static int g(List<Integer> list) {
        int iF;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof iy) {
            iy iyVar = (iy) list;
            iF = 0;
            while (i < size) {
                int iB = iyVar.b(i);
                iF += id.f((iB >> 31) ^ (iB + iB));
                i++;
            }
        } else {
            iF = 0;
            while (i < size) {
                int iIntValue = list.get(i).intValue();
                iF += id.f((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
        }
        return iF;
    }

    public static void g(int i, List<Integer> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.g(i, list, z);
    }

    static int h(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return h(list) + (size * id.e(i));
    }

    static int h(List<Long> list) {
        int iC;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof jt) {
            jt jtVar = (jt) list;
            iC = 0;
            while (i < size) {
                long jB = jtVar.b(i);
                iC += id.c((jB >> 63) ^ (jB + jB));
                i++;
            }
        } else {
            iC = 0;
            while (i < size) {
                long jLongValue = list.get(i).longValue();
                iC += id.c((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
        }
        return iC;
    }

    public static void h(int i, List<Long> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.h(i, list, z);
    }

    static int i(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return i(list) + (size * id.e(i));
    }

    static int i(List<Integer> list) {
        int iF;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof iy) {
            iy iyVar = (iy) list;
            iF = 0;
            while (i < size) {
                iF += id.f(iyVar.b(i));
                i++;
            }
        } else {
            iF = 0;
            while (i < size) {
                iF += id.f(list.get(i).intValue());
                i++;
            }
        }
        return iF;
    }

    public static void i(int i, List<Integer> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.i(i, list, z);
    }

    static int j(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return j(list) + (size * id.e(i));
    }

    static int j(List<Long> list) {
        int iC;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof jt) {
            jt jtVar = (jt) list;
            iC = 0;
            while (i < size) {
                iC += id.c(jtVar.b(i));
                i++;
            }
        } else {
            iC = 0;
            while (i < size) {
                iC += id.c(list.get(i).longValue());
                i++;
            }
        }
        return iC;
    }

    public static void j(int i, List<Long> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.j(i, list, z);
    }

    public static void k(int i, List<Integer> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.k(i, list, z);
    }

    public static void l(int i, List<Long> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.l(i, list, z);
    }

    public static void m(int i, List<Integer> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.m(i, list, z);
    }

    public static void n(int i, List<Long> list, ie ieVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ieVar.n(i, list, z);
    }
}
