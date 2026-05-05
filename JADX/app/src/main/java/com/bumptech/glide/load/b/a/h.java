package com.bumptech.glide.load.b.a;

import com.bumptech.glide.load.b.a.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class h<K extends m, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<K, V> f3991a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<K, a<K, V>> f3992b = new HashMap();

    h() {
    }

    public void a(K k, V v) {
        a<K, V> aVar = this.f3992b.get(k);
        if (aVar == null) {
            aVar = new a<>(k);
            b(aVar);
            this.f3992b.put(k, aVar);
        } else {
            k.a();
        }
        aVar.a(v);
    }

    public V a(K k) {
        a<K, V> aVar = this.f3992b.get(k);
        if (aVar == null) {
            aVar = new a<>(k);
            this.f3992b.put(k, aVar);
        } else {
            k.a();
        }
        a(aVar);
        return aVar.a();
    }

    public V a() {
        for (a aVar = this.f3991a.f3995c; !aVar.equals(this.f3991a); aVar = aVar.f3995c) {
            V v = (V) aVar.a();
            if (v != null) {
                return v;
            }
            d(aVar);
            this.f3992b.remove(aVar.f3993a);
            ((m) aVar.f3993a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (a aVar = this.f3991a.f3994b; !aVar.equals(this.f3991a); aVar = aVar.f3994b) {
            z = true;
            sb.append('{');
            sb.append(aVar.f3993a);
            sb.append(':');
            sb.append(aVar.b());
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }

    private void a(a<K, V> aVar) {
        d(aVar);
        aVar.f3995c = this.f3991a;
        aVar.f3994b = this.f3991a.f3994b;
        c(aVar);
    }

    private void b(a<K, V> aVar) {
        d(aVar);
        aVar.f3995c = this.f3991a.f3995c;
        aVar.f3994b = this.f3991a;
        c(aVar);
    }

    private static <K, V> void c(a<K, V> aVar) {
        aVar.f3994b.f3995c = aVar;
        aVar.f3995c.f3994b = aVar;
    }

    private static <K, V> void d(a<K, V> aVar) {
        aVar.f3995c.f3994b = aVar.f3994b;
        aVar.f3994b.f3995c = aVar.f3995c;
    }

    private static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f3993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a<K, V> f3994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a<K, V> f3995c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<V> f3996d;

        a() {
            this(null);
        }

        a(K k) {
            this.f3995c = this;
            this.f3994b = this;
            this.f3993a = k;
        }

        public V a() {
            int iB = b();
            if (iB > 0) {
                return this.f3996d.remove(iB - 1);
            }
            return null;
        }

        public int b() {
            List<V> list = this.f3996d;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public void a(V v) {
            if (this.f3996d == null) {
                this.f3996d = new ArrayList();
            }
            this.f3996d.add(v);
        }
    }
}
