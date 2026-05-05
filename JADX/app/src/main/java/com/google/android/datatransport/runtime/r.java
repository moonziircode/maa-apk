package com.google.android.datatransport.runtime;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
abstract class r implements Closeable {

    interface a {
        r a();

        a b(Context context);
    }

    abstract q b();

    abstract com.google.android.datatransport.runtime.scheduling.a.c c();

    r() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        c().close();
    }
}
