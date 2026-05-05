package androidx.lifecycle;

import androidx.lifecycle.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class r extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.a.a.b.a<o, a> f2724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i.b f2725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakReference<p> f2726d;
    private int e;
    private boolean f;
    private boolean g;
    private ArrayList<i.b> h;
    private final boolean i;

    public r(p pVar) {
        this(pVar, true);
    }

    private r(p pVar, boolean z) {
        this.f2724b = new androidx.a.a.b.a<>();
        this.e = 0;
        this.f = false;
        this.g = false;
        this.h = new ArrayList<>();
        this.f2726d = new WeakReference<>(pVar);
        this.f2725c = i.b.INITIALIZED;
        this.i = z;
    }

    @Deprecated
    public void a(i.b bVar) {
        a("markState");
        b(bVar);
    }

    public void b(i.b bVar) {
        a("setCurrentState");
        c(bVar);
    }

    public void a(i.a aVar) {
        a("handleLifecycleEvent");
        c(aVar.a());
    }

    private void c(i.b bVar) {
        if (this.f2725c == bVar) {
            return;
        }
        this.f2725c = bVar;
        if (this.f || this.e != 0) {
            this.g = true;
            return;
        }
        this.f = true;
        d();
        this.f = false;
    }

    private boolean b() {
        if (this.f2724b.a() == 0) {
            return true;
        }
        i.b bVar = this.f2724b.d().getValue().f2727a;
        i.b bVar2 = this.f2724b.e().getValue().f2727a;
        return bVar == bVar2 && this.f2725c == bVar2;
    }

    private i.b c(o oVar) {
        Map.Entry<o, a> entryD = this.f2724b.d(oVar);
        i.b bVar = null;
        i.b bVar2 = entryD != null ? entryD.getValue().f2727a : null;
        if (!this.h.isEmpty()) {
            bVar = this.h.get(r0.size() - 1);
        }
        return a(a(this.f2725c, bVar2), bVar);
    }

    @Override // androidx.lifecycle.i
    public void a(o oVar) {
        p pVar;
        a("addObserver");
        a aVar = new a(oVar, this.f2725c == i.b.DESTROYED ? i.b.DESTROYED : i.b.INITIALIZED);
        if (this.f2724b.a(oVar, aVar) == null && (pVar = this.f2726d.get()) != null) {
            boolean z = this.e != 0 || this.f;
            i.b bVarC = c(oVar);
            this.e++;
            while (aVar.f2727a.compareTo(bVarC) < 0 && this.f2724b.c(oVar)) {
                d(aVar.f2727a);
                i.a aVarB = i.a.b(aVar.f2727a);
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + aVar.f2727a);
                }
                aVar.a(pVar, aVarB);
                c();
                bVarC = c(oVar);
            }
            if (!z) {
                d();
            }
            this.e--;
        }
    }

    private void c() {
        this.h.remove(r0.size() - 1);
    }

    private void d(i.b bVar) {
        this.h.add(bVar);
    }

    @Override // androidx.lifecycle.i
    public void b(o oVar) {
        a("removeObserver");
        this.f2724b.b(oVar);
    }

    @Override // androidx.lifecycle.i
    public i.b a() {
        return this.f2725c;
    }

    private void a(p pVar) {
        androidx.a.a.b.b<o, a>.d dVarC = this.f2724b.c();
        while (dVarC.hasNext() && !this.g) {
            Map.Entry next = dVarC.next();
            a aVar = (a) next.getValue();
            while (aVar.f2727a.compareTo(this.f2725c) < 0 && !this.g && this.f2724b.c((o) next.getKey())) {
                d(aVar.f2727a);
                i.a aVarB = i.a.b(aVar.f2727a);
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + aVar.f2727a);
                }
                aVar.a(pVar, aVarB);
                c();
            }
        }
    }

    private void b(p pVar) {
        Iterator<Map.Entry<o, a>> itB = this.f2724b.b();
        while (itB.hasNext() && !this.g) {
            Map.Entry<o, a> next = itB.next();
            a value = next.getValue();
            while (value.f2727a.compareTo(this.f2725c) > 0 && !this.g && this.f2724b.c(next.getKey())) {
                i.a aVarA = i.a.a(value.f2727a);
                if (aVarA == null) {
                    throw new IllegalStateException("no event down from " + value.f2727a);
                }
                d(aVarA.a());
                value.a(pVar, aVarA);
                c();
            }
        }
    }

    private void d() {
        p pVar = this.f2726d.get();
        if (pVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (!b()) {
            this.g = false;
            if (this.f2725c.compareTo(this.f2724b.d().getValue().f2727a) < 0) {
                b(pVar);
            }
            Map.Entry<o, a> entryE = this.f2724b.e();
            if (!this.g && entryE != null && this.f2725c.compareTo(entryE.getValue().f2727a) > 0) {
                a(pVar);
            }
        }
        this.g = false;
    }

    private void a(String str) {
        if (!this.i || androidx.a.a.a.a.a().c()) {
            return;
        }
        throw new IllegalStateException("Method " + str + " must be called on the main thread");
    }

    static i.b a(i.b bVar, i.b bVar2) {
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i.b f2727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        m f2728b;

        a(o oVar, i.b bVar) {
            this.f2728b = t.a(oVar);
            this.f2727a = bVar;
        }

        void a(p pVar, i.a aVar) {
            i.b bVarA = aVar.a();
            this.f2727a = r.a(this.f2727a, bVarA);
            this.f2728b.a(pVar, aVar);
            this.f2727a = bVarA;
        }
    }
}
