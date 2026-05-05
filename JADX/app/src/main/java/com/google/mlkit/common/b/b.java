package com.google.mlkit.common.b;

import com.google.mlkit.common.b.a;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f10832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.InterfaceC0235a f10833b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.mlkit.common.b.a f10834a;

        public a(com.google.mlkit.common.b.a aVar) {
            this.f10834a = aVar;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10832a.set(true);
        this.f10833b.a();
    }
}
