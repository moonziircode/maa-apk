package com.google.android.datatransport;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4601a;

    public static b a(String str) {
        return new b(str);
    }

    public String a() {
        return this.f4601a;
    }

    private b(String str) {
        Objects.requireNonNull(str, "name is null");
        this.f4601a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f4601a.equals(((b) obj).f4601a);
        }
        return false;
    }

    public int hashCode() {
        return this.f4601a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f4601a + "\"}";
    }
}
