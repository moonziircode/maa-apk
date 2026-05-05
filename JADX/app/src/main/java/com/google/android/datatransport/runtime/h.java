package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.a;
import com.karumi.dexter.BuildConfig;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public abstract String a();

    public abstract Integer b();

    public abstract g c();

    public abstract long d();

    public abstract long e();

    protected abstract Map<String, String> f();

    public final Map<String, String> g() {
        return Collections.unmodifiableMap(f());
    }

    public final int a(String str) {
        String str2 = f().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final long b(String str) {
        String str2 = f().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }

    public final String c(String str) {
        String str2 = f().get(str);
        return str2 == null ? BuildConfig.FLAVOR : str2;
    }

    public a h() {
        return new a.C0119a().a(a()).a(b()).a(c()).a(d()).b(e()).a(new HashMap(f()));
    }

    public static a i() {
        return new a.C0119a().a(new HashMap());
    }

    public static abstract class a {
        public abstract a a(long j);

        public abstract a a(g gVar);

        public abstract a a(Integer num);

        public abstract a a(String str);

        protected abstract a a(Map<String, String> map);

        protected abstract Map<String, String> a();

        public abstract a b(long j);

        public abstract h b();

        public final a a(String str, String str2) {
            a().put(str, str2);
            return this;
        }

        public final a a(String str, long j) {
            a().put(str, String.valueOf(j));
            return this;
        }

        public final a a(String str, int i) {
            a().put(str, String.valueOf(i));
            return this;
        }
    }
}
