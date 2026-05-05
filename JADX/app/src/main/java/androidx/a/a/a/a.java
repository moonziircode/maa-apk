package androidx.a.a.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f77a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f78d = new Executor() { // from class: androidx.a.a.a.a.1
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.a().b(runnable);
        }
    };
    private static final Executor e = new Executor() { // from class: androidx.a.a.a.a.2
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.a().a(runnable);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f79b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f80c;

    private a() {
        b bVar = new b();
        this.f80c = bVar;
        this.f79b = bVar;
    }

    public static a a() {
        if (f77a != null) {
            return f77a;
        }
        synchronized (a.class) {
            if (f77a == null) {
                f77a = new a();
            }
        }
        return f77a;
    }

    @Override // androidx.a.a.a.c
    public void a(Runnable runnable) {
        this.f79b.a(runnable);
    }

    @Override // androidx.a.a.a.c
    public void b(Runnable runnable) {
        this.f79b.b(runnable);
    }

    public static Executor b() {
        return e;
    }

    @Override // androidx.a.a.a.c
    public boolean c() {
        return this.f79b.c();
    }
}
