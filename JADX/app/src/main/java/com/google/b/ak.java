package com.google.b;

import com.google.b.bv;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ak<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f8945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f8946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f8947c;

    static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final bv.a f8948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f8949b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final bv.a f8950c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final V f8951d;

        public a(bv.a aVar, K k, bv.a aVar2, V v) {
            this.f8948a = aVar;
            this.f8949b = k;
            this.f8950c = aVar2;
            this.f8951d = v;
        }
    }

    private ak(bv.a aVar, K k, bv.a aVar2, V v) {
        this.f8945a = new a<>(aVar, k, aVar2, v);
        this.f8946b = k;
        this.f8947c = v;
    }

    public static <K, V> ak<K, V> a(bv.a aVar, K k, bv.a aVar2, V v) {
        return new ak<>(aVar, k, aVar2, v);
    }

    static <K, V> void a(k kVar, a<K, V> aVar, K k, V v) throws IOException {
        u.a(kVar, aVar.f8948a, 1, k);
        u.a(kVar, aVar.f8950c, 2, v);
    }

    static <K, V> int a(a<K, V> aVar, K k, V v) {
        return u.a(aVar.f8948a, 1, k) + u.a(aVar.f8950c, 2, v);
    }

    public int a(int i, K k, V v) {
        return k.g(i) + k.n(a(this.f8945a, k, v));
    }

    a<K, V> a() {
        return this.f8945a;
    }
}
