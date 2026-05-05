package com.google.android.libraries.barhopper;

import android.graphics.Bitmap;
import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class BarhopperV2 implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8191b = "BarhopperV2";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f8192a;

    public BarhopperV2() {
        System.loadLibrary("barhopper_v2");
    }

    private native void closeNative(long j);

    private native long createNative();

    private native Barcode[] recognizeBitmapNative(long j, Bitmap bitmap, RecognitionOptions recognitionOptions);

    private native Barcode[] recognizeBufferNative(long j, int i, int i2, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions);

    private native Barcode[] recognizeNative(long j, int i, int i2, byte[] bArr, RecognitionOptions recognitionOptions);

    public void a() {
        if (this.f8192a != 0) {
            Log.w(f8191b, "Native context already exists.");
            return;
        }
        long jCreateNative = createNative();
        this.f8192a = jCreateNative;
        if (jCreateNative == 0) {
            throw new RuntimeException("Failed to create native context.");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.f8192a;
        if (j != 0) {
            closeNative(j);
            this.f8192a = 0L;
        }
    }

    protected void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    public Barcode[] a(int i, int i2, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions) {
        long j = this.f8192a;
        if (j != 0) {
            return recognizeBufferNative(j, i, i2, byteBuffer, recognitionOptions);
        }
        throw new RuntimeException("Native context does not exist.");
    }

    public Barcode[] a(int i, int i2, byte[] bArr, RecognitionOptions recognitionOptions) {
        long j = this.f8192a;
        if (j != 0) {
            return recognizeNative(j, i, i2, bArr, recognitionOptions);
        }
        throw new RuntimeException("Native context does not exist.");
    }

    public Barcode[] a(Bitmap bitmap, RecognitionOptions recognitionOptions) {
        long j = this.f8192a;
        if (j != 0) {
            return recognizeBitmapNative(j, bitmap, recognitionOptions);
        }
        throw new RuntimeException("Native context does not exist.");
    }
}
