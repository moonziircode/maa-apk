package rx.g;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import rx.j;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<j> f18473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f18474b;

    @Override // rx.j
    public boolean b() {
        return this.f18474b;
    }

    public void a(j jVar) {
        if (jVar.b()) {
            return;
        }
        if (!this.f18474b) {
            synchronized (this) {
                if (!this.f18474b) {
                    if (this.f18473a == null) {
                        this.f18473a = new HashSet(4);
                    }
                    this.f18473a.add(jVar);
                    return;
                }
            }
        }
        jVar.ag_();
    }

    public void b(j jVar) {
        Set<j> set;
        if (this.f18474b) {
            return;
        }
        synchronized (this) {
            if (!this.f18474b && (set = this.f18473a) != null) {
                boolean zRemove = set.remove(jVar);
                if (zRemove) {
                    jVar.ag_();
                }
            }
        }
    }

    @Override // rx.j
    public void ag_() {
        if (this.f18474b) {
            return;
        }
        synchronized (this) {
            if (this.f18474b) {
                return;
            }
            this.f18474b = true;
            Set<j> set = this.f18473a;
            this.f18473a = null;
            a(set);
        }
    }

    private static void a(Collection<j> collection) {
        if (collection == null) {
            return;
        }
        ArrayList arrayList = null;
        Iterator<j> it = collection.iterator();
        while (it.hasNext()) {
            try {
                it.next().ag_();
            } catch (Throwable th) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        rx.a.b.a(arrayList);
    }
}
