package com.google.android.gms.f.m;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<ia, List<Throwable>> f7013a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReferenceQueue<Throwable> f7014b = new ReferenceQueue<>();

    b() {
    }

    public final List<Throwable> a(Throwable th, boolean z) {
        ReferenceQueue<Throwable> referenceQueue = this.f7014b;
        while (true) {
            Reference<? extends Throwable> referencePoll = referenceQueue.poll();
            if (referencePoll == null) {
                break;
            }
            this.f7013a.remove(referencePoll);
            referenceQueue = this.f7014b;
        }
        List<Throwable> list = this.f7013a.get(new ia(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> listPutIfAbsent = this.f7013a.putIfAbsent(new ia(th, this.f7014b), vector);
        return listPutIfAbsent == null ? vector : listPutIfAbsent;
    }
}
