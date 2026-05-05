package com.google.firebase.crashlytics.a.d;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
class c implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f9770b = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f9771a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RandomAccessFile f9772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9773d;
    private a e;
    private a f;
    private final byte[] g = new byte[16];

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.d.c$c, reason: collision with other inner class name */
    public interface InterfaceC0202c {
        void a(InputStream inputStream, int i) throws IOException;
    }

    public c(File file) throws IOException {
        if (!file.exists()) {
            a(file);
        }
        this.f9772c = b(file);
        e();
    }

    private static void b(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    private static void a(byte[] bArr, int... iArr) {
        int i = 0;
        for (int i2 : iArr) {
            b(bArr, i, i2);
            i += 4;
        }
    }

    private static int a(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    private void e() throws IOException {
        this.f9772c.seek(0L);
        this.f9772c.readFully(this.g);
        int iA = a(this.g, 0);
        this.f9771a = iA;
        if (iA > this.f9772c.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f9771a + ", Actual length: " + this.f9772c.length());
        }
        this.f9773d = a(this.g, 4);
        int iA2 = a(this.g, 8);
        int iA3 = a(this.g, 12);
        this.e = a(iA2);
        this.f = a(iA3);
    }

    private void a(int i, int i2, int i3, int i4) throws IOException {
        a(this.g, i, i2, i3, i4);
        this.f9772c.seek(0L);
        this.f9772c.write(this.g);
    }

    private a a(int i) throws IOException {
        if (i == 0) {
            return a.f9777a;
        }
        this.f9772c.seek(i);
        return new a(i, this.f9772c.readInt());
    }

    private static void a(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileB = b(file2);
        try {
            randomAccessFileB.setLength(4096L);
            randomAccessFileB.seek(0L);
            byte[] bArr = new byte[16];
            a(bArr, 4096, 0, 0, 0);
            randomAccessFileB.write(bArr);
            randomAccessFileB.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileB.close();
            throw th;
        }
    }

    private static RandomAccessFile b(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b(int i) {
        int i2 = this.f9771a;
        return i < i2 ? i : (i + 16) - i2;
    }

    private void a(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iB = b(i);
        int i4 = iB + i3;
        int i5 = this.f9771a;
        if (i4 <= i5) {
            this.f9772c.seek(iB);
            this.f9772c.write(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iB;
        this.f9772c.seek(iB);
        this.f9772c.write(bArr, i2, i6);
        this.f9772c.seek(16L);
        this.f9772c.write(bArr, i2 + i6, i3 - i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iB = b(i);
        int i4 = iB + i3;
        int i5 = this.f9771a;
        if (i4 <= i5) {
            this.f9772c.seek(iB);
            this.f9772c.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iB;
        this.f9772c.seek(iB);
        this.f9772c.readFully(bArr, i2, i6);
        this.f9772c.seek(16L);
        this.f9772c.readFully(bArr, i2 + i6, i3 - i6);
    }

    public void a(byte[] bArr) throws IOException {
        a(bArr, 0, bArr.length);
    }

    public synchronized void a(byte[] bArr, int i, int i2) throws IOException {
        b(bArr, "buffer");
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        c(i2);
        boolean zB = b();
        a aVar = new a(zB ? 16 : b(this.f.f9778b + 4 + this.f.f9779c), i2);
        b(this.g, 0, i2);
        a(aVar.f9778b, this.g, 0, 4);
        a(aVar.f9778b + 4, bArr, i, i2);
        a(this.f9771a, this.f9773d + 1, zB ? aVar.f9778b : this.e.f9778b, aVar.f9778b);
        this.f = aVar;
        this.f9773d++;
        if (zB) {
            this.e = aVar;
        }
    }

    public int a() {
        if (this.f9773d == 0) {
            return 16;
        }
        if (this.f.f9778b >= this.e.f9778b) {
            return (this.f.f9778b - this.e.f9778b) + 4 + this.f.f9779c + 16;
        }
        return (((this.f.f9778b + 4) + this.f.f9779c) + this.f9771a) - this.e.f9778b;
    }

    private int f() {
        return this.f9771a - a();
    }

    public synchronized boolean b() {
        return this.f9773d == 0;
    }

    private void c(int i) throws IOException {
        int i2 = i + 4;
        int iF = f();
        if (iF >= i2) {
            return;
        }
        int i3 = this.f9771a;
        do {
            iF += i3;
            i3 <<= 1;
        } while (iF < i2);
        d(i3);
        int iB = b(this.f.f9778b + 4 + this.f.f9779c);
        if (iB < this.e.f9778b) {
            FileChannel channel = this.f9772c.getChannel();
            channel.position(this.f9771a);
            long j = iB - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        if (this.f.f9778b < this.e.f9778b) {
            int i4 = (this.f9771a + this.f.f9778b) - 16;
            a(i3, this.f9773d, this.e.f9778b, i4);
            this.f = new a(i4, this.f.f9779c);
        } else {
            a(i3, this.f9773d, this.e.f9778b, this.f.f9778b);
        }
        this.f9771a = i3;
    }

    private void d(int i) throws IOException {
        this.f9772c.setLength(i);
        this.f9772c.getChannel().force(true);
    }

    public synchronized void a(InterfaceC0202c interfaceC0202c) throws IOException {
        int iB = this.e.f9778b;
        for (int i = 0; i < this.f9773d; i++) {
            a aVarA = a(iB);
            interfaceC0202c.a(new b(aVarA), aVarA.f9779c);
            iB = b(aVarA.f9778b + 4 + aVarA.f9779c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T b(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    private final class b extends InputStream {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f9782c;

        private b(a aVar) {
            this.f9781b = c.this.b(aVar.f9778b + 4);
            this.f9782c = aVar.f9779c;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            c.b(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.f9782c;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            c.this.b(this.f9781b, bArr, i, i2);
            this.f9781b = c.this.b(this.f9781b + i2);
            this.f9782c -= i2;
            return i2;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f9782c == 0) {
                return -1;
            }
            c.this.f9772c.seek(this.f9781b);
            int i = c.this.f9772c.read();
            this.f9781b = c.this.b(this.f9781b + 1);
            this.f9782c--;
            return i;
        }
    }

    public synchronized void c() throws IOException {
        if (b()) {
            throw new NoSuchElementException();
        }
        if (this.f9773d == 1) {
            d();
        } else {
            int iB = b(this.e.f9778b + 4 + this.e.f9779c);
            b(iB, this.g, 0, 4);
            int iA = a(this.g, 0);
            a(this.f9771a, this.f9773d - 1, iB, this.f.f9778b);
            this.f9773d--;
            this.e = new a(iB, iA);
        }
    }

    public synchronized void d() throws IOException {
        a(4096, 0, 0, 0);
        this.f9773d = 0;
        this.e = a.f9777a;
        this.f = a.f9777a;
        if (this.f9771a > 4096) {
            d(4096);
        }
        this.f9771a = 4096;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f9772c.close();
    }

    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.f9771a);
        sb.append(", size=");
        sb.append(this.f9773d);
        sb.append(", first=");
        sb.append(this.e);
        sb.append(", last=");
        sb.append(this.f);
        sb.append(", element lengths=[");
        try {
            a(new InterfaceC0202c() { // from class: com.google.firebase.crashlytics.a.d.c.1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                boolean f9774a = true;

                @Override // com.google.firebase.crashlytics.a.d.c.InterfaceC0202c
                public void a(InputStream inputStream, int i) throws IOException {
                    if (this.f9774a) {
                        this.f9774a = false;
                    } else {
                        sb.append(", ");
                    }
                    sb.append(i);
                }
            });
        } catch (IOException e) {
            f9770b.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f9777a = new a(0, 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f9778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f9779c;

        a(int i, int i2) {
            this.f9778b = i;
            this.f9779c = i2;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f9778b + ", length = " + this.f9779c + "]";
        }
    }
}
