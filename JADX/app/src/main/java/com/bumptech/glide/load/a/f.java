package com.bumptech.glide.load.a;

import com.bumptech.glide.load.a.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e.a<?> f3951b = new e.a<Object>() { // from class: com.bumptech.glide.load.a.f.1
        @Override // com.bumptech.glide.load.a.e.a
        public e<Object> a(Object obj) {
            return new a(obj);
        }

        @Override // com.bumptech.glide.load.a.e.a
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, e.a<?>> f3952a = new HashMap();

    public synchronized void a(e.a<?> aVar) {
        this.f3952a.put(aVar.a(), aVar);
    }

    public synchronized <T> e<T> a(T t) {
        e.a<?> aVar;
        com.bumptech.glide.h.j.a(t);
        aVar = this.f3952a.get(t.getClass());
        if (aVar == null) {
            Iterator<e.a<?>> it = this.f3952a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e.a<?> next = it.next();
                if (next.a().isAssignableFrom(t.getClass())) {
                    aVar = next;
                    break;
                }
            }
        }
        if (aVar == null) {
            aVar = f3951b;
        }
        return (e<T>) aVar.a(t);
    }

    private static final class a implements e<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f3953a;

        @Override // com.bumptech.glide.load.a.e
        public void b() {
        }

        a(Object obj) {
            this.f3953a = obj;
        }

        @Override // com.bumptech.glide.load.a.e
        public Object a() {
            return this.f3953a;
        }
    }
}
