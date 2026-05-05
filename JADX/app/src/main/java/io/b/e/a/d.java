package io.b.e.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements io.b.b.b, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<io.b.b.b> f17114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f17115b;

    @Override // io.b.b.b
    public void a() {
        if (this.f17115b) {
            return;
        }
        synchronized (this) {
            if (this.f17115b) {
                return;
            }
            this.f17115b = true;
            List<io.b.b.b> list = this.f17114a;
            this.f17114a = null;
            a(list);
        }
    }

    @Override // io.b.e.a.a
    public boolean a(io.b.b.b bVar) {
        io.b.e.b.b.a(bVar, "d is null");
        if (!this.f17115b) {
            synchronized (this) {
                if (!this.f17115b) {
                    List linkedList = this.f17114a;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.f17114a = linkedList;
                    }
                    linkedList.add(bVar);
                    return true;
                }
            }
        }
        bVar.a();
        return false;
    }

    @Override // io.b.e.a.a
    public boolean b(io.b.b.b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.a();
        return true;
    }

    @Override // io.b.e.a.a
    public boolean c(io.b.b.b bVar) {
        io.b.e.b.b.a(bVar, "Disposable item is null");
        if (this.f17115b) {
            return false;
        }
        synchronized (this) {
            if (this.f17115b) {
                return false;
            }
            List<io.b.b.b> list = this.f17114a;
            if (list != null && list.remove(bVar)) {
                return true;
            }
            return false;
        }
    }

    void a(List<io.b.b.b> list) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = null;
        Iterator<io.b.b.b> it = list.iterator();
        while (it.hasNext()) {
            try {
                it.next().a();
            } catch (Throwable th) {
                io.b.c.b.b(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() == 1) {
                throw io.b.e.h.d.a((Throwable) arrayList.get(0));
            }
            throw new io.b.c.a(arrayList);
        }
    }
}
