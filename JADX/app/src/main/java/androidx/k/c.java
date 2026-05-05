package androidx.k;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> extends j {
    protected abstract void a(androidx.m.a.f fVar, T t);

    public c(f fVar) {
        super(fVar);
    }

    public final void a(T t) {
        androidx.m.a.f fVarC = c();
        try {
            a(fVarC, t);
            fVarC.executeInsert();
        } finally {
            a(fVarC);
        }
    }

    public final void a(Iterable<T> iterable) {
        androidx.m.a.f fVarC = c();
        try {
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                a(fVarC, it.next());
                fVarC.executeInsert();
            }
        } finally {
            a(fVarC);
        }
    }
}
