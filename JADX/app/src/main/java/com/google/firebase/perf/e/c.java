package com.google.firebase.perf.e;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10431a = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bundle f10432b;

    public c() {
        this(new Bundle());
    }

    public c(Bundle bundle) {
        this.f10432b = (Bundle) bundle.clone();
    }

    public boolean a(String str) {
        return str != null && this.f10432b.containsKey(str);
    }

    public d<Boolean> b(String str) {
        if (!a(str)) {
            return d.a();
        }
        try {
            return d.b((Boolean) this.f10432b.get(str));
        } catch (ClassCastException e) {
            f10431a.a("Metadata key %s contains type other than boolean: %s", str, e.getMessage());
            return d.a();
        }
    }

    public d<Float> c(String str) {
        if (!a(str)) {
            return d.a();
        }
        try {
            return d.b((Float) this.f10432b.get(str));
        } catch (ClassCastException e) {
            f10431a.a("Metadata key %s contains type other than float: %s", str, e.getMessage());
            return d.a();
        }
    }

    public d<Long> d(String str) {
        if (e(str).c()) {
            return d.a(Long.valueOf(r3.b().intValue()));
        }
        return d.a();
    }

    private d<Integer> e(String str) {
        if (!a(str)) {
            return d.a();
        }
        try {
            return d.b((Integer) this.f10432b.get(str));
        } catch (ClassCastException e) {
            f10431a.a("Metadata key %s contains type other than int: %s", str, e.getMessage());
            return d.a();
        }
    }
}
