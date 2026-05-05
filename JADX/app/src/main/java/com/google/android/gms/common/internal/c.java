package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.i;
import com.google.android.gms.common.internal.m;
import com.google.android.gms.common.internal.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T extends IInterface> {
    private final String A;
    private com.google.android.gms.common.b B;
    private boolean C;
    private volatile ag D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Handler f5137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected InterfaceC0130c f5138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AtomicInteger f5139c;
    private int f;
    private long g;
    private long h;
    private int i;
    private long j;
    private volatile String k;
    private ap l;
    private final Context m;
    private final Looper n;
    private final com.google.android.gms.common.internal.i o;
    private final com.google.android.gms.common.f p;
    private final Object q;
    private final Object r;
    private n s;
    private T t;
    private final ArrayList<h<?>> u;
    private i v;
    private int w;
    private final a x;
    private final b y;
    private final int z;
    private static final com.google.android.gms.common.d[] e = new com.google.android.gms.common.d[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f5136d = {"service_esmobile", "service_googleme"};

    public interface a {
        void a(int i);

        void a(Bundle bundle);
    }

    public interface b {
        void a(com.google.android.gms.common.b bVar);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.c$c, reason: collision with other inner class name */
    public interface InterfaceC0130c {
        void a(com.google.android.gms.common.b bVar);
    }

    protected class d implements InterfaceC0130c {
        public d() {
        }

        @Override // com.google.android.gms.common.internal.c.InterfaceC0130c
        public void a(com.google.android.gms.common.b bVar) {
            if (bVar.b()) {
                c cVar = c.this;
                cVar.a((com.google.android.gms.common.internal.k) null, cVar.y());
            } else if (c.this.y != null) {
                c.this.y.a(bVar);
            }
        }
    }

    public interface e {
        void a();
    }

    public boolean A() {
        return false;
    }

    protected abstract T a(IBinder iBinder);

    public boolean d() {
        return false;
    }

    public boolean e() {
        return true;
    }

    protected abstract String k();

    protected String l() {
        return "com.google.android.gms";
    }

    protected abstract String m();

    protected String n() {
        return null;
    }

    public Account q() {
        return null;
    }

    public Bundle u() {
        return null;
    }

    protected boolean w() {
        return false;
    }

    public boolean x() {
        return false;
    }

    protected boolean z() {
        return false;
    }

    protected c(Context context, Looper looper, int i2, a aVar, b bVar, String str) {
        this(context, looper, com.google.android.gms.common.internal.i.a(context), com.google.android.gms.common.f.b(), i2, (a) q.a(aVar), (b) q.a(bVar), str);
    }

    final class g extends com.google.android.gms.f.f.i {
        public g(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            com.google.android.gms.common.b bVar;
            com.google.android.gms.common.b bVar2;
            if (c.this.f5139c.get() != message.arg1) {
                if (b(message)) {
                    a(message);
                    return;
                }
                return;
            }
            if ((message.what == 1 || message.what == 7 || ((message.what == 4 && !c.this.w()) || message.what == 5)) && !c.this.c()) {
                a(message);
                return;
            }
            if (message.what != 4) {
                if (message.what != 5) {
                    if (message.what == 3) {
                        com.google.android.gms.common.b bVar3 = new com.google.android.gms.common.b(message.arg2, message.obj instanceof PendingIntent ? (PendingIntent) message.obj : null);
                        c.this.f5138b.a(bVar3);
                        c.this.a(bVar3);
                        return;
                    }
                    if (message.what != 6) {
                        if (message.what == 2 && !c.this.b()) {
                            a(message);
                            return;
                        }
                        if (b(message)) {
                            ((h) message.obj).c();
                            return;
                        }
                        int i = message.what;
                        StringBuilder sb = new StringBuilder(45);
                        sb.append("Don't know how to handle message: ");
                        sb.append(i);
                        Log.wtf("GmsClient", sb.toString(), new Exception());
                        return;
                    }
                    c.this.a(5, (IInterface) null);
                    if (c.this.x != null) {
                        c.this.x.a(message.arg2);
                    }
                    c.this.a(message.arg2);
                    c.this.a(5, 1, (IInterface) null);
                    return;
                }
                if (c.this.B == null) {
                    bVar = new com.google.android.gms.common.b(8);
                } else {
                    bVar = c.this.B;
                }
                c.this.f5138b.a(bVar);
                c.this.a(bVar);
                return;
            }
            c.this.B = new com.google.android.gms.common.b(message.arg2);
            if (c.this.D() && !c.this.C) {
                c.this.a(3, (IInterface) null);
                return;
            }
            if (c.this.B == null) {
                bVar2 = new com.google.android.gms.common.b(8);
            } else {
                bVar2 = c.this.B;
            }
            c.this.f5138b.a(bVar2);
            c.this.a(bVar2);
        }

        private static void a(Message message) {
            h hVar = (h) message.obj;
            hVar.b();
            hVar.d();
        }

        private static boolean b(Message message) {
            return message.what == 2 || message.what == 1 || message.what == 7;
        }
    }

    protected final class l extends f {
        public l(int i, Bundle bundle) {
            super(i, null);
        }

        @Override // com.google.android.gms.common.internal.c.f
        protected final void a(com.google.android.gms.common.b bVar) {
            if (!c.this.w() || !c.this.D()) {
                c.this.f5138b.a(bVar);
                c.this.a(bVar);
            } else {
                c.this.c(16);
            }
        }

        @Override // com.google.android.gms.common.internal.c.f
        protected final boolean a() {
            c.this.f5138b.a(com.google.android.gms.common.b.f5066a);
            return true;
        }
    }

    protected abstract class h<TListener> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TListener f5145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5146b = false;

        public h(TListener tlistener) {
            this.f5145a = tlistener;
        }

        protected abstract void a(TListener tlistener);

        protected abstract void b();

        public final void c() {
            TListener tlistener;
            synchronized (this) {
                tlistener = this.f5145a;
                if (this.f5146b) {
                    String strValueOf = String.valueOf(this);
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(strValueOf);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            }
            if (tlistener != null) {
                try {
                    a(tlistener);
                } catch (RuntimeException e) {
                    b();
                    throw e;
                }
            } else {
                b();
            }
            synchronized (this) {
                this.f5146b = true;
            }
            d();
        }

        public final void d() {
            e();
            synchronized (c.this.u) {
                c.this.u.remove(this);
            }
        }

        public final void e() {
            synchronized (this) {
                this.f5145a = null;
            }
        }
    }

    public final class i implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5148a;

        public i(int i) {
            this.f5148a = i;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            n c0132a;
            if (iBinder == null) {
                c.this.c(16);
                return;
            }
            synchronized (c.this.r) {
                c cVar = c.this;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof n)) {
                    c0132a = (n) iInterfaceQueryLocalInterface;
                } else {
                    c0132a = new n.a.C0132a(iBinder);
                }
                cVar.s = c0132a;
            }
            c.this.a(0, (Bundle) null, this.f5148a);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            synchronized (c.this.r) {
                c.this.s = null;
            }
            c.this.f5137a.sendMessage(c.this.f5137a.obtainMessage(6, this.f5148a, 1));
        }
    }

    public static final class j extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f5150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f5151b;

        public j(c cVar, int i) {
            this.f5150a = cVar;
            this.f5151b = i;
        }

        @Override // com.google.android.gms.common.internal.m
        public final void a(int i, Bundle bundle) {
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        }

        @Override // com.google.android.gms.common.internal.m
        public final void a(int i, IBinder iBinder, Bundle bundle) {
            q.a(this.f5150a, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f5150a.a(i, iBinder, bundle, this.f5151b);
            this.f5150a = null;
        }

        @Override // com.google.android.gms.common.internal.m
        public final void a(int i, IBinder iBinder, ag agVar) {
            c cVar = this.f5150a;
            q.a(cVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            q.a(agVar);
            cVar.a(agVar);
            a(i, iBinder, agVar.f5113a);
        }
    }

    protected final class k extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IBinder f5152a;

        public k(int i, IBinder iBinder, Bundle bundle) {
            super(i, bundle);
            this.f5152a = iBinder;
        }

        @Override // com.google.android.gms.common.internal.c.f
        protected final void a(com.google.android.gms.common.b bVar) {
            if (c.this.y != null) {
                c.this.y.a(bVar);
            }
            c.this.a(bVar);
        }

        @Override // com.google.android.gms.common.internal.c.f
        protected final boolean a() {
            try {
                String interfaceDescriptor = ((IBinder) q.a(this.f5152a)).getInterfaceDescriptor();
                if (!c.this.m().equals(interfaceDescriptor)) {
                    String strM = c.this.m();
                    StringBuilder sb = new StringBuilder(String.valueOf(strM).length() + 34 + String.valueOf(interfaceDescriptor).length());
                    sb.append("service descriptor mismatch: ");
                    sb.append(strM);
                    sb.append(" vs. ");
                    sb.append(interfaceDescriptor);
                    Log.e("GmsClient", sb.toString());
                    return false;
                }
                IInterface iInterfaceA = c.this.a(this.f5152a);
                if (iInterfaceA == null || !(c.this.a(2, 4, iInterfaceA) || c.this.a(3, 4, iInterfaceA))) {
                    return false;
                }
                c.this.B = null;
                Bundle bundleU = c.this.u();
                if (c.this.x == null) {
                    return true;
                }
                c.this.x.a(bundleU);
                return true;
            } catch (RemoteException unused) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }
    }

    private abstract class f extends h<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f5142b;

        protected f(int i, Bundle bundle) {
            super(true);
            this.f5141a = i;
            this.f5142b = bundle;
        }

        protected abstract void a(com.google.android.gms.common.b bVar);

        protected abstract boolean a();

        @Override // com.google.android.gms.common.internal.c.h
        protected final void b() {
        }

        @Override // com.google.android.gms.common.internal.c.h
        protected final /* synthetic */ void a(Boolean bool) {
            if (bool != null) {
                if (this.f5141a == 0) {
                    if (a()) {
                        return;
                    }
                    c.this.a(1, (IInterface) null);
                    a(new com.google.android.gms.common.b(8, null));
                    return;
                }
                c.this.a(1, (IInterface) null);
                Bundle bundle = this.f5142b;
                a(new com.google.android.gms.common.b(this.f5141a, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
                return;
            }
            c.this.a(1, (IInterface) null);
        }
    }

    protected c(Context context, Looper looper, com.google.android.gms.common.internal.i iVar, com.google.android.gms.common.f fVar, int i2, a aVar, b bVar, String str) {
        this.k = null;
        this.q = new Object();
        this.r = new Object();
        this.u = new ArrayList<>();
        this.w = 1;
        this.B = null;
        this.C = false;
        this.D = null;
        this.f5139c = new AtomicInteger(0);
        this.m = (Context) q.a(context, "Context must not be null");
        this.n = (Looper) q.a(looper, "Looper must not be null");
        this.o = (com.google.android.gms.common.internal.i) q.a(iVar, "Supervisor must not be null");
        this.p = (com.google.android.gms.common.f) q.a(fVar, "API availability must not be null");
        this.f5137a = new g(looper);
        this.z = i2;
        this.x = aVar;
        this.y = bVar;
        this.A = str;
    }

    private final String B() {
        String str = this.A;
        return str == null ? this.m.getClass().getName() : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ag agVar) {
        this.D = agVar;
    }

    public final com.google.android.gms.common.d[] h() {
        ag agVar = this.D;
        if (agVar == null) {
            return null;
        }
        return agVar.f5114b;
    }

    protected void a(T t) {
        this.h = System.currentTimeMillis();
    }

    protected void a(int i2) {
        this.f = i2;
        this.g = System.currentTimeMillis();
    }

    protected void a(com.google.android.gms.common.b bVar) {
        this.i = bVar.c();
        this.j = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, T t) {
        ap apVar;
        ap apVar2;
        q.b((i2 == 4) == (t != null));
        synchronized (this.q) {
            this.w = i2;
            this.t = t;
            if (i2 == 1) {
                i iVar = this.v;
                if (iVar != null) {
                    this.o.a((String) q.a(this.l.a()), this.l.b(), this.l.c(), iVar, B(), this.l.d());
                    this.v = null;
                }
            } else if (i2 == 2 || i2 == 3) {
                i iVar2 = this.v;
                if (iVar2 != null && (apVar2 = this.l) != null) {
                    String strA = apVar2.a();
                    String strB = this.l.b();
                    StringBuilder sb = new StringBuilder(String.valueOf(strA).length() + 70 + String.valueOf(strB).length());
                    sb.append("Calling connect() while still connected, missing disconnect() for ");
                    sb.append(strA);
                    sb.append(" on ");
                    sb.append(strB);
                    Log.e("GmsClient", sb.toString());
                    this.o.a((String) q.a(this.l.a()), this.l.b(), this.l.c(), iVar2, B(), this.l.d());
                    this.f5139c.incrementAndGet();
                }
                i iVar3 = new i(this.f5139c.get());
                this.v = iVar3;
                if (this.w == 3 && n() != null) {
                    apVar = new ap(p().getPackageName(), n(), true, com.google.android.gms.common.internal.i.a(), false);
                } else {
                    apVar = new ap(l(), k(), false, com.google.android.gms.common.internal.i.a(), z());
                }
                this.l = apVar;
                if (apVar.d() && g() < 17895000) {
                    String strValueOf = String.valueOf(this.l.a());
                    throw new IllegalStateException(strValueOf.length() != 0 ? "Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(strValueOf) : new String("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: "));
                }
                if (!this.o.a(new i.a((String) q.a(this.l.a()), this.l.b(), this.l.c(), this.l.d()), iVar3, B())) {
                    String strA2 = this.l.a();
                    String strB2 = this.l.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strA2).length() + 34 + String.valueOf(strB2).length());
                    sb2.append("unable to connect to service: ");
                    sb2.append(strA2);
                    sb2.append(" on ");
                    sb2.append(strB2);
                    Log.e("GmsClient", sb2.toString());
                    a(16, (Bundle) null, this.f5139c.get());
                }
            } else if (i2 == 4) {
                a((IInterface) q.a(t));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(int i2, int i3, T t) {
        synchronized (this.q) {
            if (this.w != i2) {
                return false;
            }
            a(i3, t);
            return true;
        }
    }

    public void o() {
        int iB = this.p.b(this.m, g());
        if (iB != 0) {
            a(1, (IInterface) null);
            a(new d(), iB, (PendingIntent) null);
        } else {
            a(new d());
        }
    }

    public void a(InterfaceC0130c interfaceC0130c) {
        this.f5138b = (InterfaceC0130c) q.a(interfaceC0130c, "Connection progress callbacks cannot be null.");
        a(2, (IInterface) null);
    }

    public boolean b() {
        boolean z;
        synchronized (this.q) {
            z = this.w == 4;
        }
        return z;
    }

    public boolean c() {
        boolean z;
        synchronized (this.q) {
            int i2 = this.w;
            z = i2 == 2 || i2 == 3;
        }
        return z;
    }

    private final boolean C() {
        boolean z;
        synchronized (this.q) {
            z = this.w == 3;
        }
        return z;
    }

    public void a(String str) {
        this.k = str;
        a();
    }

    public void a() {
        this.f5139c.incrementAndGet();
        synchronized (this.u) {
            int size = this.u.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.u.get(i2).e();
            }
            this.u.clear();
        }
        synchronized (this.r) {
            this.s = null;
        }
        a(1, (IInterface) null);
    }

    public String j() {
        return this.k;
    }

    public void b(int i2) {
        Handler handler = this.f5137a;
        handler.sendMessage(handler.obtainMessage(6, this.f5139c.get(), i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(int i2) {
        int i3;
        if (C()) {
            i3 = 5;
            this.C = true;
        } else {
            i3 = 4;
        }
        Handler handler = this.f5137a;
        handler.sendMessage(handler.obtainMessage(i3, this.f5139c.get(), 16));
    }

    protected void a(InterfaceC0130c interfaceC0130c, int i2, PendingIntent pendingIntent) {
        this.f5138b = (InterfaceC0130c) q.a(interfaceC0130c, "Connection progress callbacks cannot be null.");
        Handler handler = this.f5137a;
        handler.sendMessage(handler.obtainMessage(3, this.f5139c.get(), i2, pendingIntent));
    }

    public final Context p() {
        return this.m;
    }

    public com.google.android.gms.common.d[] r() {
        return e;
    }

    protected Bundle s() {
        return new Bundle();
    }

    protected void a(int i2, IBinder iBinder, Bundle bundle, int i3) {
        Handler handler = this.f5137a;
        handler.sendMessage(handler.obtainMessage(1, i3, -1, new k(i2, iBinder, bundle)));
    }

    protected final void a(int i2, Bundle bundle, int i3) {
        Handler handler = this.f5137a;
        handler.sendMessage(handler.obtainMessage(7, i3, -1, new l(i2, null)));
    }

    protected final void t() {
        if (!b()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public final T v() throws DeadObjectException {
        T t;
        synchronized (this.q) {
            if (this.w == 5) {
                throw new DeadObjectException();
            }
            t();
            t = (T) q.a(this.t, "Client is connected but service is null");
        }
        return t;
    }

    public void a(com.google.android.gms.common.internal.k kVar, Set<Scope> set) {
        Bundle bundleS = s();
        com.google.android.gms.common.internal.g gVar = new com.google.android.gms.common.internal.g(this.z);
        gVar.f5170a = this.m.getPackageName();
        gVar.f5173d = bundleS;
        if (set != null) {
            gVar.f5172c = (Scope[]) set.toArray(new Scope[set.size()]);
        }
        if (d()) {
            Account accountQ = q();
            if (accountQ == null) {
                accountQ = new Account("<<default account>>", "com.google");
            }
            gVar.e = accountQ;
            if (kVar != null) {
                gVar.f5171b = kVar.asBinder();
            }
        } else if (x()) {
            gVar.e = q();
        }
        gVar.f = e;
        gVar.g = r();
        if (A()) {
            gVar.h = true;
        }
        try {
            synchronized (this.r) {
                n nVar = this.s;
                if (nVar != null) {
                    nVar.a(new j(this, this.f5139c.get()), gVar);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            b(3);
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            a(8, (IBinder) null, (Bundle) null, this.f5139c.get());
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            a(8, (IBinder) null, (Bundle) null, this.f5139c.get());
        }
    }

    public void a(e eVar) {
        eVar.a();
    }

    protected Set<Scope> y() {
        return Collections.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean D() {
        if (this.C || TextUtils.isEmpty(m()) || TextUtils.isEmpty(n())) {
            return false;
        }
        try {
            Class.forName(m());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public String f() {
        ap apVar;
        if (b() && (apVar = this.l) != null) {
            return apVar.b();
        }
        throw new RuntimeException("Failed to connect when checking package");
    }

    public int g() {
        return com.google.android.gms.common.f.f5100b;
    }
}
