package io.b.a.b;

import android.os.Handler;
import android.os.Message;
import io.b.b.c;
import io.b.j;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class b extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f17093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f17094c;

    b(Handler handler, boolean z) {
        this.f17093b = handler;
        this.f17094c = z;
    }

    @Override // io.b.j
    public io.b.b.b a(Runnable runnable, long j, TimeUnit timeUnit) {
        Objects.requireNonNull(runnable, "run == null");
        Objects.requireNonNull(timeUnit, "unit == null");
        RunnableC0257b runnableC0257b = new RunnableC0257b(this.f17093b, io.b.g.a.a(runnable));
        this.f17093b.postDelayed(runnableC0257b, timeUnit.toMillis(j));
        return runnableC0257b;
    }

    @Override // io.b.j
    public j.b a() {
        return new a(this.f17093b, this.f17094c);
    }

    private static final class a extends j.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f17095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f17096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile boolean f17097c;

        a(Handler handler, boolean z) {
            this.f17095a = handler;
            this.f17096b = z;
        }

        @Override // io.b.j.b
        public io.b.b.b a(Runnable runnable, long j, TimeUnit timeUnit) {
            Objects.requireNonNull(runnable, "run == null");
            Objects.requireNonNull(timeUnit, "unit == null");
            if (this.f17097c) {
                return c.a();
            }
            RunnableC0257b runnableC0257b = new RunnableC0257b(this.f17095a, io.b.g.a.a(runnable));
            Message messageObtain = Message.obtain(this.f17095a, runnableC0257b);
            messageObtain.obj = this;
            if (this.f17096b) {
                messageObtain.setAsynchronous(true);
            }
            this.f17095a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.f17097c) {
                return runnableC0257b;
            }
            this.f17095a.removeCallbacks(runnableC0257b);
            return c.a();
        }

        @Override // io.b.b.b
        public void a() {
            this.f17097c = true;
            this.f17095a.removeCallbacksAndMessages(this);
        }
    }

    /* JADX INFO: renamed from: io.b.a.b.b$b, reason: collision with other inner class name */
    private static final class RunnableC0257b implements io.b.b.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f17098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f17099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile boolean f17100c;

        RunnableC0257b(Handler handler, Runnable runnable) {
            this.f17098a = handler;
            this.f17099b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f17099b.run();
            } catch (Throwable th) {
                io.b.g.a.a(th);
            }
        }

        @Override // io.b.b.b
        public void a() {
            this.f17098a.removeCallbacks(this);
            this.f17100c = true;
        }
    }
}
