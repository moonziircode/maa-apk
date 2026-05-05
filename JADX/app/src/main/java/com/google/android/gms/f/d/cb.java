package com.google.android.gms.f.d;

/* JADX INFO: loaded from: classes.dex */
abstract class cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final cb f5474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final cb f5475b;

    static {
        cc ccVar = null;
        f5474a = new ce();
        f5475b = new cf();
    }

    private cb() {
    }

    static cb a() {
        return f5474a;
    }

    static cb b() {
        return f5475b;
    }

    abstract void a(Object obj, long j);

    abstract <L> void a(Object obj, Object obj2, long j);
}
