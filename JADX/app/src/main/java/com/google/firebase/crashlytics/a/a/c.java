package com.google.firebase.crashlytics.a.a;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class c implements a, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f9632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeUnit f9634c;
    private CountDownLatch e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f9635d = new Object();
    private boolean f = false;

    public c(e eVar, int i, TimeUnit timeUnit) {
        this.f9632a = eVar;
        this.f9633b = i;
        this.f9634c = timeUnit;
    }

    @Override // com.google.firebase.crashlytics.a.a.a
    public void logEvent(String str, Bundle bundle) {
        synchronized (this.f9635d) {
            com.google.firebase.crashlytics.a.c.a().b("Logging event " + str + " to Firebase Analytics with params " + bundle);
            this.e = new CountDownLatch(1);
            this.f = false;
            this.f9632a.logEvent(str, bundle);
            com.google.firebase.crashlytics.a.c.a().b("Awaiting app exception callback from Analytics...");
            try {
                if (this.e.await(this.f9633b, this.f9634c)) {
                    this.f = true;
                    com.google.firebase.crashlytics.a.c.a().b("App exception callback received from Analytics listener.");
                } else {
                    com.google.firebase.crashlytics.a.c.a().d("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                }
            } catch (InterruptedException unused) {
                com.google.firebase.crashlytics.a.c.a().e("Interrupted while awaiting app exception callback from Analytics listener.");
            }
            this.e = null;
        }
    }

    @Override // com.google.firebase.crashlytics.a.a.b
    public void a(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
