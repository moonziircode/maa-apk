package com.google.android.gms.f.j;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class py extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<String, j> f6287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final hw f6288d;

    public py(hw hwVar) {
        super("require");
        this.f6287c = new HashMap();
        this.f6288d = hwVar;
    }

    @Override // com.google.android.gms.f.j.j
    public final q a(et etVar, List<q> list) {
        j jVarCall;
        fu.a("require", 1, list);
        String strF = etVar.a(list.get(0)).f();
        if (this.f6287c.containsKey(strF)) {
            return this.f6287c.get(strF);
        }
        hw hwVar = this.f6288d;
        if (hwVar.f6018a.containsKey(strF)) {
            try {
                jVarCall = hwVar.f6018a.get(strF).call();
            } catch (Exception unused) {
                String strValueOf = String.valueOf(strF);
                throw new IllegalStateException(strValueOf.length() != 0 ? "Failed to create API implementation: ".concat(strValueOf) : new String("Failed to create API implementation: "));
            }
        } else {
            jVarCall = q.f;
        }
        if (jVarCall instanceof j) {
            this.f6287c.put(strF, (j) jVarCall);
        }
        return jVarCall;
    }
}
