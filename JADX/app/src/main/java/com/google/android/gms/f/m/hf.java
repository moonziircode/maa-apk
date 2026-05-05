package com.google.android.gms.f.m;

/* JADX INFO: loaded from: classes.dex */
public final class hf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static he f7332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final hr<String> f7333b = hr.a("common", "vision-common", "play-services-mlkit-barcode-scanning", "barcode-scanning", "play-services-mlkit-face-detection", "face-detection", "play-services-mlkit-image-labeling", "play-services-mlkit-text-recognition");

    public static synchronized gu a(gn gnVar) {
        if (f7332a == null) {
            f7332a = new he(null);
        }
        return f7332a.b(gnVar);
    }

    public static synchronized gu a(String str) {
        gm gmVarA;
        gmVarA = gn.a("vision-common");
        gmVarA.a(f7333b.contains("vision-common"));
        return a(gmVarA.a());
    }
}
