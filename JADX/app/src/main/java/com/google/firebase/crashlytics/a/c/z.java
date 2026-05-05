package com.google.firebase.crashlytics.a.c;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
class z {
    static void a(File file, List<y> list) {
        for (y yVar : list) {
            InputStream inputStreamB = null;
            try {
                inputStreamB = yVar.b();
                if (inputStreamB != null) {
                    a(inputStreamB, new File(file, yVar.a()));
                }
            } catch (IOException unused) {
            } catch (Throwable th) {
                g.a((Closeable) null);
                throw th;
            }
            g.a((Closeable) inputStreamB);
        }
    }

    private static void a(InputStream inputStream, File file) throws Throwable {
        if (inputStream == null) {
            return;
        }
        byte[] bArr = new byte[8192];
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file));
            while (true) {
                try {
                    int i = inputStream.read(bArr);
                    if (i > 0) {
                        gZIPOutputStream2.write(bArr, 0, i);
                    } else {
                        gZIPOutputStream2.finish();
                        g.a(gZIPOutputStream2);
                        return;
                    }
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    g.a(gZIPOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
