package com.google.android.gms.f.d;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class ep extends em {
    ep() {
    }

    private static int a(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            return el.b(i);
        }
        if (i2 == 1) {
            return el.b(i, ej.a(bArr, j));
        }
        if (i2 == 2) {
            return el.b(i, ej.a(bArr, j), ej.a(bArr, j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0061, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008b, code lost:
    
        return -1;
     */
    @Override // com.google.android.gms.f.d.em
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final int a(int r16, byte[] r17, int r18, int r19) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.ep.a(int, byte[], int, int):int");
    }

    @Override // com.google.android.gms.f.d.em
    final int a(CharSequence charSequence, byte[] bArr, int i, int i2) {
        char c2;
        long j;
        long j2;
        long j3;
        int i3;
        char cCharAt;
        long j4 = i;
        long j5 = ((long) i2) + j4;
        int length = charSequence.length();
        if (length > i2 || bArr.length - i2 < i) {
            char cCharAt2 = charSequence.charAt(length - 1);
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(cCharAt2);
            sb.append(" at index ");
            sb.append(i + i2);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i4 = 0;
        while (true) {
            c2 = 128;
            j = 1;
            if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                break;
            }
            ej.a(bArr, j4, (byte) cCharAt);
            i4++;
            j4 = 1 + j4;
        }
        if (i4 == length) {
            return (int) j4;
        }
        while (i4 < length) {
            char cCharAt3 = charSequence.charAt(i4);
            if (cCharAt3 >= c2 || j4 >= j5) {
                if (cCharAt3 < 2048 && j4 <= j5 - 2) {
                    long j6 = j4 + j;
                    ej.a(bArr, j4, (byte) ((cCharAt3 >>> 6) | 960));
                    ej.a(bArr, j6, (byte) ((cCharAt3 & '?') | 128));
                    j2 = j6 + j;
                    j3 = j;
                } else {
                    if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || j4 > j5 - 3) {
                        if (j4 > j5 - 4) {
                            if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i3)))) {
                                throw new eo(i4, length);
                            }
                            StringBuilder sb2 = new StringBuilder(46);
                            sb2.append("Failed writing ");
                            sb2.append(cCharAt3);
                            sb2.append(" at index ");
                            sb2.append(j4);
                            throw new ArrayIndexOutOfBoundsException(sb2.toString());
                        }
                        int i5 = i4 + 1;
                        if (i5 != length) {
                            char cCharAt4 = charSequence.charAt(i5);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                long j7 = j4 + 1;
                                ej.a(bArr, j4, (byte) ((codePoint >>> 18) | 240));
                                long j8 = j7 + 1;
                                ej.a(bArr, j7, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j9 = j8 + 1;
                                ej.a(bArr, j8, (byte) (((codePoint >>> 6) & 63) | 128));
                                j3 = 1;
                                j2 = j9 + 1;
                                ej.a(bArr, j9, (byte) ((codePoint & 63) | 128));
                                i4 = i5;
                            } else {
                                i4 = i5;
                            }
                        }
                        throw new eo(i4 - 1, length);
                    }
                    long j10 = j4 + j;
                    ej.a(bArr, j4, (byte) ((cCharAt3 >>> '\f') | 480));
                    long j11 = j10 + j;
                    ej.a(bArr, j10, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                    ej.a(bArr, j11, (byte) ((cCharAt3 & '?') | 128));
                    j2 = j11 + 1;
                    j3 = 1;
                }
                i4++;
                c2 = 128;
                long j12 = j3;
                j4 = j2;
                j = j12;
            } else {
                long j13 = j4 + j;
                ej.a(bArr, j4, (byte) cCharAt3);
                j3 = j;
                j2 = j13;
            }
            i4++;
            c2 = 128;
            long j122 = j3;
            j4 = j2;
            j = j122;
        }
        return (int) j4;
    }

    @Override // com.google.android.gms.f.d.em
    final void a(CharSequence charSequence, ByteBuffer byteBuffer) {
        char c2;
        int i;
        long j;
        int i2;
        char cCharAt;
        ByteBuffer byteBuffer2 = byteBuffer;
        long jA = ej.a(byteBuffer);
        long jPosition = ((long) byteBuffer.position()) + jA;
        long jLimit = ((long) byteBuffer.limit()) + jA;
        int length = charSequence.length();
        if (length > jLimit - jPosition) {
            char cCharAt2 = charSequence.charAt(length - 1);
            int iLimit = byteBuffer.limit();
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(cCharAt2);
            sb.append(" at index ");
            sb.append(iLimit);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i3 = 0;
        while (true) {
            c2 = 128;
            if (i3 >= length || (cCharAt = charSequence.charAt(i3)) >= 128) {
                break;
            }
            ej.a(jPosition, (byte) cCharAt);
            i3++;
            jPosition++;
        }
        if (i3 == length) {
            i = (int) (jPosition - jA);
        } else {
            while (i3 < length) {
                char cCharAt3 = charSequence.charAt(i3);
                if (cCharAt3 < c2 && jPosition < jLimit) {
                    ej.a(jPosition, (byte) cCharAt3);
                    jPosition++;
                    j = jA;
                } else if (cCharAt3 >= 2048 || jPosition > jLimit - 2) {
                    j = jA;
                    if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || jPosition > jLimit - 3) {
                        if (jPosition > jLimit - 4) {
                            if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i2 = i3 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i2)))) {
                                throw new eo(i3, length);
                            }
                            StringBuilder sb2 = new StringBuilder(46);
                            sb2.append("Failed writing ");
                            sb2.append(cCharAt3);
                            sb2.append(" at index ");
                            sb2.append(jPosition);
                            throw new ArrayIndexOutOfBoundsException(sb2.toString());
                        }
                        int i4 = i3 + 1;
                        if (i4 != length) {
                            char cCharAt4 = charSequence.charAt(i4);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                long j2 = jPosition + 1;
                                ej.a(jPosition, (byte) ((codePoint >>> 18) | 240));
                                long j3 = j2 + 1;
                                ej.a(j2, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j4 = j3 + 1;
                                ej.a(j3, (byte) (((codePoint >>> 6) & 63) | 128));
                                long j5 = j4 + 1;
                                ej.a(j4, (byte) ((codePoint & 63) | 128));
                                i3 = i4;
                                jPosition = j5;
                            } else {
                                i3 = i4;
                            }
                        }
                        throw new eo(i3 - 1, length);
                    }
                    long j6 = jPosition + 1;
                    ej.a(jPosition, (byte) ((cCharAt3 >>> '\f') | 480));
                    long j7 = j6 + 1;
                    ej.a(j6, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                    ej.a(j7, (byte) ((cCharAt3 & '?') | 128));
                    jPosition = j7 + 1;
                } else {
                    j = jA;
                    long j8 = jPosition + 1;
                    ej.a(jPosition, (byte) ((cCharAt3 >>> 6) | 960));
                    ej.a(j8, (byte) ((cCharAt3 & '?') | 128));
                    jPosition = j8 + 1;
                }
                i3++;
                jA = j;
                c2 = 128;
            }
            i = (int) (jPosition - jA);
            byteBuffer2 = byteBuffer;
        }
        byteBuffer2.position(i);
    }
}
