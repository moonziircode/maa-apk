package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.core.c.b;
import androidx.fragment.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<b> f2357a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final HashMap<e, b> f2358b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ViewGroup f2359c;

    abstract void a(List<b> list);

    static ah a(ViewGroup viewGroup, n nVar) {
        return a(viewGroup, nVar.D());
    }

    static ah a(ViewGroup viewGroup, ai aiVar) {
        Object tag = viewGroup.getTag(a.b.f2277b);
        if (tag instanceof ah) {
            return (ah) tag;
        }
        ah ahVarA = aiVar.a(viewGroup);
        viewGroup.setTag(a.b.f2277b, ahVarA);
        return ahVarA;
    }

    ah(ViewGroup viewGroup) {
        this.f2359c = viewGroup;
    }

    public ViewGroup a() {
        return this.f2359c;
    }

    b.a a(w wVar) {
        b bVar = this.f2358b.get(wVar.a());
        if (bVar != null) {
            return bVar.b();
        }
        return null;
    }

    void a(w wVar, androidx.core.c.b bVar) {
        a(b.a.ADD, wVar, bVar);
    }

    void b(w wVar, androidx.core.c.b bVar) {
        a(b.a.REMOVE, wVar, bVar);
    }

    private void a(b.a aVar, w wVar, androidx.core.c.b bVar) {
        if (bVar.a()) {
            return;
        }
        synchronized (this.f2357a) {
            final androidx.core.c.b bVar2 = new androidx.core.c.b();
            final a aVar2 = new a(aVar, wVar, bVar2);
            this.f2357a.add(aVar2);
            this.f2358b.put(aVar2.c(), aVar2);
            bVar.a(new b.a() { // from class: androidx.fragment.app.ah.1
                @Override // androidx.core.c.b.a
                public void a() {
                    synchronized (ah.this.f2357a) {
                        ah.this.f2357a.remove(aVar2);
                        ah.this.f2358b.remove(aVar2.c());
                        bVar2.b();
                    }
                }
            });
            aVar2.a(new Runnable() { // from class: androidx.fragment.app.ah.2
                @Override // java.lang.Runnable
                public void run() {
                    ah.this.f2358b.remove(aVar2.c());
                }
            });
        }
    }

    void b() {
        synchronized (this.f2357a) {
            a(new ArrayList(this.f2357a));
            this.f2357a.clear();
        }
    }

    void c() {
        synchronized (this.f2357a) {
            Iterator<b> it = this.f2358b.values().iterator();
            while (it.hasNext()) {
                it.next().d().b();
            }
            this.f2358b.clear();
            this.f2357a.clear();
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f2366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f2367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.core.c.b f2368c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<Runnable> f2369d = new ArrayList();

        enum a {
            ADD,
            REMOVE
        }

        b(a aVar, e eVar, androidx.core.c.b bVar) {
            this.f2366a = aVar;
            this.f2367b = eVar;
            this.f2368c = bVar;
        }

        public final a b() {
            return this.f2366a;
        }

        public final e c() {
            return this.f2367b;
        }

        public final androidx.core.c.b d() {
            return this.f2368c;
        }

        final void a(Runnable runnable) {
            this.f2369d.add(runnable);
        }

        public void a() {
            Iterator<Runnable> it = this.f2369d.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }
    }

    private static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w f2365a;

        a(b.a aVar, w wVar, androidx.core.c.b bVar) {
            super(aVar, wVar.a(), bVar);
            this.f2365a = wVar;
        }

        @Override // androidx.fragment.app.ah.b
        public void a() {
            super.a();
            this.f2365a.c();
        }
    }
}
