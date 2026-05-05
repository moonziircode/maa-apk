package com.google.gson;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.internal.g<String, l> f10797a = new com.google.gson.internal.g<>();

    public void a(String str, l lVar) {
        if (lVar == null) {
            lVar = n.f10796a;
        }
        this.f10797a.put(str, lVar);
    }

    public Set<Map.Entry<String, l>> o() {
        return this.f10797a.entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof o) && ((o) obj).f10797a.equals(this.f10797a));
    }

    public int hashCode() {
        return this.f10797a.hashCode();
    }
}
