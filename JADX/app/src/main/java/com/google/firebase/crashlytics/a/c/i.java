package com.google.firebase.crashlytics.a.c;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import com.google.firebase.crashlytics.a.c.n;
import com.google.firebase.crashlytics.a.d.b;
import com.google.firebase.crashlytics.a.e.ac;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final FilenameFilter f9685a = new FilenameFilter() { // from class: com.google.firebase.crashlytics.a.c.-$$Lambda$i$kfOdFm2YPu76MobmlEda8RL3gf4
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return i.a(file, str);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.gms.j.m<Boolean> f9686b = new com.google.android.gms.j.m<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.google.android.gms.j.m<Boolean> f9687c = new com.google.android.gms.j.m<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final com.google.android.gms.j.m<Void> f9688d = new com.google.android.gms.j.m<>();
    final AtomicBoolean e = new AtomicBoolean(false);
    private final Context f;
    private final p g;
    private final k h;
    private final ac i;
    private final h j;
    private final t k;
    private final com.google.firebase.crashlytics.a.g.b l;
    private final a m;
    private final b.a n;
    private final com.google.firebase.crashlytics.a.d.b o;
    private final com.google.firebase.crashlytics.a.a p;
    private final String q;
    private final com.google.firebase.crashlytics.a.a.a r;
    private final aa s;
    private n t;

    private static File[] b(File[] fileArr) {
        return fileArr == null ? new File[0] : fileArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(File file, String str) {
        return str.startsWith(".ae");
    }

    i(Context context, h hVar, t tVar, p pVar, com.google.firebase.crashlytics.a.g.b bVar, k kVar, a aVar, ac acVar, com.google.firebase.crashlytics.a.d.b bVar2, b.a aVar2, aa aaVar, com.google.firebase.crashlytics.a.a aVar3, com.google.firebase.crashlytics.a.a.a aVar4) {
        this.f = context;
        this.j = hVar;
        this.k = tVar;
        this.g = pVar;
        this.l = bVar;
        this.h = kVar;
        this.m = aVar;
        this.i = acVar;
        this.o = bVar2;
        this.n = aVar2;
        this.p = aVar3;
        this.q = aVar.g.a();
        this.r = aVar4;
        this.s = aaVar;
    }

    private Context g() {
        return this.f;
    }

    void a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, com.google.firebase.crashlytics.a.i.e eVar) {
        b();
        n nVar = new n(new n.a() { // from class: com.google.firebase.crashlytics.a.c.i.1
            @Override // com.google.firebase.crashlytics.a.c.n.a
            public void a(com.google.firebase.crashlytics.a.i.e eVar2, Thread thread, Throwable th) {
                i.this.a(eVar2, thread, th);
            }
        }, eVar, uncaughtExceptionHandler);
        this.t = nVar;
        Thread.setDefaultUncaughtExceptionHandler(nVar);
    }

    synchronized void a(final com.google.firebase.crashlytics.a.i.e eVar, final Thread thread, final Throwable th) {
        com.google.firebase.crashlytics.a.c.a().a("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ad.a(this.j.b(new Callable<com.google.android.gms.j.l<Void>>() { // from class: com.google.firebase.crashlytics.a.c.i.3
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public com.google.android.gms.j.l<Void> call() throws Exception {
                    long jB = i.b(jCurrentTimeMillis);
                    String strI = i.this.i();
                    if (strI != null) {
                        i.this.h.a();
                        i.this.s.a(th, thread, strI, jB);
                        i.this.c(jCurrentTimeMillis);
                        i.this.b(eVar);
                        i.this.j();
                        if (i.this.g.a()) {
                            final Executor executorA = i.this.j.a();
                            return eVar.b().a(executorA, (com.google.android.gms.j.k<com.google.firebase.crashlytics.a.i.a.a, TContinuationResult>) new com.google.android.gms.j.k<com.google.firebase.crashlytics.a.i.a.a, Void>() { // from class: com.google.firebase.crashlytics.a.c.i.3.1
                                @Override // com.google.android.gms.j.k
                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                public com.google.android.gms.j.l<Void> then(com.google.firebase.crashlytics.a.i.a.a aVar) throws Exception {
                                    if (aVar == null) {
                                        com.google.firebase.crashlytics.a.c.a().d("Received null app settings, cannot send reports at crash time.");
                                        return com.google.android.gms.j.o.a((Object) null);
                                    }
                                    return com.google.android.gms.j.o.a((com.google.android.gms.j.l<?>[]) new com.google.android.gms.j.l[]{i.this.l(), i.this.s.a(executorA)});
                                }
                            });
                        }
                        return com.google.android.gms.j.o.a((Object) null);
                    }
                    com.google.firebase.crashlytics.a.c.a().e("Tried to write a fatal exception while no session was open.");
                    return com.google.android.gms.j.o.a((Object) null);
                }
            }));
        } catch (Exception e) {
            com.google.firebase.crashlytics.a.c.a().e("Error handling uncaught exception", e);
        }
    }

    private com.google.android.gms.j.l<Boolean> h() {
        if (this.g.a()) {
            com.google.firebase.crashlytics.a.c.a().a("Automatic data collection is enabled. Allowing upload.");
            this.f9686b.b(false);
            return com.google.android.gms.j.o.a(true);
        }
        com.google.firebase.crashlytics.a.c.a().a("Automatic data collection is disabled.");
        com.google.firebase.crashlytics.a.c.a().b("Notifying that unsent reports are available.");
        this.f9686b.b(true);
        com.google.android.gms.j.l<TContinuationResult> lVarA = this.g.b().a((com.google.android.gms.j.k<Void, TContinuationResult>) new com.google.android.gms.j.k<Void, Boolean>() { // from class: com.google.firebase.crashlytics.a.c.i.4
            @Override // com.google.android.gms.j.k
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.google.android.gms.j.l<Boolean> then(Void r1) throws Exception {
                return com.google.android.gms.j.o.a(true);
            }
        });
        com.google.firebase.crashlytics.a.c.a().a("Waiting for send/deleteUnsentReports to be called.");
        return ad.a(lVarA, this.f9687c.a());
    }

    boolean a() {
        if (!this.h.b()) {
            String strI = i();
            return strI != null && this.p.a(strI);
        }
        com.google.firebase.crashlytics.a.c.a().b("Found previous crash marker.");
        this.h.c();
        Boolean bool = Boolean.TRUE;
        return true;
    }

    com.google.android.gms.j.l<Void> a(com.google.android.gms.j.l<com.google.firebase.crashlytics.a.i.a.a> lVar) {
        if (!this.s.b()) {
            com.google.firebase.crashlytics.a.c.a().b("No crash reports are available to be sent.");
            this.f9686b.b(false);
            return com.google.android.gms.j.o.a((Object) null);
        }
        com.google.firebase.crashlytics.a.c.a().b("Crash reports are available to be sent.");
        return h().a(new AnonymousClass5(lVar));
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.c.i$5, reason: invalid class name */
    class AnonymousClass5 implements com.google.android.gms.j.k<Boolean, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.gms.j.l f9699a;

        AnonymousClass5(com.google.android.gms.j.l lVar) {
            this.f9699a = lVar;
        }

        @Override // com.google.android.gms.j.k
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.gms.j.l<Void> then(final Boolean bool) throws Exception {
            return i.this.j.b(new Callable<com.google.android.gms.j.l<Void>>() { // from class: com.google.firebase.crashlytics.a.c.i.5.1
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public com.google.android.gms.j.l<Void> call() throws Exception {
                    if (!bool.booleanValue()) {
                        com.google.firebase.crashlytics.a.c.a().b("Deleting cached crash reports...");
                        i.c(i.this.c());
                        i.this.s.c();
                        i.this.f9688d.b((Void) null);
                        return com.google.android.gms.j.o.a((Object) null);
                    }
                    com.google.firebase.crashlytics.a.c.a().a("Sending cached crash reports...");
                    i.this.g.a(bool.booleanValue());
                    final Executor executorA = i.this.j.a();
                    return AnonymousClass5.this.f9699a.a(executorA, new com.google.android.gms.j.k<com.google.firebase.crashlytics.a.i.a.a, Void>() { // from class: com.google.firebase.crashlytics.a.c.i.5.1.1
                        @Override // com.google.android.gms.j.k
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public com.google.android.gms.j.l<Void> then(com.google.firebase.crashlytics.a.i.a.a aVar) throws Exception {
                            if (aVar != null) {
                                i.this.l();
                                i.this.s.a(executorA);
                                i.this.f9688d.b((Void) null);
                                return com.google.android.gms.j.o.a((Object) null);
                            }
                            com.google.firebase.crashlytics.a.c.a().d("Received null app settings at app startup. Cannot send cached reports");
                            return com.google.android.gms.j.o.a((Object) null);
                        }
                    });
                }
            });
        }
    }

    void a(final long j, final String str) {
        this.j.a(new Callable<Void>() { // from class: com.google.firebase.crashlytics.a.c.i.6
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() throws Exception {
                if (i.this.d()) {
                    return null;
                }
                i.this.o.a(j, str);
                return null;
            }
        });
    }

    void a(final Thread thread, final Throwable th) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.j.a(new Runnable() { // from class: com.google.firebase.crashlytics.a.c.i.7
            @Override // java.lang.Runnable
            public void run() {
                if (i.this.d()) {
                    return;
                }
                long jB = i.b(jCurrentTimeMillis);
                String strI = i.this.i();
                if (strI != null) {
                    i.this.s.b(th, thread, strI, jB);
                } else {
                    com.google.firebase.crashlytics.a.c.a().d("Tried to write a non-fatal exception while no session was open.");
                }
            }
        });
    }

    void a(String str, String str2) {
        try {
            this.i.a(str, str2);
            a(this.i.a(), false);
        } catch (IllegalArgumentException e) {
            Context context = this.f;
            if (context != null && g.g(context)) {
                throw e;
            }
            com.google.firebase.crashlytics.a.c.a().e("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    private void a(final Map<String, String> map, final boolean z) {
        this.j.a(new Callable<Void>() { // from class: com.google.firebase.crashlytics.a.c.i.8
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() throws Exception {
                new x(i.this.e()).a(i.this.i(), map, z);
                return null;
            }
        });
    }

    void b() {
        this.j.a(new Callable<Void>() { // from class: com.google.firebase.crashlytics.a.c.i.9
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() throws Exception {
                i.this.j();
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String i() {
        List<String> listA = this.s.a();
        if (listA.isEmpty()) {
            return null;
        }
        return listA.get(0);
    }

    boolean a(com.google.firebase.crashlytics.a.i.e eVar) {
        this.j.b();
        if (d()) {
            com.google.firebase.crashlytics.a.c.a().d("Skipping session finalization because a crash has already occurred.");
            Boolean bool = Boolean.FALSE;
            return false;
        }
        com.google.firebase.crashlytics.a.c.a().b("Finalizing previously open sessions.");
        try {
            a(true, eVar);
            com.google.firebase.crashlytics.a.c.a().b("Closed all previously open sessions.");
            return true;
        } catch (Exception e) {
            com.google.firebase.crashlytics.a.c.a().e("Unable to finalize previously open sessions.", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        long jK = k();
        String string = new f(this.k).toString();
        com.google.firebase.crashlytics.a.c.a().a("Opening a new session with ID " + string);
        this.p.a(string, String.format(Locale.US, "Crashlytics Android SDK/%s", j.a()), jK, com.google.firebase.crashlytics.a.e.ac.a(a(this.k, this.m, this.q), a(g()), b(g())));
        this.o.a(string);
        this.s.a(string, jK);
    }

    void b(com.google.firebase.crashlytics.a.i.e eVar) {
        a(false, eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(boolean z, com.google.firebase.crashlytics.a.i.e eVar) {
        List<String> listA = this.s.a();
        if (listA.size() <= z) {
            com.google.firebase.crashlytics.a.c.a().b("No open sessions to be closed.");
            return;
        }
        String str = listA.get(z ? 1 : 0);
        if (eVar.a().b().f10038b) {
            b(str);
        }
        if (this.p.a(str)) {
            a(str);
            this.p.b(str);
        }
        this.s.a(k(), z != 0 ? listA.get(0) : null);
    }

    File[] c() {
        return a(f9685a);
    }

    private File[] a(FilenameFilter filenameFilter) {
        return a(e(), filenameFilter);
    }

    private static File[] a(File file, FilenameFilter filenameFilter) {
        return b(file.listFiles(filenameFilter));
    }

    private void a(String str) {
        com.google.firebase.crashlytics.a.c.a().b("Finalizing native report for session " + str);
        com.google.firebase.crashlytics.a.d dVarC = this.p.c(str);
        File fileA = dVarC.a();
        if (fileA == null || !fileA.exists()) {
            com.google.firebase.crashlytics.a.c.a().d("No minidump data found for session " + str);
            return;
        }
        long jLastModified = fileA.lastModified();
        com.google.firebase.crashlytics.a.d.b bVar = new com.google.firebase.crashlytics.a.d.b(this.f, this.n, str);
        File file = new File(f(), str);
        if (!file.mkdirs()) {
            com.google.firebase.crashlytics.a.c.a().d("Couldn't create directory to store native session files, aborting.");
            return;
        }
        c(jLastModified);
        List<y> listA = a(dVarC, str, e(), bVar.a());
        z.a(file, listA);
        this.s.a(str, listA);
        bVar.c();
    }

    private static long k() {
        return b(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long b(long j) {
        return j / 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(long j) {
        try {
            new File(e(), ".ae" + j).createNewFile();
        } catch (IOException e) {
            com.google.firebase.crashlytics.a.c.a().d("Could not create app exception marker file.", e);
        }
    }

    private static ac.a a(t tVar, a aVar, String str) {
        return ac.a.a(tVar.c(), aVar.e, aVar.f, tVar.a(), q.a(aVar.f9646c).a(), str);
    }

    private static ac.c a(Context context) {
        return ac.c.a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, g.e(context));
    }

    private static ac.b b(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ac.b.a(g.a(), Build.MODEL, Runtime.getRuntime().availableProcessors(), g.b(), ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()), g.d(context), g.f(context), Build.MANUFACTURER, Build.PRODUCT);
    }

    boolean d() {
        n nVar = this.t;
        return nVar != null && nVar.a();
    }

    File e() {
        return this.l.a();
    }

    File f() {
        return new File(e(), "native-sessions");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.gms.j.l<Void> l() {
        ArrayList arrayList = new ArrayList();
        for (File file : c()) {
            try {
                arrayList.add(d(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                com.google.firebase.crashlytics.a.c.a().d("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return com.google.android.gms.j.o.a((Collection<? extends com.google.android.gms.j.l<?>>) arrayList);
    }

    private com.google.android.gms.j.l<Void> d(final long j) {
        if (m()) {
            com.google.firebase.crashlytics.a.c.a().d("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return com.google.android.gms.j.o.a((Object) null);
        }
        com.google.firebase.crashlytics.a.c.a().a("Logging app exception event to Firebase Analytics");
        return com.google.android.gms.j.o.a(new ScheduledThreadPoolExecutor(1), new Callable<Void>() { // from class: com.google.firebase.crashlytics.a.c.i.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() throws Exception {
                Bundle bundle = new Bundle();
                bundle.putInt("fatal", 1);
                bundle.putLong("timestamp", j);
                i.this.r.logEvent("_ae", bundle);
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(File[] fileArr) {
        if (fileArr == null) {
            return;
        }
        for (File file : fileArr) {
            file.delete();
        }
    }

    private static boolean m() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    static List<y> a(com.google.firebase.crashlytics.a.d dVar, String str, File file, byte[] bArr) {
        x xVar = new x(file);
        File fileB = xVar.b(str);
        File fileC = xVar.c(str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e("logs_file", "logs", bArr));
        arrayList.add(new s("crash_meta_file", "metadata", dVar.b()));
        arrayList.add(new s("session_meta_file", "session", dVar.c()));
        arrayList.add(new s("app_meta_file", "app", dVar.d()));
        arrayList.add(new s("device_meta_file", "device", dVar.e()));
        arrayList.add(new s("os_meta_file", "os", dVar.f()));
        arrayList.add(new s("minidump_file", "minidump", dVar.a()));
        arrayList.add(new s("user_meta_file", "user", fileB));
        arrayList.add(new s("keys_file", "keys", fileC));
        return arrayList;
    }

    private void b(String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 1);
            if (historicalProcessExitReasons.size() != 0) {
                com.google.firebase.crashlytics.a.d.b bVar = new com.google.firebase.crashlytics.a.d.b(this.f, this.n, str);
                ac acVar = new ac();
                acVar.a(new x(e()).a(str));
                this.s.a(str, historicalProcessExitReasons.get(0), bVar, acVar);
                return;
            }
            return;
        }
        com.google.firebase.crashlytics.a.c.a().b("ANR feature enabled, but device is API " + Build.VERSION.SDK_INT);
    }
}
