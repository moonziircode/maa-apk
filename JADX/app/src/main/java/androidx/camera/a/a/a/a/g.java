package androidx.camera.a.a.a.a;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
final class g implements Executor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f869d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Deque<Runnable> f866a = new ArrayDeque();
    private final a e = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b f867b = b.IDLE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f868c = 0;

    enum b {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    g(Executor executor) {
        this.f869d = (Executor) androidx.core.f.f.a(executor);
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        androidx.core.f.f.a(runnable);
        synchronized (this.f866a) {
            if (this.f867b != b.RUNNING && this.f867b != b.QUEUED) {
                long j = this.f868c;
                Runnable runnable2 = new Runnable() { // from class: androidx.camera.a.a.a.a.g.1
                    @Override // java.lang.Runnable
                    public void run() {
                        runnable.run();
                    }
                };
                this.f866a.add(runnable2);
                this.f867b = b.QUEUING;
                try {
                    this.f869d.execute(this.e);
                    if (this.f867b != b.QUEUING) {
                        return;
                    }
                    synchronized (this.f866a) {
                        if (this.f868c == j && this.f867b == b.QUEUING) {
                            this.f867b = b.QUEUED;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.f866a) {
                        if ((this.f867b != b.IDLE && this.f867b != b.QUEUING) || !this.f866a.removeLastOccurrence(runnable2)) {
                            z = false;
                        }
                        if (!(e instanceof RejectedExecutionException) || z) {
                            throw e;
                        }
                    }
                    return;
                }
            }
            this.f866a.add(runnable);
        }
    }

    final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a();
            } catch (Error e) {
                synchronized (g.this.f866a) {
                    g.this.f867b = b.IDLE;
                    throw e;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
        
            r3.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
        
            androidx.camera.a.ai.d("SequentialExecutor", "Exception while executing runnable " + r3, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void a() {
            /*
                r7 = this;
                r0 = 0
                r1 = 0
            L2:
                androidx.camera.a.a.a.a.g r2 = androidx.camera.a.a.a.a.g.this     // Catch: java.lang.Throwable -> L6e
                java.util.Deque<java.lang.Runnable> r2 = r2.f866a     // Catch: java.lang.Throwable -> L6e
                monitor-enter(r2)     // Catch: java.lang.Throwable -> L6e
                if (r0 != 0) goto L2c
                androidx.camera.a.a.a.a.g r0 = androidx.camera.a.a.a.a.g.this     // Catch: java.lang.Throwable -> L6b
                androidx.camera.a.a.a.a.g$b r0 = r0.f867b     // Catch: java.lang.Throwable -> L6b
                androidx.camera.a.a.a.a.g$b r3 = androidx.camera.a.a.a.a.g.b.RUNNING     // Catch: java.lang.Throwable -> L6b
                if (r0 != r3) goto L1c
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L6b
                if (r1 == 0) goto L1b
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
            L1b:
                return
            L1c:
                androidx.camera.a.a.a.a.g r0 = androidx.camera.a.a.a.a.g.this     // Catch: java.lang.Throwable -> L6b
                long r3 = r0.f868c     // Catch: java.lang.Throwable -> L6b
                r5 = 1
                long r3 = r3 + r5
                r0.f868c = r3     // Catch: java.lang.Throwable -> L6b
                androidx.camera.a.a.a.a.g r0 = androidx.camera.a.a.a.a.g.this     // Catch: java.lang.Throwable -> L6b
                androidx.camera.a.a.a.a.g$b r3 = androidx.camera.a.a.a.a.g.b.RUNNING     // Catch: java.lang.Throwable -> L6b
                r0.f867b = r3     // Catch: java.lang.Throwable -> L6b
                r0 = 1
            L2c:
                androidx.camera.a.a.a.a.g r3 = androidx.camera.a.a.a.a.g.this     // Catch: java.lang.Throwable -> L6b
                java.util.Deque<java.lang.Runnable> r3 = r3.f866a     // Catch: java.lang.Throwable -> L6b
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L6b
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L6b
                if (r3 != 0) goto L49
                androidx.camera.a.a.a.a.g r0 = androidx.camera.a.a.a.a.g.this     // Catch: java.lang.Throwable -> L6b
                androidx.camera.a.a.a.a.g$b r3 = androidx.camera.a.a.a.a.g.b.IDLE     // Catch: java.lang.Throwable -> L6b
                r0.f867b = r3     // Catch: java.lang.Throwable -> L6b
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L6b
                if (r1 == 0) goto L48
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
            L48:
                return
            L49:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L6b
                boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L6e
                r1 = r1 | r2
                r3.run()     // Catch: java.lang.RuntimeException -> L53 java.lang.Throwable -> L6e
                goto L2
            L53:
                r2 = move-exception
                java.lang.String r4 = "SequentialExecutor"
                java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6e
                r5.<init>()     // Catch: java.lang.Throwable -> L6e
                java.lang.String r6 = "Exception while executing runnable "
                r5.append(r6)     // Catch: java.lang.Throwable -> L6e
                r5.append(r3)     // Catch: java.lang.Throwable -> L6e
                java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L6e
                androidx.camera.a.ai.d(r4, r3, r2)     // Catch: java.lang.Throwable -> L6e
                goto L2
            L6b:
                r0 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L6b
                throw r0     // Catch: java.lang.Throwable -> L6e
            L6e:
                r0 = move-exception
                if (r1 == 0) goto L78
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                r1.interrupt()
            L78:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.a.a.a.a.g.a.a():void");
        }
    }
}
