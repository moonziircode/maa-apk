package io.b.b;

import io.b.e.h.f;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b, io.b.e.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    f<b> f17101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f17102b;

    @Override // io.b.b.b
    public void a() {
        if (this.f17102b) {
            return;
        }
        synchronized (this) {
            if (this.f17102b) {
                return;
            }
            this.f17102b = true;
            f<b> fVar = this.f17101a;
            this.f17101a = null;
            a(fVar);
        }
    }

    public boolean b() {
        return this.f17102b;
    }

    @Override // io.b.e.a.a
    public boolean a(b bVar) {
        io.b.e.b.b.a(bVar, "d is null");
        if (!this.f17102b) {
            synchronized (this) {
                if (!this.f17102b) {
                    f<b> fVar = this.f17101a;
                    if (fVar == null) {
                        fVar = new f<>();
                        this.f17101a = fVar;
                    }
                    fVar.a(bVar);
                    return true;
                }
            }
        }
        bVar.a();
        return false;
    }

    public boolean a(b... bVarArr) {
        io.b.e.b.b.a(bVarArr, "ds is null");
        if (!this.f17102b) {
            synchronized (this) {
                if (!this.f17102b) {
                    f<b> fVar = this.f17101a;
                    if (fVar == null) {
                        fVar = new f<>(bVarArr.length + 1);
                        this.f17101a = fVar;
                    }
                    for (b bVar : bVarArr) {
                        io.b.e.b.b.a(bVar, "d is null");
                        fVar.a(bVar);
                    }
                    return true;
                }
            }
        }
        for (b bVar2 : bVarArr) {
            bVar2.a();
        }
        return false;
    }

    @Override // io.b.e.a.a
    public boolean b(b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.a();
        return true;
    }

    @Override // io.b.e.a.a
    public boolean c(b bVar) {
        io.b.e.b.b.a(bVar, "Disposable item is null");
        if (this.f17102b) {
            return false;
        }
        synchronized (this) {
            if (this.f17102b) {
                return false;
            }
            f<b> fVar = this.f17101a;
            if (fVar != null && fVar.b(bVar)) {
                return true;
            }
            return false;
        }
    }

    public void c() {
        if (this.f17102b) {
            return;
        }
        synchronized (this) {
            if (this.f17102b) {
                return;
            }
            f<b> fVar = this.f17101a;
            this.f17101a = null;
            a(fVar);
        }
    }

    void a(f<b> fVar) {
        if (fVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : fVar.b()) {
            if (obj instanceof b) {
                try {
                    ((b) obj).a();
                } catch (Throwable th) {
                    io.b.c.b.b(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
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
