package com.google.firebase.crashlytics.a.g;

import com.google.firebase.crashlytics.a.c.m;
import com.google.firebase.crashlytics.a.e.aa;
import com.google.firebase.crashlytics.a.e.ab;
import com.google.firebase.crashlytics.a.i.e;
import com.karumi.dexter.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f10023a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f10024b = 15;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.crashlytics.a.e.a.a f10025c = new com.google.firebase.crashlytics.a.e.a.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator<? super File> f10026d = new Comparator() { // from class: com.google.firebase.crashlytics.a.g.-$$Lambda$a$780lb9oh1mb8xBNFTZy7Z1Rh9Fg
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return a.b((File) obj, (File) obj2);
        }
    };
    private static final FilenameFilter e = new FilenameFilter() { // from class: com.google.firebase.crashlytics.a.g.-$$Lambda$a$uQsv-dxdVX2r-K2Q7H6Q_tSkxyE
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return a.c(file, str);
        }
    };
    private final AtomicInteger f = new AtomicInteger(0);
    private final File g;
    private final File h;
    private final File i;
    private final File j;
    private final e k;

    private static long a(long j) {
        return j * 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b(File file, File file2) {
        return file2.getName().compareTo(file.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(File file, String str) {
        return str.startsWith("event");
    }

    public a(File file, e eVar) {
        File file2 = new File(file, "report-persistence");
        this.g = new File(file2, "sessions");
        this.h = new File(file2, "priority-reports");
        this.i = new File(file2, "reports");
        this.j = new File(file2, "native-reports");
        this.k = eVar;
    }

    public void a(aa aaVar) {
        aa.e eVarG = aaVar.g();
        if (eVarG == null) {
            com.google.firebase.crashlytics.a.c.a().a("Could not get session for report");
            return;
        }
        String strB = eVarG.b();
        try {
            File fileB = b(d(strB));
            b(new File(fileB, "report"), f10025c.a(aaVar));
            a(new File(fileB, "start-time"), BuildConfig.FLAVOR, eVarG.c());
        } catch (IOException e2) {
            com.google.firebase.crashlytics.a.c.a().a("Could not persist report for session " + strB, e2);
        }
    }

    public void a(aa.e.d dVar, String str, boolean z) {
        int i = this.k.a().a().f10039a;
        File fileD = d(str);
        try {
            b(new File(fileD, a(this.f.getAndIncrement(), z)), f10025c.a(dVar));
        } catch (IOException e2) {
            com.google.firebase.crashlytics.a.c.a().d("Could not persist event for session " + str, e2);
        }
        a(fileD, i);
    }

    public List<String> a() {
        List<File> listA = a(this.g);
        Collections.sort(listA, f10026d);
        ArrayList arrayList = new ArrayList();
        Iterator<File> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getName());
        }
        return arrayList;
    }

    public long a(String str) {
        return new File(d(str), "start-time").lastModified();
    }

    public boolean b() {
        return !f().isEmpty();
    }

    public void c() {
        Iterator<File> it = f().iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(String str, File file, String str2) {
        return str2.startsWith(str);
    }

    public void b(final String str) {
        FilenameFilter filenameFilter = new FilenameFilter() { // from class: com.google.firebase.crashlytics.a.g.-$$Lambda$a$LxxvGkXhslZikUW_kaTq8eDbXKA
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return a.a(str, file, str2);
            }
        };
        Iterator<File> it = b((List<File>[]) new List[]{a(this.h, filenameFilter), a(this.j, filenameFilter), a(this.i, filenameFilter)}).iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    public void a(String str, long j) {
        for (File file : c(str)) {
            com.google.firebase.crashlytics.a.c.a().b("Finalizing report for session " + file.getName());
            a(file, j);
            e(file);
        }
        e();
    }

    public void a(String str, aa.d dVar) {
        a(new File(d(str), "report"), this.j, dVar, str);
    }

    public List<m> d() {
        List<File> listF = f();
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(listF.size());
        for (File file : f()) {
            try {
                arrayList.add(m.a(f10025c.a(d(file)), file.getName()));
            } catch (IOException e2) {
                com.google.firebase.crashlytics.a.c.a().d("Could not load report file " + file + "; deleting", e2);
                file.delete();
            }
        }
        return arrayList;
    }

    private List<File> c(final String str) {
        List<File> listA = a(this.g, new FileFilter() { // from class: com.google.firebase.crashlytics.a.g.-$$Lambda$a$fv65C9rhpLOza563ASRo-jw8MdM
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return a.a(str, file);
            }
        });
        Collections.sort(listA, f10026d);
        if (listA.size() <= 8) {
            return listA;
        }
        Iterator<File> it = listA.subList(8, listA.size()).iterator();
        while (it.hasNext()) {
            e(it.next());
        }
        return listA.subList(0, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(String str, File file) {
        return file.isDirectory() && !file.getName().equals(str);
    }

    private void e() {
        int i = this.k.a().a().f10040b;
        List<File> listF = f();
        int size = listF.size();
        if (size <= i) {
            return;
        }
        Iterator<File> it = listF.subList(i, size).iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    private List<File> f() {
        return a((List<File>[]) new List[]{b((List<File>[]) new List[]{a(this.h), a(this.j)}), a(this.i)});
    }

    private File d(String str) {
        return new File(this.g, str);
    }

    private void a(File file, long j) {
        boolean z;
        List<File> listA = a(file, e);
        if (listA.isEmpty()) {
            com.google.firebase.crashlytics.a.c.a().b("Session " + file.getName() + " has no events.");
            return;
        }
        Collections.sort(listA);
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            z = false;
            for (File file2 : listA) {
                try {
                    arrayList.add(f10025c.b(d(file2)));
                } catch (IOException e2) {
                    com.google.firebase.crashlytics.a.c.a().d("Could not add event to report for " + file2, e2);
                }
                if (z || e(file2.getName())) {
                    z = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            com.google.firebase.crashlytics.a.c.a().d("Could not parse event files for session " + file.getName());
            return;
        }
        String strD = null;
        File file3 = new File(file, "user");
        if (file3.isFile()) {
            try {
                strD = d(file3);
            } catch (IOException e3) {
                com.google.firebase.crashlytics.a.c.a().d("Could not read user ID file in " + file.getName(), e3);
            }
        }
        a(new File(file, "report"), z ? this.h : this.i, arrayList, j, z, strD);
    }

    private static void a(File file, File file2, aa.d dVar, String str) {
        try {
            com.google.firebase.crashlytics.a.e.a.a aVar = f10025c;
            b(new File(b(file2), str), aVar.a(aVar.a(d(file)).a(dVar)));
        } catch (IOException e2) {
            com.google.firebase.crashlytics.a.c.a().d("Could not synthesize final native report file for " + file, e2);
        }
    }

    private static void a(File file, File file2, List<aa.e.d> list, long j, boolean z, String str) {
        try {
            com.google.firebase.crashlytics.a.e.a.a aVar = f10025c;
            aa aaVarA = aVar.a(d(file)).a(j, z, str).a(ab.a(list));
            aa.e eVarG = aaVarA.g();
            if (eVarG == null) {
                return;
            }
            b(new File(b(file2), eVarG.b()), aVar.a(aaVarA));
        } catch (IOException e2) {
            com.google.firebase.crashlytics.a.c.a().d("Could not synthesize final report file for " + file, e2);
        }
    }

    private static List<File> a(List<File>... listArr) {
        for (List<File> list : listArr) {
            Collections.sort(list, f10026d);
        }
        return b(listArr);
    }

    private static List<File> b(List<File>... listArr) {
        ArrayList arrayList = new ArrayList();
        int size = 0;
        for (List<File> list : listArr) {
            size += list.size();
        }
        arrayList.ensureCapacity(size);
        for (List<File> list2 : listArr) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }

    private static boolean e(String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean a(File file, String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    private static String a(int i, boolean z) {
        return "event" + String.format(Locale.US, "%010d", Integer.valueOf(i)) + (z ? "_" : BuildConfig.FLAVOR);
    }

    private static int a(File file, int i) {
        List<File> listA = a(file, new FilenameFilter() { // from class: com.google.firebase.crashlytics.a.g.-$$Lambda$a$zLIBzCTqG6nP58xZNejslNBxlLU
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                return a.a(file2, str);
            }
        });
        Collections.sort(listA, new Comparator() { // from class: com.google.firebase.crashlytics.a.g.-$$Lambda$a$AAn3grfVt60AcMSvrUkTFuyiKIk
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return a.a((File) obj, (File) obj2);
            }
        });
        return a(listA, i);
    }

    private static String f(String str) {
        return str.substring(0, f10024b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int a(File file, File file2) {
        return f(file.getName()).compareTo(f(file2.getName()));
    }

    private static List<File> a(File file) {
        return a(file, (FileFilter) null);
    }

    private static List<File> a(File file, FilenameFilter filenameFilter) {
        if (!file.isDirectory()) {
            return Collections.emptyList();
        }
        File[] fileArrListFiles = filenameFilter == null ? file.listFiles() : file.listFiles(filenameFilter);
        return fileArrListFiles != null ? Arrays.asList(fileArrListFiles) : Collections.emptyList();
    }

    private static List<File> a(File file, FileFilter fileFilter) {
        if (!file.isDirectory()) {
            return Collections.emptyList();
        }
        File[] fileArrListFiles = fileFilter == null ? file.listFiles() : file.listFiles(fileFilter);
        return fileArrListFiles != null ? Arrays.asList(fileArrListFiles) : Collections.emptyList();
    }

    private static File b(File file) throws IOException {
        if (c(file)) {
            return file;
        }
        throw new IOException("Could not create directory " + file);
    }

    private static boolean c(File file) {
        return file.exists() || file.mkdirs();
    }

    private static void b(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f10023a);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void a(File file, String str, long j) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f10023a);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(a(j));
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static String d(File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i = fileInputStream.read(bArr);
                if (i > 0) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    String str = new String(byteArrayOutputStream.toByteArray(), f10023a);
                    fileInputStream.close();
                    return str;
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private static int a(List<File> list, int i) {
        int size = list.size();
        for (File file : list) {
            if (size <= i) {
                return size;
            }
            e(file);
            size--;
        }
        return size;
    }

    private static void e(File file) {
        if (file == null) {
            return;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                e(file2);
            }
        }
        file.delete();
    }
}
