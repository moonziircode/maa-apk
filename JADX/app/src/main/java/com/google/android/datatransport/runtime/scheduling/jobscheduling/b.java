package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.e;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.e.a f4823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<com.google.android.datatransport.d, e.b> f4824b;

    b(com.google.android.datatransport.runtime.e.a aVar, Map<com.google.android.datatransport.d, e.b> map) {
        Objects.requireNonNull(aVar, "Null clock");
        this.f4823a = aVar;
        Objects.requireNonNull(map, "Null values");
        this.f4824b = map;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.e
    com.google.android.datatransport.runtime.e.a a() {
        return this.f4823a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.e
    Map<com.google.android.datatransport.d, e.b> b() {
        return this.f4824b;
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f4823a + ", values=" + this.f4824b + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f4823a.equals(eVar.a()) && this.f4824b.equals(eVar.b());
    }

    public int hashCode() {
        return ((this.f4823a.hashCode() ^ 1000003) * 1000003) ^ this.f4824b.hashCode();
    }
}
