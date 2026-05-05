package io.b.e.a;

import io.b.c.e;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public enum b implements io.b.b.b {
    DISPOSED;

    @Override // io.b.b.b
    public void a() {
    }

    public static boolean a(AtomicReference<io.b.b.b> atomicReference, io.b.b.b bVar) {
        io.b.b.b bVar2;
        do {
            bVar2 = atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.a();
                return false;
            }
        } while (!atomicReference.compareAndSet(bVar2, bVar));
        if (bVar2 == null) {
            return true;
        }
        bVar2.a();
        return true;
    }

    public static boolean b(AtomicReference<io.b.b.b> atomicReference, io.b.b.b bVar) {
        io.b.e.b.b.a(bVar, "d is null");
        if (atomicReference.compareAndSet(null, bVar)) {
            return true;
        }
        bVar.a();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        b();
        return false;
    }

    public static boolean c(AtomicReference<io.b.b.b> atomicReference, io.b.b.b bVar) {
        io.b.b.b bVar2;
        do {
            bVar2 = atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.a();
                return false;
            }
        } while (!atomicReference.compareAndSet(bVar2, bVar));
        return true;
    }

    public static boolean a(AtomicReference<io.b.b.b> atomicReference) {
        io.b.b.b andSet;
        io.b.b.b bVar = atomicReference.get();
        b bVar2 = DISPOSED;
        if (bVar == bVar2 || (andSet = atomicReference.getAndSet(bVar2)) == bVar2) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.a();
        return true;
    }

    public static boolean a(io.b.b.b bVar, io.b.b.b bVar2) {
        if (bVar2 == null) {
            io.b.g.a.a(new NullPointerException("next is null"));
            return false;
        }
        if (bVar == null) {
            return true;
        }
        bVar2.a();
        b();
        return false;
    }

    public static void b() {
        io.b.g.a.a(new e("Disposable already set!"));
    }
}
