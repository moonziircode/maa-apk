package com.bumptech.glide.load.b.b;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f4016a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f4017b = new b();

    c() {
    }

    void a(String str) {
        a aVarA;
        synchronized (this) {
            aVarA = this.f4016a.get(str);
            if (aVarA == null) {
                aVarA = this.f4017b.a();
                this.f4016a.put(str, aVarA);
            }
            aVarA.f4019b++;
        }
        aVarA.f4018a.lock();
    }

    void b(String str) {
        a aVar;
        synchronized (this) {
            aVar = (a) com.bumptech.glide.h.j.a(this.f4016a.get(str));
            if (aVar.f4019b < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f4019b);
            }
            aVar.f4019b--;
            if (aVar.f4019b == 0) {
                a aVarRemove = this.f4016a.remove(str);
                if (!aVarRemove.equals(aVar)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                }
                this.f4017b.a(aVarRemove);
            }
        }
        aVar.f4018a.unlock();
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f4018a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4019b;

        a() {
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<a> f4020a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVarPoll;
            synchronized (this.f4020a) {
                aVarPoll = this.f4020a.poll();
            }
            return aVarPoll == null ? new a() : aVarPoll;
        }

        void a(a aVar) {
            synchronized (this.f4020a) {
                if (this.f4020a.size() < 10) {
                    this.f4020a.offer(aVar);
                }
            }
        }
    }
}
