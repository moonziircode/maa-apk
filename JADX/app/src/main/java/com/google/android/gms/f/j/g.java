package com.google.android.gms.f.j;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5966a;

    public g(Boolean bool) {
        if (bool == null) {
            this.f5966a = false;
        } else {
            this.f5966a = bool.booleanValue();
        }
    }

    @Override // com.google.android.gms.f.j.q
    public final q a(String str, et etVar, List<q> list) {
        if ("toString".equals(str)) {
            return new u(Boolean.toString(this.f5966a));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(this.f5966a), str));
    }

    @Override // com.google.android.gms.f.j.q
    public final q c() {
        return new g(Boolean.valueOf(this.f5966a));
    }

    @Override // com.google.android.gms.f.j.q
    public final Boolean d() {
        return Boolean.valueOf(this.f5966a);
    }

    @Override // com.google.android.gms.f.j.q
    public final Double e() {
        return Double.valueOf(true != this.f5966a ? 0.0d : 1.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f5966a == ((g) obj).f5966a;
    }

    @Override // com.google.android.gms.f.j.q
    public final String f() {
        return Boolean.toString(this.f5966a);
    }

    @Override // com.google.android.gms.f.j.q
    public final Iterator<q> h() {
        return null;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f5966a).hashCode();
    }

    public final String toString() {
        return String.valueOf(this.f5966a);
    }
}
