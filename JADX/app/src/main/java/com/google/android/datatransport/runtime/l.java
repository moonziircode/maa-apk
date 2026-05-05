package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.b;

/* JADX INFO: loaded from: classes.dex */
abstract class l {

    public static abstract class a {
        abstract a a(com.google.android.datatransport.b bVar);

        abstract a a(com.google.android.datatransport.c<?> cVar);

        abstract a a(com.google.android.datatransport.e<?, byte[]> eVar);

        public abstract a a(m mVar);

        public abstract a a(String str);

        public abstract l a();
    }

    public abstract m a();

    public abstract String b();

    abstract com.google.android.datatransport.c<?> c();

    abstract com.google.android.datatransport.e<?, byte[]> d();

    public abstract com.google.android.datatransport.b e();

    l() {
    }

    public byte[] f() {
        return d().apply(c().b());
    }

    public static a g() {
        return new b.a();
    }
}
