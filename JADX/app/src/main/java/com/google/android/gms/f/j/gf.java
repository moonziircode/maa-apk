package com.google.android.gms.f.j;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class gf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.b.a<String, Uri> f5975a = new androidx.b.a<>();

    public static synchronized Uri a(String str) {
        Uri uri;
        androidx.b.a<String, Uri> aVar = f5975a;
        uri = aVar.get("com.google.android.gms.measurement");
        if (uri == null) {
            String strValueOf = String.valueOf(Uri.encode("com.google.android.gms.measurement"));
            uri = Uri.parse(strValueOf.length() != 0 ? "content://com.google.android.gms.phenotype/".concat(strValueOf) : new String("content://com.google.android.gms.phenotype/"));
            aVar.put("com.google.android.gms.measurement", uri);
        }
        return uri;
    }
}
