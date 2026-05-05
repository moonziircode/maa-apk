package c.a.a;

import c.m;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m<T> f3468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f3469b;

    public static <T> e<T> a(Throwable th) {
        Objects.requireNonNull(th, "error == null");
        return new e<>(null, th);
    }

    public static <T> e<T> a(m<T> mVar) {
        Objects.requireNonNull(mVar, "response == null");
        return new e<>(mVar, null);
    }

    private e(m<T> mVar, Throwable th) {
        this.f3468a = mVar;
        this.f3469b = th;
    }
}
