package com.google.android.gms.f.j;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class gv {
    public static q a(fn fnVar) {
        if (fnVar == null) {
            return q.f;
        }
        int iJ = fnVar.j() - 1;
        if (iJ == 1) {
            return fnVar.i() ? new u(fnVar.d()) : q.m;
        }
        if (iJ == 2) {
            return fnVar.h() ? new i(Double.valueOf(fnVar.a())) : new i(null);
        }
        if (iJ == 3) {
            return fnVar.g() ? new g(Boolean.valueOf(fnVar.f())) : new g(null);
        }
        if (iJ != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List<fn> listE = fnVar.e();
        ArrayList arrayList = new ArrayList();
        Iterator<fn> it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return new r(fnVar.c(), arrayList);
    }

    public static q a(Object obj) {
        if (obj == null) {
            return q.g;
        }
        if (obj instanceof String) {
            return new u((String) obj);
        }
        if (obj instanceof Double) {
            return new i((Double) obj);
        }
        if (obj instanceof Long) {
            return new i(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new i(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new g((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            f fVar = new f();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                fVar.b(fVar.b(), a(it.next()));
            }
            return fVar;
        }
        n nVar = new n();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            q qVarA = a(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                nVar.a((String) string, qVarA);
            }
        }
        return nVar;
    }
}
