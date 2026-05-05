package com.google.android.gms.f.j;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class al extends x {
    @Override // com.google.android.gms.f.j.x
    public final q a(String str, et etVar, List<q> list) {
        if (str == null || str.isEmpty() || !etVar.b(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        q qVarA = etVar.a(str);
        if (qVarA instanceof j) {
            return ((j) qVarA).a(etVar, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
