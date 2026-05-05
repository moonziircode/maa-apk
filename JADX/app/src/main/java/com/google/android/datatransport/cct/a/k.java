package com.google.android.datatransport.cct.a;

import com.google.android.datatransport.cct.a.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    public static abstract class a {
        public abstract a a(com.google.android.datatransport.cct.a.a aVar);

        public abstract a a(b bVar);

        public abstract k a();
    }

    public abstract b a();

    public abstract com.google.android.datatransport.cct.a.a b();

    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);


        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f4664c;

        b(int i) {
            this.f4664c = i;
        }
    }

    public static a c() {
        return new e.a();
    }
}
