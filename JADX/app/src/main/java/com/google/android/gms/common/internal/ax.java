package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f5131a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f5132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f5133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f5134d;

    public static int a(Context context) {
        b(context);
        return f5134d;
    }

    private static void b(Context context) {
        synchronized (f5131a) {
            if (f5132b) {
                return;
            }
            f5132b = true;
            try {
                Bundle bundle = com.google.android.gms.common.c.c.a(context).a(context.getPackageName(), 128).metaData;
                if (bundle == null) {
                    return;
                }
                f5133c = bundle.getString("com.google.app.id");
                f5134d = bundle.getInt("com.google.android.gms.version");
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("MetadataValueReader", "This should never happen.", e);
            }
        }
    }
}
