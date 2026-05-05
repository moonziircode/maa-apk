package com.google.mlkit.vision.common.internal;

import com.google.android.gms.common.internal.q;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<? extends Object<?>>, com.google.firebase.e.b<? extends Object<?, ?>>> f10938a = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<? extends Object<?>> f10939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.firebase.e.b<? extends Object<?, ?>> f10940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f10941c;

        final Class<? extends Object<?>> a() {
            return this.f10939a;
        }

        final com.google.firebase.e.b<? extends Object<?, ?>> b() {
            return this.f10940b;
        }

        final int c() {
            return this.f10941c;
        }
    }

    f(Set<a> set) {
        HashMap map = new HashMap();
        for (a aVar : set) {
            Class<? extends Object<?>> clsA = aVar.a();
            if (!this.f10938a.containsKey(clsA) || aVar.c() >= ((Integer) q.a((Integer) map.get(clsA))).intValue()) {
                this.f10938a.put(clsA, aVar.b());
                map.put(clsA, Integer.valueOf(aVar.c()));
            }
        }
    }
}
