package com.google.android.gms.j;

/* JADX INFO: loaded from: classes.dex */
final class q implements h<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ i f7454a;

    q(p pVar, i iVar) {
        this.f7454a = iVar;
    }

    @Override // com.google.android.gms.j.h
    public final /* synthetic */ void onSuccess(Void r1) {
        this.f7454a.onCanceled();
    }
}
