package com.google.android.gms.common.util.a;

import com.google.android.gms.common.internal.q;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ThreadFactory f5230c;

    public a(String str) {
        this(str, 0);
    }

    private a(String str, int i) {
        this.f5230c = Executors.defaultThreadFactory();
        this.f5228a = (String) q.a(str, (Object) "Name must not be null");
        this.f5229b = 0;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f5230c.newThread(new b(runnable, 0));
        threadNewThread.setName(this.f5228a);
        return threadNewThread;
    }
}
