package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class u<T> extends w<T> {
    private androidx.a.a.b.b<LiveData<?>, a<?>> e = new androidx.a.a.b.b<>();

    public <S> void a(LiveData<S> liveData, x<? super S> xVar) {
        a<?> aVar = new a<>(liveData, xVar);
        a<?> aVarA = this.e.a(liveData, aVar);
        if (aVarA != null && aVarA.f2732b != xVar) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVarA == null && e()) {
            aVar.a();
        }
    }

    public <S> void b(LiveData<S> liveData) {
        a<?> aVarB = this.e.b(liveData);
        if (aVarB != null) {
            aVarB.b();
        }
    }

    @Override // androidx.lifecycle.LiveData
    protected void c() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().getValue().a();
        }
    }

    @Override // androidx.lifecycle.LiveData
    protected void d() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().getValue().b();
        }
    }

    private static class a<V> implements x<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final LiveData<V> f2731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final x<? super V> f2732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2733c = -1;

        a(LiveData<V> liveData, x<? super V> xVar) {
            this.f2731a = liveData;
            this.f2732b = xVar;
        }

        void a() {
            this.f2731a.a(this);
        }

        void b() {
            this.f2731a.b(this);
        }

        @Override // androidx.lifecycle.x
        public void onChanged(V v) {
            if (this.f2733c != this.f2731a.b()) {
                this.f2733c = this.f2731a.b();
                this.f2732b.onChanged(v);
            }
        }
    }
}
