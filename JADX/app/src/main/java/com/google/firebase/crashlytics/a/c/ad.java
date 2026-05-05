package com.google.firebase.crashlytics.a.c;

import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f9655a = r.a("awaitEvenIfOnMainThread task continuation executor");

    public static <T> com.google.android.gms.j.l<T> a(com.google.android.gms.j.l<T> lVar, com.google.android.gms.j.l<T> lVar2) {
        final com.google.android.gms.j.m mVar = new com.google.android.gms.j.m();
        com.google.android.gms.j.c<T, Void> cVar = new com.google.android.gms.j.c<T, Void>() { // from class: com.google.firebase.crashlytics.a.c.ad.1
            @Override // com.google.android.gms.j.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void then(com.google.android.gms.j.l<T> lVar3) throws Exception {
                if (lVar3.b()) {
                    mVar.b(lVar3.d());
                    return null;
                }
                mVar.b(lVar3.e());
                return null;
            }
        };
        lVar.a((com.google.android.gms.j.c<T, TContinuationResult>) cVar);
        lVar2.a((com.google.android.gms.j.c<T, TContinuationResult>) cVar);
        return mVar.a();
    }

    public static <T> com.google.android.gms.j.l<T> a(Executor executor, final Callable<com.google.android.gms.j.l<T>> callable) {
        final com.google.android.gms.j.m mVar = new com.google.android.gms.j.m();
        executor.execute(new Runnable() { // from class: com.google.firebase.crashlytics.a.c.ad.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ((com.google.android.gms.j.l) callable.call()).a((com.google.android.gms.j.c) new com.google.android.gms.j.c<T, Void>() { // from class: com.google.firebase.crashlytics.a.c.ad.2.1
                        @Override // com.google.android.gms.j.c
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public Void then(com.google.android.gms.j.l<T> lVar) throws Exception {
                            if (lVar.b()) {
                                mVar.a(lVar.d());
                                return null;
                            }
                            mVar.a(lVar.e());
                            return null;
                        }
                    });
                } catch (Exception e) {
                    mVar.a(e);
                }
            }
        });
        return mVar.a();
    }

    public static <T> T a(com.google.android.gms.j.l<T> lVar) throws InterruptedException, TimeoutException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        lVar.a(f9655a, new com.google.android.gms.j.c() { // from class: com.google.firebase.crashlytics.a.c.-$$Lambda$ad$Jv4U-vnNjOQv83XSENMhzruhINw
            @Override // com.google.android.gms.j.c
            public final Object then(com.google.android.gms.j.l lVar2) {
                return ad.a(countDownLatch, lVar2);
            }
        });
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(4L, TimeUnit.SECONDS);
        } else {
            countDownLatch.await();
        }
        if (lVar.b()) {
            return lVar.d();
        }
        if (lVar.c()) {
            throw new CancellationException("Task is already canceled");
        }
        if (lVar.a()) {
            throw new IllegalStateException(lVar.e());
        }
        throw new TimeoutException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a(CountDownLatch countDownLatch, com.google.android.gms.j.l lVar) throws Exception {
        countDownLatch.countDown();
        return null;
    }
}
