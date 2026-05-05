package com.google.android.gms.f.j;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v implements q {
    @Override // com.google.android.gms.f.j.q
    public final q a(String str, et etVar, List<q> list) {
        throw new IllegalStateException(String.format("Undefined has no function %s", str));
    }

    @Override // com.google.android.gms.f.j.q
    public final q c() {
        return q.f;
    }

    @Override // com.google.android.gms.f.j.q
    public final Boolean d() {
        return false;
    }

    @Override // com.google.android.gms.f.j.q
    public final Double e() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof v;
    }

    @Override // com.google.android.gms.f.j.q
    public final String f() {
        return "undefined";
    }

    @Override // com.google.android.gms.f.j.q
    public final Iterator<q> h() {
        return null;
    }
}
