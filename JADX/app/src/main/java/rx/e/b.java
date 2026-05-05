package rx.e;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    @Deprecated
    public void a(Throwable th) {
    }

    protected String b(Object obj) throws InterruptedException {
        return null;
    }

    public final String a(Object obj) {
        try {
            return b(obj);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return obj.getClass().getName() + ".errorRendering";
        } catch (Throwable th) {
            rx.a.b.a(th);
            return obj.getClass().getName() + ".errorRendering";
        }
    }
}
