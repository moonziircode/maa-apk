package rx.c.e;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rx.j;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<j> f18440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f18441b;

    public d() {
    }

    public d(j... jVarArr) {
        this.f18440a = new LinkedList(Arrays.asList(jVarArr));
    }

    @Override // rx.j
    public boolean b() {
        return this.f18441b;
    }

    public void a(j jVar) {
        if (jVar.b()) {
            return;
        }
        if (!this.f18441b) {
            synchronized (this) {
                if (!this.f18441b) {
                    List linkedList = this.f18440a;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.f18440a = linkedList;
                    }
                    linkedList.add(jVar);
                    return;
                }
            }
        }
        jVar.ag_();
    }

    @Override // rx.j
    public void ag_() {
        if (this.f18441b) {
            return;
        }
        synchronized (this) {
            if (this.f18441b) {
                return;
            }
            this.f18441b = true;
            List<j> list = this.f18440a;
            this.f18440a = null;
            a(list);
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
