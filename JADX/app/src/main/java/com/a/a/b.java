package com.a.a;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    a a(String str);

    void a();

    void a(String str, a aVar);

    void a(String str, boolean z);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f3608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f3610c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f3611d;
        public long e;
        public long f;
        public Map<String, String> g = Collections.emptyMap();
        public List<g> h;

        public boolean a() {
            return a(System.currentTimeMillis());
        }

        boolean a(long j) {
            return this.e < j;
        }

        boolean b(long j) {
            return this.f < j;
        }
    }
}
