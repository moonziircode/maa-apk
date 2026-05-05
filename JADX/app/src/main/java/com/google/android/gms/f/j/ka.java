package com.google.android.gms.f.j;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class ka {
    ka() {
    }

    public static final int a(int i, Object obj, Object obj2) {
        jz jzVar = (jz) obj;
        if (jzVar.isEmpty()) {
            return 0;
        }
        Iterator it = jzVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object a(Object obj, Object obj2) {
        jz jzVarB = (jz) obj;
        jz jzVar = (jz) obj2;
        if (!jzVar.isEmpty()) {
            if (!jzVarB.d()) {
                jzVarB = jzVarB.b();
            }
            jzVarB.a(jzVar);
        }
        return jzVarB;
    }
}
