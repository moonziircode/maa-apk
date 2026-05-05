package rx.c.d;

import java.util.concurrent.atomic.AtomicReference;
import rx.j;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AtomicReference<j> implements j {
    public boolean a(j jVar) {
        j jVar2;
        do {
            jVar2 = get();
            if (jVar2 == b.INSTANCE) {
                if (jVar == null) {
                    return false;
                }
                jVar.ag_();
                return false;
            }
        } while (!compareAndSet(jVar2, jVar));
        return true;
    }

    @Override // rx.j
    public void ag_() {
        j andSet;
        if (get() == b.INSTANCE || (andSet = getAndSet(b.INSTANCE)) == null || andSet == b.INSTANCE) {
            return;
        }
        andSet.ag_();
    }

    @Override // rx.j
    public boolean b() {
        return get() == b.INSTANCE;
    }
}
