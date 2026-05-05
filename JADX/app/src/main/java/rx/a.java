package rx;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f18308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f18309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f18310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f18311d;

    public interface d {
        boolean a() throws rx.a.c;
    }

    static {
        c cVar = c.f18314a;
        f18308a = cVar;
        f18309b = cVar;
        f18310c = b.f18313a;
        f18311d = C0281a.f18312a;
    }

    static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f18313a = new b();

        @Override // rx.a.d
        public boolean a() {
            return true;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: rx.a$a, reason: collision with other inner class name */
    static final class C0281a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0281a f18312a = new C0281a();

        @Override // rx.a.d
        public boolean a() {
            return false;
        }

        private C0281a() {
        }
    }

    static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f18314a = new c();

        private c() {
        }

        @Override // rx.a.d
        public boolean a() throws rx.a.c {
            throw new rx.a.c("Overflowed buffer");
        }
    }
}
