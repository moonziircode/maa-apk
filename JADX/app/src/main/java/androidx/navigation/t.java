package androidx.navigation;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2862d;
    private int e;
    private int f;
    private int g;

    t(boolean z, int i, boolean z2, int i2, int i3, int i4, int i5) {
        this.f2859a = z;
        this.f2860b = i;
        this.f2861c = z2;
        this.f2862d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
    }

    public boolean a() {
        return this.f2859a;
    }

    public int b() {
        return this.f2860b;
    }

    public boolean c() {
        return this.f2861c;
    }

    public int d() {
        return this.f2862d;
    }

    public int e() {
        return this.e;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.g;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f2863a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f2865c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2864b = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f2866d = -1;
        int e = -1;
        int f = -1;
        int g = -1;

        public a a(boolean z) {
            this.f2863a = z;
            return this;
        }

        public a a(int i, boolean z) {
            this.f2864b = i;
            this.f2865c = z;
            return this;
        }

        public a a(int i) {
            this.f2866d = i;
            return this;
        }

        public a b(int i) {
            this.e = i;
            return this;
        }

        public a c(int i) {
            this.f = i;
            return this;
        }

        public a d(int i) {
            this.g = i;
            return this;
        }

        public t a() {
            return new t(this.f2863a, this.f2864b, this.f2865c, this.f2866d, this.e, this.f, this.g);
        }
    }
}
