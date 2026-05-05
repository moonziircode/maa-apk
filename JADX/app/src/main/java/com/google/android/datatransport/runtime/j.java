package com.google.android.datatransport.runtime;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class j implements com.google.android.datatransport.runtime.a.a.b<Executor> {
    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Executor d() {
        return c();
    }

    public static j b() {
        return a.f4757a;
    }

    public static Executor c() {
        return (Executor) com.google.android.datatransport.runtime.a.a.e.a(i.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final j f4757a = new j();
    }
}
