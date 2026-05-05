package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.j.l;
import com.google.android.gms.j.m;
import com.google.android.gms.j.o;
import com.google.firebase.installations.c.d;
import com.google.firebase.installations.c.f;
import com.google.firebase.installations.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class c implements d {
    private static final Object m = new Object();
    private static final ThreadFactory n = new ThreadFactory() { // from class: com.google.firebase.installations.c.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f10135a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f10135a.getAndIncrement())));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.b f10131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.installations.c.c f10132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.installations.b.c f10133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f10134d;
    private final com.google.firebase.installations.b.b e;
    private final i f;
    private final Object g;
    private final ExecutorService h;
    private final ExecutorService i;
    private String j;
    private Set<com.google.firebase.installations.a.a> k;
    private final List<j> l;

    c(com.google.firebase.b bVar, com.google.firebase.e.b<com.google.firebase.g.g> bVar2, com.google.firebase.e.b<com.google.firebase.d.c> bVar3) {
        this(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), n), bVar, new com.google.firebase.installations.c.c(bVar.a(), bVar2, bVar3), new com.google.firebase.installations.b.c(bVar), k.a(), new com.google.firebase.installations.b.b(bVar), new i());
    }

    c(ExecutorService executorService, com.google.firebase.b bVar, com.google.firebase.installations.c.c cVar, com.google.firebase.installations.b.c cVar2, k kVar, com.google.firebase.installations.b.b bVar2, i iVar) {
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.f10131a = bVar;
        this.f10132b = cVar;
        this.f10133c = cVar2;
        this.f10134d = kVar;
        this.e = bVar2;
        this.f = iVar;
        this.h = executorService;
        this.i = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), n);
    }

    private void f() {
        q.a(c(), (Object) "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        q.a(a(), (Object) "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        q.a(d(), (Object) "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        q.b(k.a(c()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        q.b(k.b(d()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    String a() {
        return this.f10131a.c().d();
    }

    public static c b() {
        return a(com.google.firebase.b.d());
    }

    public static c a(com.google.firebase.b bVar) {
        q.b(bVar != null, "Null is not a valid value of FirebaseApp.");
        return (c) bVar.a(d.class);
    }

    String c() {
        return this.f10131a.c().b();
    }

    String d() {
        return this.f10131a.c().a();
    }

    @Override // com.google.firebase.installations.d
    public l<String> e() {
        f();
        String strI = i();
        if (strI != null) {
            return o.a(strI);
        }
        l<String> lVarG = g();
        this.h.execute(new Runnable() { // from class: com.google.firebase.installations.-$$Lambda$c$oVpVYufsp7CJKmF-dlZf7qZbNH8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.l();
            }
        });
        return lVarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        e(false);
    }

    @Override // com.google.firebase.installations.d
    public l<h> a(final boolean z) {
        f();
        l<h> lVarH = h();
        this.h.execute(new Runnable() { // from class: com.google.firebase.installations.-$$Lambda$c$fTQ4fMeHAeTxja_G6TEMRCajZLM
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e(z);
            }
        });
        return lVarH;
    }

    private l<String> g() {
        m mVar = new m();
        a(new g(mVar));
        return mVar.a();
    }

    private l<h> h() {
        m mVar = new m();
        a(new f(this.f10134d, mVar));
        return mVar.a();
    }

    private void a(j jVar) {
        synchronized (this.g) {
            this.l.add(jVar);
        }
    }

    private void a(com.google.firebase.installations.b.d dVar) {
        synchronized (this.g) {
            Iterator<j> it = this.l.iterator();
            while (it.hasNext()) {
                if (it.next().a(dVar)) {
                    it.remove();
                }
            }
        }
    }

    private void a(Exception exc) {
        synchronized (this.g) {
            Iterator<j> it = this.l.iterator();
            while (it.hasNext()) {
                if (it.next().a(exc)) {
                    it.remove();
                }
            }
        }
    }

    private synchronized void a(String str) {
        this.j = str;
    }

    private synchronized String i() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void e(final boolean z) {
        com.google.firebase.installations.b.d dVarJ = j();
        if (z) {
            dVarJ = dVarJ.o();
        }
        a(dVarJ);
        this.i.execute(new Runnable() { // from class: com.google.firebase.installations.-$$Lambda$c$MWngo5N_TTBg09GElHQYS24s4js
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void d(boolean z) {
        com.google.firebase.installations.b.d dVarD;
        com.google.firebase.installations.b.d dVarK = k();
        try {
            if (dVarK.j() || dVarK.k()) {
                dVarD = d(dVarK);
            } else {
                if (!z && !this.f10134d.a(dVarK)) {
                    return;
                }
                dVarD = e(dVarK);
            }
            b(dVarD);
            a(dVarK, dVarD);
            if (dVarD.i()) {
                a(dVarD.a());
            }
            if (dVarD.j()) {
                a(new e(e.a.BAD_CONFIG));
            } else if (dVarD.l()) {
                a(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                a(dVarD);
            }
        } catch (e e) {
            a(e);
        }
    }

    private synchronized void a(com.google.firebase.installations.b.d dVar, com.google.firebase.installations.b.d dVar2) {
        if (this.k.size() != 0 && !dVar.a().equals(dVar2.a())) {
            Iterator<com.google.firebase.installations.a.a> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().a(dVar2.a());
            }
        }
    }

    private void b(com.google.firebase.installations.b.d dVar) {
        synchronized (m) {
            b bVarA = b.a(this.f10131a.a(), "generatefid.lock");
            try {
                this.f10133c.a(dVar);
            } finally {
                if (bVarA != null) {
                    bVarA.a();
                }
            }
        }
    }

    private com.google.firebase.installations.b.d j() {
        com.google.firebase.installations.b.d dVarA;
        synchronized (m) {
            b bVarA = b.a(this.f10131a.a(), "generatefid.lock");
            try {
                dVarA = this.f10133c.a();
                if (dVarA.l()) {
                    dVarA = this.f10133c.a(dVarA.a(c(dVarA)));
                }
            } finally {
                if (bVarA != null) {
                    bVarA.a();
                }
            }
        }
        return dVarA;
    }

    private String c(com.google.firebase.installations.b.d dVar) {
        if ((!this.f10131a.b().equals("CHIME_ANDROID_SDK") && !this.f10131a.f()) || !dVar.m()) {
            return this.f.a();
        }
        String strB = this.e.b();
        return TextUtils.isEmpty(strB) ? this.f.a() : strB;
    }

    private com.google.firebase.installations.b.d d(com.google.firebase.installations.b.d dVar) throws e {
        com.google.firebase.installations.c.d dVarA = this.f10132b.a(d(), dVar.a(), a(), c(), (dVar.a() == null || dVar.a().length() != 11) ? null : this.e.a());
        int i = AnonymousClass2.f10136a[dVarA.e().ordinal()];
        if (i == 1) {
            return dVar.a(dVarA.b(), dVarA.c(), this.f10134d.b(), dVarA.d().a(), dVarA.d().b());
        }
        if (i == 2) {
            return dVar.b("BAD CONFIG");
        }
        throw new e("Firebase Installations Service is unavailable. Please try again later.", e.a.UNAVAILABLE);
    }

    private com.google.firebase.installations.b.d e(com.google.firebase.installations.b.d dVar) throws e {
        com.google.firebase.installations.c.f fVarA = this.f10132b.a(d(), dVar.a(), a(), dVar.d());
        int i = AnonymousClass2.f10137b[fVarA.c().ordinal()];
        if (i == 1) {
            return dVar.a(fVarA.a(), fVarA.b(), this.f10134d.b());
        }
        if (i == 2) {
            return dVar.b("BAD CONFIG");
        }
        if (i == 3) {
            a((String) null);
            return dVar.n();
        }
        throw new e("Firebase Installations Service is unavailable. Please try again later.", e.a.UNAVAILABLE);
    }

    /* JADX INFO: renamed from: com.google.firebase.installations.c$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f10137b;

        static {
            int[] iArr = new int[f.b.values().length];
            f10137b = iArr;
            try {
                iArr[f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10137b[f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10137b[f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[d.b.values().length];
            f10136a = iArr2;
            try {
                iArr2[d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10136a[d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private com.google.firebase.installations.b.d k() {
        com.google.firebase.installations.b.d dVarA;
        synchronized (m) {
            b bVarA = b.a(this.f10131a.a(), "generatefid.lock");
            try {
                dVarA = this.f10133c.a();
            } finally {
                if (bVarA != null) {
                    bVarA.a();
                }
            }
        }
        return dVarA;
    }
}
