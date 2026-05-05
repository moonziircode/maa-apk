package com.google.b;

import com.google.b.aa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ah f8936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ah f8937b;

    abstract <L> List<L> a(Object obj, long j);

    abstract <L> void a(Object obj, Object obj2, long j);

    abstract void b(Object obj, long j);

    private ah() {
    }

    static {
        f8936a = new a();
        f8937b = new b();
    }

    static ah a() {
        return f8936a;
    }

    static ah b() {
        return f8937b;
    }

    private static final class a extends ah {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Class<?> f8938a = Collections.unmodifiableList(Collections.emptyList()).getClass();

        private a() {
            super();
        }

        @Override // com.google.b.ah
        <L> List<L> a(Object obj, long j) {
            return a(obj, j, 10);
        }

        @Override // com.google.b.ah
        void b(Object obj, long j) {
            Object objUnmodifiableList;
            List list = (List) bt.f(obj, j);
            if (list instanceof ag) {
                objUnmodifiableList = ((ag) list).e();
            } else {
                if (f8938a.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof bb) && (list instanceof aa.j)) {
                    aa.j jVar = (aa.j) list;
                    if (jVar.a()) {
                        jVar.b();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            bt.a(obj, j, objUnmodifiableList);
        }

        private static <L> List<L> a(Object obj, long j, int i) {
            Object obj2;
            List<L> arrayList;
            List<L> listC = c(obj, j);
            if (listC.isEmpty()) {
                if (listC instanceof ag) {
                    arrayList = new af(i);
                } else if ((listC instanceof bb) && (listC instanceof aa.j)) {
                    arrayList = ((aa.j) listC).e(i);
                } else {
                    arrayList = new ArrayList<>(i);
                }
                bt.a(obj, j, arrayList);
                return arrayList;
            }
            if (f8938a.isAssignableFrom(listC.getClass())) {
                ArrayList arrayList2 = new ArrayList(listC.size() + i);
                arrayList2.addAll(listC);
                bt.a(obj, j, arrayList2);
                obj2 = arrayList2;
            } else if (listC instanceof bs) {
                af afVar = new af(listC.size() + i);
                afVar.addAll((bs) listC);
                bt.a(obj, j, afVar);
                obj2 = afVar;
            } else {
                if (!(listC instanceof bb) || !(listC instanceof aa.j)) {
                    return listC;
                }
                aa.j jVar = (aa.j) listC;
                if (jVar.a()) {
                    return listC;
                }
                aa.j jVarE = jVar.e(listC.size() + i);
                bt.a(obj, j, jVarE);
                return jVarE;
            }
            return (List<L>) obj2;
        }

        @Override // com.google.b.ah
        <E> void a(Object obj, Object obj2, long j) {
            List listC = c(obj2, j);
            List listA = a(obj, j, listC.size());
            int size = listA.size();
            int size2 = listC.size();
            if (size > 0 && size2 > 0) {
                listA.addAll(listC);
            }
            if (size > 0) {
                listC = listA;
            }
            bt.a(obj, j, listC);
        }

        static <E> List<E> c(Object obj, long j) {
            return (List) bt.f(obj, j);
        }
    }

    private static final class b extends ah {
        private b() {
            super();
        }

        @Override // com.google.b.ah
        <L> List<L> a(Object obj, long j) {
            aa.j jVarC = c(obj, j);
            if (jVarC.a()) {
                return jVarC;
            }
            int size = jVarC.size();
            aa.j jVarE = jVarC.e(size == 0 ? 10 : size * 2);
            bt.a(obj, j, jVarE);
            return jVarE;
        }

        @Override // com.google.b.ah
        void b(Object obj, long j) {
            c(obj, j).b();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [com.google.b.aa$j] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r6v1, types: [com.google.b.aa$j, java.util.Collection] */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v3 */
        @Override // com.google.b.ah
        <E> void a(Object obj, Object obj2, long j) {
            aa.j jVarC = c(obj, j);
            ?? C = c(obj2, j);
            int size = jVarC.size();
            int size2 = C.size();
            ?? r0 = jVarC;
            r0 = jVarC;
            if (size > 0 && size2 > 0) {
                boolean zA = jVarC.a();
                ?? E = jVarC;
                if (!zA) {
                    E = jVarC.e(size2 + size);
                }
                E.addAll(C);
                r0 = E;
            }
            if (size > 0) {
                C = r0;
            }
            bt.a(obj, j, (Object) C);
        }

        static <E> aa.j<E> c(Object obj, long j) {
            return (aa.j) bt.f(obj, j);
        }
    }
}
