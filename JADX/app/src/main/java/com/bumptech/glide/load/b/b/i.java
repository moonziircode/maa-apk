package com.bumptech.glide.load.b.b;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f4032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4033d;

    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        int i;
        this.f4032c = aVar.f4035b;
        if (a(aVar.f4036c)) {
            i = aVar.i / 2;
        } else {
            i = aVar.i;
        }
        this.f4033d = i;
        int iA = a(aVar.f4036c, aVar.g, aVar.h);
        float fA = aVar.f4037d.a() * aVar.f4037d.b() * 4;
        int iRound = Math.round(aVar.f * fA);
        int iRound2 = Math.round(fA * aVar.e);
        int i2 = iA - i;
        int i3 = iRound2 + iRound;
        if (i3 <= i2) {
            this.f4031b = iRound2;
            this.f4030a = iRound;
        } else {
            float f = i2 / (aVar.f + aVar.e);
            this.f4031b = Math.round(aVar.e * f);
            this.f4030a = Math.round(f * aVar.f);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(a(this.f4031b));
            sb.append(", pool size: ");
            sb.append(a(this.f4030a));
            sb.append(", byte array size: ");
            sb.append(a(i));
            sb.append(", memory class limited? ");
            sb.append(i3 > iA);
            sb.append(", max size: ");
            sb.append(a(iA));
            sb.append(", memoryClass: ");
            sb.append(aVar.f4036c.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(a(aVar.f4036c));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    public int a() {
        return this.f4031b;
    }

    public int b() {
        return this.f4030a;
    }

    public int c() {
        return this.f4033d;
    }

    private static int a(ActivityManager activityManager, float f, float f2) {
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (a(activityManager)) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    private String a(int i) {
        return Formatter.formatFileSize(this.f4032c, i);
    }

    static boolean a(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f4034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f4035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ActivityManager f4036c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c f4037d;
        float f;
        float e = 2.0f;
        float g = 0.4f;
        float h = 0.33f;
        int i = 4194304;

        static {
            f4034a = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f = f4034a;
            this.f4035b = context;
            this.f4036c = (ActivityManager) context.getSystemService("activity");
            this.f4037d = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !i.a(this.f4036c)) {
                return;
            }
            this.f = 0.0f;
        }

        public i a() {
            return new i(this);
        }
    }

    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f4038a;

        b(DisplayMetrics displayMetrics) {
            this.f4038a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.b.b.i.c
        public int a() {
            return this.f4038a.widthPixels;
        }

        @Override // com.bumptech.glide.load.b.b.i.c
        public int b() {
            return this.f4038a.heightPixels;
        }
    }
}
