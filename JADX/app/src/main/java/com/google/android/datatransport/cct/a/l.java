package com.google.android.datatransport.cct.a;

import com.google.android.datatransport.cct.a.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    public static abstract class a {
        public abstract a a(long j);

        public abstract a a(o oVar);

        public abstract a a(Integer num);

        abstract a a(String str);

        abstract a a(byte[] bArr);

        public abstract l a();

        public abstract a b(long j);

        public abstract a c(long j);
    }

    public abstract long a();

    public abstract Integer b();

    public abstract long c();

    public abstract byte[] d();

    public abstract String e();

    public abstract long f();

    public abstract o g();

    public static a a(byte[] bArr) {
        return h().a(bArr);
    }

    public static a a(String str) {
        return h().a(str);
    }

    private static a h() {
        return new f.a();
    }
}
