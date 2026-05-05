package com.bumptech.glide.load.d.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final File f4328a = new File("/proc/self/fd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile r f4329b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4331d;
    private final int e;
    private int f;
    private boolean g = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4330c = b();

    public static r a() {
        if (f4329b == null) {
            synchronized (r.class) {
                if (f4329b == null) {
                    f4329b = new r();
                }
            }
        }
        return f4329b;
    }

    r() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f4331d = 20000;
            this.e = 0;
        } else {
            this.f4331d = 700;
            this.e = 128;
        }
    }

    public boolean a(int i, int i2, boolean z, boolean z2) {
        int i3;
        return z && this.f4330c && Build.VERSION.SDK_INT >= 26 && !z2 && i >= (i3 = this.e) && i2 >= i3 && c();
    }

    boolean a(int i, int i2, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean zA = a(i, i2, z, z2);
        if (zA) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zA;
    }

    private static boolean b() {
        if (Build.MODEL == null || Build.MODEL.length() < 7) {
            return true;
        }
        String strSubstring = Build.MODEL.substring(0, 7);
        strSubstring.hashCode();
        switch (strSubstring) {
            case "SM-A520":
            case "SM-G930":
            case "SM-G935":
            case "SM-G960":
            case "SM-G965":
            case "SM-J720":
            case "SM-N935":
                if (Build.VERSION.SDK_INT != 26) {
                }
                break;
        }
        return true;
    }

    private synchronized boolean c() {
        boolean z = true;
        int i = this.f + 1;
        this.f = i;
        if (i >= 50) {
            this.f = 0;
            int length = f4328a.list().length;
            if (length >= this.f4331d) {
                z = false;
            }
            this.g = z;
            if (!z && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + this.f4331d);
            }
        }
        return this.g;
    }
}
