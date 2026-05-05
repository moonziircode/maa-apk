package com.google.firebase.messaging;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f10274a = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f10275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ah f10276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final aa f10277d;
    private final FirebaseMessaging e;
    private final com.google.firebase.installations.d f;
    private final ScheduledExecutorService h;
    private final au j;
    private final Map<String, ArrayDeque<com.google.android.gms.j.m<Void>>> g = new androidx.b.a();
    private boolean i = false;

    private av(FirebaseMessaging firebaseMessaging, com.google.firebase.installations.d dVar, ah ahVar, au auVar, aa aaVar, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.e = firebaseMessaging;
        this.f = dVar;
        this.f10276c = ahVar;
        this.j = auVar;
        this.f10277d = aaVar;
        this.f10275b = context;
        this.h = scheduledExecutorService;
    }

    static com.google.android.gms.j.l<av> a(final FirebaseMessaging firebaseMessaging, final com.google.firebase.installations.d dVar, final ah ahVar, final aa aaVar, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return com.google.android.gms.j.o.a(scheduledExecutorService, new Callable(context, scheduledExecutorService, firebaseMessaging, dVar, ahVar, aaVar) { // from class: com.google.firebase.messaging.aw

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Context f10278a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ScheduledExecutorService f10279b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final FirebaseMessaging f10280c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final com.google.firebase.installations.d f10281d;
            private final ah e;
            private final aa f;

            {
                this.f10278a = context;
                this.f10279b = scheduledExecutorService;
                this.f10280c = firebaseMessaging;
                this.f10281d = dVar;
                this.e = ahVar;
                this.f = aaVar;
            }

            @Override // java.util.concurrent.Callable
            public Object call() {
                return av.a(this.f10278a, this.f10279b, this.f10280c, this.f10281d, this.e, this.f);
            }
        });
    }

    static final /* synthetic */ av a(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, com.google.firebase.installations.d dVar, ah ahVar, aa aaVar) throws Exception {
        return new av(firebaseMessaging, dVar, ahVar, au.a(context, scheduledExecutorService), aaVar, context, scheduledExecutorService);
    }

    private static <T> T a(com.google.android.gms.j.l<T> lVar) throws IOException {
        try {
            return (T) com.google.android.gms.j.o.a(lVar, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e = e;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e2);
        } catch (TimeoutException e3) {
            e = e3;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    private void a(at atVar, com.google.android.gms.j.m<Void> mVar) {
        ArrayDeque<com.google.android.gms.j.m<Void>> arrayDeque;
        synchronized (this.g) {
            String strC = atVar.c();
            if (this.g.containsKey(strC)) {
                arrayDeque = this.g.get(strC);
            } else {
                ArrayDeque<com.google.android.gms.j.m<Void>> arrayDeque2 = new ArrayDeque<>();
                this.g.put(strC, arrayDeque2);
                arrayDeque = arrayDeque2;
            }
            arrayDeque.add(mVar);
        }
    }

    private void b(String str) throws IOException {
        a(this.f10277d.a((String) a(this.f.e()), this.e.h(), str));
    }

    private void c(at atVar) {
        synchronized (this.g) {
            String strC = atVar.c();
            if (this.g.containsKey(strC)) {
                ArrayDeque<com.google.android.gms.j.m<Void>> arrayDeque = this.g.get(strC);
                com.google.android.gms.j.m<Void> mVarPoll = arrayDeque.poll();
                if (mVarPoll != null) {
                    mVarPoll.a((Void) null);
                }
                if (arrayDeque.isEmpty()) {
                    this.g.remove(strC);
                }
            }
        }
    }

    private void c(String str) throws IOException {
        a(this.f10277d.b((String) a(this.f.e()), this.e.h(), str));
    }

    static boolean e() {
        return Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3));
    }

    private void f() {
        if (d()) {
            return;
        }
        a(0L);
    }

    com.google.android.gms.j.l<Void> a(at atVar) {
        this.j.a(atVar);
        com.google.android.gms.j.m<Void> mVar = new com.google.android.gms.j.m<>();
        a(atVar, mVar);
        return mVar.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.gms.j.l<Void> a(String str) {
        com.google.android.gms.j.l<Void> lVarA = a(at.a(str));
        b();
        return lVarA;
    }

    void a(long j) {
        a(new ax(this, this.f10275b, this.f10276c, Math.min(Math.max(30L, j + j), f10274a)), j);
        a(true);
    }

    void a(Runnable runnable, long j) {
        this.h.schedule(runnable, j, TimeUnit.SECONDS);
    }

    synchronized void a(boolean z) {
        this.i = z;
    }

    boolean a() {
        return this.j.a() != null;
    }

    void b() {
        if (a()) {
            f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean b(com.google.firebase.messaging.at r7) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.av.b(com.google.firebase.messaging.at):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (e() == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        android.util.Log.d("FirebaseMessaging", "topic sync succeeded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean c() throws java.io.IOException {
        /*
            r2 = this;
        L0:
            monitor-enter(r2)
            com.google.firebase.messaging.au r0 = r2.j     // Catch: java.lang.Throwable -> L2b
            com.google.firebase.messaging.at r0 = r0.a()     // Catch: java.lang.Throwable -> L2b
            if (r0 != 0) goto L19
            boolean r0 = e()     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto L16
            java.lang.String r0 = "FirebaseMessaging"
            java.lang.String r1 = "topic sync succeeded"
            android.util.Log.d(r0, r1)     // Catch: java.lang.Throwable -> L2b
        L16:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2b
            r0 = 1
            return r0
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2b
            boolean r1 = r2.b(r0)
            if (r1 != 0) goto L22
            r0 = 0
            return r0
        L22:
            com.google.firebase.messaging.au r1 = r2.j
            r1.b(r0)
            r2.c(r0)
            goto L0
        L2b:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.av.c():boolean");
    }

    synchronized boolean d() {
        return this.i;
    }
}
