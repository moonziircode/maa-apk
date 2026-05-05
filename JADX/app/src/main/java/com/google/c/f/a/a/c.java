package com.google.c.f.a.a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b> f9323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9325c;

    c(List<b> list, int i, boolean z) {
        this.f9323a = new ArrayList(list);
        this.f9324b = i;
        this.f9325c = z;
    }

    List<b> a() {
        return this.f9323a;
    }

    int b() {
        return this.f9324b;
    }

    boolean a(List<b> list) {
        return this.f9323a.equals(list);
    }

    public String toString() {
        return "{ " + this.f9323a + " }";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f9323a.equals(cVar.f9323a) && this.f9325c == cVar.f9325c;
    }

    public int hashCode() {
        return this.f9323a.hashCode() ^ Boolean.valueOf(this.f9325c).hashCode();
    }
}
