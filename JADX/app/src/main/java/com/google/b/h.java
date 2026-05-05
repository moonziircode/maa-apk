package com.google.b;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements Serializable, Iterable<Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f9053a = new C0192h(aa.f8917c);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f9054b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator<h> f9055d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9056c = 0;

    private interface d {
        byte[] a(byte[] bArr, int i, int i2);
    }

    public interface e extends Iterator<Byte> {
        byte a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(byte b2) {
        return b2 & 255;
    }

    public abstract byte a(int i2);

    protected abstract int a(int i2, int i3, int i4);

    public abstract h a(int i2, int i3);

    abstract void a(com.google.b.g gVar) throws IOException;

    protected abstract void a(byte[] bArr, int i2, int i3, int i4);

    abstract byte b(int i2);

    public abstract int b();

    protected abstract String b(Charset charset);

    public abstract boolean e();

    public abstract boolean equals(Object obj);

    public abstract com.google.b.i f();

    static {
        f9054b = com.google.b.d.a() ? new i() : new b();
        f9055d = new Comparator<h>() { // from class: com.google.b.h.2
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(h hVar, h hVar2) {
                e it = hVar.iterator();
                e it2 = hVar2.iterator();
                while (it.hasNext() && it2.hasNext()) {
                    int iCompare = Integer.compare(h.b(it.a()), h.b(it2.a()));
                    if (iCompare != 0) {
                        return iCompare;
                    }
                }
                return Integer.compare(hVar.b(), hVar2.b());
            }
        };
    }

    private static final class i implements d {
        private i() {
        }

        @Override // com.google.b.h.d
        public byte[] a(byte[] bArr, int i, int i2) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return bArr2;
        }
    }

    private static final class b implements d {
        private b() {
        }

        @Override // com.google.b.h.d
        public byte[] a(byte[] bArr, int i, int i2) {
            return Arrays.copyOfRange(bArr, i, i2 + i);
        }
    }

    h() {
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e iterator() {
        return new a() { // from class: com.google.b.h.1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f9058b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final int f9059c;

            {
                this.f9059c = h.this.b();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f9058b < this.f9059c;
            }

            @Override // com.google.b.h.e
            public byte a() {
                int i2 = this.f9058b;
                if (i2 >= this.f9059c) {
                    throw new NoSuchElementException();
                }
                this.f9058b = i2 + 1;
                return h.this.b(i2);
            }
        };
    }

    static abstract class a implements e {
        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(a());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public static h a(byte[] bArr, int i2, int i3) {
        b(i2, i2 + i3, bArr.length);
        return new C0192h(f9054b.a(bArr, i2, i3));
    }

    static h a(byte[] bArr) {
        return new C0192h(bArr);
    }

    static h b(byte[] bArr, int i2, int i3) {
        return new c(bArr, i2, i3);
    }

    public static h a(String str) {
        return new C0192h(str.getBytes(aa.f8915a));
    }

    public final byte[] c() {
        int iB = b();
        if (iB == 0) {
            return aa.f8917c;
        }
        byte[] bArr = new byte[iB];
        a(bArr, 0, 0, iB);
        return bArr;
    }

    public final String a(Charset charset) {
        return b() == 0 ? BuildConfig.FLAVOR : b(charset);
    }

    public final String d() {
        return a(aa.f8915a);
    }

    static abstract class g extends h {
        abstract boolean a(h hVar, int i, int i2);

        g() {
        }

        @Override // com.google.b.h, java.lang.Iterable
        public /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }
    }

    public final int hashCode() {
        int iA = this.f9056c;
        if (iA == 0) {
            int iB = b();
            iA = a(iB, 0, iB);
            if (iA == 0) {
                iA = 1;
            }
            this.f9056c = iA;
        }
        return iA;
    }

    static f c(int i2) {
        return new f(i2);
    }

    static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f9062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f9063b;

        private f(int i) {
            byte[] bArr = new byte[i];
            this.f9063b = bArr;
            this.f9062a = k.a(bArr);
        }

        public h a() {
            this.f9062a.c();
            return new C0192h(this.f9063b);
        }

        public k b() {
            return this.f9062a;
        }
    }

    protected final int g() {
        return this.f9056c;
    }

    static void b(int i2, int i3) {
        if (((i3 - (i2 + 1)) | i2) < 0) {
            if (i2 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i2);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i2 + ", " + i3);
        }
    }

    static int b(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i2 + " < 0");
        }
        if (i3 < i2) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i2 + ", " + i3);
        }
        throw new IndexOutOfBoundsException("End index: " + i3 + " >= " + i4);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(b()), h());
    }

    private String h() {
        if (b() <= 50) {
            return bn.a(this);
        }
        return bn.a(a(0, 47)) + "...";
    }

    /* JADX INFO: renamed from: com.google.b.h$h, reason: collision with other inner class name */
    private static class C0192h extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final byte[] f9064b;

        protected int h() {
            return 0;
        }

        C0192h(byte[] bArr) {
            Objects.requireNonNull(bArr);
            this.f9064b = bArr;
        }

        @Override // com.google.b.h
        public byte a(int i) {
            return this.f9064b[i];
        }

        @Override // com.google.b.h
        byte b(int i) {
            return this.f9064b[i];
        }

        @Override // com.google.b.h
        public int b() {
            return this.f9064b.length;
        }

        @Override // com.google.b.h
        public final h a(int i, int i2) {
            int iB = b(i, i2, b());
            if (iB == 0) {
                return h.f9053a;
            }
            return new c(this.f9064b, h() + i, iB);
        }

        @Override // com.google.b.h
        protected void a(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.f9064b, i, bArr, i2, i3);
        }

        @Override // com.google.b.h
        final void a(com.google.b.g gVar) throws IOException {
            gVar.a(this.f9064b, h(), b());
        }

        @Override // com.google.b.h
        protected final String b(Charset charset) {
            return new String(this.f9064b, h(), b(), charset);
        }

        @Override // com.google.b.h
        public final boolean e() {
            int iH = h();
            return bu.a(this.f9064b, iH, b() + iH);
        }

        @Override // com.google.b.h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof h) || b() != ((h) obj).b()) {
                return false;
            }
            if (b() == 0) {
                return true;
            }
            if (obj instanceof C0192h) {
                C0192h c0192h = (C0192h) obj;
                int iG = g();
                int iG2 = c0192h.g();
                if (iG == 0 || iG2 == 0 || iG == iG2) {
                    return a(c0192h, 0, b());
                }
                return false;
            }
            return obj.equals(this);
        }

        @Override // com.google.b.h.g
        final boolean a(h hVar, int i, int i2) {
            if (i2 > hVar.b()) {
                throw new IllegalArgumentException("Length too large: " + i2 + b());
            }
            int i3 = i + i2;
            if (i3 > hVar.b()) {
                throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + hVar.b());
            }
            if (hVar instanceof C0192h) {
                C0192h c0192h = (C0192h) hVar;
                byte[] bArr = this.f9064b;
                byte[] bArr2 = c0192h.f9064b;
                int iH = h() + i2;
                int iH2 = h();
                int iH3 = c0192h.h() + i;
                while (iH2 < iH) {
                    if (bArr[iH2] != bArr2[iH3]) {
                        return false;
                    }
                    iH2++;
                    iH3++;
                }
                return true;
            }
            return hVar.a(i, i3).equals(a(0, i2));
        }

        @Override // com.google.b.h
        protected final int a(int i, int i2, int i3) {
            return aa.a(i, this.f9064b, h() + i2, i3);
        }

        @Override // com.google.b.h
        public final com.google.b.i f() {
            return com.google.b.i.a(this.f9064b, h(), b(), true);
        }
    }

    private static final class c extends C0192h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9060c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f9061d;

        c(byte[] bArr, int i, int i2) {
            super(bArr);
            b(i, i + i2, bArr.length);
            this.f9060c = i;
            this.f9061d = i2;
        }

        @Override // com.google.b.h.C0192h, com.google.b.h
        public byte a(int i) {
            b(i, b());
            return this.f9064b[this.f9060c + i];
        }

        @Override // com.google.b.h.C0192h, com.google.b.h
        byte b(int i) {
            return this.f9064b[this.f9060c + i];
        }

        @Override // com.google.b.h.C0192h, com.google.b.h
        public int b() {
            return this.f9061d;
        }

        @Override // com.google.b.h.C0192h
        protected int h() {
            return this.f9060c;
        }

        @Override // com.google.b.h.C0192h, com.google.b.h
        protected void a(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.f9064b, h() + i, bArr, i2, i3);
        }
    }
}
