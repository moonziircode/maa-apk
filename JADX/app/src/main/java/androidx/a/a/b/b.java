package androidx.a.a.b;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c<K, V> f87a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c<K, V> f88b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WeakHashMap<f<K, V>, Boolean> f89c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f90d = 0;

    interface f<K, V> {
        void a_(c<K, V> cVar);
    }

    protected c<K, V> a(K k) {
        c<K, V> cVar = this.f87a;
        while (cVar != null && !cVar.f91a.equals(k)) {
            cVar = cVar.f93c;
        }
        return cVar;
    }

    public V a(K k, V v) {
        c<K, V> cVarA = a(k);
        if (cVarA != null) {
            return cVarA.f92b;
        }
        b(k, v);
        return null;
    }

    protected c<K, V> b(K k, V v) {
        c<K, V> cVar = new c<>(k, v);
        this.f90d++;
        c<K, V> cVar2 = this.f88b;
        if (cVar2 == null) {
            this.f87a = cVar;
            this.f88b = cVar;
            return cVar;
        }
        cVar2.f93c = cVar;
        cVar.f94d = this.f88b;
        this.f88b = cVar;
        return cVar;
    }

    public V b(K k) {
        c<K, V> cVarA = a(k);
        if (cVarA == null) {
            return null;
        }
        this.f90d--;
        if (!this.f89c.isEmpty()) {
            Iterator<f<K, V>> it = this.f89c.keySet().iterator();
            while (it.hasNext()) {
                it.next().a_(cVarA);
            }
        }
        if (cVarA.f94d != null) {
            cVarA.f94d.f93c = cVarA.f93c;
        } else {
            this.f87a = cVarA.f93c;
        }
        if (cVarA.f93c != null) {
            cVarA.f93c.f94d = cVarA.f94d;
        } else {
            this.f88b = cVarA.f94d;
        }
        cVarA.f93c = null;
        cVarA.f94d = null;
        return cVarA.f92b;
    }

    public int a() {
        return this.f90d;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f87a, this.f88b);
        this.f89c.put(aVar, false);
        return aVar;
    }

    public Iterator<Map.Entry<K, V>> b() {
        C0007b c0007b = new C0007b(this.f88b, this.f87a);
        this.f89c.put(c0007b, false);
        return c0007b;
    }

    public b<K, V>.d c() {
        b<K, V>.d dVar = new d();
        this.f89c.put(dVar, false);
        return dVar;
    }

    public Map.Entry<K, V> d() {
        return this.f87a;
    }

    public Map.Entry<K, V> e() {
        return this.f88b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (a() != bVar.a()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    private static abstract class e<K, V> implements f<K, V>, Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c<K, V> f98a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c<K, V> f99b;

        abstract c<K, V> a(c<K, V> cVar);

        abstract c<K, V> b(c<K, V> cVar);

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f98a = cVar2;
            this.f99b = cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f99b != null;
        }

        @Override // androidx.a.a.b.b.f
        public void a_(c<K, V> cVar) {
            if (this.f98a == cVar && cVar == this.f99b) {
                this.f99b = null;
                this.f98a = null;
            }
            c<K, V> cVar2 = this.f98a;
            if (cVar2 == cVar) {
                this.f98a = b(cVar2);
            }
            if (this.f99b == cVar) {
                this.f99b = b();
            }
        }

        private c<K, V> b() {
            c<K, V> cVar = this.f99b;
            c<K, V> cVar2 = this.f98a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return a(cVar);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f99b;
            this.f99b = b();
            return cVar;
        }
    }

    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // androidx.a.a.b.b.e
        c<K, V> a(c<K, V> cVar) {
            return cVar.f93c;
        }

        @Override // androidx.a.a.b.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f94d;
        }
    }

    /* JADX INFO: renamed from: androidx.a.a.b.b$b, reason: collision with other inner class name */
    private static class C0007b<K, V> extends e<K, V> {
        C0007b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // androidx.a.a.b.b.e
        c<K, V> a(c<K, V> cVar) {
            return cVar.f94d;
        }

        @Override // androidx.a.a.b.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f93c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public class d implements f<K, V>, Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c<K, V> f96b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f97c = true;

        d() {
        }

        @Override // androidx.a.a.b.b.f
        public void a_(c<K, V> cVar) {
            c<K, V> cVar2 = this.f96b;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f94d;
                this.f96b = cVar3;
                this.f97c = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f97c) {
                return b.this.f87a != null;
            }
            c<K, V> cVar = this.f96b;
            return (cVar == null || cVar.f93c == null) ? false : true;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.f97c) {
                this.f97c = false;
                this.f96b = b.this.f87a;
            } else {
                c<K, V> cVar = this.f96b;
                this.f96b = cVar != null ? cVar.f93c : null;
            }
            return this.f96b;
        }
    }

    static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f91a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final V f92b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c<K, V> f93c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c<K, V> f94d;

        c(K k, V v) {
            this.f91a = k;
            this.f92b = v;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f91a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f92b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f91a + "=" + this.f92b;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f91a.equals(cVar.f91a) && this.f92b.equals(cVar.f92b);
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f91a.hashCode() ^ this.f92b.hashCode();
        }
    }
}
