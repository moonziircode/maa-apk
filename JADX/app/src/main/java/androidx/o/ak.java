package androidx.o;

import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
class ak implements am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f2904a;

    ak(IBinder iBinder) {
        this.f2904a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ak) && ((ak) obj).f2904a.equals(this.f2904a);
    }

    public int hashCode() {
        return this.f2904a.hashCode();
    }
}
