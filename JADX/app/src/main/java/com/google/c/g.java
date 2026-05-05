package com.google.c;

/* JADX INFO: loaded from: classes.dex */
public final class g extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g f9376c;

    static {
        g gVar = new g();
        f9376c = gVar;
        gVar.setStackTrace(f9506b);
    }

    private g() {
    }

    private g(Throwable th) {
        super(th);
    }

    public static g a() {
        return f9505a ? new g() : f9376c;
    }

    public static g a(Throwable th) {
        return f9505a ? new g(th) : f9376c;
    }
}
