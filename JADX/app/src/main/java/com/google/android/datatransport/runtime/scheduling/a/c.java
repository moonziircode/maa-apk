package com.google.android.datatransport.runtime.scheduling.a;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface c extends Closeable {
    long a(com.google.android.datatransport.runtime.m mVar);

    i a(com.google.android.datatransport.runtime.m mVar, com.google.android.datatransport.runtime.h hVar);

    Iterable<com.google.android.datatransport.runtime.m> a();

    void a(com.google.android.datatransport.runtime.m mVar, long j);

    void a(Iterable<i> iterable);

    int b();

    void b(Iterable<i> iterable);

    boolean b(com.google.android.datatransport.runtime.m mVar);

    Iterable<i> c(com.google.android.datatransport.runtime.m mVar);
}
