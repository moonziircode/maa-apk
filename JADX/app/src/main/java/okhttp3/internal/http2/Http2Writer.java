package okhttp3.internal.http2;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import okhttp3.internal.b;
import okhttp3.internal.http2.Hpack;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: renamed from: okhttp3.internal.g.j, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 :2\u00020\u0001:\u0001:B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\u0006\u0010\u0015\u001a\u00020\u0011J(\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u000fJ(\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u000fJ\u0006\u0010\u001e\u001a\u00020\u0011J&\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fJ\u001e\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'J$\u0010(\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*J\u0006\u0010,\u001a\u00020\u000fJ\u001e\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000fJ$\u00101\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u000f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020+0*J\u0016\u00104\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%J\u000e\u00105\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u0013J\u0016\u00106\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u00107\u001a\u000208J\u0018\u00109\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u000208H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lokhttp3/internal/http2/Http2Writer;", "Ljava/io/Closeable;", "sink", "Lokio/BufferedSink;", "client", BuildConfig.FLAVOR, "(Lokio/BufferedSink;Z)V", "closed", "hpackBuffer", "Lokio/Buffer;", "hpackWriter", "Lokhttp3/internal/http2/Hpack$Writer;", "getHpackWriter", "()Lokhttp3/internal/http2/Hpack$Writer;", "maxFrameSize", BuildConfig.FLAVOR, "applyAndAckSettings", BuildConfig.FLAVOR, "peerSettings", "Lokhttp3/internal/http2/Settings;", "close", "connectionPreface", "data", "outFinished", "streamId", "source", "byteCount", "dataFrame", "flags", "buffer", "flush", "frameHeader", "length", "type", "goAway", "lastGoodStreamId", "errorCode", "Lokhttp3/internal/http2/ErrorCode;", "debugData", BuildConfig.FLAVOR, "headers", "headerBlock", BuildConfig.FLAVOR, "Lokhttp3/internal/http2/Header;", "maxDataLength", "ping", "ack", "payload1", "payload2", "pushPromise", "promisedStreamId", "requestHeaders", "rstStream", "settings", "windowUpdate", "windowSizeIncrement", BuildConfig.FLAVOR, "writeContinuationFrames", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Http2Writer implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f18047a = new a(null);
    private static final Logger h = Logger.getLogger(Http2.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Buffer f18048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18050d;
    private final Hpack.b e;
    private final BufferedSink f;
    private final boolean g;

    public Http2Writer(BufferedSink bufferedSink, boolean z) {
        j.d(bufferedSink, "sink");
        this.f = bufferedSink;
        this.g = z;
        Buffer buffer = new Buffer();
        this.f18048b = buffer;
        this.f18049c = 16384;
        this.e = new Hpack.b(0, false, buffer, 3, null);
    }

    public final synchronized void a() throws IOException {
        if (this.f18050d) {
            throw new IOException("closed");
        }
        if (this.g) {
            Logger logger = h;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(b.a(">> CONNECTION " + Http2.f17961a.h(), new Object[0]));
            }
            this.f.b(Http2.f17961a);
            this.f.flush();
        }
    }

    public final synchronized void a(Settings settings) throws IOException {
        j.d(settings, "peerSettings");
        if (this.f18050d) {
            throw new IOException("closed");
        }
        this.f18049c = settings.c(this.f18049c);
        if (settings.a() != -1) {
            this.e.a(settings.a());
        }
        a(0, 0, 4, 1);
        this.f.flush();
    }

    public final synchronized void a(int i, int i2, List<Header> list) throws IOException {
        j.d(list, "requestHeaders");
        if (this.f18050d) {
            throw new IOException("closed");
        }
        this.e.a(list);
        long f3405b = this.f18048b.getF3405b();
        int iMin = (int) Math.min(((long) this.f18049c) - 4, f3405b);
        long j = iMin;
        a(i, iMin + 4, 5, f3405b == j ? 4 : 0);
        this.f.g(i2 & Reader.READ_DONE);
        this.f.a_(this.f18048b, j);
        if (f3405b > j) {
            b(i, f3405b - j);
        }
    }

    public final synchronized void b() throws IOException {
        if (this.f18050d) {
            throw new IOException("closed");
        }
        this.f.flush();
    }

    public final synchronized void a(int i, ErrorCode errorCode) throws IOException {
        j.d(errorCode, "errorCode");
        if (this.f18050d) {
            throw new IOException("closed");
        }
        if (!(errorCode.getQ() != -1)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        a(i, 4, 3, 0);
        this.f.g(errorCode.getQ());
        this.f.flush();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getF18049c() {
        return this.f18049c;
    }

    public final synchronized void a(boolean z, int i, Buffer buffer, int i2) throws IOException {
        if (this.f18050d) {
            throw new IOException("closed");
        }
        a(i, z ? 1 : 0, buffer, i2);
    }

    public final void a(int i, int i2, Buffer buffer, int i3) throws IOException {
        a(i, i3, 0, i2);
        if (i3 > 0) {
            BufferedSink bufferedSink = this.f;
            j.a(buffer);
            bufferedSink.a_(buffer, i3);
        }
    }

    public final synchronized void b(Settings settings) throws IOException {
        j.d(settings, "settings");
        if (this.f18050d) {
            throw new IOException("closed");
        }
        int i = 0;
        a(0, settings.c() * 6, 4, 0);
        while (i < 10) {
            if (settings.a(i)) {
                this.f.e(i != 4 ? i != 7 ? i : 4 : 3);
                this.f.g(settings.b(i));
            }
            i++;
        }
        this.f.flush();
    }

    public final synchronized void a(boolean z, int i, int i2) throws IOException {
        if (this.f18050d) {
            throw new IOException("closed");
        }
        a(0, 8, 6, z ? 1 : 0);
        this.f.g(i);
        this.f.g(i2);
        this.f.flush();
    }

    public final synchronized void a(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
        j.d(errorCode, "errorCode");
        j.d(bArr, "debugData");
        if (this.f18050d) {
            throw new IOException("closed");
        }
        if (!(errorCode.getQ() != -1)) {
            throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
        }
        a(0, bArr.length + 8, 7, 0);
        this.f.g(i);
        this.f.g(errorCode.getQ());
        if (!(bArr.length == 0)) {
            this.f.c(bArr);
        }
        this.f.flush();
    }

    public final synchronized void a(int i, long j) throws IOException {
        if (this.f18050d) {
            throw new IOException("closed");
        }
        if (!(j != 0 && j <= 2147483647L)) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        a(i, 4, 8, 0);
        this.f.g((int) j);
        this.f.flush();
    }

    public final void a(int i, int i2, int i3, int i4) throws IOException {
        Logger logger = h;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(Http2.f17962b.a(false, i, i2, i3, i4));
        }
        if (!(i2 <= this.f18049c)) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f18049c + ": " + i2).toString());
        }
        if (!((((int) 2147483648L) & i) == 0)) {
            throw new IllegalArgumentException(("reserved bit set: " + i).toString());
        }
        b.a(this.f, i2);
        this.f.c(i3 & 255);
        this.f.c(i4 & 255);
        this.f.g(i & Reader.READ_DONE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f18050d = true;
        this.f.close();
    }

    private final void b(int i, long j) throws IOException {
        while (j > 0) {
            long jMin = Math.min(this.f18049c, j);
            j -= jMin;
            a(i, (int) jMin, 9, j == 0 ? 4 : 0);
            this.f.a_(this.f18048b, jMin);
        }
    }

    public final synchronized void a(boolean z, int i, List<Header> list) throws IOException {
        j.d(list, "headerBlock");
        if (this.f18050d) {
            throw new IOException("closed");
        }
        this.e.a(list);
        long f3405b = this.f18048b.getF3405b();
        long jMin = Math.min(this.f18049c, f3405b);
        int i2 = f3405b == jMin ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        a(i, (int) jMin, 1, i2);
        this.f.a_(this.f18048b, jMin);
        if (f3405b > jMin) {
            b(i, f3405b - jMin);
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.j$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lokhttp3/internal/http2/Http2Writer$Companion;", BuildConfig.FLAVOR, "()V", "logger", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
