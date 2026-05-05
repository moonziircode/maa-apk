package com.google.android.gms.f.d;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class ce extends cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f5476a = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private ce() {
        super();
    }

    private static <E> List<E> b(Object obj, long j) {
        return (List) ej.f(obj, j);
    }

    @Override // com.google.android.gms.f.d.cb
    final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) ej.f(obj, j);
        if (list instanceof ca) {
            objUnmodifiableList = ((ca) list).e();
        } else if (f5476a.isAssignableFrom(list.getClass())) {
            return;
        } else {
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        ej.a(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.f.d.cb
    final <E> void a(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List listB = b(obj2, j);
        int size = listB.size();
        List listB2 = b(obj, j);
        if (listB2.isEmpty()) {
            List bzVar = listB2 instanceof ca ? new bz(size) : new ArrayList(size);
            ej.a(obj, j, bzVar);
            list2 = bzVar;
        } else {
            if (f5476a.isAssignableFrom(listB2.getClass())) {
                ArrayList arrayList = new ArrayList(listB2.size() + size);
                arrayList.addAll(listB2);
                list = arrayList;
            } else {
                boolean z = listB2 instanceof eg;
                list2 = listB2;
                if (z) {
                    bz bzVar2 = new bz(listB2.size() + size);
                    bzVar2.addAll((eg) listB2);
                    list = bzVar2;
                }
            }
            ej.a(obj, j, list);
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = listB.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(listB);
        }
        if (size2 > 0) {
            listB = list2;
        }
        ej.a(obj, j, listB);
    }
}
