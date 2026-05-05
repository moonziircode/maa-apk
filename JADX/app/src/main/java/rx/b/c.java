package rx.b;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public interface c<R> extends Callable<R> {
    @Override // java.util.concurrent.Callable
    R call();
}
