package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
public final class la {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static kz f6889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final bf<String> f6890b = bf.a("common", "vision-common", "play-services-mlkit-barcode-scanning", "barcode-scanning", "play-services-mlkit-face-detection", "face-detection", "play-services-mlkit-image-labeling", "play-services-mlkit-text-recognition");

    public static synchronized kp a(kg kgVar) {
        if (f6889a == null) {
            f6889a = new kz(null);
        }
        return f6889a.b(kgVar);
    }

    public static synchronized kp a(String str) {
        kf kfVarA;
        kfVarA = kg.a(str);
        kfVarA.a(f6890b.contains(str));
        return a(kfVarA.a());
    }
}
