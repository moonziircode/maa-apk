package org.apache.b.a;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public class w implements Closeable {
    private static final long m = x.a(y.f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<u> f18279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, LinkedList<u>> f18280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f18282d;
    private final String e;
    private final RandomAccessFile f;
    private final boolean g;
    private volatile boolean h;
    private final byte[] i;
    private final byte[] j;
    private final byte[] k;
    private final byte[] l;
    private final Comparator<u> n;

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f18293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f18294b;

        private d() {
            this.f18293a = -1L;
            this.f18294b = -1L;
        }
    }

    public w(File file) throws IOException {
        this(file, null);
    }

    public w(File file, String str) throws IOException {
        this(file, str, true);
    }

    public w(File file, String str, boolean z) throws IOException {
        this.f18279a = new LinkedList();
        this.f18280b = new HashMap(509);
        this.i = new byte[8];
        this.j = new byte[4];
        this.k = new byte[42];
        this.l = new byte[2];
        this.n = new Comparator<u>() { // from class: org.apache.b.a.w.2
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(u uVar, u uVar2) {
                if (uVar == uVar2) {
                    return 0;
                }
                b bVar = uVar instanceof b ? (b) uVar : null;
                b bVar2 = uVar2 instanceof b ? (b) uVar2 : null;
                if (bVar == null) {
                    return 1;
                }
                if (bVar2 == null) {
                    return -1;
                }
                long j = bVar.h().f18293a - bVar2.h().f18293a;
                if (j == 0) {
                    return 0;
                }
                return j < 0 ? -1 : 1;
            }
        };
        this.e = file.getAbsolutePath();
        this.f18281c = str;
        this.f18282d = t.a(str);
        this.g = z;
        this.f = new RandomAccessFile(file, "r");
        try {
            b(b());
            this.h = false;
        } catch (Throwable th) {
            this.h = true;
            try {
                this.f.close();
            } catch (IOException unused) {
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.h = true;
        this.f.close();
    }

    public Enumeration<u> a() {
        return Collections.enumeration(this.f18279a);
    }

    public InputStream a(u uVar) throws IOException {
        if (!(uVar instanceof b)) {
            return null;
        }
        d dVarH = ((b) uVar).h();
        aa.a(uVar);
        a aVar = new a(dVarH.f18294b, uVar.getCompressedSize());
        int method = uVar.getMethod();
        if (method == 0) {
            return aVar;
        }
        if (method == 8) {
            aVar.a();
            final Inflater inflater = new Inflater(true);
            return new InflaterInputStream(aVar, inflater) { // from class: org.apache.b.a.w.1
                @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    super.close();
                    inflater.end();
                }
            };
        }
        throw new ZipException("Found unsupported compression method " + uVar.getMethod());
    }

    protected void finalize() throws Throwable {
        try {
            if (!this.h) {
                System.err.println("Cleaning up unclosed ZipFile for archive " + this.e);
                close();
            }
        } finally {
            super.finalize();
        }
    }

    private Map<u, c> b() throws IOException {
        HashMap map = new HashMap();
        c();
        this.f.readFully(this.j);
        long jA = x.a(this.j);
        if (jA != m && g()) {
            throw new IOException("central directory is empty, can't expand corrupt archive.");
        }
        while (jA == m) {
            a(map);
            this.f.readFully(this.j);
            jA = x.a(this.j);
        }
        return map;
    }

    private void a(Map<u, c> map) throws IOException {
        this.f.readFully(this.k);
        d dVar = new d();
        b bVar = new b(dVar);
        bVar.b((z.a(this.k, 0) >> 8) & 15);
        f fVarB = f.b(this.k, 4);
        boolean zA = fVarB.a();
        s sVar = zA ? t.f18270a : this.f18282d;
        bVar.a(fVarB);
        bVar.setMethod(z.a(this.k, 6));
        bVar.setTime(aa.a(x.b(this.k, 8)));
        bVar.setCrc(x.b(this.k, 12));
        bVar.setCompressedSize(x.b(this.k, 16));
        bVar.setSize(x.b(this.k, 20));
        int iA = z.a(this.k, 24);
        int iA2 = z.a(this.k, 26);
        int iA3 = z.a(this.k, 28);
        int iA4 = z.a(this.k, 30);
        bVar.a(z.a(this.k, 32));
        bVar.a(x.b(this.k, 34));
        byte[] bArr = new byte[iA];
        this.f.readFully(bArr);
        bVar.a(sVar.a(bArr), bArr);
        dVar.f18293a = x.b(this.k, 38);
        this.f18279a.add(bVar);
        byte[] bArr2 = new byte[iA2];
        this.f.readFully(bArr2);
        bVar.a(bArr2);
        a(bVar, dVar, iA4);
        byte[] bArr3 = new byte[iA3];
        this.f.readFully(bArr3);
        bVar.setComment(sVar.a(bArr3));
        if (zA || !this.g) {
            return;
        }
        map.put(bVar, new c(bArr, bArr3));
    }

    private void a(u uVar, d dVar, int i) throws IOException {
        o oVar = (o) uVar.b(o.f18260a);
        if (oVar != null) {
            boolean z = uVar.getSize() == 4294967295L;
            boolean z2 = uVar.getCompressedSize() == 4294967295L;
            boolean z3 = dVar.f18293a == 4294967295L;
            oVar.a(z, z2, z3, i == 65535);
            if (z) {
                uVar.setSize(oVar.b().b());
            } else if (z2) {
                oVar.a(new r(uVar.getSize()));
            }
            if (z2) {
                uVar.setCompressedSize(oVar.g().b());
            } else if (z) {
                oVar.b(new r(uVar.getCompressedSize()));
            }
            if (z3) {
                dVar.f18293a = oVar.h().b();
            }
        }
    }

    private void c() throws IOException {
        f();
        boolean zEquals = false;
        boolean z = this.f.getFilePointer() > 20;
        if (z) {
            RandomAccessFile randomAccessFile = this.f;
            randomAccessFile.seek(randomAccessFile.getFilePointer() - 20);
            this.f.readFully(this.j);
            zEquals = Arrays.equals(y.i, this.j);
        }
        if (!zEquals) {
            if (z) {
                a(16);
            }
            e();
            return;
        }
        d();
    }

    private void d() throws IOException {
        a(4);
        this.f.readFully(this.i);
        this.f.seek(r.a(this.i));
        this.f.readFully(this.j);
        if (!Arrays.equals(this.j, y.h)) {
            throw new ZipException("archive's ZIP64 end of central directory locator is corrupt.");
        }
        a(44);
        this.f.readFully(this.i);
        this.f.seek(r.a(this.i));
    }

    private void e() throws IOException {
        a(16);
        this.f.readFully(this.j);
        this.f.seek(x.a(this.j));
    }

    private void f() throws IOException {
        if (!a(22L, 65557L, y.g)) {
            throw new ZipException("archive is not a ZIP archive");
        }
    }

    private boolean a(long j, long j2, byte[] bArr) throws IOException {
        long length = this.f.length() - j;
        long jMax = Math.max(0L, this.f.length() - j2);
        boolean z = true;
        if (length >= 0) {
            while (length >= jMax) {
                this.f.seek(length);
                int i = this.f.read();
                if (i != -1) {
                    if (i == bArr[0] && this.f.read() == bArr[1] && this.f.read() == bArr[2] && this.f.read() == bArr[3]) {
                        break;
                    }
                    length--;
                } else {
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (z) {
            this.f.seek(length);
        }
        return z;
    }

    private void a(int i) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int iSkipBytes = this.f.skipBytes(i - i2);
            if (iSkipBytes <= 0) {
                throw new EOFException();
            }
            i2 += iSkipBytes;
        }
    }

    private void b(Map<u, c> map) throws IOException {
        Iterator<u> it = this.f18279a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            d dVarH = bVar.h();
            long j = dVarH.f18293a + 26;
            this.f.seek(j);
            this.f.readFully(this.l);
            int iA = z.a(this.l);
            this.f.readFully(this.l);
            int iA2 = z.a(this.l);
            int i = iA;
            while (i > 0) {
                int iSkipBytes = this.f.skipBytes(i);
                if (iSkipBytes <= 0) {
                    throw new IOException("failed to skip file name in local file header");
                }
                i -= iSkipBytes;
            }
            byte[] bArr = new byte[iA2];
            this.f.readFully(bArr);
            bVar.setExtra(bArr);
            dVarH.f18294b = j + 2 + 2 + ((long) iA) + ((long) iA2);
            if (map.containsKey(bVar)) {
                c cVar = map.get(bVar);
                aa.a(bVar, cVar.f18291a, cVar.f18292b);
            }
            String name = bVar.getName();
            LinkedList<u> linkedList = this.f18280b.get(name);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                this.f18280b.put(name, linkedList);
            }
            linkedList.addLast(bVar);
        }
    }

    private boolean g() throws IOException {
        this.f.seek(0L);
        this.f.readFully(this.j);
        return Arrays.equals(this.j, y.f18300d);
    }

    private class a extends InputStream {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f18287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f18288c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f18289d = false;

        a(long j, long j2) {
            this.f18287b = j2;
            this.f18288c = j;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            int i;
            long j = this.f18287b;
            this.f18287b = j - 1;
            if (j > 0) {
                synchronized (w.this.f) {
                    RandomAccessFile randomAccessFile = w.this.f;
                    long j2 = this.f18288c;
                    this.f18288c = 1 + j2;
                    randomAccessFile.seek(j2);
                    i = w.this.f.read();
                }
                return i;
            }
            if (!this.f18289d) {
                return -1;
            }
            this.f18289d = false;
            return 0;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3;
            long j = this.f18287b;
            if (j <= 0) {
                if (!this.f18289d) {
                    return -1;
                }
                this.f18289d = false;
                bArr[i] = 0;
                return 1;
            }
            if (i2 <= 0) {
                return 0;
            }
            if (i2 > j) {
                i2 = (int) j;
            }
            synchronized (w.this.f) {
                w.this.f.seek(this.f18288c);
                i3 = w.this.f.read(bArr, i, i2);
            }
            if (i3 > 0) {
                long j2 = i3;
                this.f18288c += j2;
                this.f18287b -= j2;
            }
            return i3;
        }

        void a() {
            this.f18289d = true;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f18291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f18292b;

        private c(byte[] bArr, byte[] bArr2) {
            this.f18291a = bArr;
            this.f18292b = bArr2;
        }
    }

    private static class b extends u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f18290a;

        b(d dVar) {
            this.f18290a = dVar;
        }

        d h() {
            return this.f18290a;
        }

        @Override // org.apache.b.a.u, java.util.zip.ZipEntry
        public int hashCode() {
            return (super.hashCode() * 3) + ((int) (this.f18290a.f18293a % 2147483647L));
        }

        @Override // org.apache.b.a.u
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f18290a.f18293a == bVar.f18290a.f18293a && this.f18290a.f18294b == bVar.f18290a.f18294b;
        }
    }
}
