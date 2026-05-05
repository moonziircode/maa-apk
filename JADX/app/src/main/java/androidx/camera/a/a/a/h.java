package androidx.camera.a.a.a;

/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f940b;

    h(long j, long j2) {
        this.f939a = j;
        this.f940b = j2;
    }

    h(double d2) {
        this((long) (d2 * 10000.0d), 10000L);
    }

    long a() {
        return this.f939a;
    }

    long b() {
        return this.f940b;
    }

    public String toString() {
        return this.f939a + "/" + this.f940b;
    }
}
