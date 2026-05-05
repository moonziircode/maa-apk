package com.google.firebase.installations.d;

/* JADX INFO: loaded from: classes.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f10167a;

    private b() {
    }

    public static b b() {
        if (f10167a == null) {
            f10167a = new b();
        }
        return f10167a;
    }

    @Override // com.google.firebase.installations.d.a
    public long a() {
        return System.currentTimeMillis();
    }
}
