package com.google.android.gms.f.l;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
final class cg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<cf, List<Throwable>> f6420a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReferenceQueue<Throwable> f6421b = new ReferenceQueue<>();

    cg() {
    }

    public final List<Throwable> a(Throwable th, boolean z) {
        ReferenceQueue<Throwable> referenceQueue = this.f6421b;
        while (true) {
            Reference<? extends Throwable> referencePoll = referenceQueue.poll();
            if (referencePoll == null) {
                break;
            }
            this.f6420a.remove(referencePoll);
            referenceQueue = this.f6421b;
        }
        List<Throwable> list = this.f6420a.get(new cf(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> listPutIfAbsent = this.f6420a.putIfAbsent(new cf(th, this.f6421b), vector);
        return listPutIfAbsent == null ? vector : listPutIfAbsent;
    }
}
