package com.google.android.gms.f.j;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class jo extends js {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f6080a = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private jo() {
        super(null);
    }

    /* synthetic */ jo(jn jnVar) {
        super(null);
    }

    @Override // com.google.android.gms.f.j.js
    final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) ls.e(obj, j);
        if (list instanceof jm) {
            objUnmodifiableList = ((jm) list).d();
        } else {
            if (f6080a.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof km) && (list instanceof je)) {
                je jeVar = (je) list;
                if (jeVar.c()) {
                    jeVar.b();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        ls.a(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.f.j.js
    final <E> void a(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List list3 = (List) ls.e(obj2, j);
        int size = list3.size();
        List list4 = (List) ls.e(obj, j);
        if (list4.isEmpty()) {
            List jlVar = list4 instanceof jm ? new jl(size) : ((list4 instanceof km) && (list4 instanceof je)) ? ((je) list4).a(size) : new ArrayList(size);
            ls.a(obj, j, jlVar);
            list2 = jlVar;
        } else {
            if (f6080a.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                ls.a(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof ln) {
                jl jlVar2 = new jl(list4.size() + size);
                jlVar2.addAll(jlVar2.size(), (ln) list4);
                ls.a(obj, j, jlVar2);
                list = jlVar2;
            } else {
                boolean z = list4 instanceof km;
                list2 = list4;
                if (z) {
                    boolean z2 = list4 instanceof je;
                    list2 = list4;
                    if (z2) {
                        je jeVar = (je) list4;
                        list2 = list4;
                        if (!jeVar.c()) {
                            je<E> jeVarA = jeVar.a(list4.size() + size);
                            ls.a(obj, j, jeVarA);
                            list2 = jeVarA;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        ls.a(obj, j, list3);
    }
}
