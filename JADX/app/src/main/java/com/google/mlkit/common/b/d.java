package com.google.mlkit.common.b;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.e.b<? extends Executor> f10836a;

    public d(com.google.firebase.e.b<? extends Executor> bVar) {
        this.f10836a = bVar;
    }

    public Executor a(Executor executor) {
        return executor != null ? executor : this.f10836a.get();
    }
}
