package com.bumptech.glide.e;

import com.bumptech.glide.load.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f3814a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f3815b = new HashMap();

    public synchronized void a(List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f3814a);
        this.f3814a.clear();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f3814a.add(it.next());
        }
        for (String str : arrayList) {
            if (!list.contains(str)) {
                this.f3814a.add(str);
            }
        }
    }

    public synchronized <T, R> List<k<T, R>> a(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f3814a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f3815b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f3817b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> List<Class<R>> b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f3814a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f3815b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f3816a)) {
                        arrayList.add(aVar.f3816a);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> void a(String str, k<T, R> kVar, Class<T> cls, Class<R> cls2) {
        a(str).add(new a<>(cls, cls2, kVar));
    }

    private synchronized List<a<?, ?>> a(String str) {
        List<a<?, ?>> arrayList;
        if (!this.f3814a.contains(str)) {
            this.f3814a.add(str);
        }
        arrayList = this.f3815b.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f3815b.put(str, arrayList);
        }
        return arrayList;
    }

    private static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<R> f3816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final k<T, R> f3817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<T> f3818c;

        public a(Class<T> cls, Class<R> cls2, k<T, R> kVar) {
            this.f3818c = cls;
            this.f3816a = cls2;
            this.f3817b = kVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f3818c.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f3816a);
        }
    }
}
