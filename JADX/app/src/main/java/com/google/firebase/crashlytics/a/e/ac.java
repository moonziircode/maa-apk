package com.google.firebase.crashlytics.a.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class ac {
    public abstract a a();

    public abstract c b();

    public abstract b c();

    public static ac a(a aVar, c cVar, b bVar) {
        return new w(aVar, cVar, bVar);
    }

    public static abstract class a {
        public abstract String a();

        public abstract String b();

        public abstract String c();

        public abstract String d();

        public abstract int e();

        public abstract String f();

        public static a a(String str, String str2, String str3, String str4, int i, String str5) {
            return new x(str, str2, str3, str4, i, str5);
        }
    }

    public static abstract class c {
        public abstract String a();

        public abstract String b();

        public abstract boolean c();

        public static c a(String str, String str2, boolean z) {
            return new z(str, str2, z);
        }
    }

    public static abstract class b {
        public abstract int a();

        public abstract String b();

        public abstract int c();

        public abstract long d();

        public abstract long e();

        public abstract boolean f();

        public abstract int g();

        public abstract String h();

        public abstract String i();

        public static b a(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
            return new y(i, str, i2, j, j2, z, i3, str2, str3);
        }
    }
}
