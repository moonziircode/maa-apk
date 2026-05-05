package com.google.c.c.a;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static int a(float f) {
        return (int) (f + (f < 0.0f ? -0.5f : 0.5f));
    }

    public static float a(float f, float f2, float f3, float f4) {
        double d2 = f - f3;
        double d3 = f2 - f4;
        return (float) Math.sqrt((d2 * d2) + (d3 * d3));
    }

    public static float a(int i, int i2, int i3, int i4) {
        double d2 = i - i3;
        double d3 = i2 - i4;
        return (float) Math.sqrt((d2 * d2) + (d3 * d3));
    }

    public static int a(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        return i;
    }
}
