package androidx.camera.camera2.b;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static androidx.camera.a.n a(androidx.camera.camera2.b.a.a aVar) {
        int iA = aVar.a();
        int i = 5;
        if (iA == 1) {
            i = 1;
        } else if (iA == 2) {
            i = 2;
        } else if (iA == 3) {
            i = 3;
        } else if (iA == 4) {
            i = 4;
        } else if (iA != 5) {
            i = iA != 10001 ? 0 : 6;
        }
        return new androidx.camera.a.n(i, aVar);
    }
}
