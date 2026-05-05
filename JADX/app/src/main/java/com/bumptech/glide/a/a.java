package com.bumptech.glide.a;

import android.os.Build;
import android.os.StrictMode;
import com.karumi.dexter.BuildConfig;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f3722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f3723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f3724d;
    private final File e;
    private final int f;
    private long g;
    private final int h;
    private Writer j;
    private int l;
    private long i = 0;
    private final LinkedHashMap<String, c> k = new LinkedHashMap<>(0, 0.75f, true);
    private long m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ThreadPoolExecutor f3721a = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0091a());
    private final Callable<Void> n = new Callable<Void>() { // from class: com.bumptech.glide.a.a.1
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (a.this) {
                if (a.this.j == null) {
                    return null;
                }
                a.this.g();
                if (a.this.e()) {
                    a.this.d();
                    a.this.l = 0;
                }
                return null;
            }
        }
    };

    private a(File file, int i, int i2, long j) {
        this.f3722b = file;
        this.f = i;
        this.f3723c = new File(file, "journal");
        this.f3724d = new File(file, "journal.tmp");
        this.e = new File(file, "journal.bkp");
        this.h = i2;
        this.g = j;
    }

    public static a a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                a(file2, file3, false);
            }
        }
        a aVar = new a(file, i, i2, j);
        if (aVar.f3723c.exists()) {
            try {
                aVar.b();
                aVar.c();
                return aVar;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                aVar.a();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i, i2, j);
        aVar2.d();
        return aVar2;
    }

    private void b() throws IOException {
        com.bumptech.glide.a.b bVar = new com.bumptech.glide.a.b(new FileInputStream(this.f3723c), com.bumptech.glide.a.c.f3743a);
        try {
            String strA = bVar.a();
            String strA2 = bVar.a();
            String strA3 = bVar.a();
            String strA4 = bVar.a();
            String strA5 = bVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.f).equals(strA3) || !Integer.toString(this.h).equals(strA4) || !BuildConfig.FLAVOR.equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    d(bVar.a());
                    i++;
                } catch (EOFException unused) {
                    this.l = i - this.k.size();
                    if (bVar.b()) {
                        d();
                    } else {
                        this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3723c, true), com.bumptech.glide.a.c.f3743a));
                    }
                    com.bumptech.glide.a.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.bumptech.glide.a.c.a(bVar);
            throw th;
        }
    }

    private void d(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.k.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        c cVar = this.k.get(strSubstring);
        if (cVar == null) {
            cVar = new c(strSubstring);
            this.k.put(strSubstring, cVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            cVar.f = true;
            cVar.g = null;
            cVar.a(strArrSplit);
            return;
        }
        if (iIndexOf2 != -1 || iIndexOf != 5 || !str.startsWith("DIRTY")) {
            if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                return;
            }
            throw new IOException("unexpected journal line: " + str);
        }
        cVar.g = new b(cVar);
    }

    private void c() throws IOException {
        a(this.f3724d);
        Iterator<c> it = this.k.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            int i = 0;
            if (next.g == null) {
                while (i < this.h) {
                    this.i += next.e[i];
                    i++;
                }
            } else {
                next.g = null;
                while (i < this.h) {
                    a(next.a(i));
                    a(next.b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void d() throws IOException {
        Writer writer = this.j;
        if (writer != null) {
            a(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3724d), com.bumptech.glide.a.c.f3743a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.h));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (c cVar : this.k.values()) {
                if (cVar.g != null) {
                    bufferedWriter.write("DIRTY " + cVar.f3733d + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + cVar.f3733d + cVar.a() + '\n');
                }
            }
            a(bufferedWriter);
            if (this.f3723c.exists()) {
                a(this.f3723c, this.e, true);
            }
            a(this.f3724d, this.f3723c, false);
            this.e.delete();
            this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3723c, true), com.bumptech.glide.a.c.f3743a));
        } catch (Throwable th) {
            a(bufferedWriter);
            throw th;
        }
    }

    private static void a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void a(File file, File file2, boolean z) throws IOException {
        if (z) {
            a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public synchronized d a(String str) throws IOException {
        f();
        c cVar = this.k.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.f) {
            return null;
        }
        for (File file : cVar.f3730a) {
            if (!file.exists()) {
                return null;
            }
        }
        this.l++;
        this.j.append((CharSequence) "READ");
        this.j.append(' ');
        this.j.append((CharSequence) str);
        this.j.append('\n');
        if (e()) {
            this.f3721a.submit(this.n);
        }
        return new d(str, cVar.h, cVar.f3730a, cVar.e);
    }

    public b b(String str) throws IOException {
        return a(str, -1L);
    }

    private synchronized b a(String str, long j) throws IOException {
        f();
        c cVar = this.k.get(str);
        if (j != -1 && (cVar == null || cVar.h != j)) {
            return null;
        }
        if (cVar == null) {
            cVar = new c(str);
            this.k.put(str, cVar);
        } else if (cVar.g != null) {
            return null;
        }
        b bVar = new b(cVar);
        cVar.g = bVar;
        this.j.append((CharSequence) "DIRTY");
        this.j.append(' ');
        this.j.append((CharSequence) str);
        this.j.append('\n');
        b(this.j);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(b bVar, boolean z) throws IOException {
        c cVar = bVar.f3727b;
        if (cVar.g != bVar) {
            throw new IllegalStateException();
        }
        if (z && !cVar.f) {
            for (int i = 0; i < this.h; i++) {
                if (!bVar.f3728c[i]) {
                    bVar.b();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!cVar.b(i).exists()) {
                    bVar.b();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.h; i2++) {
            File fileB = cVar.b(i2);
            if (z) {
                if (fileB.exists()) {
                    File fileA = cVar.a(i2);
                    fileB.renameTo(fileA);
                    long j = cVar.e[i2];
                    long length = fileA.length();
                    cVar.e[i2] = length;
                    this.i = (this.i - j) + length;
                }
            } else {
                a(fileB);
            }
        }
        this.l++;
        cVar.g = null;
        if (cVar.f | z) {
            cVar.f = true;
            this.j.append((CharSequence) "CLEAN");
            this.j.append(' ');
            this.j.append((CharSequence) cVar.f3733d);
            this.j.append((CharSequence) cVar.a());
            this.j.append('\n');
            if (z) {
                long j2 = this.m;
                this.m = 1 + j2;
                cVar.h = j2;
            }
        } else {
            this.k.remove(cVar.f3733d);
            this.j.append((CharSequence) "REMOVE");
            this.j.append(' ');
            this.j.append((CharSequence) cVar.f3733d);
            this.j.append('\n');
        }
        b(this.j);
        if (this.i > this.g || e()) {
            this.f3721a.submit(this.n);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        int i = this.l;
        return i >= 2000 && i >= this.k.size();
    }

    public synchronized boolean c(String str) throws IOException {
        f();
        c cVar = this.k.get(str);
        if (cVar != null && cVar.g == null) {
            for (int i = 0; i < this.h; i++) {
                File fileA = cVar.a(i);
                if (fileA.exists() && !fileA.delete()) {
                    throw new IOException("failed to delete " + fileA);
                }
                this.i -= cVar.e[i];
                cVar.e[i] = 0;
            }
            this.l++;
            this.j.append((CharSequence) "REMOVE");
            this.j.append(' ');
            this.j.append((CharSequence) str);
            this.j.append('\n');
            this.k.remove(str);
            if (e()) {
                this.f3721a.submit(this.n);
            }
            return true;
        }
        return false;
    }

    private void f() {
        if (this.j == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.j == null) {
            return;
        }
        for (c cVar : new ArrayList(this.k.values())) {
            if (cVar.g != null) {
                cVar.g.b();
            }
        }
        g();
        a(this.j);
        this.j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() throws IOException {
        while (this.i > this.g) {
            c(this.k.entrySet().iterator().next().getKey());
        }
    }

    public void a() throws IOException {
        close();
        com.bumptech.glide.a.c.a(this.f3722b);
    }

    private static void a(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    private static void b(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f3735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f3736c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long[] f3737d;
        private final File[] e;

        private d(String str, long j, File[] fileArr, long[] jArr) {
            this.f3735b = str;
            this.f3736c = j;
            this.e = fileArr;
            this.f3737d = jArr;
        }

        public File a(int i) {
            return this.e[i];
        }
    }

    public final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c f3727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean[] f3728c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f3729d;

        private b(c cVar) {
            this.f3727b = cVar;
            this.f3728c = cVar.f ? null : new boolean[a.this.h];
        }

        public File a(int i) throws IOException {
            File fileB;
            synchronized (a.this) {
                if (this.f3727b.g != this) {
                    throw new IllegalStateException();
                }
                if (!this.f3727b.f) {
                    this.f3728c[i] = true;
                }
                fileB = this.f3727b.b(i);
                if (!a.this.f3722b.exists()) {
                    a.this.f3722b.mkdirs();
                }
            }
            return fileB;
        }

        public void a() throws IOException {
            a.this.a(this, true);
            this.f3729d = true;
        }

        public void b() throws IOException {
            a.this.a(this, false);
        }

        public void c() {
            if (this.f3729d) {
                return;
            }
            try {
                b();
            } catch (IOException unused) {
            }
        }
    }

    private final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        File[] f3730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        File[] f3731b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f3733d;
        private final long[] e;
        private boolean f;
        private b g;
        private long h;

        private c(String str) {
            this.f3733d = str;
            this.e = new long[a.this.h];
            this.f3730a = new File[a.this.h];
            this.f3731b = new File[a.this.h];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < a.this.h; i++) {
                sb.append(i);
                this.f3730a[i] = new File(a.this.f3722b, sb.toString());
                sb.append(".tmp");
                this.f3731b[i] = new File(a.this.f3722b, sb.toString());
                sb.setLength(length);
            }
        }

        public String a() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.e) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String[] strArr) throws IOException {
            if (strArr.length != a.this.h) {
                throw b(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.e[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw b(strArr);
                }
            }
        }

        private IOException b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File a(int i) {
            return this.f3730a[i];
        }

        public File b(int i) {
            return this.f3731b[i];
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.a.a$a, reason: collision with other inner class name */
    private static final class ThreadFactoryC0091a implements ThreadFactory {
        private ThreadFactoryC0091a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }
}
