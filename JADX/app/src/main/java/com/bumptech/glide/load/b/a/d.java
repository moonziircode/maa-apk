package com.bumptech.glide.load.b.a;

import com.bumptech.glide.load.b.a.m;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
abstract class d<T extends m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<T> f3990a = com.bumptech.glide.h.k.a(20);

    abstract T b();

    d() {
    }

    T c() {
        T tPoll = this.f3990a.poll();
        return tPoll == null ? (T) b() : tPoll;
    }

    public void a(T t) {
        if (this.f3990a.size() < 20) {
            this.f3990a.offer(t);
        }
    }
}
