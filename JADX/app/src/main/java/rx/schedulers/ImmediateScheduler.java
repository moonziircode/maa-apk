package rx.schedulers;

import rx.g;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class ImmediateScheduler extends g {
    @Override // rx.g
    public g.a createWorker() {
        return null;
    }

    private ImmediateScheduler() {
        throw new IllegalStateException("No instances!");
    }
}
