package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class BasePendingResult<R extends com.google.android.gms.common.api.k> extends com.google.android.gms.common.api.g<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ThreadLocal<Boolean> f4952a = new av();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a<R> f4954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakReference<com.google.android.gms.common.api.f> f4955d;
    private final CountDownLatch e;
    private final ArrayList<g.a> f;
    private com.google.android.gms.common.api.l<? super R> g;
    private final AtomicReference<ak> h;
    private R i;
    private Status j;
    private volatile boolean k;
    private boolean l;
    private boolean m;
    private b mResultGuardian;
    private com.google.android.gms.common.internal.l n;
    private boolean o;

    private final class b {
        private b() {
        }

        protected final void finalize() throws Throwable {
            BasePendingResult.c(BasePendingResult.this.i);
            super.finalize();
        }

        /* synthetic */ b(BasePendingResult basePendingResult, av avVar) {
            this();
        }
    }

    @Deprecated
    BasePendingResult() {
        this.f4953b = new Object();
        this.e = new CountDownLatch(1);
        this.f = new ArrayList<>();
        this.h = new AtomicReference<>();
        this.o = false;
        this.f4954c = new a<>(Looper.getMainLooper());
        this.f4955d = new WeakReference<>(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <R extends com.google.android.gms.common.api.k> com.google.android.gms.common.api.l<R> b(com.google.android.gms.common.api.l<R> lVar) {
        return lVar;
    }

    protected abstract R c(Status status);

    public static class a<R extends com.google.android.gms.common.api.k> extends com.google.android.gms.f.c.e {
        public a() {
            this(Looper.getMainLooper());
        }

        public a(Looper looper) {
            super(looper);
        }

        public final void a(com.google.android.gms.common.api.l<? super R> lVar, R r) {
            sendMessage(obtainMessage(1, new Pair((com.google.android.gms.common.api.l) com.google.android.gms.common.internal.q.a(BasePendingResult.b(lVar)), r)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                Pair pair = (Pair) message.obj;
                com.google.android.gms.common.api.l lVar = (com.google.android.gms.common.api.l) pair.first;
                com.google.android.gms.common.api.k kVar = (com.google.android.gms.common.api.k) pair.second;
                try {
                    lVar.a(kVar);
                    return;
                } catch (RuntimeException e) {
                    BasePendingResult.c(kVar);
                    throw e;
                }
            }
            if (i == 2) {
                ((BasePendingResult) message.obj).b(Status.f4935d);
                return;
            }
            int i2 = message.what;
            StringBuilder sb = new StringBuilder(45);
            sb.append("Don't know how to handle message: ");
            sb.append(i2);
            Log.wtf("BasePendingResult", sb.toString(), new Exception());
        }
    }

    protected BasePendingResult(com.google.android.gms.common.api.f fVar) {
        this.f4953b = new Object();
        this.e = new CountDownLatch(1);
        this.f = new ArrayList<>();
        this.h = new AtomicReference<>();
        this.o = false;
        this.f4954c = new a<>(fVar != null ? fVar.a() : Looper.getMainLooper());
        this.f4955d = new WeakReference<>(fVar);
    }

    public final boolean a() {
        return this.e.getCount() == 0;
    }

    @Override // com.google.android.gms.common.api.g
    public final void a(g.a aVar) {
        com.google.android.gms.common.internal.q.b(aVar != null, "Callback cannot be null.");
        synchronized (this.f4953b) {
            if (a()) {
                aVar.a(this.j);
            } else {
                this.f.add(aVar);
            }
        }
    }

    public final void b(R r) {
        synchronized (this.f4953b) {
            if (this.m || this.l) {
                c(r);
                return;
            }
            a();
            boolean z = true;
            com.google.android.gms.common.internal.q.a(!a(), "Results have already been set");
            if (this.k) {
                z = false;
            }
            com.google.android.gms.common.internal.q.a(z, "Result has already been consumed");
            a(r);
        }
    }

    @Deprecated
    public final void b(Status status) {
        synchronized (this.f4953b) {
            if (!a()) {
                b(c(status));
                this.m = true;
            }
        }
    }

    public final void b() {
        this.o = this.o || f4952a.get().booleanValue();
    }

    private final R c() {
        R r;
        synchronized (this.f4953b) {
            com.google.android.gms.common.internal.q.a(!this.k, "Result has already been consumed.");
            com.google.android.gms.common.internal.q.a(a(), "Result is not ready.");
            r = this.i;
            this.i = null;
            this.g = null;
            this.k = true;
        }
        ak andSet = this.h.getAndSet(null);
        if (andSet != null) {
            andSet.a(this);
        }
        return (R) com.google.android.gms.common.internal.q.a(r);
    }

    private final void a(R r) {
        this.i = r;
        this.j = r.a();
        av avVar = null;
        this.n = null;
        this.e.countDown();
        if (this.l) {
            this.g = null;
        } else {
            com.google.android.gms.common.api.l<? super R> lVar = this.g;
            if (lVar == null) {
                if (this.i instanceof com.google.android.gms.common.api.i) {
                    this.mResultGuardian = new b(this, avVar);
                }
            } else {
                this.f4954c.removeMessages(2);
                this.f4954c.a(lVar, c());
            }
        }
        ArrayList<g.a> arrayList = this.f;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            g.a aVar = arrayList.get(i);
            i++;
            aVar.a(this.j);
        }
        this.f.clear();
    }

    public static void c(com.google.android.gms.common.api.k kVar) {
        if (kVar instanceof com.google.android.gms.common.api.i) {
            try {
                ((com.google.android.gms.common.api.i) kVar).a();
            } catch (RuntimeException e) {
                String strValueOf = String.valueOf(kVar);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 18);
                sb.append("Unable to release ");
                sb.append(strValueOf);
                Log.w("BasePendingResult", sb.toString(), e);
            }
        }
    }
}
