package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.google.android.gms.j.k;
import com.google.android.gms.j.l;
import com.google.android.gms.j.o;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, a> f10569a = new HashMap();
    private static final Executor e = new Executor() { // from class: com.google.firebase.remoteconfig.internal.-$$Lambda$PNiE7SuEFxRjAZH7pJpZIFOFjWg
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f10570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f10571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l<b> f10572d = null;

    private a(ExecutorService executorService, f fVar) {
        this.f10570b = executorService;
        this.f10571c = fVar;
    }

    public b a() {
        return a(5L);
    }

    b a(long j) {
        synchronized (this) {
            l<b> lVar = this.f10572d;
            if (lVar != null && lVar.b()) {
                return this.f10572d.d();
            }
            try {
                return (b) a(b(), j, TimeUnit.SECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException e2) {
                Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e2);
                return null;
            }
        }
    }

    public l<b> a(b bVar) {
        return a(bVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void c(b bVar) throws Exception {
        return this.f10571c.a(bVar);
    }

    public l<b> a(final b bVar, final boolean z) {
        return o.a(this.f10570b, new Callable() { // from class: com.google.firebase.remoteconfig.internal.-$$Lambda$a$vqbgGl2ZBCser_aJissMMevhdic
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.c(bVar);
            }
        }).a(this.f10570b, new k() { // from class: com.google.firebase.remoteconfig.internal.-$$Lambda$a$Tmu5q1KQUBsvz_QwR87hfp5relo
            @Override // com.google.android.gms.j.k
            public final l then(Object obj) {
                return this.f$0.a(z, bVar, (Void) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ l a(boolean z, b bVar, Void r3) throws Exception {
        if (z) {
            b(bVar);
        }
        return o.a(bVar);
    }

    public synchronized l<b> b() {
        l<b> lVar = this.f10572d;
        if (lVar == null || (lVar.a() && !this.f10572d.b())) {
            ExecutorService executorService = this.f10570b;
            final f fVar = this.f10571c;
            Objects.requireNonNull(fVar);
            this.f10572d = o.a(executorService, new Callable() { // from class: com.google.firebase.remoteconfig.internal.-$$Lambda$EH5sIEqAdg9I3e6JRBCQf5RXTmY
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return fVar.a();
                }
            });
        }
        return this.f10572d;
    }

    public void c() {
        synchronized (this) {
            this.f10572d = o.a((Object) null);
        }
        this.f10571c.b();
    }

    private synchronized void b(b bVar) {
        this.f10572d = o.a(bVar);
    }

    public static synchronized a a(ExecutorService executorService, f fVar) {
        String strC;
        Map<String, a> map;
        strC = fVar.c();
        map = f10569a;
        if (!map.containsKey(strC)) {
            map.put(strC, new a(executorService, fVar));
        }
        return map.get(strC);
    }

    private static <TResult> TResult a(l<TResult> lVar, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        C0232a c0232a = new C0232a();
        Executor executor = e;
        lVar.a(executor, (com.google.android.gms.j.h) c0232a);
        lVar.a(executor, (com.google.android.gms.j.g) c0232a);
        lVar.a(executor, (com.google.android.gms.j.e) c0232a);
        if (!c0232a.a(j, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (lVar.b()) {
            return lVar.d();
        }
        throw new ExecutionException(lVar.e());
    }

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.a$a, reason: collision with other inner class name */
    private static class C0232a<TResult> implements com.google.android.gms.j.e, com.google.android.gms.j.g, com.google.android.gms.j.h<TResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CountDownLatch f10573a;

        private C0232a() {
            this.f10573a = new CountDownLatch(1);
        }

        @Override // com.google.android.gms.j.h
        public void onSuccess(TResult tresult) {
            this.f10573a.countDown();
        }

        @Override // com.google.android.gms.j.g
        public void onFailure(Exception exc) {
            this.f10573a.countDown();
        }

        @Override // com.google.android.gms.j.e
        public void a() {
            this.f10573a.countDown();
        }

        public boolean a(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.f10573a.await(j, timeUnit);
        }
    }
}
