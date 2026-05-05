package androidx.camera.camera2.b;

/* JADX INFO: loaded from: classes.dex */
class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1589a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.camera2.b.a.e f1590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1591c;

    z(androidx.camera.camera2.b.a.e eVar, int i) {
        this.f1590b = eVar;
        this.f1591c = i;
    }

    public int a() {
        int i;
        synchronized (this.f1589a) {
            i = this.f1591c;
        }
        return i;
    }

    void a(int i) {
        synchronized (this.f1589a) {
            this.f1591c = i;
        }
    }
}
