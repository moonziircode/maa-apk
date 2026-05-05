package com.google.mlkit.common.b;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f10838a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g f10839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f10840c;

    private g(Looper looper) {
        this.f10840c = new com.google.android.gms.f.k.a(looper);
    }

    public static Executor a() {
        return u.f10865a;
    }

    public static g b() {
        g gVar;
        synchronized (f10838a) {
            if (f10839b == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                f10839b = new g(handlerThread.getLooper());
            }
            gVar = f10839b;
        }
        return gVar;
    }

    public <ResultT> com.google.android.gms.j.l<ResultT> a(final Callable<ResultT> callable) {
        final com.google.android.gms.j.m mVar = new com.google.android.gms.j.m();
        a(new Runnable(callable, mVar) { // from class: com.google.mlkit.common.b.t

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Callable f10863a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final com.google.android.gms.j.m f10864b;

            {
                this.f10863a = callable;
                this.f10864b = mVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = this.f10863a;
                com.google.android.gms.j.m mVar2 = this.f10864b;
                try {
                    mVar2.a(callable2.call());
                } catch (com.google.mlkit.common.a e) {
                    mVar2.a((Exception) e);
                } catch (Exception e2) {
                    mVar2.a((Exception) new com.google.mlkit.common.a("Internal error has occurred when executing ML Kit tasks", 13, e2));
                }
            }
        });
        return mVar.a();
    }

    public void a(Runnable runnable) {
        a().execute(runnable);
    }
}
