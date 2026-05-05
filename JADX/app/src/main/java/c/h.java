package c;

/* JADX INFO: loaded from: classes.dex */
public class h extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient m<?> f3501c;

    private static String a(m<?> mVar) {
        p.a(mVar, "response == null");
        return "HTTP " + mVar.a() + " " + mVar.b();
    }

    public h(m<?> mVar) {
        super(a(mVar));
        this.f3499a = mVar.a();
        this.f3500b = mVar.b();
        this.f3501c = mVar;
    }

    public int a() {
        return this.f3499a;
    }

    public String b() {
        return this.f3500b;
    }

    public m<?> c() {
        return this.f3501c;
    }
}
