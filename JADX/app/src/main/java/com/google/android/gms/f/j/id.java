package com.google.android.gms.f.j;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class id extends hj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f6028b = Logger.getLogger(id.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f6029c = ls.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ie f6030a;

    private id() {
    }

    /* synthetic */ id(ic icVar) {
    }

    @Deprecated
    static int a(int i, kf kfVar, kq kqVar) {
        int iF = f(i << 3);
        int i2 = iF + iF;
        hd hdVar = (hd) kfVar;
        int iAi = hdVar.ai();
        if (iAi == -1) {
            iAi = kqVar.a(hdVar);
            hdVar.c(iAi);
        }
        return i2 + iAi;
    }

    public static int a(hu huVar) {
        int iB = huVar.b();
        return f(iB) + iB;
    }

    public static int a(jk jkVar) {
        int iA = jkVar.a();
        return f(iA) + iA;
    }

    static int a(kf kfVar, kq kqVar) {
        hd hdVar = (hd) kfVar;
        int iAi = hdVar.ai();
        if (iAi == -1) {
            iAi = kqVar.a(hdVar);
            hdVar.c(iAi);
        }
        return f(iAi) + iAi;
    }

    public static id a(byte[] bArr) {
        return new ia(bArr, 0, bArr.length);
    }

    public static int b(String str) {
        int length;
        try {
            length = lx.a(str);
        } catch (lw unused) {
            length = str.getBytes(jf.f6066a).length;
        }
        return f(length) + length;
    }

    public static int c(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int d(int i) {
        if (i >= 0) {
            return f(i);
        }
        return 10;
    }

    public static int e(int i) {
        return f(i << 3);
    }

    public static int f(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public abstract int a();

    public abstract void a(byte b2) throws IOException;

    public abstract void a(int i) throws IOException;

    public abstract void a(int i, int i2) throws IOException;

    public abstract void a(int i, long j) throws IOException;

    public abstract void a(int i, hu huVar) throws IOException;

    public abstract void a(int i, String str) throws IOException;

    public abstract void a(int i, boolean z) throws IOException;

    public abstract void a(long j) throws IOException;

    final void a(String str, lw lwVar) throws IOException {
        f6028b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) lwVar);
        byte[] bytes = str.getBytes(jf.f6066a);
        try {
            int length = bytes.length;
            c(length);
            b(bytes, 0, length);
        } catch (ib e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new ib(e2);
        }
    }

    public final void b() {
        if (a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void b(int i) throws IOException;

    public abstract void b(int i, int i2) throws IOException;

    public abstract void b(int i, long j) throws IOException;

    public abstract void b(long j) throws IOException;

    public abstract void b(byte[] bArr, int i, int i2) throws IOException;

    public abstract void c(int i) throws IOException;

    public abstract void c(int i, int i2) throws IOException;

    public abstract void d(int i, int i2) throws IOException;
}
