package com.bumptech.glide.load.c;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class t implements com.bumptech.glide.load.d<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.b.a.b f4267a;

    public t(com.bumptech.glide.load.b.a.b bVar) {
        this.f4267a = bVar;
    }

    @Override // com.bumptech.glide.load.d
    public boolean a(InputStream inputStream, File file, com.bumptech.glide.load.i iVar) throws Throwable {
        FileOutputStream fileOutputStream;
        byte[] bArr = (byte[]) this.f4267a.a(65536, byte[].class);
        boolean z = false;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e) {
                e = e;
            }
        } catch (IOException unused) {
        }
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i);
            } catch (IOException e2) {
                e = e2;
                fileOutputStream2 = fileOutputStream;
                if (Log.isLoggable("StreamEncoder", 3)) {
                    Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                }
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                this.f4267a.a(bArr);
                return z;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused2) {
                    }
                }
                this.f4267a.a(bArr);
                throw th;
            }
            this.f4267a.a(bArr);
            return z;
        }
        fileOutputStream.close();
        z = true;
        fileOutputStream.close();
        this.f4267a.a(bArr);
        return z;
    }
}
