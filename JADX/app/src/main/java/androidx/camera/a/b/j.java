package androidx.camera.a.b;

import android.graphics.Rect;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.a.a.a.e;
import androidx.camera.a.a.w;
import androidx.camera.a.ac;
import androidx.camera.a.ai;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class j implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Rect f1209a = new Rect(0, 0, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1211c;
    private ImageWriter g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f1212d = new Object();
    private boolean e = false;
    private int f = 0;
    private Rect h = f1209a;

    public j(int i, int i2) {
        this.f1210b = i;
        this.f1211c = i2;
    }

    @Override // androidx.camera.a.a.w
    public void a(Surface surface, int i) {
        androidx.core.f.f.a(i == 256, "YuvToJpegProcessor only supports JPEG output format.");
        synchronized (this.f1212d) {
            if (!this.e) {
                if (this.g != null) {
                    throw new IllegalStateException("Output surface already set.");
                }
                this.g = androidx.camera.a.b.a.a.a(surface, this.f1211c, i);
            } else {
                ai.c("YuvToJpegProcessor", "Cannot set output surface. Processor is closed.");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013b A[Catch: all -> 0x015e, TRY_ENTER, TRY_LEAVE, TryCatch #18 {all -> 0x015e, blocks: (B:43:0x00e3, B:90:0x013b), top: B:151:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0162  */
    @Override // androidx.camera.a.a.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(androidx.camera.a.a.ag r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.a.b.j.a(androidx.camera.a.a.ag):void");
    }

    public void a() {
        synchronized (this.f1212d) {
            if (!this.e) {
                this.e = true;
                if (this.f == 0 && this.g != null) {
                    ai.a("YuvToJpegProcessor", "No processing in progress. Closing immediately.");
                    this.g.close();
                } else {
                    ai.a("YuvToJpegProcessor", "close() called while processing. Will close after completion.");
                }
            }
        }
    }

    @Override // androidx.camera.a.a.w
    public void a(Size size) {
        synchronized (this.f1212d) {
            this.h = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
    }

    private static androidx.camera.a.a.a.e a(ac acVar) {
        e.a aVarB = androidx.camera.a.a.a.e.b();
        acVar.f().a(aVarB);
        return aVarB.a(acVar.d()).b(acVar.c()).a();
    }

    private static final class a extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f1213a;

        a(ByteBuffer byteBuffer) {
            this.f1213a = byteBuffer;
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            if (!this.f1213a.hasRemaining()) {
                throw new EOFException("Output ByteBuffer has no bytes remaining.");
            }
            this.f1213a.put((byte) i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            int i3;
            Objects.requireNonNull(bArr);
            if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (i2 == 0) {
                return;
            }
            if (this.f1213a.remaining() < i2) {
                throw new EOFException("Output ByteBuffer has insufficient bytes remaining.");
            }
            this.f1213a.put(bArr, i, i2);
        }
    }
}
