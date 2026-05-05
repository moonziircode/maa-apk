package com.google.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final boolean f9505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final StackTraceElement[] f9506b;

    static {
        f9505a = System.getProperty("surefire.test.class.path") != null;
        f9506b = new StackTraceElement[0];
    }

    n() {
    }

    n(Throwable th) {
        super(th);
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
