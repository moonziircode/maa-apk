package com.a.a.a;

import android.os.SystemClock;
import android.text.TextUtils;
import com.a.a.b;
import com.a.a.v;
import com.karumi.dexter.BuildConfig;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e implements com.a.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f3585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f3587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3588d;

    public interface c {
        File a();
    }

    public e(c cVar, int i) {
        this.f3585a = new LinkedHashMap(16, 0.75f, true);
        this.f3586b = 0L;
        this.f3587c = cVar;
        this.f3588d = i;
    }

    public e(c cVar) {
        this(cVar, 5242880);
    }

    @Override // com.a.a.b
    public synchronized b.a a(String str) {
        a aVar = this.f3585a.get(str);
        if (aVar == null) {
            return null;
        }
        File fileC = c(str);
        try {
            b bVar = new b(new BufferedInputStream(a(fileC)), fileC.length());
            try {
                a aVarA = a.a(bVar);
                if (!TextUtils.equals(str, aVarA.f3590b)) {
                    v.b("%s: key=%s, found=%s", fileC.getAbsolutePath(), str, aVarA.f3590b);
                    e(str);
                    return null;
                }
                return aVar.a(a(bVar, bVar.a()));
            } finally {
                bVar.close();
            }
        } catch (IOException e) {
            v.b("%s: %s", fileC.getAbsolutePath(), e.toString());
            b(str);
            return null;
        }
    }

    @Override // com.a.a.b
    public synchronized void a() {
        long length;
        b bVar;
        File fileA = this.f3587c.a();
        if (!fileA.exists()) {
            if (!fileA.mkdirs()) {
                v.c("Unable to create cache dir %s", fileA.getAbsolutePath());
            }
            return;
        }
        File[] fileArrListFiles = fileA.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            try {
                length = file.length();
                bVar = new b(new BufferedInputStream(a(file)), length);
            } catch (IOException unused) {
                file.delete();
            }
            try {
                a aVarA = a.a(bVar);
                aVarA.f3589a = length;
                a(aVarA.f3590b, aVarA);
                bVar.close();
            } catch (Throwable th) {
                bVar.close();
                throw th;
            }
        }
    }

    @Override // com.a.a.b
    public synchronized void a(String str, boolean z) {
        b.a aVarA = a(str);
        if (aVarA != null) {
            aVarA.f = 0L;
            if (z) {
                aVarA.e = 0L;
            }
            a(str, aVarA);
        }
    }

    @Override // com.a.a.b
    public synchronized void a(String str, b.a aVar) {
        BufferedOutputStream bufferedOutputStream;
        a aVar2;
        if (this.f3586b + ((long) aVar.f3608a.length) <= this.f3588d || aVar.f3608a.length <= this.f3588d * 0.9f) {
            File fileC = c(str);
            try {
                bufferedOutputStream = new BufferedOutputStream(b(fileC));
                aVar2 = new a(str, aVar);
            } catch (IOException unused) {
                if (!fileC.delete()) {
                    v.b("Could not clean up file %s", fileC.getAbsolutePath());
                }
                b();
            }
            if (!aVar2.a(bufferedOutputStream)) {
                bufferedOutputStream.close();
                v.b("Failed to write header for %s", fileC.getAbsolutePath());
                throw new IOException();
            }
            bufferedOutputStream.write(aVar.f3608a);
            bufferedOutputStream.close();
            aVar2.f3589a = fileC.length();
            a(str, aVar2);
            c();
        }
    }

    public synchronized void b(String str) {
        boolean zDelete = c(str).delete();
        e(str);
        if (!zDelete) {
            v.b("Could not delete cache entry for key=%s, filename=%s", str, d(str));
        }
    }

    private String d(String str) {
        int length = str.length() / 2;
        return String.valueOf(str.substring(0, length).hashCode()) + String.valueOf(str.substring(length).hashCode());
    }

    public File c(String str) {
        return new File(this.f3587c.a(), d(str));
    }

    private void b() {
        if (this.f3587c.a().exists()) {
            return;
        }
        v.b("Re-initializing cache after external clearing.", new Object[0]);
        this.f3585a.clear();
        this.f3586b = 0L;
        a();
    }

    private void c() {
        if (this.f3586b < this.f3588d) {
            return;
        }
        if (v.f3656b) {
            v.a("Pruning old cache entries.", new Object[0]);
        }
        long j = this.f3586b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<String, a>> it = this.f3585a.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (c(value.f3590b).delete()) {
                this.f3586b -= value.f3589a;
            } else {
                v.b("Could not delete cache entry for key=%s, filename=%s", value.f3590b, d(value.f3590b));
            }
            it.remove();
            i++;
            if (this.f3586b < this.f3588d * 0.9f) {
                break;
            }
        }
        if (v.f3656b) {
            v.a("pruned %d files, %d bytes, %d ms", Integer.valueOf(i), Long.valueOf(this.f3586b - j), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    private void a(String str, a aVar) {
        if (!this.f3585a.containsKey(str)) {
            this.f3586b += aVar.f3589a;
        } else {
            this.f3586b += aVar.f3589a - this.f3585a.get(str).f3589a;
        }
        this.f3585a.put(str, aVar);
    }

    private void e(String str) {
        a aVarRemove = this.f3585a.remove(str);
        if (aVarRemove != null) {
            this.f3586b -= aVarRemove.f3589a;
        }
    }

    static byte[] a(b bVar, long j) throws IOException {
        long jA = bVar.a();
        if (j >= 0 && j <= jA) {
            int i = (int) j;
            if (i == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(bVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j + ", maxLength=" + jA);
    }

    InputStream a(File file) throws FileNotFoundException {
        return new FileInputStream(file);
    }

    OutputStream b(File file) throws FileNotFoundException {
        return new FileOutputStream(file);
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f3589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f3590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f3591c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f3592d;
        final long e;
        final long f;
        final long g;
        final List<com.a.a.g> h;

        private a(String str, String str2, long j, long j2, long j3, long j4, List<com.a.a.g> list) {
            this.f3590b = str;
            this.f3591c = BuildConfig.FLAVOR.equals(str2) ? null : str2;
            this.f3592d = j;
            this.e = j2;
            this.f = j3;
            this.g = j4;
            this.h = list;
        }

        a(String str, b.a aVar) {
            this(str, aVar.f3609b, aVar.f3610c, aVar.f3611d, aVar.e, aVar.f, a(aVar));
        }

        private static List<com.a.a.g> a(b.a aVar) {
            if (aVar.h != null) {
                return aVar.h;
            }
            return g.a(aVar.g);
        }

        static a a(b bVar) throws IOException {
            if (e.a((InputStream) bVar) != 538247942) {
                throw new IOException();
            }
            return new a(e.a(bVar), e.a(bVar), e.b((InputStream) bVar), e.b((InputStream) bVar), e.b((InputStream) bVar), e.b((InputStream) bVar), e.b(bVar));
        }

        b.a a(byte[] bArr) {
            b.a aVar = new b.a();
            aVar.f3608a = bArr;
            aVar.f3609b = this.f3591c;
            aVar.f3610c = this.f3592d;
            aVar.f3611d = this.e;
            aVar.e = this.f;
            aVar.f = this.g;
            aVar.g = g.a(this.h);
            aVar.h = Collections.unmodifiableList(this.h);
            return aVar;
        }

        boolean a(OutputStream outputStream) {
            try {
                e.a(outputStream, 538247942);
                e.a(outputStream, this.f3590b);
                String str = this.f3591c;
                if (str == null) {
                    str = BuildConfig.FLAVOR;
                }
                e.a(outputStream, str);
                e.a(outputStream, this.f3592d);
                e.a(outputStream, this.e);
                e.a(outputStream, this.f);
                e.a(outputStream, this.g);
                e.a(this.h, outputStream);
                outputStream.flush();
                return true;
            } catch (IOException e) {
                v.b("%s", e.toString());
                return false;
            }
        }
    }

    static class b extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f3593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3594b;

        b(InputStream inputStream, long j) {
            super(inputStream);
            this.f3593a = j;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i = super.read();
            if (i != -1) {
                this.f3594b++;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = super.read(bArr, i, i2);
            if (i3 != -1) {
                this.f3594b += (long) i3;
            }
            return i3;
        }

        long a() {
            return this.f3593a - this.f3594b;
        }
    }

    private static int c(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i != -1) {
            return i;
        }
        throw new EOFException();
    }

    static void a(OutputStream outputStream, int i) throws IOException {
        outputStream.write((i >> 0) & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    static int a(InputStream inputStream) throws IOException {
        return (c(inputStream) << 24) | (c(inputStream) << 0) | 0 | (c(inputStream) << 8) | (c(inputStream) << 16);
    }

    static void a(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) (j >>> 0));
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    static long b(InputStream inputStream) throws IOException {
        return ((((long) c(inputStream)) & 255) << 0) | 0 | ((((long) c(inputStream)) & 255) << 8) | ((((long) c(inputStream)) & 255) << 16) | ((((long) c(inputStream)) & 255) << 24) | ((((long) c(inputStream)) & 255) << 32) | ((((long) c(inputStream)) & 255) << 40) | ((((long) c(inputStream)) & 255) << 48) | ((255 & ((long) c(inputStream))) << 56);
    }

    static void a(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        a(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    static String a(b bVar) throws IOException {
        return new String(a(bVar, b((InputStream) bVar)), "UTF-8");
    }

    static void a(List<com.a.a.g> list, OutputStream outputStream) throws IOException {
        if (list != null) {
            a(outputStream, list.size());
            for (com.a.a.g gVar : list) {
                a(outputStream, gVar.a());
                a(outputStream, gVar.b());
            }
            return;
        }
        a(outputStream, 0);
    }

    static List<com.a.a.g> b(b bVar) throws IOException {
        int iA = a((InputStream) bVar);
        if (iA < 0) {
            throw new IOException("readHeaderList size=" + iA);
        }
        List<com.a.a.g> listEmptyList = iA == 0 ? Collections.emptyList() : new ArrayList<>();
        for (int i = 0; i < iA; i++) {
            listEmptyList.add(new com.a.a.g(a(bVar).intern(), a(bVar).intern()));
        }
        return listEmptyList;
    }
}
