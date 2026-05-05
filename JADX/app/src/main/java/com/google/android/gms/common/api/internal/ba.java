package com.google.android.gms.common.api.internal;

/* JADX INFO: Add missing generic type declarations: [TResult] */
/* JADX INFO: loaded from: classes.dex */
final class ba<TResult> implements com.google.android.gms.j.f<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.j.m f5001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ ay f5002b;

    ba(ay ayVar, com.google.android.gms.j.m mVar) {
        this.f5002b = ayVar;
        this.f5001a = mVar;
    }

    @Override // com.google.android.gms.j.f
    public final void onComplete(com.google.android.gms.j.l<TResult> lVar) {
        this.f5002b.f4996b.remove(this.f5001a);
    }
}
