package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
class aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f605a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f606b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f607c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f608d = Integer.MIN_VALUE;
    private int e = 0;
    private int f = 0;
    private boolean g = false;
    private boolean h = false;

    aj() {
    }

    public int a() {
        return this.f605a;
    }

    public int b() {
        return this.f606b;
    }

    public int c() {
        return this.g ? this.f606b : this.f605a;
    }

    public int d() {
        return this.g ? this.f605a : this.f606b;
    }

    public void a(int i, int i2) {
        this.f607c = i;
        this.f608d = i2;
        this.h = true;
        if (this.g) {
            if (i2 != Integer.MIN_VALUE) {
                this.f605a = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f606b = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f605a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f606b = i2;
        }
    }

    public void b(int i, int i2) {
        this.h = false;
        if (i != Integer.MIN_VALUE) {
            this.e = i;
            this.f605a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f = i2;
            this.f606b = i2;
        }
    }

    public void a(boolean z) {
        if (z == this.g) {
            return;
        }
        this.g = z;
        if (!this.h) {
            this.f605a = this.e;
            this.f606b = this.f;
            return;
        }
        if (z) {
            int i = this.f608d;
            if (i == Integer.MIN_VALUE) {
                i = this.e;
            }
            this.f605a = i;
            int i2 = this.f607c;
            if (i2 == Integer.MIN_VALUE) {
                i2 = this.f;
            }
            this.f606b = i2;
            return;
        }
        int i3 = this.f607c;
        if (i3 == Integer.MIN_VALUE) {
            i3 = this.e;
        }
        this.f605a = i3;
        int i4 = this.f608d;
        if (i4 == Integer.MIN_VALUE) {
            i4 = this.f;
        }
        this.f606b = i4;
    }
}
