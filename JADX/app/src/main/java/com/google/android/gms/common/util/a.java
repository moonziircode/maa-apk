package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f5227a = -1;

    @Deprecated
    public static byte[] a(Context context, String str) throws PackageManager.NameNotFoundException {
        MessageDigest messageDigestA;
        PackageInfo packageInfoB = com.google.android.gms.common.c.c.a(context).b(str, 64);
        if (packageInfoB.signatures == null || packageInfoB.signatures.length != 1 || (messageDigestA = a("SHA1")) == null) {
            return null;
        }
        return messageDigestA.digest(packageInfoB.signatures[0].toByteArray());
    }

    public static MessageDigest a(String str) {
        MessageDigest messageDigest;
        for (int i = 0; i < 2; i++) {
            try {
                messageDigest = MessageDigest.getInstance(str);
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }
}
