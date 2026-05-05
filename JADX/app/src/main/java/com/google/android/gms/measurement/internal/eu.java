package com.google.android.gms.measurement.internal;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
final class eu extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ev f7776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BlockingQueue<et<?>> f7778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7779d = false;

    public eu(ev evVar, String str, BlockingQueue<et<?>> blockingQueue) {
        this.f7776a = evVar;
        com.google.android.gms.common.internal.q.a(str);
        com.google.android.gms.common.internal.q.a(blockingQueue);
        this.f7777b = new Object();
        this.f7778c = blockingQueue;
        setName(str);
    }

    private final void a(InterruptedException interruptedException) {
        this.f7776a.s.y_().i().a(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    private final void b() {
        synchronized (this.f7776a.h) {
            if (!this.f7779d) {
                this.f7776a.i.release();
                this.f7776a.h.notifyAll();
                if (this == this.f7776a.f7781b) {
                    this.f7776a.f7781b = null;
                } else if (this == this.f7776a.f7782c) {
                    this.f7776a.f7782c = null;
                } else {
                    this.f7776a.s.y_().K_().a("Current scheduler thread is neither worker nor network");
                }
                this.f7779d = true;
            }
        }
    }

    public final void a() {
        synchronized (this.f7777b) {
            this.f7777b.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.f7776a.i.acquire();
                z = true;
            } catch (InterruptedException e) {
                a(e);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                et<?> etVarPoll = this.f7778c.poll();
                if (etVarPoll == null) {
                    synchronized (this.f7777b) {
                        if (this.f7778c.peek() == null) {
                            ev.e(this.f7776a);
                            try {
                                this.f7777b.wait(30000L);
                            } catch (InterruptedException e2) {
                                a(e2);
                            }
                        }
                    }
                    synchronized (this.f7776a.h) {
                        if (this.f7778c.peek() == null) {
                            break;
                        }
                    }
                } else {
                    Process.setThreadPriority(true != etVarPoll.f7772a ? 10 : threadPriority);
                    etVarPoll.run();
                }
            }
            if (this.f7776a.s.f().e(null, da.ak)) {
                b();
            }
        } finally {
            b();
        }
    }
}
