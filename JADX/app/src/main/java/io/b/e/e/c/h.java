package io.b.e.e.c;

import io.b.j;

/* JADX INFO: loaded from: classes2.dex */
public final class h<T> extends io.b.e.e.c.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.b.j f17177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f17178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f17179d;

    public h(io.b.h<T> hVar, io.b.j jVar, boolean z, int i) {
        super(hVar);
        this.f17177b = jVar;
        this.f17178c = z;
        this.f17179d = i;
    }

    @Override // io.b.g
    protected void b(io.b.i<? super T> iVar) {
        io.b.j jVar = this.f17177b;
        if (jVar instanceof io.b.e.g.k) {
            this.f17134a.a(iVar);
        } else {
            this.f17134a.a(new a(iVar, jVar.a(), this.f17178c, this.f17179d));
        }
    }

    static final class a<T> extends io.b.e.d.a<T> implements io.b.i<T>, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.b.i<? super T> f17180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final j.b f17181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f17182c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f17183d;
        io.b.e.c.e<T> e;
        io.b.b.b f;
        Throwable g;
        volatile boolean h;
        volatile boolean i;
        int j;
        boolean k;

        a(io.b.i<? super T> iVar, j.b bVar, boolean z, int i) {
            this.f17180a = iVar;
            this.f17181b = bVar;
            this.f17182c = z;
            this.f17183d = i;
        }

        @Override // io.b.i
        public void a(io.b.b.b bVar) {
            if (io.b.e.a.b.a(this.f, bVar)) {
                this.f = bVar;
                if (bVar instanceof io.b.e.c.a) {
                    io.b.e.c.a aVar = (io.b.e.c.a) bVar;
                    int iA = aVar.a(7);
                    if (iA == 1) {
                        this.j = iA;
                        this.e = aVar;
                        this.h = true;
                        this.f17180a.a(this);
                        e();
                        return;
                    }
                    if (iA == 2) {
                        this.j = iA;
                        this.e = aVar;
                        this.f17180a.a(this);
                        return;
                    }
                }
                this.e = new io.b.e.f.b(this.f17183d);
                this.f17180a.a(this);
            }
        }

        @Override // io.b.i
        public void a_(T t) {
            if (this.h) {
                return;
            }
            if (this.j != 2) {
                this.e.a(t);
            }
            e();
        }

        @Override // io.b.i
        public void a(Throwable th) {
            if (this.h) {
                io.b.g.a.a(th);
                return;
            }
            this.g = th;
            this.h = true;
            e();
        }

        @Override // io.b.i
        public void U_() {
            if (this.h) {
                return;
            }
            this.h = true;
            e();
        }

        @Override // io.b.b.b
        public void a() {
            if (this.i) {
                return;
            }
            this.i = true;
            this.f.a();
            this.f17181b.a();
            if (getAndIncrement() == 0) {
                this.e.d();
            }
        }

        void e() {
            if (getAndIncrement() == 0) {
                this.f17181b.a(this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        
            r3 = addAndGet(-r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        
            if (r3 != 0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void f() {
            /*
                r7 = this;
                io.b.e.c.e<T> r0 = r7.e
                io.b.i<? super T> r1 = r7.f17180a
                r2 = 1
                r3 = 1
            L6:
                boolean r4 = r7.h
                boolean r5 = r0.c()
                boolean r4 = r7.a(r4, r5, r1)
                if (r4 == 0) goto L13
                return
            L13:
                boolean r4 = r7.h
                java.lang.Object r5 = r0.b()     // Catch: java.lang.Throwable -> L33
                if (r5 != 0) goto L1d
                r6 = 1
                goto L1e
            L1d:
                r6 = 0
            L1e:
                boolean r4 = r7.a(r4, r6, r1)
                if (r4 == 0) goto L25
                return
            L25:
                if (r6 == 0) goto L2f
                int r3 = -r3
                int r3 = r7.addAndGet(r3)
                if (r3 != 0) goto L6
                return
            L2f:
                r1.a_(r5)
                goto L13
            L33:
                r2 = move-exception
                io.b.c.b.b(r2)
                io.b.b.b r3 = r7.f
                r3.a()
                r0.d()
                r1.a(r2)
                io.b.j$b r0 = r7.f17181b
                r0.a()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.b.e.e.c.h.a.f():void");
        }

        void g() {
            int iAddAndGet = 1;
            while (!this.i) {
                boolean z = this.h;
                Throwable th = this.g;
                if (!this.f17182c && z && th != null) {
                    this.f17180a.a(th);
                    this.f17181b.a();
                    return;
                }
                this.f17180a.a_(null);
                if (z) {
                    Throwable th2 = this.g;
                    if (th2 != null) {
                        this.f17180a.a(th2);
                    } else {
                        this.f17180a.U_();
                    }
                    this.f17181b.a();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.k) {
                g();
            } else {
                f();
            }
        }

        boolean a(boolean z, boolean z2, io.b.i<? super T> iVar) {
            if (this.i) {
                this.e.d();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.g;
            if (this.f17182c) {
                if (!z2) {
                    return false;
                }
                if (th != null) {
                    iVar.a(th);
                } else {
                    iVar.U_();
                }
                this.f17181b.a();
                return true;
            }
            if (th != null) {
                this.e.d();
                iVar.a(th);
                this.f17181b.a();
                return true;
            }
            if (!z2) {
                return false;
            }
            iVar.U_();
            this.f17181b.a();
            return true;
        }

        @Override // io.b.e.c.b
        public int a(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.k = true;
            return 2;
        }

        @Override // io.b.e.c.e
        public T b() throws Exception {
            return this.e.b();
        }

        @Override // io.b.e.c.e
        public void d() {
            this.e.d();
        }

        @Override // io.b.e.c.e
        public boolean c() {
            return this.e.c();
        }
    }
}
