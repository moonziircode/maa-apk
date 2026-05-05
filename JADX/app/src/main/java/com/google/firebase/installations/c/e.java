package com.google.firebase.installations.c;

import com.google.firebase.installations.k;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f10159a = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f10160b = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f10161c = k.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f10162d;
    private int e;

    private static boolean c(int i) {
        return i == 429 || (i >= 500 && i < 600);
    }

    private static boolean d(int i) {
        return (i >= 200 && i < 300) || i == 401 || i == 404;
    }

    e() {
    }

    public synchronized void a(int i) {
        if (d(i)) {
            b();
            return;
        }
        this.e++;
        this.f10162d = this.f10161c.c() + b(i);
    }

    private synchronized void b() {
        this.e = 0;
    }

    private synchronized long b(int i) {
        if (!c(i)) {
            return f10159a;
        }
        return (long) Math.min(Math.pow(2.0d, this.e) + this.f10161c.d(), f10160b);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean a() {
        /*
            r5 = this;
            monitor-enter(r5)
            int r0 = r5.e     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L14
            com.google.firebase.installations.k r0 = r5.f10161c     // Catch: java.lang.Throwable -> L17
            long r0 = r0.c()     // Catch: java.lang.Throwable -> L17
            long r2 = r5.f10162d     // Catch: java.lang.Throwable -> L17
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L12
            goto L14
        L12:
            r0 = 0
            goto L15
        L14:
            r0 = 1
        L15:
            monitor-exit(r5)
            return r0
        L17:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.c.e.a():boolean");
    }
}
