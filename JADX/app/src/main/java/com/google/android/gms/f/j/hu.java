package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class hu implements Serializable, Iterable<Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<hu> f6014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final hu f6015b = new hr(jf.f6068c);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ht f6016d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6017c = 0;

    static {
        int i = hf.f6001a;
        f6016d = new ht(null);
        f6014a = new hm();
    }

    hu() {
    }

    public static hu a(String str) {
        return new hr(str.getBytes(jf.f6066a));
    }

    public static hu a(byte[] bArr, int i, int i2) {
        b(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new hr(bArr2);
    }

    public abstract byte a(int i);

    protected abstract int a(int i, int i2, int i3);

    public abstract hu a(int i, int i2);

    protected abstract String a(Charset charset);

    abstract void a(hj hjVar) throws IOException;

    abstract byte b(int i);

    public abstract int b();

    public final String b(Charset charset) {
        return b() == 0 ? BuildConfig.FLAVOR : a(charset);
    }

    public abstract boolean c();

    protected final int d() {
        return this.f6017c;
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iA = this.f6017c;
        if (iA == 0) {
            int iB = b();
            iA = a(iB, 0, iB);
            if (iA == 0) {
                iA = 1;
            }
            this.f6017c = iA;
        }
        return iA;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new hk(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(b());
        objArr[2] = b() <= 50 ? lg.a(this) : String.valueOf(lg.a(a(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    static int b(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }
}
