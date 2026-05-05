package com.google.b;

import com.google.b.ak;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class an implements am {
    an() {
    }

    @Override // com.google.b.am
    public Map<?, ?> a(Object obj) {
        return (al) obj;
    }

    @Override // com.google.b.am
    public ak.a<?, ?> f(Object obj) {
        return ((ak) obj).a();
    }

    @Override // com.google.b.am
    public Map<?, ?> b(Object obj) {
        return (al) obj;
    }

    @Override // com.google.b.am
    public boolean c(Object obj) {
        return !((al) obj).d();
    }

    @Override // com.google.b.am
    public Object d(Object obj) {
        ((al) obj).c();
        return obj;
    }

    @Override // com.google.b.am
    public Object e(Object obj) {
        return al.a().b();
    }

    @Override // com.google.b.am
    public Object a(Object obj, Object obj2) {
        return b(obj, obj2);
    }

    private static <K, V> al<K, V> b(Object obj, Object obj2) {
        al<K, V> alVarB = (al) obj;
        al<K, V> alVar = (al) obj2;
        if (!alVar.isEmpty()) {
            if (!alVarB.d()) {
                alVarB = alVarB.b();
            }
            alVarB.a((al) alVar);
        }
        return alVarB;
    }

    @Override // com.google.b.am
    public int a(int i, Object obj, Object obj2) {
        return b(i, obj, obj2);
    }

    private static <K, V> int b(int i, Object obj, Object obj2) {
        al alVar = (al) obj;
        ak akVar = (ak) obj2;
        int iA = 0;
        if (alVar.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : alVar.entrySet()) {
            iA += akVar.a(i, entry.getKey(), entry.getValue());
        }
        return iA;
    }
}
