package androidx.camera.a.a.a;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
class a extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final OutputStream f843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteOrder f844b;

    a(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f843a = outputStream;
        this.f844b = byteOrder;
    }

    public void a(ByteOrder byteOrder) {
        this.f844b = byteOrder;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f843a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f843a.write(bArr, i, i2);
    }

    public void a(int i) throws IOException {
        this.f843a.write(i);
    }

    public void a(short s) throws IOException {
        if (this.f844b == ByteOrder.LITTLE_ENDIAN) {
            this.f843a.write((s >>> 0) & 255);
            this.f843a.write((s >>> 8) & 255);
        } else if (this.f844b == ByteOrder.BIG_ENDIAN) {
            this.f843a.write((s >>> 8) & 255);
            this.f843a.write((s >>> 0) & 255);
        }
    }

    public void b(int i) throws IOException {
        if (this.f844b == ByteOrder.LITTLE_ENDIAN) {
            this.f843a.write((i >>> 0) & 255);
            this.f843a.write((i >>> 8) & 255);
            this.f843a.write((i >>> 16) & 255);
            this.f843a.write((i >>> 24) & 255);
            return;
        }
        if (this.f844b == ByteOrder.BIG_ENDIAN) {
            this.f843a.write((i >>> 24) & 255);
            this.f843a.write((i >>> 16) & 255);
            this.f843a.write((i >>> 8) & 255);
            this.f843a.write((i >>> 0) & 255);
        }
    }

    public void c(int i) throws IOException {
        a((short) i);
    }

    public void a(long j) throws IOException {
        b((int) j);
    }
}
