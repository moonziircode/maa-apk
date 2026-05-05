package com.bumptech.glide.load.b.b;

import android.util.Log;
import com.bumptech.glide.a.a;
import com.bumptech.glide.load.b.b.a;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f4024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4025c;
    private com.bumptech.glide.a.a e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f4026d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f4023a = new j();

    public static a a(File file, long j) {
        return new e(file, j);
    }

    @Deprecated
    protected e(File file, long j) {
        this.f4024b = file;
        this.f4025c = j;
    }

    private synchronized com.bumptech.glide.a.a a() throws IOException {
        if (this.e == null) {
            this.e = com.bumptech.glide.a.a.a(this.f4024b, 1, 1, this.f4025c);
        }
        return this.e;
    }

    @Override // com.bumptech.glide.load.b.b.a
    public File a(com.bumptech.glide.load.g gVar) {
        String strA = this.f4023a.a(gVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strA + " for for Key: " + gVar);
        }
        try {
            a.d dVarA = a().a(strA);
            if (dVarA != null) {
                return dVarA.a(0);
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.b.b.a
    public void a(com.bumptech.glide.load.g gVar, a.b bVar) {
        com.bumptech.glide.a.a aVarA;
        String strA = this.f4023a.a(gVar);
        this.f4026d.a(strA);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strA + " for for Key: " + gVar);
            }
            try {
                aVarA = a();
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            if (aVarA.a(strA) != null) {
                return;
            }
            a.b bVarB = aVarA.b(strA);
            if (bVarB == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + strA);
            }
            try {
                if (bVar.a(bVarB.a(0))) {
                    bVarB.a();
                }
                bVarB.c();
            } catch (Throwable th) {
                bVarB.c();
                throw th;
            }
        } finally {
            this.f4026d.b(strA);
        }
    }
}
