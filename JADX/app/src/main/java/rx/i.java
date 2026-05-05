package rx;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i<T> implements e<T>, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final rx.c.e.d f18478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i<?> f18479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f18480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f18481d;

    public void c() {
    }

    protected i() {
        this(null, false);
    }

    protected i(i<?> iVar, boolean z) {
        this.f18481d = Long.MIN_VALUE;
        this.f18479b = iVar;
        this.f18478a = (!z || iVar == null) ? new rx.c.e.d() : iVar.f18478a;
    }

    public final void a(j jVar) {
        this.f18478a.a(jVar);
    }

    @Override // rx.j
    public final void ag_() {
        this.f18478a.ag_();
    }

    @Override // rx.j
    public final boolean b() {
        return this.f18478a.b();
    }

    protected final void a(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("number requested cannot be negative: " + j);
        }
        synchronized (this) {
            f fVar = this.f18480c;
            if (fVar == null) {
                b(j);
            } else {
                fVar.a(j);
            }
        }
    }

    private void b(long j) {
        long j2 = this.f18481d;
        if (j2 == Long.MIN_VALUE) {
            this.f18481d = j;
            return;
        }
        long j3 = j2 + j;
        if (j3 < 0) {
            this.f18481d = Long.MAX_VALUE;
        } else {
            this.f18481d = j3;
        }
    }

    public void a(f fVar) {
        long j;
        i<?> iVar;
        boolean z;
        synchronized (this) {
            j = this.f18481d;
            this.f18480c = fVar;
            iVar = this.f18479b;
            z = iVar != null && j == Long.MIN_VALUE;
        }
        if (z) {
            iVar.a(fVar);
        } else if (j == Long.MIN_VALUE) {
            fVar.a(Long.MAX_VALUE);
        } else {
            fVar.a(j);
        }
    }
}
