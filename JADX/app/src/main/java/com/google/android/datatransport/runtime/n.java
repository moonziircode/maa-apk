package com.google.android.datatransport.runtime;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class n implements com.google.android.datatransport.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<com.google.android.datatransport.b> f4760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f4761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f4762c;

    n(Set<com.google.android.datatransport.b> set, m mVar, p pVar) {
        this.f4760a = set;
        this.f4761b = mVar;
        this.f4762c = pVar;
    }

    @Override // com.google.android.datatransport.g
    public <T> com.google.android.datatransport.f<T> a(String str, Class<T> cls, com.google.android.datatransport.b bVar, com.google.android.datatransport.e<T, byte[]> eVar) {
        if (!this.f4760a.contains(bVar)) {
            throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, this.f4760a));
        }
        return new o(this.f4761b, str, bVar, eVar, this.f4762c);
    }
}
