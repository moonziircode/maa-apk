package com.google.mlkit.vision.common.internal;

import androidx.lifecycle.i;
import androidx.lifecycle.o;
import androidx.lifecycle.y;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.j.l;
import com.karumi.dexter.BuildConfig;
import java.io.Closeable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class MobileVisionBase<DetectionResultT> implements o, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f10927a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.common.internal.j f10928b = new com.google.android.gms.common.internal.j("MobileVisionBase", BuildConfig.FLAVOR);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f10929c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.mlkit.common.b.f<DetectionResultT, com.google.mlkit.vision.common.a> f10930d;
    private final com.google.android.gms.j.b e;
    private final Executor f;

    public MobileVisionBase(com.google.mlkit.common.b.f<DetectionResultT, com.google.mlkit.vision.common.a> fVar, Executor executor) {
        this.f10930d = fVar;
        com.google.android.gms.j.b bVar = new com.google.android.gms.j.b();
        this.e = bVar;
        this.f = executor;
        fVar.a();
        fVar.a(executor, g.f10942a, bVar.a()).a(h.f10943a);
    }

    public synchronized l<DetectionResultT> b(final com.google.mlkit.vision.common.a aVar) {
        q.a(aVar, "InputImage can not be null");
        if (this.f10929c.get()) {
            return com.google.android.gms.j.o.a((Exception) new com.google.mlkit.common.a("This detector is already closed!", 14));
        }
        if (aVar.e() < 32 || aVar.f() < 32) {
            return com.google.android.gms.j.o.a((Exception) new com.google.mlkit.common.a("InputImage width and height should be at least 32!", 3));
        }
        return this.f10930d.a(this.f, new Callable(this, aVar) { // from class: com.google.mlkit.vision.common.internal.i

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final MobileVisionBase f10944a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final com.google.mlkit.vision.common.a f10945b;

            {
                this.f10944a = this;
                this.f10945b = aVar;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f10944a.c(this.f10945b);
            }
        }, this.e.a());
    }

    final /* synthetic */ Object c(com.google.mlkit.vision.common.a aVar) throws Exception {
        return this.f10930d.a(aVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @y(a = i.a.ON_DESTROY)
    public synchronized void close() {
        if (this.f10929c.getAndSet(true)) {
            return;
        }
        this.e.b();
        this.f10930d.a(this.f);
    }
}
