package com.google.firebase.messaging;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.firebase.iid.a.a;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.al;
import com.google.firebase.messaging.ar;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static com.google.android.datatransport.g f10182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static ScheduledExecutorService f10183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f10184c = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ar f10185d;
    private final com.google.firebase.b e;
    private final com.google.firebase.iid.a.a f;
    private final com.google.firebase.installations.d g;
    private final Context h;
    private final aa i;
    private final al j;
    private final a k;
    private final Executor l;
    private final Executor m;
    private final com.google.android.gms.j.l<av> n;
    private final ah o;
    private boolean p;
    private final Application.ActivityLifecycleCallbacks q;

    /* JADX INFO: Access modifiers changed from: private */
    class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.firebase.c.d f10187b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f10188c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.google.firebase.c.b<com.google.firebase.a> f10189d;
        private Boolean e;

        a(com.google.firebase.c.d dVar) {
            this.f10187b = dVar;
        }

        private Boolean c() {
            ApplicationInfo applicationInfo;
            Context contextA = FirebaseMessaging.this.e.a();
            SharedPreferences sharedPreferences = contextA.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextA.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextA.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void a() {
            if (this.f10188c) {
                return;
            }
            Boolean boolC = c();
            this.e = boolC;
            if (boolC == null) {
                com.google.firebase.c.b<com.google.firebase.a> bVar = new com.google.firebase.c.b(this) { // from class: com.google.firebase.messaging.y

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    private final FirebaseMessaging.a f10341a;

                    {
                        this.f10341a = this;
                    }

                    @Override // com.google.firebase.c.b
                    public void a(com.google.firebase.c.a aVar) {
                        this.f10341a.a(aVar);
                    }
                };
                this.f10189d = bVar;
                this.f10187b.a(com.google.firebase.a.class, bVar);
            }
            this.f10188c = true;
        }

        final /* synthetic */ void a(com.google.firebase.c.a aVar) {
            if (b()) {
                FirebaseMessaging.this.j();
            }
        }

        synchronized boolean b() {
            Boolean bool;
            a();
            bool = this.e;
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.e.e();
        }
    }

    FirebaseMessaging(com.google.firebase.b bVar, com.google.firebase.iid.a.a aVar, com.google.firebase.e.b<com.google.firebase.g.g> bVar2, com.google.firebase.e.b<com.google.firebase.d.c> bVar3, com.google.firebase.installations.d dVar, com.google.android.datatransport.g gVar, com.google.firebase.c.d dVar2) {
        this(bVar, aVar, bVar2, bVar3, dVar, gVar, dVar2, new ah(bVar.a()));
    }

    public static synchronized FirebaseMessaging a() {
        return getInstance(com.google.firebase.b.d());
    }

    private void b(String str) {
        if ("[DEFAULT]".equals(this.e.b())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                String strValueOf = String.valueOf(this.e.b());
                Log.d("FirebaseMessaging", strValueOf.length() != 0 ? "Invoking onNewToken for app: ".concat(strValueOf) : new String("Invoking onNewToken for app: "));
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new h(this.h).a(intent);
        }
    }

    public static com.google.android.datatransport.g d() {
        return f10182a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        com.google.firebase.iid.a.a aVar = this.f;
        if (aVar != null) {
            aVar.a();
        } else if (a(g())) {
            k();
        }
    }

    private synchronized void k() {
        if (this.p) {
            return;
        }
        a(0L);
    }

    private String l() {
        return "[DEFAULT]".equals(this.e.b()) ? BuildConfig.FLAVOR : this.e.g();
    }

    final /* synthetic */ com.google.android.gms.j.l a(com.google.android.gms.j.l lVar) {
        return this.i.a((String) lVar.d());
    }

    public com.google.android.gms.j.l<Void> a(final String str) {
        return this.n.a(new com.google.android.gms.j.k(str) { // from class: com.google.firebase.messaging.v

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f10336a;

            {
                this.f10336a = str;
            }

            @Override // com.google.android.gms.j.k
            public com.google.android.gms.j.l then(Object obj) {
                return ((av) obj).a(this.f10336a);
            }
        });
    }

    final /* synthetic */ com.google.android.gms.j.l a(String str, final com.google.android.gms.j.l lVar) throws Exception {
        return this.j.a(str, new al.a(this, lVar) { // from class: com.google.firebase.messaging.x

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final FirebaseMessaging f10339a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final com.google.android.gms.j.l f10340b;

            {
                this.f10339a = this;
                this.f10340b = lVar;
            }

            @Override // com.google.firebase.messaging.al.a
            public com.google.android.gms.j.l a() {
                return this.f10339a.a(this.f10340b);
            }
        });
    }

    synchronized void a(long j) {
        a(new as(this, Math.min(Math.max(30L, j + j), f10184c)), j);
        this.p = true;
    }

    final /* synthetic */ void a(com.google.android.gms.j.m mVar) {
        try {
            mVar.a(h());
        } catch (Exception e) {
            mVar.a(e);
        }
    }

    final /* synthetic */ void a(av avVar) {
        if (b()) {
            avVar.b();
        }
    }

    void a(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            if (f10183b == null) {
                f10183b = new ScheduledThreadPoolExecutor(1, new com.google.android.gms.common.util.a.a("TAG"));
            }
            f10183b.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    synchronized void a(boolean z) {
        this.p = z;
    }

    boolean a(ar.a aVar) {
        return aVar == null || aVar.b(this.o.c());
    }

    public boolean b() {
        return this.k.b();
    }

    public com.google.android.gms.j.l<String> c() {
        com.google.firebase.iid.a.a aVar = this.f;
        if (aVar != null) {
            return aVar.b();
        }
        final com.google.android.gms.j.m mVar = new com.google.android.gms.j.m();
        this.l.execute(new Runnable(this, mVar) { // from class: com.google.firebase.messaging.u

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final FirebaseMessaging f10334a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final com.google.android.gms.j.m f10335b;

            {
                this.f10334a = this;
                this.f10335b = mVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f10334a.a(this.f10335b);
            }
        });
        return mVar.a();
    }

    boolean e() {
        return this.o.a();
    }

    Context f() {
        return this.h;
    }

    ar.a g() {
        return f10185d.a(l(), ah.a(this.e));
    }

    String h() throws IOException {
        com.google.firebase.iid.a.a aVar = this.f;
        if (aVar != null) {
            try {
                return (String) com.google.android.gms.j.o.a((com.google.android.gms.j.l) aVar.b());
            } catch (InterruptedException | ExecutionException e) {
                throw new IOException(e);
            }
        }
        ar.a aVarG = g();
        if (!a(aVarG)) {
            return aVarG.f10258a;
        }
        final String strA = ah.a(this.e);
        try {
            String str = (String) com.google.android.gms.j.o.a((com.google.android.gms.j.l) this.g.e().b(p.c(), new com.google.android.gms.j.c(this, strA) { // from class: com.google.firebase.messaging.w

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final FirebaseMessaging f10337a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final String f10338b;

                {
                    this.f10337a = this;
                    this.f10338b = strA;
                }

                @Override // com.google.android.gms.j.c
                public Object then(com.google.android.gms.j.l lVar) {
                    return this.f10337a.a(this.f10338b, lVar);
                }
            }));
            f10185d.a(l(), strA, str, this.o.c());
            if (aVarG == null || !str.equals(aVarG.f10258a)) {
                b(str);
            }
            return str;
        } catch (InterruptedException | ExecutionException e2) {
            throw new IOException(e2);
        }
    }

    final /* synthetic */ void i() {
        if (b()) {
            j();
        }
    }

    static synchronized FirebaseMessaging getInstance(com.google.firebase.b bVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) bVar.a(FirebaseMessaging.class);
        com.google.android.gms.common.internal.q.a(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    FirebaseMessaging(com.google.firebase.b bVar, com.google.firebase.iid.a.a aVar, com.google.firebase.e.b<com.google.firebase.g.g> bVar2, com.google.firebase.e.b<com.google.firebase.d.c> bVar3, com.google.firebase.installations.d dVar, com.google.android.datatransport.g gVar, com.google.firebase.c.d dVar2, ah ahVar) {
        this(bVar, aVar, dVar, gVar, dVar2, ahVar, new aa(bVar, ahVar, bVar2, bVar3, dVar), p.d(), p.f());
    }

    FirebaseMessaging(com.google.firebase.b bVar, com.google.firebase.iid.a.a aVar, com.google.firebase.installations.d dVar, com.google.android.datatransport.g gVar, com.google.firebase.c.d dVar2, ah ahVar, aa aaVar, Executor executor, Executor executor2) {
        this.p = false;
        f10182a = gVar;
        this.e = bVar;
        this.f = aVar;
        this.g = dVar;
        this.k = new a(dVar2);
        Context contextA = bVar.a();
        this.h = contextA;
        q qVar = new q();
        this.q = qVar;
        this.o = ahVar;
        this.m = executor;
        this.i = aaVar;
        this.j = new al(executor);
        this.l = executor2;
        Context contextA2 = bVar.a();
        if (contextA2 instanceof Application) {
            ((Application) contextA2).registerActivityLifecycleCallbacks(qVar);
        } else {
            String strValueOf = String.valueOf(contextA2);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 125);
            sb.append("Context ");
            sb.append(strValueOf);
            sb.append(" was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
            Log.w("FirebaseMessaging", sb.toString());
        }
        if (aVar != null) {
            aVar.a(new a.InterfaceC0221a(this) { // from class: com.google.firebase.messaging.r

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final FirebaseMessaging f10331a;

                {
                    this.f10331a = this;
                }
            });
        }
        synchronized (FirebaseMessaging.class) {
            if (f10185d == null) {
                f10185d = new ar(contextA);
            }
        }
        executor2.execute(new Runnable(this) { // from class: com.google.firebase.messaging.s

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final FirebaseMessaging f10332a;

            {
                this.f10332a = this;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f10332a.i();
            }
        });
        com.google.android.gms.j.l<av> lVarA = av.a(this, dVar, ahVar, aaVar, contextA, p.b());
        this.n = lVarA;
        lVarA.a(p.a(), new com.google.android.gms.j.h(this) { // from class: com.google.firebase.messaging.t

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final FirebaseMessaging f10333a;

            {
                this.f10333a = this;
            }

            @Override // com.google.android.gms.j.h
            public void onSuccess(Object obj) {
                this.f10333a.a((av) obj);
            }
        });
    }
}
