package rx.c.c;

import rx.g;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends rx.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f18401a = new f();

    private f() {
    }

    @Override // rx.g
    public g.a createWorker() {
        return new a();
    }

    final class a extends g.a implements rx.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final rx.g.a f18402a = new rx.g.a();

        a() {
        }

        @Override // rx.j
        public void ag_() {
            this.f18402a.ag_();
        }

        @Override // rx.j
        public boolean b() {
            return this.f18402a.b();
        }
    }
}
