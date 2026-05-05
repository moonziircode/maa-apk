package androidx.camera.a;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import androidx.camera.a.b.b.a;
import androidx.camera.a.z;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
final class af implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ac f1088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z.j f1090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f1091d;
    private final a e;
    private final Executor f;

    public interface a {
        void a(b bVar, String str, Throwable th);

        void a(z.k kVar);
    }

    public enum b {
        FILE_IO_FAILED,
        ENCODE_FAILED,
        CROP_FAILED,
        UNKNOWN
    }

    af(ac acVar, z.j jVar, int i, Executor executor, Executor executor2, a aVar) {
        this.f1088a = acVar;
        this.f1090c = jVar;
        this.f1089b = i;
        this.e = aVar;
        this.f1091d = executor;
        this.f = executor2;
    }

    @Override // java.lang.Runnable
    public void run() {
        final File fileA = a();
        if (fileA != null) {
            this.f.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$af$UocRANnTvTY5izMA_pWaJt54P5g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(fileA);
                }
            });
        }
    }

    private File a() {
        File fileCreateTempFile;
        b bVar;
        String str;
        Throwable th;
        ac acVar;
        try {
            if (c()) {
                fileCreateTempFile = new File(this.f1090c.a().getParent(), "CameraX" + UUID.randomUUID().toString() + ".tmp");
            } else {
                fileCreateTempFile = File.createTempFile("CameraX", ".tmp");
            }
            try {
                acVar = this.f1088a;
            } catch (a.C0024a e) {
                int i = AnonymousClass1.f1092a[e.a().ordinal()];
                if (i == 1) {
                    bVar = b.ENCODE_FAILED;
                    str = "Failed to encode mImage";
                    th = e;
                } else if (i == 2) {
                    bVar = b.CROP_FAILED;
                    str = "Failed to crop mImage";
                    th = e;
                } else {
                    bVar = b.UNKNOWN;
                    str = "Failed to transcode mImage";
                    th = e;
                }
            } catch (IOException e2) {
                e = e2;
                bVar = b.FILE_IO_FAILED;
                str = "Failed to write temp file";
                th = e;
            } catch (IllegalArgumentException e3) {
                e = e3;
                bVar = b.FILE_IO_FAILED;
                str = "Failed to write temp file";
                th = e;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    fileOutputStream.write(androidx.camera.a.b.b.a.a(this.f1088a));
                    androidx.camera.a.a.a.c cVarA = androidx.camera.a.a.a.c.a(fileCreateTempFile);
                    cVarA.m();
                    if (new androidx.camera.a.b.a.b.a().a(this.f1088a)) {
                        ByteBuffer byteBufferC = this.f1088a.e()[0].c();
                        byteBufferC.rewind();
                        byte[] bArr = new byte[byteBufferC.capacity()];
                        byteBufferC.get(bArr);
                        cVarA.a(androidx.camera.a.a.a.c.a(new ByteArrayInputStream(bArr)).b());
                    } else {
                        cVarA.b(this.f1089b);
                    }
                    z.g gVarF = this.f1090c.f();
                    if (gVarF.a()) {
                        cVarA.l();
                    }
                    if (gVarF.b()) {
                        cVarA.k();
                    }
                    if (gVarF.c() != null) {
                        cVarA.a(this.f1090c.f().c());
                    }
                    cVarA.a();
                    fileOutputStream.close();
                    if (acVar != null) {
                        acVar.close();
                    }
                    th = null;
                    bVar = null;
                    str = null;
                    if (bVar == null) {
                        return fileCreateTempFile;
                    }
                    a(bVar, str, th);
                    fileCreateTempFile.delete();
                    return null;
                } finally {
                }
            } finally {
            }
        } catch (IOException e4) {
            a(b.FILE_IO_FAILED, "Failed to create temp file", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.a.af$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1092a;

        static {
            int[] iArr = new int[a.C0024a.EnumC0025a.values().length];
            f1092a = iArr;
            try {
                iArr[a.C0024a.EnumC0025a.ENCODE_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1092a[a.C0024a.EnumC0025a.DECODE_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1092a[a.C0024a.EnumC0025a.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(File file) {
        Uri uriInsert;
        b bVar;
        String str;
        ContentValues contentValues;
        androidx.core.f.f.a(file);
        Throwable e = null;
        try {
            try {
                if (b()) {
                    if (this.f1090c.d() != null) {
                        contentValues = new ContentValues(this.f1090c.d());
                    } else {
                        contentValues = new ContentValues();
                    }
                    a(contentValues, 1);
                    uriInsert = this.f1090c.b().insert(this.f1090c.c(), contentValues);
                    try {
                        if (uriInsert == null) {
                            bVar = b.FILE_IO_FAILED;
                            str = "Failed to insert URI.";
                        } else {
                            if (a(file, uriInsert)) {
                                bVar = null;
                                str = null;
                            } else {
                                bVar = b.FILE_IO_FAILED;
                                str = "Failed to save to URI.";
                            }
                            a(uriInsert);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        bVar = b.FILE_IO_FAILED;
                        str = "Failed to write destination file.";
                    } catch (IllegalArgumentException e3) {
                        e = e3;
                        bVar = b.FILE_IO_FAILED;
                        str = "Failed to write destination file.";
                    }
                } else {
                    if (d()) {
                        a(file, this.f1090c.e());
                    } else if (c()) {
                        File fileA = this.f1090c.a();
                        if (fileA.exists()) {
                            fileA.delete();
                        }
                        if (!file.renameTo(fileA)) {
                            bVar = b.FILE_IO_FAILED;
                            str = "Failed to rename file.";
                            uriInsert = null;
                        }
                    }
                    uriInsert = null;
                    bVar = null;
                    str = null;
                }
            } catch (IOException | IllegalArgumentException e4) {
                uriInsert = null;
                e = e4;
            }
            if (bVar != null) {
                a(bVar, str, e);
            } else {
                b(uriInsert);
            }
        } finally {
            file.delete();
        }
    }

    private boolean b() {
        return (this.f1090c.c() == null || this.f1090c.b() == null || this.f1090c.d() == null) ? false : true;
    }

    private boolean c() {
        return this.f1090c.a() != null;
    }

    private boolean d() {
        return this.f1090c.e() != null;
    }

    private void a(Uri uri) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            a(contentValues, 0);
            this.f1090c.b().update(uri, contentValues, null, null);
        }
    }

    private void a(ContentValues contentValues, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i));
        }
    }

    private boolean a(File file, Uri uri) throws IOException {
        OutputStream outputStreamOpenOutputStream = this.f1090c.b().openOutputStream(uri);
        if (outputStreamOpenOutputStream == null) {
            if (outputStreamOpenOutputStream != null) {
                outputStreamOpenOutputStream.close();
            }
            return false;
        }
        try {
            a(file, outputStreamOpenOutputStream);
            if (outputStreamOpenOutputStream == null) {
                return true;
            }
            outputStreamOpenOutputStream.close();
            return true;
        } catch (Throwable th) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private void a(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i > 0) {
                    outputStream.write(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    return;
                }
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

    private void b(final Uri uri) {
        try {
            this.f1091d.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$af$LB3wxThdewgNX1EoM6dwvCVjKkY
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.c(uri);
                }
            });
        } catch (RejectedExecutionException unused) {
            ai.d("ImageSaver", "Application executor rejected executing OnImageSavedCallback.onImageSaved callback. Skipping.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Uri uri) {
        this.e.a(new z.k(uri));
    }

    private void a(final b bVar, final String str, final Throwable th) {
        try {
            this.f1091d.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$af$X7kf3E6RShS0zp5Ykga3W2-j6FU
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(bVar, str, th);
                }
            });
        } catch (RejectedExecutionException unused) {
            ai.d("ImageSaver", "Application executor rejected executing OnImageSavedCallback.onError callback. Skipping.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(b bVar, String str, Throwable th) {
        this.e.a(bVar, str, th);
    }
}
