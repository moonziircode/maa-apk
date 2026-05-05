package com.google.android.gms.f.d;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class ad implements Serializable, Iterable<Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad f5365a = new ak(bl.f5453b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ah f5366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5367c = 0;

    static {
        f5366b = x.a() ? new al(null) : new af(null);
    }

    ad() {
    }

    public static ad a(String str) {
        return new ak(str.getBytes(bl.f5452a));
    }

    public static ad a(byte[] bArr, int i, int i2) {
        return new ak(f5366b.a(bArr, i, i2));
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

    static ai b(int i) {
        return new ai(i, null);
    }

    public abstract byte a(int i);

    public abstract int a();

    protected abstract int a(int i, int i2, int i3);

    public abstract ad a(int i, int i2);

    protected abstract String a(Charset charset);

    abstract void a(ac acVar) throws IOException;

    public final String b() {
        return a() == 0 ? BuildConfig.FLAVOR : a(bl.f5452a);
    }

    public abstract boolean c();

    protected final int d() {
        return this.f5367c;
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iA = this.f5367c;
        if (iA == 0) {
            int iA2 = a();
            iA = a(iA2, 0, iA2);
            if (iA == 0) {
                iA = 1;
            }
            this.f5367c = iA;
        }
        return iA;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new ae(this);
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(a()));
    }
}
