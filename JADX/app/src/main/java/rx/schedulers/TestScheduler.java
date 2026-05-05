package rx.schedulers;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import rx.g;

/* JADX INFO: loaded from: classes2.dex */
public class TestScheduler extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Queue<c> f18486a = new PriorityQueue(11, new a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f18487b;

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f18490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final rx.b.a f18491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final g.a f18492c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f18493d;

        public String toString() {
            return String.format("TimedAction(time = %d, action = %s)", Long.valueOf(this.f18490a), this.f18491b.toString());
        }
    }

    static final class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            if (cVar.f18490a == cVar2.f18490a) {
                if (cVar.f18493d < cVar2.f18493d) {
                    return -1;
                }
                return cVar.f18493d > cVar2.f18493d ? 1 : 0;
            }
            if (cVar.f18490a < cVar2.f18490a) {
                return -1;
            }
            return cVar.f18490a > cVar2.f18490a ? 1 : 0;
        }
    }

    @Override // rx.g
    public long now() {
        return TimeUnit.NANOSECONDS.toMillis(this.f18487b);
    }

    public void advanceTimeBy(long j, TimeUnit timeUnit) {
        advanceTimeTo(this.f18487b + timeUnit.toNanos(j), TimeUnit.NANOSECONDS);
    }

    public void advanceTimeTo(long j, TimeUnit timeUnit) {
        a(timeUnit.toNanos(j));
    }

    public void triggerActions() {
        a(this.f18487b);
    }

    private void a(long j) {
        while (!this.f18486a.isEmpty()) {
            c cVarPeek = this.f18486a.peek();
            if (cVarPeek.f18490a > j) {
                break;
            }
            this.f18487b = cVarPeek.f18490a == 0 ? this.f18487b : cVarPeek.f18490a;
            this.f18486a.remove();
            if (!cVarPeek.f18492c.b()) {
                cVarPeek.f18491b.c();
            }
        }
        this.f18487b = j;
    }

    @Override // rx.g
    public g.a createWorker() {
        return new b();
    }

    final class b extends g.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final rx.g.a f18489b = new rx.g.a();

        b() {
        }

        @Override // rx.j
        public void ag_() {
            this.f18489b.ag_();
        }

        @Override // rx.j
        public boolean b() {
            return this.f18489b.b();
        }
    }
}
