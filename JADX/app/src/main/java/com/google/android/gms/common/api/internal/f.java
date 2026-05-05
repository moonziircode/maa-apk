package com.google.android.gms.common.api.internal;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.f;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.i;
import com.google.android.gms.common.internal.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes.dex */
public class f implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Status f5024a = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Status f5025b = new Status(4, "The user must be signed in to make this API call.");
    private static final Object f = new Object();
    private static f g;
    private final Context h;
    private final com.google.android.gms.common.e i;
    private final com.google.android.gms.common.internal.aa j;

    @NotOnlyInitialized
    private final Handler q;
    private volatile boolean r;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f5026c = 5000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f5027d = 120000;
    private long e = 10000;
    private final AtomicInteger k = new AtomicInteger(1);
    private final AtomicInteger l = new AtomicInteger(0);
    private final Map<com.google.android.gms.common.api.internal.b<?>, a<?>> m = new ConcurrentHashMap(5, 0.75f, 1);
    private az n = null;
    private final Set<com.google.android.gms.common.api.internal.b<?>> o = new androidx.b.b();
    private final Set<com.google.android.gms.common.api.internal.b<?>> p = new androidx.b.b();

    public static f a(Context context) {
        f fVar;
        synchronized (f) {
            if (g == null) {
                HandlerThread handlerThread = new HandlerThread("GoogleApiHandler", 9);
                handlerThread.start();
                g = new f(context.getApplicationContext(), handlerThread.getLooper(), com.google.android.gms.common.e.a());
            }
            fVar = g;
        }
        return fVar;
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.gms.common.api.internal.b<?> f5032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.gms.common.d f5033b;

        private b(com.google.android.gms.common.api.internal.b<?> bVar, com.google.android.gms.common.d dVar) {
            this.f5032a = bVar;
            this.f5033b = dVar;
        }

        public final boolean equals(Object obj) {
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (com.google.android.gms.common.internal.p.a(this.f5032a, bVar.f5032a) && com.google.android.gms.common.internal.p.a(this.f5033b, bVar.f5033b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return com.google.android.gms.common.internal.p.a(this.f5032a, this.f5033b);
        }

        public final String toString() {
            return com.google.android.gms.common.internal.p.a(this).a("key", this.f5032a).a("feature", this.f5033b).toString();
        }

        /* synthetic */ b(com.google.android.gms.common.api.internal.b bVar, com.google.android.gms.common.d dVar, t tVar) {
            this(bVar, dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class c implements ai, c.InterfaceC0130c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a.f f5035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.gms.common.api.internal.b<?> f5036c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.google.android.gms.common.internal.k f5037d = null;
        private Set<Scope> e = null;
        private boolean f = false;

        public c(a.f fVar, com.google.android.gms.common.api.internal.b<?> bVar) {
            this.f5035b = fVar;
            this.f5036c = bVar;
        }

        @Override // com.google.android.gms.common.internal.c.InterfaceC0130c
        public final void a(com.google.android.gms.common.b bVar) {
            f.this.q.post(new y(this, bVar));
        }

        @Override // com.google.android.gms.common.api.internal.ai
        public final void b(com.google.android.gms.common.b bVar) {
            a aVar = (a) f.this.m.get(this.f5036c);
            if (aVar != null) {
                aVar.a(bVar);
            }
        }

        @Override // com.google.android.gms.common.api.internal.ai
        public final void a(com.google.android.gms.common.internal.k kVar, Set<Scope> set) {
            if (kVar == null || set == null) {
                Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                b(new com.google.android.gms.common.b(4));
            } else {
                this.f5037d = kVar;
                this.e = set;
                a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a() {
            com.google.android.gms.common.internal.k kVar;
            if (!this.f || (kVar = this.f5037d) == null) {
                return;
            }
            this.f5035b.a(kVar, this.e);
        }

        static /* synthetic */ boolean a(c cVar, boolean z) {
            cVar.f = true;
            return true;
        }
    }

    public class a<O extends a.d> implements f.a, f.b, aw {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotOnlyInitialized
        private final a.f f5030c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final com.google.android.gms.common.api.internal.b<O> f5031d;
        private final ay e;
        private final int h;
        private final af i;
        private boolean j;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Queue<ae> f5029b = new LinkedList();
        private final Set<aq> f = new HashSet();
        private final Map<i.a<?>, ad> g = new HashMap();
        private final List<b> k = new ArrayList();
        private com.google.android.gms.common.b l = null;

        public a(com.google.android.gms.common.api.e<O> eVar) {
            a.f fVarA = eVar.a(f.this.q.getLooper(), this);
            this.f5030c = fVarA;
            this.f5031d = eVar.b();
            this.e = new ay();
            this.h = eVar.c();
            if (fVarA.d()) {
                this.i = eVar.a(f.this.h, f.this.q);
            } else {
                this.i = null;
            }
        }

        @Override // com.google.android.gms.common.api.internal.e
        public final void a(Bundle bundle) {
            if (Looper.myLooper() == f.this.q.getLooper()) {
                m();
            } else {
                f.this.q.post(new v(this));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void m() {
            d();
            d(com.google.android.gms.common.b.f5066a);
            o();
            Iterator<ad> it = this.g.values().iterator();
            while (it.hasNext()) {
                ad next = it.next();
                if (a(next.f4962a.c()) != null) {
                    it.remove();
                } else {
                    try {
                        next.f4962a.a(this.f5030c, new com.google.android.gms.j.m<>());
                    } catch (DeadObjectException unused) {
                        a(3);
                        this.f5030c.a("DeadObjectException thrown while calling register listener method.");
                    } catch (RemoteException unused2) {
                        it.remove();
                    }
                }
            }
            n();
            p();
        }

        @Override // com.google.android.gms.common.api.internal.e
        public final void a(int i) {
            if (Looper.myLooper() == f.this.q.getLooper()) {
                b(i);
            } else {
                f.this.q.post(new u(this, i));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(int i) {
            d();
            this.j = true;
            this.e.a(i, this.f5030c.j());
            f.this.q.sendMessageDelayed(Message.obtain(f.this.q, 9, this.f5031d), f.this.f5026c);
            f.this.q.sendMessageDelayed(Message.obtain(f.this.q, 11, this.f5031d), f.this.f5027d);
            f.this.j.a();
            Iterator<ad> it = this.g.values().iterator();
            while (it.hasNext()) {
                it.next().f4964c.run();
            }
        }

        public final void a(com.google.android.gms.common.b bVar) {
            com.google.android.gms.common.internal.q.a(f.this.q);
            a.f fVar = this.f5030c;
            String name = fVar.getClass().getName();
            String strValueOf = String.valueOf(bVar);
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 25 + String.valueOf(strValueOf).length());
            sb.append("onSignInFailed for ");
            sb.append(name);
            sb.append(" with ");
            sb.append(strValueOf);
            fVar.a(sb.toString());
            b(bVar);
        }

        private final boolean c(com.google.android.gms.common.b bVar) {
            synchronized (f.f) {
                if (f.this.n == null || !f.this.o.contains(this.f5031d)) {
                    return false;
                }
                f.this.n.b(bVar, this.h);
                return true;
            }
        }

        @Override // com.google.android.gms.common.api.internal.k
        public final void b(com.google.android.gms.common.b bVar) {
            a(bVar, (Exception) null);
        }

        private final void a(com.google.android.gms.common.b bVar, Exception exc) {
            com.google.android.gms.common.internal.q.a(f.this.q);
            af afVar = this.i;
            if (afVar != null) {
                afVar.a();
            }
            d();
            f.this.j.a();
            d(bVar);
            if (bVar.c() != 4) {
                if (this.f5029b.isEmpty()) {
                    this.l = bVar;
                    return;
                }
                if (exc != null) {
                    com.google.android.gms.common.internal.q.a(f.this.q);
                    a(null, exc, false);
                    return;
                }
                if (!f.this.r) {
                    a(e(bVar));
                    return;
                }
                a(e(bVar), null, true);
                if (this.f5029b.isEmpty() || c(bVar) || f.this.a(bVar, this.h)) {
                    return;
                }
                if (bVar.c() == 18) {
                    this.j = true;
                }
                if (this.j) {
                    f.this.q.sendMessageDelayed(Message.obtain(f.this.q, 9, this.f5031d), f.this.f5026c);
                    return;
                } else {
                    a(e(bVar));
                    return;
                }
            }
            a(f.f5025b);
        }

        private final void n() {
            ArrayList arrayList = new ArrayList(this.f5029b);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ae aeVar = (ae) obj;
                if (!this.f5030c.b()) {
                    return;
                }
                if (b(aeVar)) {
                    this.f5029b.remove(aeVar);
                }
            }
        }

        public final void a(ae aeVar) {
            com.google.android.gms.common.internal.q.a(f.this.q);
            if (this.f5030c.b()) {
                if (b(aeVar)) {
                    p();
                    return;
                } else {
                    this.f5029b.add(aeVar);
                    return;
                }
            }
            this.f5029b.add(aeVar);
            com.google.android.gms.common.b bVar = this.l;
            if (bVar != null && bVar.a()) {
                b(this.l);
            } else {
                i();
            }
        }

        public final void a() {
            com.google.android.gms.common.internal.q.a(f.this.q);
            a(f.f5024a);
            this.e.b();
            for (i.a aVar : (i.a[]) this.g.keySet().toArray(new i.a[0])) {
                a(new ap(aVar, new com.google.android.gms.j.m()));
            }
            d(new com.google.android.gms.common.b(4));
            if (this.f5030c.b()) {
                this.f5030c.a(new w(this));
            }
        }

        public final a.f b() {
            return this.f5030c;
        }

        public final Map<i.a<?>, ad> c() {
            return this.g;
        }

        public final void d() {
            com.google.android.gms.common.internal.q.a(f.this.q);
            this.l = null;
        }

        public final com.google.android.gms.common.b e() {
            com.google.android.gms.common.internal.q.a(f.this.q);
            return this.l;
        }

        private final boolean b(ae aeVar) {
            if (!(aeVar instanceof s)) {
                c(aeVar);
                return true;
            }
            s sVar = (s) aeVar;
            com.google.android.gms.common.d dVarA = a(sVar.a((a<?>) this));
            if (dVarA == null) {
                c(aeVar);
                return true;
            }
            String name = this.f5030c.getClass().getName();
            String strA = dVarA.a();
            long jB = dVarA.b();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 77 + String.valueOf(strA).length());
            sb.append(name);
            sb.append(" could not execute call because it requires feature (");
            sb.append(strA);
            sb.append(", ");
            sb.append(jB);
            sb.append(").");
            Log.w("GoogleApiManager", sb.toString());
            if (f.this.r && sVar.b((a<?>) this)) {
                b bVar = new b(this.f5031d, dVarA, null);
                int iIndexOf = this.k.indexOf(bVar);
                if (iIndexOf >= 0) {
                    b bVar2 = this.k.get(iIndexOf);
                    f.this.q.removeMessages(15, bVar2);
                    f.this.q.sendMessageDelayed(Message.obtain(f.this.q, 15, bVar2), f.this.f5026c);
                    return false;
                }
                this.k.add(bVar);
                f.this.q.sendMessageDelayed(Message.obtain(f.this.q, 15, bVar), f.this.f5026c);
                f.this.q.sendMessageDelayed(Message.obtain(f.this.q, 16, bVar), f.this.f5027d);
                com.google.android.gms.common.b bVar3 = new com.google.android.gms.common.b(2, null);
                if (c(bVar3)) {
                    return false;
                }
                f.this.a(bVar3, this.h);
                return false;
            }
            sVar.a(new com.google.android.gms.common.api.m(dVarA));
            return true;
        }

        private final void c(ae aeVar) {
            aeVar.a(this.e, k());
            try {
                aeVar.c(this);
            } catch (DeadObjectException unused) {
                a(1);
                this.f5030c.a("DeadObjectException thrown while running ApiCallRunner.");
            } catch (Throwable th) {
                throw new IllegalStateException(String.format("Error in GoogleApi implementation for client %s.", this.f5030c.getClass().getName()), th);
            }
        }

        private final void a(Status status, Exception exc, boolean z) {
            com.google.android.gms.common.internal.q.a(f.this.q);
            if ((status == null) == (exc == null)) {
                throw new IllegalArgumentException("Status XOR exception should be null");
            }
            Iterator<ae> it = this.f5029b.iterator();
            while (it.hasNext()) {
                ae next = it.next();
                if (!z || next.f4965a == 2) {
                    if (status != null) {
                        next.a(status);
                    } else {
                        next.a(exc);
                    }
                    it.remove();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(Status status) {
            com.google.android.gms.common.internal.q.a(f.this.q);
            a(status, null, false);
        }

        public final void f() {
            com.google.android.gms.common.internal.q.a(f.this.q);
            if (this.j) {
                i();
            }
        }

        private final void o() {
            if (this.j) {
                f.this.q.removeMessages(11, this.f5031d);
                f.this.q.removeMessages(9, this.f5031d);
                this.j = false;
            }
        }

        public final void g() {
            Status status;
            com.google.android.gms.common.internal.q.a(f.this.q);
            if (this.j) {
                o();
                if (f.this.i.a(f.this.h) == 18) {
                    status = new Status(21, "Connection timed out waiting for Google Play services update to complete.");
                } else {
                    status = new Status(22, "API failed to connect while resuming due to an unknown error.");
                }
                a(status);
                this.f5030c.a("Timing out connection while resuming.");
            }
        }

        private final void p() {
            f.this.q.removeMessages(12, this.f5031d);
            f.this.q.sendMessageDelayed(f.this.q.obtainMessage(12, this.f5031d), f.this.e);
        }

        public final boolean h() {
            return a(true);
        }

        private final boolean a(boolean z) {
            com.google.android.gms.common.internal.q.a(f.this.q);
            if (!this.f5030c.b() || this.g.size() != 0) {
                return false;
            }
            if (!this.e.a()) {
                this.f5030c.a("Timing out service connection.");
                return true;
            }
            if (z) {
                p();
            }
            return false;
        }

        public final void i() {
            com.google.android.gms.common.internal.q.a(f.this.q);
            if (this.f5030c.b() || this.f5030c.c()) {
                return;
            }
            try {
                int iA = f.this.j.a(f.this.h, this.f5030c);
                if (iA != 0) {
                    com.google.android.gms.common.b bVar = new com.google.android.gms.common.b(iA, null);
                    String name = this.f5030c.getClass().getName();
                    String strValueOf = String.valueOf(bVar);
                    StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 35 + String.valueOf(strValueOf).length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(strValueOf);
                    Log.w("GoogleApiManager", sb.toString());
                    b(bVar);
                    return;
                }
                c cVar = f.this.new c(this.f5030c, this.f5031d);
                if (this.f5030c.d()) {
                    ((af) com.google.android.gms.common.internal.q.a(this.i)).a(cVar);
                }
                try {
                    this.f5030c.a(cVar);
                } catch (SecurityException e) {
                    a(new com.google.android.gms.common.b(10), e);
                }
            } catch (IllegalStateException e2) {
                a(new com.google.android.gms.common.b(10), e2);
            }
        }

        public final void a(aq aqVar) {
            com.google.android.gms.common.internal.q.a(f.this.q);
            this.f.add(aqVar);
        }

        private final void d(com.google.android.gms.common.b bVar) {
            for (aq aqVar : this.f) {
                String strF = null;
                if (com.google.android.gms.common.internal.p.a(bVar, com.google.android.gms.common.b.f5066a)) {
                    strF = this.f5030c.f();
                }
                aqVar.a(this.f5031d, bVar, strF);
            }
            this.f.clear();
        }

        final boolean j() {
            return this.f5030c.b();
        }

        public final boolean k() {
            return this.f5030c.d();
        }

        public final int l() {
            return this.h;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final com.google.android.gms.common.d a(com.google.android.gms.common.d[] dVarArr) {
            if (dVarArr != null && dVarArr.length != 0) {
                com.google.android.gms.common.d[] dVarArrH = this.f5030c.h();
                if (dVarArrH == null) {
                    dVarArrH = new com.google.android.gms.common.d[0];
                }
                androidx.b.a aVar = new androidx.b.a(dVarArrH.length);
                for (com.google.android.gms.common.d dVar : dVarArrH) {
                    aVar.put(dVar.a(), Long.valueOf(dVar.b()));
                }
                for (com.google.android.gms.common.d dVar2 : dVarArr) {
                    Long l = (Long) aVar.get(dVar2.a());
                    if (l == null || l.longValue() < dVar2.b()) {
                        return dVar2;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(b bVar) {
            if (this.k.contains(bVar) && !this.j) {
                if (!this.f5030c.b()) {
                    i();
                } else {
                    n();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(b bVar) {
            com.google.android.gms.common.d[] dVarArrA;
            if (this.k.remove(bVar)) {
                f.this.q.removeMessages(15, bVar);
                f.this.q.removeMessages(16, bVar);
                com.google.android.gms.common.d dVar = bVar.f5033b;
                ArrayList arrayList = new ArrayList(this.f5029b.size());
                for (ae aeVar : this.f5029b) {
                    if ((aeVar instanceof s) && (dVarArrA = ((s) aeVar).a((a<?>) this)) != null && com.google.android.gms.common.util.b.a(dVarArrA, dVar)) {
                        arrayList.add(aeVar);
                    }
                }
                ArrayList arrayList2 = arrayList;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    ae aeVar2 = (ae) obj;
                    this.f5029b.remove(aeVar2);
                    aeVar2.a(new com.google.android.gms.common.api.m(dVar));
                }
            }
        }

        private final Status e(com.google.android.gms.common.b bVar) {
            return f.b((com.google.android.gms.common.api.internal.b<?>) this.f5031d, bVar);
        }

        static /* synthetic */ boolean a(a aVar, boolean z) {
            return aVar.a(false);
        }
    }

    private f(Context context, Looper looper, com.google.android.gms.common.e eVar) {
        this.r = true;
        this.h = context;
        com.google.android.gms.f.c.e eVar2 = new com.google.android.gms.f.c.e(looper, this);
        this.q = eVar2;
        this.i = eVar;
        this.j = new com.google.android.gms.common.internal.aa(eVar);
        if (com.google.android.gms.common.util.j.d(context)) {
            this.r = false;
        }
        eVar2.sendMessage(eVar2.obtainMessage(6));
    }

    public final int a() {
        return this.k.getAndIncrement();
    }

    public final void a(com.google.android.gms.common.api.e<?> eVar) {
        Handler handler = this.q;
        handler.sendMessage(handler.obtainMessage(7, eVar));
    }

    private final a<?> b(com.google.android.gms.common.api.e<?> eVar) {
        Object objB = eVar.b();
        a<?> aVar = this.m.get(objB);
        if (aVar == null) {
            aVar = new a<>(eVar);
            this.m.put((com.google.android.gms.common.api.internal.b<?>) objB, aVar);
        }
        if (aVar.k()) {
            this.p.add((com.google.android.gms.common.api.internal.b<?>) objB);
        }
        aVar.i();
        return aVar;
    }

    public final void a(az azVar) {
        synchronized (f) {
            if (this.n != azVar) {
                this.n = azVar;
                this.o.clear();
            }
            this.o.addAll(azVar.h());
        }
    }

    final void b(az azVar) {
        synchronized (f) {
            if (this.n == azVar) {
                this.n = null;
                this.o.clear();
            }
        }
    }

    public final void b() {
        Handler handler = this.q;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final <O extends a.d> void a(com.google.android.gms.common.api.e<O> eVar, int i, d.a<? extends com.google.android.gms.common.api.k, a.b> aVar) {
        al alVar = new al(i, aVar);
        Handler handler = this.q;
        handler.sendMessage(handler.obtainMessage(4, new ac(alVar, this.l.get(), eVar)));
    }

    public final <O extends a.d, ResultT> void a(com.google.android.gms.common.api.e<O> eVar, int i, o<a.b, ResultT> oVar, com.google.android.gms.j.m<ResultT> mVar, m mVar2) {
        an anVar = new an(i, oVar, mVar, mVar2);
        Handler handler = this.q;
        handler.sendMessage(handler.obtainMessage(4, new ac(anVar, this.l.get(), eVar)));
    }

    public final <O extends a.d> com.google.android.gms.j.l<Void> a(com.google.android.gms.common.api.e<O> eVar, l<a.b, ?> lVar, q<a.b, ?> qVar, Runnable runnable) {
        com.google.android.gms.j.m mVar = new com.google.android.gms.j.m();
        ao aoVar = new ao(new ad(lVar, qVar, runnable), mVar);
        Handler handler = this.q;
        handler.sendMessage(handler.obtainMessage(8, new ac(aoVar, this.l.get(), eVar)));
        return mVar.a();
    }

    public final <O extends a.d> com.google.android.gms.j.l<Boolean> a(com.google.android.gms.common.api.e<O> eVar, i.a<?> aVar) {
        com.google.android.gms.j.m mVar = new com.google.android.gms.j.m();
        ap apVar = new ap(aVar, mVar);
        Handler handler = this.q;
        handler.sendMessage(handler.obtainMessage(13, new ac(apVar, this.l.get(), eVar)));
        return mVar.a();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        a<?> aVar = null;
        switch (message.what) {
            case 1:
                this.e = ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.q.removeMessages(12);
                for (com.google.android.gms.common.api.internal.b<?> bVar : this.m.keySet()) {
                    Handler handler = this.q;
                    handler.sendMessageDelayed(handler.obtainMessage(12, bVar), this.e);
                }
                return true;
            case 2:
                aq aqVar = (aq) message.obj;
                Iterator<com.google.android.gms.common.api.internal.b<?>> it = aqVar.a().iterator();
                while (true) {
                    if (it.hasNext()) {
                        com.google.android.gms.common.api.internal.b<?> next = it.next();
                        a<?> aVar2 = this.m.get(next);
                        if (aVar2 == null) {
                            aqVar.a(next, new com.google.android.gms.common.b(13), null);
                        } else if (aVar2.j()) {
                            aqVar.a(next, com.google.android.gms.common.b.f5066a, aVar2.b().f());
                        } else {
                            com.google.android.gms.common.b bVarE = aVar2.e();
                            if (bVarE != null) {
                                aqVar.a(next, bVarE, null);
                            } else {
                                aVar2.a(aqVar);
                                aVar2.i();
                            }
                        }
                    }
                }
                return true;
            case 3:
                for (a<?> aVar3 : this.m.values()) {
                    aVar3.d();
                    aVar3.i();
                }
                return true;
            case 4:
            case 8:
            case 13:
                ac acVar = (ac) message.obj;
                a<?> aVarB = this.m.get(acVar.f4961c.b());
                if (aVarB == null) {
                    aVarB = b(acVar.f4961c);
                }
                if (aVarB.k() && this.l.get() != acVar.f4960b) {
                    acVar.f4959a.a(f5024a);
                    aVarB.a();
                } else {
                    aVarB.a(acVar.f4959a);
                }
                return true;
            case 5:
                int i = message.arg1;
                com.google.android.gms.common.b bVar2 = (com.google.android.gms.common.b) message.obj;
                Iterator<a<?>> it2 = this.m.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        a<?> next2 = it2.next();
                        if (next2.l() == i) {
                            aVar = next2;
                        }
                    }
                }
                if (aVar != null) {
                    if (bVar2.c() == 13) {
                        String strB = this.i.b(bVar2.c());
                        String strE = bVar2.e();
                        StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 69 + String.valueOf(strE).length());
                        sb.append("Error resolution was canceled by the user, original error message: ");
                        sb.append(strB);
                        sb.append(": ");
                        sb.append(strE);
                        aVar.a(new Status(17, sb.toString()));
                    } else {
                        aVar.a(b((com.google.android.gms.common.api.internal.b<?>) ((a) aVar).f5031d, bVar2));
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder(76);
                    sb2.append("Could not find API instance ");
                    sb2.append(i);
                    sb2.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb2.toString(), new Exception());
                }
                return true;
            case 6:
                if (this.h.getApplicationContext() instanceof Application) {
                    com.google.android.gms.common.api.internal.c.a((Application) this.h.getApplicationContext());
                    com.google.android.gms.common.api.internal.c.a().a(new t(this));
                    if (!com.google.android.gms.common.api.internal.c.a().a(true)) {
                        this.e = 300000L;
                    }
                }
                return true;
            case 7:
                b((com.google.android.gms.common.api.e<?>) message.obj);
                return true;
            case 9:
                if (this.m.containsKey(message.obj)) {
                    this.m.get(message.obj).f();
                }
                return true;
            case 10:
                Iterator<com.google.android.gms.common.api.internal.b<?>> it3 = this.p.iterator();
                while (it3.hasNext()) {
                    a<?> aVarRemove = this.m.remove(it3.next());
                    if (aVarRemove != null) {
                        aVarRemove.a();
                    }
                }
                this.p.clear();
                return true;
            case 11:
                if (this.m.containsKey(message.obj)) {
                    this.m.get(message.obj).g();
                }
                return true;
            case 12:
                if (this.m.containsKey(message.obj)) {
                    this.m.get(message.obj).h();
                }
                return true;
            case 14:
                r rVar = (r) message.obj;
                com.google.android.gms.common.api.internal.b<?> bVarA = rVar.a();
                if (!this.m.containsKey(bVarA)) {
                    rVar.b().a(false);
                } else {
                    rVar.b().a(Boolean.valueOf(a.a((a) this.m.get(bVarA), false)));
                }
                return true;
            case 15:
                b bVar3 = (b) message.obj;
                if (this.m.containsKey(bVar3.f5032a)) {
                    this.m.get(bVar3.f5032a).a(bVar3);
                }
                return true;
            case 16:
                b bVar4 = (b) message.obj;
                if (this.m.containsKey(bVar4.f5032a)) {
                    this.m.get(bVar4.f5032a).b(bVar4);
                }
                return true;
            default:
                int i2 = message.what;
                StringBuilder sb3 = new StringBuilder(31);
                sb3.append("Unknown message id: ");
                sb3.append(i2);
                Log.w("GoogleApiManager", sb3.toString());
                return false;
        }
    }

    final boolean a(com.google.android.gms.common.b bVar, int i) {
        return this.i.a(this.h, bVar, i);
    }

    public final void b(com.google.android.gms.common.b bVar, int i) {
        if (a(bVar, i)) {
            return;
        }
        Handler handler = this.q;
        handler.sendMessage(handler.obtainMessage(5, i, 0, bVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status b(com.google.android.gms.common.api.internal.b<?> bVar, com.google.android.gms.common.b bVar2) {
        String strA = bVar.a();
        String strValueOf = String.valueOf(bVar2);
        StringBuilder sb = new StringBuilder(String.valueOf(strA).length() + 63 + String.valueOf(strValueOf).length());
        sb.append("API: ");
        sb.append(strA);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(strValueOf);
        return new Status(bVar2, sb.toString());
    }
}
