package rx.a;

/* JADX INFO: loaded from: classes2.dex */
public class e extends RuntimeException {
    public e(String str, Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }
}
