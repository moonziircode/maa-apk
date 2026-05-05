package com.google.firebase.perf.e;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f10434a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f10435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeUnit f10437d;

    public e(long j, long j2, TimeUnit timeUnit) {
        if (!f10434a && j2 <= 0) {
            throw new AssertionError();
        }
        this.f10435b = j;
        this.f10436c = j2;
        this.f10437d = timeUnit;
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.e.e$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10438a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f10438a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10438a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10438a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public double a() {
        int i = AnonymousClass1.f10438a[this.f10437d.ordinal()];
        if (i == 1) {
            return (this.f10435b / this.f10436c) * TimeUnit.SECONDS.toNanos(1L);
        }
        if (i == 2) {
            return (this.f10435b / this.f10436c) * TimeUnit.SECONDS.toMicros(1L);
        }
        if (i == 3) {
            return (this.f10435b / this.f10436c) * TimeUnit.SECONDS.toMillis(1L);
        }
        return this.f10435b / this.f10437d.toSeconds(this.f10436c);
    }
}
