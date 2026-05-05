package rx.c.e;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f18436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f18437b;

    static {
        int iB = b();
        f18436a = iB;
        f18437b = iB != 0;
    }

    public static int a() {
        return f18436a;
    }

    private static int b() {
        try {
            return ((Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }
}
