package com.google.android.gms.f.k;

/* JADX INFO: loaded from: classes.dex */
public final class ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static aq f6325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j<String> f6326b = j.a("common", "vision-common", "play-services-mlkit-barcode-scanning", "barcode-scanning", "play-services-mlkit-face-detection", "face-detection", "play-services-mlkit-image-labeling", "play-services-mlkit-text-recognition");

    public static synchronized ai a(ad adVar) {
        if (f6325a == null) {
            f6325a = new aq(null);
        }
        return f6325a.b(adVar);
    }

    public static synchronized ai a(String str) {
        ac acVarA;
        acVarA = ad.a("common");
        acVarA.a(f6326b.contains("common"));
        return a(acVarA.a());
    }
}
