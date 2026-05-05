package com.google.mlkit.vision.common.internal;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class h implements com.google.android.gms.j.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.android.gms.j.g f10943a = new h();

    private h() {
    }

    @Override // com.google.android.gms.j.g
    public final void onFailure(Exception exc) {
        MobileVisionBase.f10928b.a("MobileVisionBase", "Error preloading model resource", exc);
    }
}
