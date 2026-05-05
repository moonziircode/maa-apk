package com.google.android.gms.f.d;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class gm {
    private static int a(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    private static long a(long j, long j2, long j3) {
        long j4 = (j ^ j2) * j3;
        long j5 = ((j4 ^ (j4 >>> 47)) ^ j2) * j3;
        return (j5 ^ (j5 >>> 47)) * j3;
    }

    public static long a(byte[] bArr) {
        int length = bArr.length;
        if (length < 0 || length > bArr.length) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("Out of bound index with offput: 0 and length: ");
            sb.append(length);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        int i = 37;
        char c2 = 0;
        if (length <= 32) {
            if (length > 16) {
                long j = ((long) (length << 1)) - 7286425919675154353L;
                long jB = b(bArr, 0) * (-5435081209227447693L);
                long jB2 = b(bArr, 8);
                int i2 = length + 0;
                long jB3 = b(bArr, i2 - 8) * j;
                return a(Long.rotateRight(jB + jB2, 43) + Long.rotateRight(jB3, 30) + (b(bArr, i2 - 16) * (-7286425919675154353L)), jB + Long.rotateRight(jB2 - 7286425919675154353L, 18) + jB3, j);
            }
            if (length >= 8) {
                long j2 = ((long) (length << 1)) - 7286425919675154353L;
                long jB4 = b(bArr, 0) - 7286425919675154353L;
                long jB5 = b(bArr, (length + 0) - 8);
                return a((Long.rotateRight(jB5, 37) * j2) + jB4, (Long.rotateRight(jB4, 25) + jB5) * j2, j2);
            }
            if (length >= 4) {
                return a(((long) length) + ((((long) a(bArr, 0)) & 4294967295L) << 3), ((long) a(bArr, (length + 0) - 4)) & 4294967295L, ((long) (length << 1)) - 7286425919675154353L);
            }
            if (length <= 0) {
                return -7286425919675154353L;
            }
            long j3 = (((long) ((bArr[0] & 255) + ((bArr[(length >> 1) + 0] & 255) << 8))) * (-7286425919675154353L)) ^ (((long) (length + ((bArr[(length - 1) + 0] & 255) << 2))) * (-4348849565147123417L));
            return (j3 ^ (j3 >>> 47)) * (-7286425919675154353L);
        }
        if (length <= 64) {
            long j4 = ((long) (length << 1)) - 7286425919675154353L;
            long jB6 = b(bArr, 0) * (-7286425919675154353L);
            long jB7 = b(bArr, 8);
            int i3 = length + 0;
            long jB8 = b(bArr, i3 - 8) * j4;
            long jRotateRight = Long.rotateRight(jB6 + jB7, 43) + Long.rotateRight(jB8, 30) + (b(bArr, i3 - 16) * (-7286425919675154353L));
            long jA = a(jRotateRight, Long.rotateRight((-7286425919675154353L) + jB7, 18) + jB6 + jB8, j4);
            long jB9 = b(bArr, 16) * j4;
            long jB10 = b(bArr, 24);
            long jB11 = (jRotateRight + b(bArr, i3 - 32)) * j4;
            return a(Long.rotateRight(jB9 + jB10, 43) + Long.rotateRight(jB11, 30) + ((jA + b(bArr, i3 - 24)) * j4), jB9 + Long.rotateRight(jB10 + jB6, 18) + jB11, j4);
        }
        long j5 = 2480279821605975764L;
        long j6 = 1390051526045402406L;
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long jB12 = b(bArr, 0) + 95310865018149119L;
        int i4 = length - 1;
        int i5 = ((i4 / 64) << 6) + 0;
        int i6 = i4 & 63;
        int i7 = (i5 + i6) - 63;
        int i8 = 0;
        while (true) {
            long jRotateRight2 = Long.rotateRight(jB12 + j5 + jArr[c2] + b(bArr, i8 + 8), i) * (-5435081209227447693L);
            long jRotateRight3 = Long.rotateRight(j5 + jArr[1] + b(bArr, i8 + 48), 42) * (-5435081209227447693L);
            long j7 = jRotateRight2 ^ jArr2[1];
            long jB13 = jRotateRight3 + jArr[0] + b(bArr, i8 + 40);
            long jRotateRight4 = Long.rotateRight(j6 + jArr2[0], 33) * (-5435081209227447693L);
            int i9 = i6;
            int i10 = i5;
            a(bArr, i8, jArr[1] * (-5435081209227447693L), j7 + jArr2[0], jArr);
            a(bArr, i8 + 32, jRotateRight4 + jArr2[1], jB13 + b(bArr, i8 + 16), jArr2);
            int i11 = i8 + 64;
            if (i11 == i10) {
                long j8 = ((255 & j7) << 1) - 5435081209227447693L;
                jArr2[0] = jArr2[0] + ((long) i9);
                jArr[0] = jArr[0] + jArr2[0];
                jArr2[0] = jArr2[0] + jArr[0];
                long jRotateRight5 = Long.rotateRight(jRotateRight4 + jB13 + jArr[0] + b(bArr, i7 + 8), 37) * j8;
                long jRotateRight6 = Long.rotateRight(jB13 + jArr[1] + b(bArr, i7 + 48), 42) * j8;
                long j9 = jRotateRight5 ^ (jArr2[1] * 9);
                long jB14 = jRotateRight6 + (jArr[0] * 9) + b(bArr, i7 + 40);
                long jRotateRight7 = Long.rotateRight(j7 + jArr2[0], 33) * j8;
                a(bArr, i7, jArr[1] * j8, j9 + jArr2[0], jArr);
                a(bArr, i7 + 32, jArr2[1] + jRotateRight7, b(bArr, i7 + 16) + jB14, jArr2);
                return a(a(jArr[0], jArr2[0], j8) + (((jB14 >>> 47) ^ jB14) * (-4348849565147123417L)) + j9, a(jArr[1], jArr2[1], j8) + jRotateRight7, j8);
            }
            i8 = i11;
            i5 = i10;
            i6 = i9;
            j6 = j7;
            j5 = jB13;
            jB12 = jRotateRight4;
            i = 37;
            c2 = 0;
        }
    }

    private static void a(byte[] bArr, int i, long j, long j2, long[] jArr) {
        long jB = b(bArr, i);
        long jB2 = b(bArr, i + 8);
        long jB3 = b(bArr, i + 16);
        long jB4 = b(bArr, i + 24);
        long j3 = j + jB;
        long j4 = jB2 + j3 + jB3;
        long jRotateRight = Long.rotateRight(j2 + j3 + jB4, 21) + Long.rotateRight(j4, 44);
        jArr[0] = j4 + jB4;
        jArr[1] = jRotateRight + j3;
    }

    private static long b(byte[] bArr, int i) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, 8);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getLong();
    }
}
