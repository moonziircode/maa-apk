package com.google.firebase;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.c.k;
import com.google.android.gms.common.api.internal.c;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.common.util.m;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.g;
import com.google.firebase.components.n;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f9562d;
    private final String e;
    private final com.google.firebase.d f;
    private final g g;
    private final n<com.google.firebase.f.a> j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f9560b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Executor f9561c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Map<String, b> f9559a = new androidx.b.a();
    private final AtomicBoolean h = new AtomicBoolean(false);
    private final AtomicBoolean i = new AtomicBoolean();
    private final List<a> k = new CopyOnWriteArrayList();
    private final List<Object> l = new CopyOnWriteArrayList();

    public interface a {
        void a(boolean z);
    }

    public Context a() {
        i();
        return this.f9562d;
    }

    public String b() {
        i();
        return this.e;
    }

    public com.google.firebase.d c() {
        i();
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.e.equals(((b) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.e.hashCode();
    }

    public String toString() {
        return p.a(this).a("name", this.e).a("options", this.f).toString();
    }

    public static b d() {
        b bVar;
        synchronized (f9560b) {
            bVar = f9559a.get("[DEFAULT]");
            if (bVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + com.google.android.gms.common.util.n.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return bVar;
    }

    public static b a(Context context) {
        synchronized (f9560b) {
            if (f9559a.containsKey("[DEFAULT]")) {
                return d();
            }
            com.google.firebase.d dVarA = com.google.firebase.d.a(context);
            if (dVarA == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return a(context, dVarA);
        }
    }

    public static b a(Context context, com.google.firebase.d dVar) {
        return a(context, dVar, "[DEFAULT]");
    }

    public static b a(Context context, com.google.firebase.d dVar, String str) {
        b bVar;
        C0197b.b(context);
        String strA = a(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f9560b) {
            Map<String, b> map = f9559a;
            q.a(!map.containsKey(strA), "FirebaseApp name " + strA + " already exists!");
            q.a(context, "Application context cannot be null.");
            bVar = new b(context, strA, dVar);
            map.put(strA, bVar);
        }
        bVar.j();
        return bVar;
    }

    public <T> T a(Class<T> cls) {
        i();
        return (T) this.g.a(cls);
    }

    public boolean e() {
        i();
        return this.j.get().a();
    }

    protected b(final Context context, String str, com.google.firebase.d dVar) {
        this.f9562d = (Context) q.a(context);
        this.e = q.a(str);
        this.f = (com.google.firebase.d) q.a(dVar);
        this.g = g.a(f9561c).a(com.google.firebase.components.d.a(context, ComponentDiscoveryService.class).b()).a(new FirebaseCommonRegistrar()).a(com.google.firebase.components.b.a(context, Context.class, new Class[0])).a(com.google.firebase.components.b.a(this, b.class, new Class[0])).a(com.google.firebase.components.b.a(dVar, com.google.firebase.d.class, new Class[0])).a();
        this.j = new n<>(new com.google.firebase.e.b() { // from class: com.google.firebase.-$$Lambda$b$pukG4svP_EQOYGx0wVEr-Je1w1s
            @Override // com.google.firebase.e.b
            public final Object get() {
                return this.f$0.b(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.firebase.f.a b(Context context) {
        return new com.google.firebase.f.a(context, g(), (com.google.firebase.c.c) this.g.a(com.google.firebase.c.c.class));
    }

    private void i() {
        q.a(!this.i.get(), "FirebaseApp was deleted");
    }

    public boolean f() {
        return "[DEFAULT]".equals(b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator<a> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().a(z);
        }
    }

    public String g() {
        return com.google.android.gms.common.util.c.a(b().getBytes(Charset.defaultCharset())) + "+" + com.google.android.gms.common.util.c.a(c().b().getBytes(Charset.defaultCharset()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (!k.a(this.f9562d)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + b());
            d.b(this.f9562d);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + b());
        this.g.a(f());
    }

    private static String a(String str) {
        return str.trim();
    }

    private static class d extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static AtomicReference<d> f9565a = new AtomicReference<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f9566b;

        public d(Context context) {
            this.f9566b = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (f9565a.get() == null) {
                d dVar = new d(context);
                if (f9565a.compareAndSet(null, dVar)) {
                    context.registerReceiver(dVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (b.f9560b) {
                Iterator<b> it = b.f9559a.values().iterator();
                while (it.hasNext()) {
                    it.next().j();
                }
            }
            a();
        }

        public void a() {
            this.f9566b.unregisterReceiver(this);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.b$b, reason: collision with other inner class name */
    private static class C0197b implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static AtomicReference<C0197b> f9563a = new AtomicReference<>();

        private C0197b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (m.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f9563a.get() == null) {
                    C0197b c0197b = new C0197b();
                    if (f9563a.compareAndSet(null, c0197b)) {
                        com.google.android.gms.common.api.internal.c.a(application);
                        com.google.android.gms.common.api.internal.c.a().a(c0197b);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.c.a
        public void a(boolean z) {
            synchronized (b.f9560b) {
                for (b bVar : new ArrayList(b.f9559a.values())) {
                    if (bVar.h.get()) {
                        bVar.a(z);
                    }
                }
            }
        }
    }

    private static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Handler f9564a = new Handler(Looper.getMainLooper());

        private c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            f9564a.post(runnable);
        }
    }
}
