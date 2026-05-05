package com.google.c.h.c;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[][] f9482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9484c;

    public b(int i, int i2) {
        this.f9482a = (byte[][]) Array.newInstance((Class<?>) byte.class, i2, i);
        this.f9483b = i;
        this.f9484c = i2;
    }

    public int a() {
        return this.f9484c;
    }

    public int b() {
        return this.f9483b;
    }

    public byte a(int i, int i2) {
        return this.f9482a[i2][i];
    }

    public byte[][] c() {
        return this.f9482a;
    }

    public void a(int i, int i2, int i3) {
        this.f9482a[i2][i] = (byte) i3;
    }

    public void a(int i, int i2, boolean z) {
        this.f9482a[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    public void a(byte b2) {
        for (byte[] bArr : this.f9482a) {
            Arrays.fill(bArr, b2);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f9483b * 2 * this.f9484c) + 2);
        for (int i = 0; i < this.f9484c; i++) {
            byte[] bArr = this.f9482a[i];
            for (int i2 = 0; i2 < this.f9483b; i2++) {
                byte b2 = bArr[i2];
                if (b2 == 0) {
                    sb.append(" 0");
                } else if (b2 == 1) {
                    sb.append(" 1");
                } else {
                    sb.append("  ");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
