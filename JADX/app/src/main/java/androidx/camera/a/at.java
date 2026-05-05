package androidx.camera.a;

/* JADX INFO: loaded from: classes.dex */
final class at extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1142b;

    at(ac acVar) {
        super(acVar);
        this.f1142b = false;
    }

    @Override // androidx.camera.a.u, androidx.camera.a.ac, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.f1142b) {
            this.f1142b = true;
            super.close();
        }
    }
}
