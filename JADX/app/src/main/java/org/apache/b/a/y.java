package org.apache.b.a;

import com.karumi.dexter.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public class y extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f18299a = null;
    private boolean A;
    private p B;
    private final Calendar C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Deflater f18301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected byte[] f18302c;
    private boolean j;
    private a l;
    private String m;
    private final List<u> n;
    private final CRC32 o;
    private long p;
    private long q;
    private long r;
    private final Map<u, Long> v;
    private s w;
    private final RandomAccessFile x;
    private boolean y;
    private boolean z;
    private static final byte[] k = new byte[0];
    private static final byte[] s = {0, 0};
    private static final byte[] t = {0, 0, 0, 0};
    private static final byte[] u = x.a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final byte[] f18300d = x.f18296b.a();
    protected static final byte[] e = x.f18297c.a();
    protected static final byte[] f = x.f18295a.a();
    protected static final byte[] g = x.a(101010256);
    static final byte[] h = x.a(101075792);
    static final byte[] i = x.a(117853008);

    public void a() throws IOException {
        if (this.j) {
            throw new IOException("This archive has already been finished");
        }
        if (this.l != null) {
            b();
        }
        this.q = this.p;
        g();
        this.r = this.p - this.q;
        e();
        d();
        this.v.clear();
        this.n.clear();
        this.f18301b.end();
        this.j = true;
    }

    private void g() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(70000);
        Iterator<u> it = this.n.iterator();
        while (true) {
            int i2 = 0;
            while (it.hasNext()) {
                byteArrayOutputStream.write(c(it.next()));
                i2++;
                if (i2 > 1000) {
                    break;
                }
            }
            b(byteArrayOutputStream.toByteArray());
            return;
            b(byteArrayOutputStream.toByteArray());
            byteArrayOutputStream.reset();
        }
    }

    public void b() throws IOException {
        h();
        i();
        p pVarF = f(this.l.f18303a);
        long j = this.p - this.l.f18305c;
        long value = this.o.getValue();
        this.o.reset();
        a(a(j, value, pVarF));
    }

    private void a(boolean z) throws IOException {
        if (this.x != null) {
            b(z);
        }
        a(this.l.f18303a);
        this.l = null;
    }

    private void h() throws IOException {
        if (this.j) {
            throw new IOException("Stream has already been finished");
        }
        a aVar = this.l;
        if (aVar == null) {
            throw new IOException("No current entry to close");
        }
        if (aVar.f) {
            return;
        }
        write(k, 0, 0);
    }

    private void i() throws IOException {
        if (this.l.f18303a.getMethod() == 8) {
            this.f18301b.finish();
            while (!this.f18301b.finished()) {
                c();
            }
        }
    }

    private boolean a(long j, long j2, p pVar) throws ZipException {
        if (this.l.f18303a.getMethod() != 8) {
            if (this.x != null) {
                this.l.f18303a.setSize(j);
                this.l.f18303a.setCompressedSize(j);
                this.l.f18303a.setCrc(j2);
            } else {
                if (this.l.f18303a.getCrc() != j2) {
                    throw new ZipException("bad CRC checksum for entry " + this.l.f18303a.getName() + ": " + Long.toHexString(this.l.f18303a.getCrc()) + " instead of " + Long.toHexString(j2));
                }
                if (this.l.f18303a.getSize() != j) {
                    throw new ZipException("bad size for entry " + this.l.f18303a.getName() + ": " + this.l.f18303a.getSize() + " instead of " + j);
                }
            }
        } else {
            this.l.f18303a.setSize(this.l.f18306d);
            this.l.f18303a.setCompressedSize(j);
            this.l.f18303a.setCrc(j2);
            this.f18301b.reset();
        }
        return a(pVar);
    }

    private boolean a(p pVar) throws ZipException {
        boolean zA = a(this.l.f18303a, pVar);
        if (zA && pVar == p.Never) {
            throw new q(q.a(this.l.f18303a));
        }
        return zA;
    }

    private boolean a(u uVar, p pVar) {
        return pVar == p.Always || b(uVar);
    }

    private boolean b(u uVar) {
        return uVar.getSize() >= 4294967295L || uVar.getCompressedSize() >= 4294967295L;
    }

    private void b(boolean z) throws IOException {
        long filePointer = this.x.getFilePointer();
        this.x.seek(this.l.f18304b);
        a(x.a(this.l.f18303a.getCrc()));
        if (e(this.l.f18303a) && z) {
            a(x.f18298d.a());
            a(x.f18298d.a());
        } else {
            a(x.a(this.l.f18303a.getCompressedSize()));
            a(x.a(this.l.f18303a.getSize()));
        }
        if (e(this.l.f18303a)) {
            this.x.seek(this.l.f18304b + 12 + 4 + ((long) h(this.l.f18303a).limit()) + 4);
            a(r.a(this.l.f18303a.getSize()));
            a(r.a(this.l.f18303a.getCompressedSize()));
            if (!z) {
                this.x.seek(this.l.f18304b - 10);
                a(z.a(10));
                this.l.f18303a.a(o.f18260a);
                this.l.f18303a.d();
                if (this.l.e) {
                    this.A = false;
                }
            }
        }
        this.x.seek(filePointer);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) throws IOException {
        a aVar = this.l;
        if (aVar == null) {
            throw new IllegalStateException("No current entry");
        }
        aa.a(aVar.f18303a);
        this.l.f = true;
        if (this.l.f18303a.getMethod() == 8) {
            c(bArr, i2, i3);
        } else {
            b(bArr, i2, i3);
        }
        this.o.update(bArr, i2, i3);
    }

    private void b(byte[] bArr) throws IOException {
        b(bArr, 0, bArr.length);
    }

    private void b(byte[] bArr, int i2, int i3) throws IOException {
        a(bArr, i2, i3);
        this.p += (long) i3;
    }

    private void c(byte[] bArr, int i2, int i3) throws IOException {
        if (i3 <= 0 || this.f18301b.finished()) {
            return;
        }
        this.l.f18306d += (long) i3;
        if (i3 <= 8192) {
            this.f18301b.setInput(bArr, i2, i3);
            j();
            return;
        }
        int i4 = i3 / 8192;
        for (int i5 = 0; i5 < i4; i5++) {
            this.f18301b.setInput(bArr, (i5 * 8192) + i2, 8192);
            j();
        }
        int i6 = i4 * 8192;
        if (i6 < i3) {
            this.f18301b.setInput(bArr, i2 + i6, i3 - i6);
            j();
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.j) {
            a();
        }
        f();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        if (this.out != null) {
            this.out.flush();
        }
    }

    protected final void c() throws IOException {
        Deflater deflater = this.f18301b;
        byte[] bArr = this.f18302c;
        int iDeflate = deflater.deflate(bArr, 0, bArr.length);
        if (iDeflate > 0) {
            b(this.f18302c, 0, iDeflate);
        }
    }

    protected void a(u uVar) throws IOException {
        if (uVar.getMethod() == 8 && this.x == null) {
            b(e);
            b(x.a(uVar.getCrc()));
            if (!e(uVar)) {
                b(x.a(uVar.getCompressedSize()));
                b(x.a(uVar.getSize()));
            } else {
                b(r.a(uVar.getCompressedSize()));
                b(r.a(uVar.getSize()));
            }
        }
    }

    private byte[] c(u uVar) throws IOException {
        long jLongValue = this.v.get(uVar).longValue();
        boolean z = e(uVar) || uVar.getCompressedSize() >= 4294967295L || uVar.getSize() >= 4294967295L || jLongValue >= 4294967295L;
        if (z && this.B == p.Never) {
            throw new q("archive's size exceeds the limit of 4GByte.");
        }
        a(uVar, jLongValue, z);
        return a(uVar, h(uVar), jLongValue, z);
    }

    private byte[] a(u uVar, ByteBuffer byteBuffer, long j, boolean z) throws IOException {
        byte[] bArrF = uVar.f();
        String comment = uVar.getComment();
        if (comment == null) {
            comment = BuildConfig.FLAVOR;
        }
        ByteBuffer byteBufferB = g(uVar).b(comment);
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        int iLimit2 = byteBufferB.limit() - byteBufferB.position();
        int i2 = iLimit + 46;
        byte[] bArr = new byte[bArrF.length + i2 + iLimit2];
        System.arraycopy(f, 0, bArr, 0, 4);
        z.a((uVar.c() << 8) | (!this.A ? 20 : 45), bArr, 4);
        int method = uVar.getMethod();
        boolean zA = this.w.a(uVar.getName());
        z.a(b(method, z), bArr, 6);
        a(method, !zA && this.z).a(bArr, 8);
        z.a(method, bArr, 10);
        aa.a(this.C, uVar.getTime(), bArr, 12);
        x.a(uVar.getCrc(), bArr, 16);
        if (uVar.getCompressedSize() >= 4294967295L || uVar.getSize() >= 4294967295L) {
            x.f18298d.a(bArr, 20);
            x.f18298d.a(bArr, 24);
        } else {
            x.a(uVar.getCompressedSize(), bArr, 20);
            x.a(uVar.getSize(), bArr, 24);
        }
        z.a(iLimit, bArr, 28);
        z.a(bArrF.length, bArr, 30);
        z.a(iLimit2, bArr, 32);
        System.arraycopy(s, 0, bArr, 34, 2);
        z.a(uVar.a(), bArr, 36);
        x.a(uVar.b(), bArr, 38);
        x.a(Math.min(j, 4294967295L), bArr, 42);
        System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset(), bArr, 46, iLimit);
        System.arraycopy(bArrF, 0, bArr, i2, bArrF.length);
        System.arraycopy(byteBufferB.array(), byteBufferB.arrayOffset(), bArr, i2 + bArrF.length, iLimit2);
        return bArr;
    }

    private void a(u uVar, long j, boolean z) {
        if (z) {
            o oVarD = d(uVar);
            if (uVar.getCompressedSize() >= 4294967295L || uVar.getSize() >= 4294967295L) {
                oVarD.b(new r(uVar.getCompressedSize()));
                oVarD.a(new r(uVar.getSize()));
            } else {
                oVarD.b(null);
                oVarD.a((r) null);
            }
            if (j >= 4294967295L) {
                oVarD.c(new r(j));
            }
            uVar.d();
        }
    }

    protected void d() throws IOException {
        b(g);
        byte[] bArr = s;
        b(bArr);
        b(bArr);
        int size = this.n.size();
        if (size > 65535 && this.B == p.Never) {
            throw new q("archive contains more than 65535 entries.");
        }
        if (this.q > 4294967295L && this.B == p.Never) {
            throw new q("archive's size exceeds the limit of 4GByte.");
        }
        byte[] bArrA = z.a(Math.min(size, 65535));
        b(bArrA);
        b(bArrA);
        b(x.a(Math.min(this.r, 4294967295L)));
        b(x.a(Math.min(this.q, 4294967295L)));
        ByteBuffer byteBufferB = this.w.b(this.m);
        int iLimit = byteBufferB.limit() - byteBufferB.position();
        b(z.a(iLimit));
        b(byteBufferB.array(), byteBufferB.arrayOffset(), iLimit);
    }

    protected void e() throws IOException {
        if (this.B == p.Never) {
            return;
        }
        if (!this.A && (this.q >= 4294967295L || this.r >= 4294967295L || this.n.size() >= 65535)) {
            this.A = true;
        }
        if (this.A) {
            long j = this.p;
            a(h);
            a(r.a(44L));
            a(z.a(45));
            a(z.a(45));
            byte[] bArr = t;
            a(bArr);
            a(bArr);
            byte[] bArrA = r.a(this.n.size());
            a(bArrA);
            a(bArrA);
            a(r.a(this.r));
            a(r.a(this.q));
            a(i);
            a(bArr);
            a(r.a(j));
            a(u);
        }
    }

    protected final void a(byte[] bArr) throws IOException {
        a(bArr, 0, bArr.length);
    }

    protected final void a(byte[] bArr, int i2, int i3) throws IOException {
        RandomAccessFile randomAccessFile = this.x;
        if (randomAccessFile != null) {
            randomAccessFile.write(bArr, i2, i3);
        } else {
            this.out.write(bArr, i2, i3);
        }
    }

    private void j() throws IOException {
        while (!this.f18301b.needsInput()) {
            c();
        }
    }

    private f a(int i2, boolean z) {
        f fVar = new f();
        fVar.a(this.y || z);
        if (a(i2)) {
            fVar.b(true);
        }
        return fVar;
    }

    private int b(int i2, boolean z) {
        if (z) {
            return 45;
        }
        return a(i2) ? 20 : 10;
    }

    private boolean a(int i2) {
        return i2 == 8 && this.x == null;
    }

    private o d(u uVar) {
        a aVar = this.l;
        if (aVar != null) {
            aVar.e = !this.A;
        }
        this.A = true;
        o oVar = (o) uVar.b(o.f18260a);
        if (oVar == null) {
            oVar = new o();
        }
        uVar.b(oVar);
        return oVar;
    }

    private boolean e(u uVar) {
        return uVar.b(o.f18260a) != null;
    }

    private p f(u uVar) {
        if (this.B != p.AsNeeded || this.x != null || uVar.getMethod() != 8 || uVar.getSize() != -1) {
            return this.B;
        }
        return p.Never;
    }

    private s g(u uVar) {
        return (this.w.a(uVar.getName()) || !this.z) ? this.w : t.f18270a;
    }

    private ByteBuffer h(u uVar) throws IOException {
        return g(uVar).b(uVar.getName());
    }

    void f() throws IOException {
        RandomAccessFile randomAccessFile = this.x;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        if (this.out != null) {
            this.out.close();
        }
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u f18303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f18304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f18305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f18306d;
        private boolean e;
        private boolean f;
    }
}
