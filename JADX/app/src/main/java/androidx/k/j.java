package androidx.k;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f2601a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f2602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile androidx.m.a.f f2603c;

    protected abstract String a();

    public j(f fVar) {
        this.f2602b = fVar;
    }

    protected void b() {
        this.f2602b.e();
    }

    private androidx.m.a.f d() {
        return this.f2602b.a(a());
    }

    private androidx.m.a.f a(boolean z) {
        if (z) {
            if (this.f2603c == null) {
                this.f2603c = d();
            }
            return this.f2603c;
        }
        return d();
    }

    public androidx.m.a.f c() {
        b();
        return a(this.f2601a.compareAndSet(false, true));
    }

    public void a(androidx.m.a.f fVar) {
        if (fVar == this.f2603c) {
            this.f2601a.set(false);
        }
    }
}
