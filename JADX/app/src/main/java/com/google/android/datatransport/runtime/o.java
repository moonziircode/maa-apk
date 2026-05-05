package com.google.android.datatransport.runtime;

/* JADX INFO: loaded from: classes.dex */
final class o<T> implements com.google.android.datatransport.f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f4763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.b f4765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.e<T, byte[]> f4766d;
    private final p e;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Exception exc) {
    }

    o(m mVar, String str, com.google.android.datatransport.b bVar, com.google.android.datatransport.e<T, byte[]> eVar, p pVar) {
        this.f4763a = mVar;
        this.f4764b = str;
        this.f4765c = bVar;
        this.f4766d = eVar;
        this.e = pVar;
    }

    @Override // com.google.android.datatransport.f
    public void a(com.google.android.datatransport.c<T> cVar) {
        a(cVar, new com.google.android.datatransport.h() { // from class: com.google.android.datatransport.runtime.-$$Lambda$o$6U3sioRV9A7VeLuN6hkZJEF1kYI
            @Override // com.google.android.datatransport.h
            public final void onSchedule(Exception exc) {
                o.a(exc);
            }
        });
    }

    @Override // com.google.android.datatransport.f
    public void a(com.google.android.datatransport.c<T> cVar, com.google.android.datatransport.h hVar) {
        this.e.a(l.g().a(this.f4763a).a((com.google.android.datatransport.c<?>) cVar).a(this.f4764b).a((com.google.android.datatransport.e<?, byte[]>) this.f4766d).a(this.f4765c).a(), hVar);
    }
}
