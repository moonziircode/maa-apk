package com.google.firebase.installations.c;

import com.google.firebase.installations.c.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    public static abstract class a {
        public abstract a a(long j);

        public abstract a a(b bVar);

        public abstract a a(String str);

        public abstract f a();
    }

    public enum b {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    public abstract String a();

    public abstract long b();

    public abstract b c();

    public static a d() {
        return new b.a().a(0L);
    }
}
