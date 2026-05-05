package androidx.lifecycle;

import androidx.lifecycle.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Object f2645b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f2646a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile Object f2648d;
    private androidx.a.a.b.b<x<? super T>, LiveData<T>.b> e;
    private boolean f;
    private volatile Object g;
    private int h;
    private boolean i;
    private boolean j;
    private final Runnable k;

    protected void c() {
    }

    protected void d() {
    }

    public LiveData(T t) {
        this.f2646a = new Object();
        this.e = new androidx.a.a.b.b<>();
        this.f2647c = 0;
        this.f2648d = f2645b;
        this.k = new Runnable() { // from class: androidx.lifecycle.LiveData.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                Object obj;
                synchronized (LiveData.this.f2646a) {
                    obj = LiveData.this.f2648d;
                    LiveData.this.f2648d = LiveData.f2645b;
                }
                LiveData.this.b(obj);
            }
        };
        this.g = t;
        this.h = 0;
    }

    public LiveData() {
        this.f2646a = new Object();
        this.e = new androidx.a.a.b.b<>();
        this.f2647c = 0;
        Object obj = f2645b;
        this.f2648d = obj;
        this.k = new Runnable() { // from class: androidx.lifecycle.LiveData.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                Object obj2;
                synchronized (LiveData.this.f2646a) {
                    obj2 = LiveData.this.f2648d;
                    LiveData.this.f2648d = LiveData.f2645b;
                }
                LiveData.this.b(obj2);
            }
        };
        this.g = obj;
        this.h = -1;
    }

    private void b(LiveData<T>.b bVar) {
        if (bVar.f2654d) {
            if (!bVar.a()) {
                bVar.a(false);
                return;
            }
            int i = bVar.e;
            int i2 = this.h;
            if (i >= i2) {
                return;
            }
            bVar.e = i2;
            bVar.f2653c.onChanged((Object) this.g);
        }
    }

    void a(LiveData<T>.b bVar) {
        if (this.i) {
            this.j = true;
            return;
        }
        this.i = true;
        do {
            this.j = false;
            if (bVar != null) {
                b((b) bVar);
                bVar = null;
            } else {
                androidx.a.a.b.b<x<? super T>, LiveData<T>.b>.d dVarC = this.e.c();
                while (dVarC.hasNext()) {
                    b((b) dVarC.next().getValue());
                    if (this.j) {
                        break;
                    }
                }
            }
        } while (this.j);
        this.i = false;
    }

    public void a(p pVar, x<? super T> xVar) {
        a("observe");
        if (pVar.getLifecycle().a() == i.b.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(pVar, xVar);
        LiveData<T>.b bVarA = this.e.a(xVar, lifecycleBoundObserver);
        if (bVarA != null && !bVarA.a(pVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (bVarA != null) {
            return;
        }
        pVar.getLifecycle().a(lifecycleBoundObserver);
    }

    public void a(x<? super T> xVar) {
        a("observeForever");
        a aVar = new a(xVar);
        LiveData<T>.b bVarA = this.e.a(xVar, aVar);
        if (bVarA instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (bVarA != null) {
            return;
        }
        aVar.a(true);
    }

    public void b(x<? super T> xVar) {
        a("removeObserver");
        LiveData<T>.b bVarB = this.e.b(xVar);
        if (bVarB == null) {
            return;
        }
        bVarB.b();
        bVarB.a(false);
    }

    protected void a(T t) {
        boolean z;
        synchronized (this.f2646a) {
            z = this.f2648d == f2645b;
            this.f2648d = t;
        }
        if (z) {
            androidx.a.a.a.a.a().b(this.k);
        }
    }

    protected void b(T t) {
        a("setValue");
        this.h++;
        this.g = t;
        a((b) null);
    }

    public T a() {
        T t = (T) this.g;
        if (t != f2645b) {
            return t;
        }
        return null;
    }

    int b() {
        return this.h;
    }

    public boolean e() {
        return this.f2647c > 0;
    }

    void a(int i) {
        int i2 = this.f2647c;
        this.f2647c = i + i2;
        if (this.f) {
            return;
        }
        this.f = true;
        while (true) {
            try {
                int i3 = this.f2647c;
                if (i2 == i3) {
                    return;
                }
                boolean z = i2 == 0 && i3 > 0;
                boolean z2 = i2 > 0 && i3 == 0;
                if (z) {
                    c();
                } else if (z2) {
                    d();
                }
                i2 = i3;
            } finally {
                this.f = false;
            }
        }
    }

    class LifecycleBoundObserver extends LiveData<T>.b implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p f2650a;

        LifecycleBoundObserver(p pVar, x<? super T> xVar) {
            super(xVar);
            this.f2650a = pVar;
        }

        @Override // androidx.lifecycle.LiveData.b
        boolean a() {
            return this.f2650a.getLifecycle().a().a(i.b.STARTED);
        }

        @Override // androidx.lifecycle.m
        public void a(p pVar, i.a aVar) {
            i.b bVarA = this.f2650a.getLifecycle().a();
            if (bVarA == i.b.DESTROYED) {
                LiveData.this.b((x) this.f2653c);
                return;
            }
            i.b bVar = null;
            while (bVar != bVarA) {
                a(a());
                bVar = bVarA;
                bVarA = this.f2650a.getLifecycle().a();
            }
        }

        @Override // androidx.lifecycle.LiveData.b
        boolean a(p pVar) {
            return this.f2650a == pVar;
        }

        @Override // androidx.lifecycle.LiveData.b
        void b() {
            this.f2650a.getLifecycle().b(this);
        }
    }

    private abstract class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final x<? super T> f2653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f2654d;
        int e = -1;

        abstract boolean a();

        boolean a(p pVar) {
            return false;
        }

        void b() {
        }

        b(x<? super T> xVar) {
            this.f2653c = xVar;
        }

        void a(boolean z) {
            if (z == this.f2654d) {
                return;
            }
            this.f2654d = z;
            LiveData.this.a(z ? 1 : -1);
            if (this.f2654d) {
                LiveData.this.a(this);
            }
        }
    }

    private class a extends LiveData<T>.b {
        @Override // androidx.lifecycle.LiveData.b
        boolean a() {
            return true;
        }

        a(x<? super T> xVar) {
            super(xVar);
        }
    }

    static void a(String str) {
        if (androidx.a.a.a.a.a().c()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }
}
