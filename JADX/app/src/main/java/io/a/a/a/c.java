package io.a.a.a;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient Integer f17072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient Integer f17073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Integer f17074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Integer f17075d;
    public final transient Integer e;
    public final transient Integer f;
    public final transient boolean g;
    public final transient boolean h;
    public final transient boolean i;
    public final transient boolean j;
    public final transient boolean k;
    public final transient boolean l;

    private c(a aVar) {
        Integer num = aVar.f17076a;
        this.f17072a = num;
        Integer num2 = aVar.f17077b;
        this.f17073b = num2;
        Integer num3 = aVar.f17078c;
        this.f17074c = num3;
        Integer num4 = aVar.f17079d;
        this.f17075d = num4;
        Integer num5 = aVar.e;
        this.e = num5;
        Integer num6 = aVar.f;
        this.f = num6;
        boolean z = aVar.g;
        this.g = z;
        boolean z2 = aVar.h;
        this.h = z2;
        boolean z3 = aVar.i;
        this.i = z3;
        boolean z4 = aVar.j;
        this.j = z4;
        boolean z5 = aVar.k;
        this.k = z5;
        boolean z6 = aVar.l;
        this.l = z6;
        if (num != null && z) {
            throw new IllegalArgumentException("itemResourceId and itemViewWillBeProvided cannot both be set");
        }
        if (num == null && !z) {
            throw new IllegalArgumentException("Either itemResourceId or itemViewWillBeProvided must be set");
        }
        if (num2 != null && z2) {
            throw new IllegalArgumentException("headerResourceId and headerViewWillBeProvided cannot both be set");
        }
        if (num3 != null && z3) {
            throw new IllegalArgumentException("footerResourceId and footerViewWillBeProvided cannot both be set");
        }
        if (num4 != null && z4) {
            throw new IllegalArgumentException("loadingResourceId and loadingViewWillBeProvided cannot both be set");
        }
        if (num5 != null && z5) {
            throw new IllegalArgumentException("failedResourceId and failedViewWillBeProvided cannot both be set");
        }
        if (num6 != null && z6) {
            throw new IllegalArgumentException("emptyResourceId and emptyViewWillBeProvided cannot both be set");
        }
    }

    public static a a() {
        return new a();
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Integer f17076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private transient Integer f17077b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private transient Integer f17078c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private transient Integer f17079d;
        private transient Integer e;
        private transient Integer f;
        private transient boolean g;
        private transient boolean h;
        private transient boolean i;
        private transient boolean j;
        private transient boolean k;
        private transient boolean l;

        private a() {
        }

        public a a(int i) {
            this.f17076a = Integer.valueOf(i);
            return this;
        }

        public a b(int i) {
            this.f17077b = Integer.valueOf(i);
            return this;
        }

        public c a() {
            return new c(this);
        }
    }
}
