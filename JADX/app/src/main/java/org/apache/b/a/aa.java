package org.apache.b.a;

import java.io.IOException;
import java.util.Calendar;
import java.util.zip.CRC32;
import org.apache.b.a.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f18222a = x.a(8448);

    static void a(Calendar calendar, long j, byte[] bArr, int i) {
        calendar.setTimeInMillis(j);
        if (calendar.get(1) < 1980) {
            byte[] bArr2 = f18222a;
            System.arraycopy(bArr2, 0, bArr, i, bArr2.length);
        } else {
            x.a((calendar.get(13) >> 1) | ((r5 - 1980) << 25) | ((calendar.get(2) + 1) << 21) | (calendar.get(5) << 16) | (calendar.get(11) << 11) | (calendar.get(12) << 5), bArr, i);
        }
    }

    public static long a(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, ((int) ((j >> 25) & 127)) + 1980);
        calendar.set(2, ((int) ((j >> 21) & 15)) - 1);
        calendar.set(5, ((int) (j >> 16)) & 31);
        calendar.set(11, ((int) (j >> 11)) & 31);
        calendar.set(12, ((int) (j >> 5)) & 63);
        calendar.set(13, ((int) (j << 1)) & 62);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    static void a(u uVar, byte[] bArr, byte[] bArr2) {
        String strA;
        k kVar = (k) uVar.b(k.f18247a);
        String name = uVar.getName();
        String strA2 = a(kVar, bArr);
        if (strA2 != null && !name.equals(strA2)) {
            uVar.a(strA2);
        }
        if (bArr2 == null || bArr2.length <= 0 || (strA = a((j) uVar.b(j.f18246a), bArr2)) == null) {
            return;
        }
        uVar.setComment(strA);
    }

    private static String a(a aVar, byte[] bArr) {
        if (aVar != null) {
            CRC32 crc32 = new CRC32();
            crc32.update(bArr);
            if (crc32.getValue() == aVar.af_()) {
                try {
                    return t.f18270a.a(aVar.b());
                } catch (IOException unused) {
                }
            }
        }
        return null;
    }

    static byte[] a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private static boolean b(u uVar) {
        return !uVar.g().b();
    }

    private static boolean c(u uVar) {
        return uVar.getMethod() == 0 || uVar.getMethod() == 8;
    }

    static void a(u uVar) throws n {
        if (!b(uVar)) {
            throw new n(n.a.f18256a, uVar);
        }
        if (!c(uVar)) {
            throw new n(n.a.f18257b, uVar);
        }
    }
}
