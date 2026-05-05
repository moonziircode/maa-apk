package com.google.android.gms.f.d;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class co implements cn {
    co() {
    }

    @Override // com.google.android.gms.f.d.cn
    public final int a(int i, Object obj, Object obj2) {
        cm cmVar = (cm) obj;
        if (cmVar.isEmpty()) {
            return 0;
        }
        Iterator it = cmVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.f.d.cn
    public final Object a(Object obj, Object obj2) {
        cm cmVarB = (cm) obj;
        cm cmVar = (cm) obj2;
        if (!cmVar.isEmpty()) {
            if (!cmVarB.d()) {
                cmVarB = cmVarB.b();
            }
            cmVarB.a(cmVar);
        }
        return cmVarB;
    }

    @Override // com.google.android.gms.f.d.cn
    public final Map<?, ?> a(Object obj) {
        return (cm) obj;
    }

    @Override // com.google.android.gms.f.d.cn
    public final Map<?, ?> b(Object obj) {
        return (cm) obj;
    }

    @Override // com.google.android.gms.f.d.cn
    public final boolean c(Object obj) {
        return !((cm) obj).d();
    }

    @Override // com.google.android.gms.f.d.cn
    public final Object d(Object obj) {
        ((cm) obj).c();
        return obj;
    }

    @Override // com.google.android.gms.f.d.cn
    public final Object e(Object obj) {
        return cm.a().b();
    }

    @Override // com.google.android.gms.f.d.cn
    public final cl<?, ?> f(Object obj) {
        throw new NoSuchMethodError();
    }
}
