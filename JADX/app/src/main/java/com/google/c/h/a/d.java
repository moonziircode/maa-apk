package com.google.c.h.a;

import com.google.c.c.l;
import java.io.UnsupportedEncodingException;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f9441a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00db A[LOOP:0: B:52:0x001e->B:49:0x00db, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ba A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.google.c.c.e a(byte[] r17, com.google.c.h.a.j r18, com.google.c.h.a.f r19, java.util.Map<com.google.c.e, ?> r20) throws com.google.c.g {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.c.h.a.d.a(byte[], com.google.c.h.a.j, com.google.c.h.a.f, java.util.Map):com.google.c.c.e");
    }

    private static void a(com.google.c.c.c cVar, StringBuilder sb, int i) throws com.google.c.g {
        if (i * 13 > cVar.c()) {
            throw com.google.c.g.a();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iA = cVar.a(13);
            int i3 = (iA % 96) | ((iA / 96) << 8);
            int i4 = i3 + (i3 < 2560 ? 41377 : 42657);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        try {
            sb.append(new String(bArr, "GB2312"));
        } catch (UnsupportedEncodingException unused) {
            throw com.google.c.g.a();
        }
    }

    private static void b(com.google.c.c.c cVar, StringBuilder sb, int i) throws com.google.c.g {
        if (i * 13 > cVar.c()) {
            throw com.google.c.g.a();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iA = cVar.a(13);
            int i3 = (iA % 192) | ((iA / 192) << 8);
            int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        try {
            sb.append(new String(bArr, "SJIS"));
        } catch (UnsupportedEncodingException unused) {
            throw com.google.c.g.a();
        }
    }

    private static void a(com.google.c.c.c cVar, StringBuilder sb, int i, com.google.c.c.d dVar, Collection<byte[]> collection, Map<com.google.c.e, ?> map) throws com.google.c.g {
        String strName;
        if ((i << 3) > cVar.c()) {
            throw com.google.c.g.a();
        }
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) cVar.a(8);
        }
        if (dVar == null) {
            strName = l.a(bArr, map);
        } else {
            strName = dVar.name();
        }
        try {
            sb.append(new String(bArr, strName));
            collection.add(bArr);
        } catch (UnsupportedEncodingException unused) {
            throw com.google.c.g.a();
        }
    }

    private static char a(int i) throws com.google.c.g {
        char[] cArr = f9441a;
        if (i >= cArr.length) {
            throw com.google.c.g.a();
        }
        return cArr[i];
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(com.google.c.c.c r3, java.lang.StringBuilder r4, int r5, boolean r6) throws com.google.c.g {
        /*
            int r0 = r4.length()
        L4:
            r1 = 1
            if (r5 <= r1) goto L2d
            int r1 = r3.c()
            r2 = 11
            if (r1 < r2) goto L28
            int r1 = r3.a(r2)
            int r2 = r1 / 45
            char r2 = a(r2)
            r4.append(r2)
            int r1 = r1 % 45
            char r1 = a(r1)
            r4.append(r1)
            int r5 = r5 + (-2)
            goto L4
        L28:
            com.google.c.g r3 = com.google.c.g.a()
            throw r3
        L2d:
            if (r5 != r1) goto L47
            int r5 = r3.c()
            r2 = 6
            if (r5 < r2) goto L42
            int r3 = r3.a(r2)
            char r3 = a(r3)
            r4.append(r3)
            goto L47
        L42:
            com.google.c.g r3 = com.google.c.g.a()
            throw r3
        L47:
            if (r6 == 0) goto L72
        L49:
            int r3 = r4.length()
            if (r0 >= r3) goto L72
            char r3 = r4.charAt(r0)
            r5 = 37
            if (r3 != r5) goto L6f
            int r3 = r4.length()
            int r3 = r3 - r1
            if (r0 >= r3) goto L6a
            int r3 = r0 + 1
            char r6 = r4.charAt(r3)
            if (r6 != r5) goto L6a
            r4.deleteCharAt(r3)
            goto L6f
        L6a:
            r3 = 29
            r4.setCharAt(r0, r3)
        L6f:
            int r0 = r0 + 1
            goto L49
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.c.h.a.d.a(com.google.c.c.c, java.lang.StringBuilder, int, boolean):void");
    }

    private static void c(com.google.c.c.c cVar, StringBuilder sb, int i) throws com.google.c.g {
        while (i >= 3) {
            if (cVar.c() < 10) {
                throw com.google.c.g.a();
            }
            int iA = cVar.a(10);
            if (iA >= 1000) {
                throw com.google.c.g.a();
            }
            sb.append(a(iA / 100));
            sb.append(a((iA / 10) % 10));
            sb.append(a(iA % 10));
            i -= 3;
        }
        if (i == 2) {
            if (cVar.c() < 7) {
                throw com.google.c.g.a();
            }
            int iA2 = cVar.a(7);
            if (iA2 >= 100) {
                throw com.google.c.g.a();
            }
            sb.append(a(iA2 / 10));
            sb.append(a(iA2 % 10));
            return;
        }
        if (i == 1) {
            if (cVar.c() < 4) {
                throw com.google.c.g.a();
            }
            int iA3 = cVar.a(4);
            if (iA3 >= 10) {
                throw com.google.c.g.a();
            }
            sb.append(a(iA3));
        }
    }

    private static int a(com.google.c.c.c cVar) throws com.google.c.g {
        int iA = cVar.a(8);
        if ((iA & 128) == 0) {
            return iA & 127;
        }
        if ((iA & 192) == 128) {
            return cVar.a(8) | ((iA & 63) << 8);
        }
        if ((iA & 224) == 192) {
            return cVar.a(16) | ((iA & 31) << 16);
        }
        throw com.google.c.g.a();
    }
}
