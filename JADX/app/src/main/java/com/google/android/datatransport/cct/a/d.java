package com.google.android.datatransport.cct.a;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class d extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<m> f4635a;

    d(List<m> list) {
        Objects.requireNonNull(list, "Null logRequests");
        this.f4635a = list;
    }

    @Override // com.google.android.datatransport.cct.a.j
    public List<m> a() {
        return this.f4635a;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f4635a + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            return this.f4635a.equals(((j) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f4635a.hashCode() ^ 1000003;
    }
}
