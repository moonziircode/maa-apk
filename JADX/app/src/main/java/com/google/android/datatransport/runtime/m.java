package com.google.android.datatransport.runtime;

import android.util.Base64;
import com.google.android.datatransport.runtime.c;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    public static abstract class a {
        public abstract a a(com.google.android.datatransport.d dVar);

        public abstract a a(String str);

        public abstract a a(byte[] bArr);

        public abstract m a();
    }

    public abstract String a();

    public abstract byte[] b();

    public abstract com.google.android.datatransport.d c();

    public final String toString() {
        Object[] objArr = new Object[3];
        objArr[0] = a();
        objArr[1] = c();
        objArr[2] = b() == null ? BuildConfig.FLAVOR : Base64.encodeToString(b(), 2);
        return String.format("TransportContext(%s, %s, %s)", objArr);
    }

    public static a d() {
        return new c.a().a(com.google.android.datatransport.d.DEFAULT);
    }

    public m a(com.google.android.datatransport.d dVar) {
        return d().a(a()).a(dVar).a(b()).a();
    }
}
