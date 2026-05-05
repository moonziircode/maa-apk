package com.google.android.gms.f.d;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class ck<K, V> {
    static <K, V> int a(cl<K, V> clVar, K k, V v) {
        return ba.a(clVar.f5483a, 1, k) + ba.a(clVar.f5485c, 2, v);
    }

    static <K, V> void a(ap apVar, cl<K, V> clVar, K k, V v) throws IOException {
        ba.a(apVar, clVar.f5483a, 1, k);
        ba.a(apVar, clVar.f5485c, 2, v);
    }
}
