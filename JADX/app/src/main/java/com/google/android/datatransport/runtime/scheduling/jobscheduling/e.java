package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.c;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    abstract com.google.android.datatransport.runtime.e.a a();

    abstract Map<com.google.android.datatransport.d, b> b();

    public static abstract class b {

        public static abstract class a {
            public abstract a a(long j);

            public abstract a a(Set<c> set);

            public abstract b a();

            public abstract a b(long j);
        }

        abstract long a();

        abstract long b();

        abstract Set<c> c();

        public static a d() {
            return new c.a().a(Collections.emptySet());
        }
    }

    public static e a(com.google.android.datatransport.runtime.e.a aVar) {
        return c().a(com.google.android.datatransport.d.DEFAULT, b.d().a(30000L).b(86400000L).a()).a(com.google.android.datatransport.d.HIGHEST, b.d().a(1000L).b(86400000L).a()).a(com.google.android.datatransport.d.VERY_LOW, b.d().a(86400000L).b(86400000L).a(a(c.NETWORK_UNMETERED, c.DEVICE_IDLE)).a()).a(aVar).a();
    }

    public static a c() {
        return new a();
    }

    static e a(com.google.android.datatransport.runtime.e.a aVar, Map<com.google.android.datatransport.d, b> map) {
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.b(aVar, map);
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.datatransport.runtime.e.a f4834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<com.google.android.datatransport.d, b> f4835b = new HashMap();

        public a a(com.google.android.datatransport.runtime.e.a aVar) {
            this.f4834a = aVar;
            return this;
        }

        public a a(com.google.android.datatransport.d dVar, b bVar) {
            this.f4835b.put(dVar, bVar);
            return this;
        }

        public e a() {
            Objects.requireNonNull(this.f4834a, "missing required property: clock");
            if (this.f4835b.keySet().size() < com.google.android.datatransport.d.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<com.google.android.datatransport.d, b> map = this.f4835b;
            this.f4835b = new HashMap();
            return e.a(this.f4834a, map);
        }
    }

    public long a(com.google.android.datatransport.d dVar, long j, int i) {
        long jA = j - a().a();
        b bVar = b().get(dVar);
        return Math.min(Math.max(a(i, bVar.a()), jA), bVar.b());
    }

    private long a(int i, long j) {
        return (long) (Math.pow(3.0d, i - 1) * j * Math.max(1.0d, Math.log(10000.0d) / Math.log((j > 1 ? j : 2L) * ((long) r7))));
    }

    public JobInfo.Builder a(JobInfo.Builder builder, com.google.android.datatransport.d dVar, long j, int i) {
        builder.setMinimumLatency(a(dVar, j, i));
        a(builder, b().get(dVar).c());
        return builder;
    }

    private void a(JobInfo.Builder builder, Set<c> set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    private static <T> Set<T> a(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }
}
