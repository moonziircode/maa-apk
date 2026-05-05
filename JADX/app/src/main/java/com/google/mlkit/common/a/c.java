package com.google.mlkit.common.a;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<? extends b>, com.google.firebase.e.b<? extends Object<? extends b>>> f10809a = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<? extends b> f10810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.firebase.e.b<? extends Object<? extends b>> f10811b;

        /* JADX WARN: Multi-variable type inference failed */
        public <RemoteT extends b> a(Class<RemoteT> cls, com.google.firebase.e.b<? extends Object<RemoteT>> bVar) {
            this.f10810a = cls;
            this.f10811b = bVar;
        }

        final Class<? extends b> a() {
            return this.f10810a;
        }

        final com.google.firebase.e.b<? extends Object<? extends b>> b() {
            return this.f10811b;
        }
    }

    public c(Set<a> set) {
        for (a aVar : set) {
            this.f10809a.put(aVar.a(), aVar.b());
        }
    }
}
