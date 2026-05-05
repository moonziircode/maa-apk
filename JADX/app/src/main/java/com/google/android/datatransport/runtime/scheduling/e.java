package com.google.android.datatransport.runtime.scheduling;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.google.android.datatransport.runtime.a.a.b<com.google.android.datatransport.runtime.scheduling.jobscheduling.e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.e.a> f4814a;

    public e(javax.a.a<com.google.android.datatransport.runtime.e.a> aVar) {
        this.f4814a = aVar;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.google.android.datatransport.runtime.scheduling.jobscheduling.e d() {
        return a(this.f4814a.d());
    }

    public static e a(javax.a.a<com.google.android.datatransport.runtime.e.a> aVar) {
        return new e(aVar);
    }

    public static com.google.android.datatransport.runtime.scheduling.jobscheduling.e a(com.google.android.datatransport.runtime.e.a aVar) {
        return (com.google.android.datatransport.runtime.scheduling.jobscheduling.e) com.google.android.datatransport.runtime.a.a.e.a(d.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }
}
