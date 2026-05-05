package androidx.camera.a.b;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.a.a.bc;
import androidx.camera.a.a.bd;
import androidx.camera.a.a.k;
import androidx.camera.a.a.l;
import androidx.camera.a.a.m;
import androidx.camera.a.a.o;
import androidx.camera.a.a.p;
import androidx.camera.a.a.y;
import androidx.camera.a.ai;
import androidx.camera.a.av;
import androidx.camera.a.ay;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements androidx.camera.a.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p f1202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet<p> f1203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f1204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final bd f1205d;
    private final b e;
    private ay g;
    private final List<av> f = new ArrayList();
    private androidx.camera.a.a.j h = k.a();
    private final Object i = new Object();
    private boolean j = true;
    private y k = null;

    public c(LinkedHashSet<p> linkedHashSet, m mVar, bd bdVar) {
        this.f1202a = linkedHashSet.iterator().next();
        LinkedHashSet<p> linkedHashSet2 = new LinkedHashSet<>(linkedHashSet);
        this.f1203b = linkedHashSet2;
        this.e = new b(linkedHashSet2);
        this.f1204c = mVar;
        this.f1205d = bdVar;
    }

    public static b a(LinkedHashSet<p> linkedHashSet) {
        return new b(linkedHashSet);
    }

    public b a() {
        return this.e;
    }

    public void a(ay ayVar) {
        synchronized (this.i) {
            this.g = ayVar;
        }
    }

    public void a(Collection<av> collection) throws a {
        synchronized (this.i) {
            ArrayList arrayList = new ArrayList();
            for (av avVar : collection) {
                if (this.f.contains(avVar)) {
                    ai.a("CameraUseCaseAdapter", "Attempting to attach already attached UseCase");
                } else {
                    arrayList.add(avVar);
                }
            }
            Map<av, C0026c> mapA = a(arrayList, this.h.b(), this.f1205d);
            try {
                Map<av, Size> mapA2 = a(this.f1202a.e(), arrayList, this.f, mapA);
                a(mapA2, collection);
                for (av avVar2 : arrayList) {
                    C0026c c0026c = mapA.get(avVar2);
                    avVar2.a(this.f1202a, c0026c.f1207a, c0026c.f1208b);
                    avVar2.b((Size) androidx.core.f.f.a(mapA2.get(avVar2)));
                }
                this.f.addAll(arrayList);
                if (this.j) {
                    a(this.f);
                    this.f1202a.a(arrayList);
                }
                Iterator<av> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().m();
                }
            } catch (IllegalArgumentException e) {
                throw new a(e.getMessage());
            }
        }
    }

    public void b(Collection<av> collection) {
        synchronized (this.i) {
            this.f1202a.b(collection);
            for (av avVar : collection) {
                if (this.f.contains(avVar)) {
                    avVar.b(this.f1202a);
                } else {
                    ai.d("CameraUseCaseAdapter", "Attempting to detach non-attached UseCase: " + avVar);
                }
            }
            this.f.removeAll(collection);
        }
    }

    public List<av> b() {
        ArrayList arrayList;
        synchronized (this.i) {
            arrayList = new ArrayList(this.f);
        }
        return arrayList;
    }

    public void c() {
        synchronized (this.i) {
            if (!this.j) {
                this.f1202a.a(this.f);
                a(this.f);
                e();
                Iterator<av> it = this.f.iterator();
                while (it.hasNext()) {
                    it.next().m();
                }
                this.j = true;
            }
        }
    }

    public void d() {
        synchronized (this.i) {
            if (this.j) {
                this.f1202a.b(new ArrayList(this.f));
                f();
                this.j = false;
            }
        }
    }

    private void e() {
        synchronized (this.i) {
            if (this.k != null) {
                this.f1202a.i().a(this.k);
            }
        }
    }

    private void f() {
        synchronized (this.i) {
            l lVarI = this.f1202a.i();
            this.k = lVarI.g();
            lVarI.f();
        }
    }

    private Map<av, Size> a(o oVar, List<av> list, List<av> list2, Map<av, C0026c> map) {
        ArrayList arrayList = new ArrayList();
        String strA = oVar.a();
        HashMap map2 = new HashMap();
        for (av avVar : list2) {
            arrayList.add(this.f1204c.a(strA, avVar.v(), avVar.r()));
            map2.put(avVar, avVar.r());
        }
        if (!list.isEmpty()) {
            HashMap map3 = new HashMap();
            for (av avVar2 : list) {
                C0026c c0026c = map.get(avVar2);
                map3.put(avVar2.a(oVar, c0026c.f1207a, c0026c.f1208b), avVar2);
            }
            Map<bc<?>, Size> mapA = this.f1204c.a(strA, arrayList, new ArrayList(map3.keySet()));
            for (Map.Entry entry : map3.entrySet()) {
                map2.put((av) entry.getValue(), mapA.get(entry.getKey()));
            }
        }
        return map2;
    }

    private void a(Map<av, Size> map, Collection<av> collection) {
        synchronized (this.i) {
            if (this.g != null) {
                Map<av, Rect> mapA = i.a(this.f1202a.i().n(), this.f1202a.e().c().intValue() == 0, this.g.a(), this.f1202a.e().a(this.g.b()), this.g.c(), this.g.d(), map);
                for (av avVar : collection) {
                    avVar.a((Rect) androidx.core.f.f.a(mapA.get(avVar)));
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.camera.a.b.c$c, reason: collision with other inner class name */
    private static class C0026c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        bc<?> f1207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        bc<?> f1208b;

        C0026c(bc<?> bcVar, bc<?> bcVar2) {
            this.f1207a = bcVar;
            this.f1208b = bcVar2;
        }
    }

    private Map<av, C0026c> a(List<av> list, bd bdVar, bd bdVar2) {
        HashMap map = new HashMap();
        for (av avVar : list) {
            map.put(avVar, new C0026c(avVar.a(false, bdVar), avVar.a(true, bdVar2)));
        }
        return map;
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f1206a = new ArrayList();

        b(LinkedHashSet<p> linkedHashSet) {
            Iterator<p> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                this.f1206a.add(it.next().e().a());
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f1206a.equals(((b) obj).f1206a);
            }
            return false;
        }

        public int hashCode() {
            return this.f1206a.hashCode() * 53;
        }
    }

    public static final class a extends Exception {
        public a() {
        }

        public a(String str) {
            super(str);
        }
    }

    @Override // androidx.camera.a.g
    public androidx.camera.a.i j() {
        return this.f1202a.i();
    }

    @Override // androidx.camera.a.g
    public androidx.camera.a.l k() {
        return this.f1202a.e();
    }

    private void a(final List<av> list) {
        androidx.camera.a.a.a.a.a.a().execute(new Runnable() { // from class: androidx.camera.a.b.-$$Lambda$c$Lv0NDHtP7TXAU3maSeGO62bSQlY
            @Override // java.lang.Runnable
            public final void run() {
                c.b(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            androidx.core.f.a<Collection<av>> aVarA = ((av) it.next()).p().a((androidx.core.f.a<Collection<av>>) null);
            if (aVarA != null) {
                aVarA.accept(Collections.unmodifiableList(list));
            }
        }
    }
}
