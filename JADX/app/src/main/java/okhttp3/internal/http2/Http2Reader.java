package okhttp3.internal.http2;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.ranges.IntProgression;
import kotlin.ranges.d;
import okhttp3.internal.http2.Hpack;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* JADX INFO: renamed from: okhttp3.internal.g.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 #2\u00020\u0001:\u0003#$%B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J(\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u001d\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J\u0018\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010 \u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010!\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J(\u0010\"\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lokhttp3/internal/http2/Http2Reader;", "Ljava/io/Closeable;", "source", "Lokio/BufferedSource;", "client", BuildConfig.FLAVOR, "(Lokio/BufferedSource;Z)V", "continuation", "Lokhttp3/internal/http2/Http2Reader$ContinuationSource;", "hpackReader", "Lokhttp3/internal/http2/Hpack$Reader;", "close", BuildConfig.FLAVOR, "nextFrame", "requireSettings", "handler", "Lokhttp3/internal/http2/Http2Reader$Handler;", "readConnectionPreface", "readData", "length", BuildConfig.FLAVOR, "flags", "streamId", "readGoAway", "readHeaderBlock", BuildConfig.FLAVOR, "Lokhttp3/internal/http2/Header;", "padding", "readHeaders", "readPing", "readPriority", "readPushPromise", "readRstStream", "readSettings", "readWindowUpdate", "Companion", "ContinuationSource", "Handler", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Http2Reader implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f18026a = new a(null);
    private static final Logger f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f18027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Hpack.a f18028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BufferedSource f18029d;
    private final boolean e;

    /* JADX INFO: renamed from: okhttp3.internal.g.h$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J8\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH&J(\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H&J \u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\nH&J.\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&J \u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H&J(\u0010#\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0011H&J&\u0010'\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH&J\u0018\u0010*\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0018\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020-H&J\u0018\u0010.\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u000eH&¨\u00060"}, d2 = {"Lokhttp3/internal/http2/Http2Reader$Handler;", BuildConfig.FLAVOR, "ackSettings", BuildConfig.FLAVOR, "alternateService", "streamId", BuildConfig.FLAVOR, "origin", BuildConfig.FLAVOR, "protocol", "Lokio/ByteString;", "host", "port", "maxAge", BuildConfig.FLAVOR, "data", "inFinished", BuildConfig.FLAVOR, "source", "Lokio/BufferedSource;", "length", "goAway", "lastGoodStreamId", "errorCode", "Lokhttp3/internal/http2/ErrorCode;", "debugData", "headers", "associatedStreamId", "headerBlock", BuildConfig.FLAVOR, "Lokhttp3/internal/http2/Header;", "ping", "ack", "payload1", "payload2", "priority", "streamDependency", "weight", "exclusive", "pushPromise", "promisedStreamId", "requestHeaders", "rstStream", "settings", "clearPrevious", "Lokhttp3/internal/http2/Settings;", "windowUpdate", "windowSizeIncrement", "okhttp"}, k = 1, mv = {1, 4, 0})
    public interface c {
        void a(int i, int i2, int i3, boolean z);

        void a(int i, int i2, List<Header> list) throws IOException;

        void a(int i, long j);

        void a(int i, ErrorCode errorCode);

        void a(int i, ErrorCode errorCode, ByteString byteString);

        void a(boolean z, int i, int i2);

        void a(boolean z, int i, int i2, List<Header> list);

        void a(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException;

        void a(boolean z, Settings settings);

        void c();
    }

    public Http2Reader(BufferedSource bufferedSource, boolean z) {
        j.d(bufferedSource, "source");
        this.f18029d = bufferedSource;
        this.e = z;
        b bVar = new b(bufferedSource);
        this.f18027b = bVar;
        this.f18028c = new Hpack.a(bVar, 4096, 0, 4, null);
    }

    public final void a(c cVar) throws IOException {
        j.d(cVar, "handler");
        if (this.e) {
            if (!a(true, cVar)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        ByteString byteStringE = this.f18029d.e(Http2.f17961a.j());
        Logger logger = f;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(okhttp3.internal.b.a("<< CONNECTION " + byteStringE.h(), new Object[0]));
        }
        if (!j.a(Http2.f17961a, byteStringE)) {
            throw new IOException("Expected a connection header but was " + byteStringE.c());
        }
    }

    public final boolean a(boolean z, c cVar) throws IOException {
        j.d(cVar, "handler");
        try {
            this.f18029d.b(9L);
            int iA = okhttp3.internal.b.a(this.f18029d);
            if (iA > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + iA);
            }
            int iA2 = okhttp3.internal.b.a(this.f18029d.k(), 255);
            int iA3 = okhttp3.internal.b.a(this.f18029d.k(), 255);
            int iM = this.f18029d.m() & Reader.READ_DONE;
            Logger logger = f;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(Http2.f17962b.a(true, iM, iA, iA2, iA3));
            }
            if (z && iA2 != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + Http2.f17962b.a(iA2));
            }
            switch (iA2) {
                case 0:
                    b(cVar, iA, iA3, iM);
                    return true;
                case 1:
                    a(cVar, iA, iA3, iM);
                    return true;
                case 2:
                    c(cVar, iA, iA3, iM);
                    return true;
                case 3:
                    d(cVar, iA, iA3, iM);
                    return true;
                case 4:
                    e(cVar, iA, iA3, iM);
                    return true;
                case 5:
                    f(cVar, iA, iA3, iM);
                    return true;
                case 6:
                    g(cVar, iA, iA3, iM);
                    return true;
                case 7:
                    h(cVar, iA, iA3, iM);
                    return true;
                case 8:
                    i(cVar, iA, iA3, iM);
                    return true;
                default:
                    this.f18029d.i(iA);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    private final void a(c cVar, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z = (i2 & 1) != 0;
        int iA = (i2 & 8) != 0 ? okhttp3.internal.b.a(this.f18029d.k(), 255) : 0;
        if ((i2 & 32) != 0) {
            a(cVar, i3);
            i -= 5;
        }
        cVar.a(z, i3, -1, a(f18026a.a(i, i2, iA), iA, i2, i3));
    }

    private final List<Header> a(int i, int i2, int i3, int i4) throws IOException {
        this.f18027b.d(i);
        b bVar = this.f18027b;
        bVar.a(bVar.getF18033d());
        this.f18027b.e(i2);
        this.f18027b.b(i3);
        this.f18027b.c(i4);
        this.f18028c.b();
        return this.f18028c.a();
    }

    private final void b(c cVar, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iA = (i2 & 8) != 0 ? okhttp3.internal.b.a(this.f18029d.k(), 255) : 0;
        cVar.a(z, i3, this.f18029d, f18026a.a(i, i2, iA));
        this.f18029d.i(iA);
    }

    private final void c(c cVar, int i, int i2, int i3) throws IOException {
        if (i == 5) {
            if (i3 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            a(cVar, i3);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i + " != 5");
        }
    }

    private final void a(c cVar, int i) throws IOException {
        int iM = this.f18029d.m();
        cVar.a(i, iM & Reader.READ_DONE, okhttp3.internal.b.a(this.f18029d.k(), 255) + 1, (iM & ((int) 2147483648L)) != 0);
    }

    private final void d(c cVar, int i, int i2, int i3) throws IOException {
        if (i != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i + " != 4");
        }
        if (i3 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int iM = this.f18029d.m();
        ErrorCode errorCodeA = ErrorCode.o.a(iM);
        if (errorCodeA == null) {
            throw new IOException("TYPE_RST_STREAM unexpected error code: " + iM);
        }
        cVar.a(i3, errorCodeA);
    }

    private final void e(c cVar, int i, int i2, int i3) throws IOException {
        int iM;
        if (i3 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i2 & 1) != 0) {
            if (i != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            cVar.c();
            return;
        }
        if (i % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i);
        }
        Settings settings = new Settings();
        IntProgression intProgressionA = d.a(d.b(0, i), 6);
        int f17412b = intProgressionA.getF17412b();
        int f17413c = intProgressionA.getF17413c();
        int f17414d = intProgressionA.getF17414d();
        if (f17414d < 0 ? f17412b >= f17413c : f17412b <= f17413c) {
            while (true) {
                int iA = okhttp3.internal.b.a(this.f18029d.l(), 65535);
                iM = this.f18029d.m();
                if (iA != 2) {
                    if (iA == 3) {
                        iA = 4;
                    } else if (iA == 4) {
                        iA = 7;
                        if (iM < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                    } else if (iA == 5 && (iM < 16384 || iM > 16777215)) {
                        break;
                    }
                } else if (iM != 0 && iM != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                settings.a(iA, iM);
                if (f17412b == f17413c) {
                    break;
                } else {
                    f17412b += f17414d;
                }
            }
            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + iM);
        }
        cVar.a(false, settings);
    }

    private final void f(c cVar, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iA = (i2 & 8) != 0 ? okhttp3.internal.b.a(this.f18029d.k(), 255) : 0;
        cVar.a(i3, this.f18029d.m() & Reader.READ_DONE, a(f18026a.a(i - 4, i2, iA), iA, i2, i3));
    }

    private final void g(c cVar, int i, int i2, int i3) throws IOException {
        if (i != 8) {
            throw new IOException("TYPE_PING length != 8: " + i);
        }
        if (i3 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        cVar.a((i2 & 1) != 0, this.f18029d.m(), this.f18029d.m());
    }

    private final void h(c cVar, int i, int i2, int i3) throws IOException {
        if (i < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i);
        }
        if (i3 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int iM = this.f18029d.m();
        int iM2 = this.f18029d.m();
        int i4 = i - 8;
        ErrorCode errorCodeA = ErrorCode.o.a(iM2);
        if (errorCodeA == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + iM2);
        }
        ByteString byteStringE = ByteString.f3408a;
        if (i4 > 0) {
            byteStringE = this.f18029d.e(i4);
        }
        cVar.a(iM, errorCodeA, byteStringE);
    }

    private final void i(c cVar, int i, int i2, int i3) throws IOException {
        if (i != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i);
        }
        long jA = okhttp3.internal.b.a(this.f18029d.m(), 2147483647L);
        if (jA == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        cVar.a(i3, jA);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f18029d.close();
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.h$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020 H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\u001a\u0010\u0011\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\n¨\u0006!"}, d2 = {"Lokhttp3/internal/http2/Http2Reader$ContinuationSource;", "Lokio/Source;", "source", "Lokio/BufferedSource;", "(Lokio/BufferedSource;)V", "flags", BuildConfig.FLAVOR, "getFlags", "()I", "setFlags", "(I)V", "left", "getLeft", "setLeft", "length", "getLength", "setLength", "padding", "getPadding", "setPadding", "streamId", "getStreamId", "setStreamId", "close", BuildConfig.FLAVOR, "read", BuildConfig.FLAVOR, "sink", "Lokio/Buffer;", "byteCount", "readContinuationHeader", "timeout", "Lokio/Timeout;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b implements Source {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f18030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f18031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f18032c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f18033d;
        private int e;
        private final BufferedSource f;

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        public b(BufferedSource bufferedSource) {
            j.d(bufferedSource, "source");
            this.f = bufferedSource;
        }

        public final void a(int i) {
            this.f18030a = i;
        }

        public final void b(int i) {
            this.f18031b = i;
        }

        public final void c(int i) {
            this.f18032c = i;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getF18033d() {
            return this.f18033d;
        }

        public final void d(int i) {
            this.f18033d = i;
        }

        public final void e(int i) {
            this.e = i;
        }

        @Override // okio.Source
        public long a(Buffer buffer, long j) throws IOException {
            j.d(buffer, "sink");
            while (true) {
                int i = this.f18033d;
                if (i == 0) {
                    this.f.i(this.e);
                    this.e = 0;
                    if ((this.f18031b & 4) != 0) {
                        return -1L;
                    }
                    c();
                } else {
                    long jA = this.f.a(buffer, Math.min(j, i));
                    if (jA == -1) {
                        return -1L;
                    }
                    this.f18033d -= (int) jA;
                    return jA;
                }
            }
        }

        @Override // okio.Source
        /* JADX INFO: renamed from: a */
        public Timeout getF3424b() {
            return this.f.getF3424b();
        }

        private final void c() throws IOException {
            int i = this.f18032c;
            int iA = okhttp3.internal.b.a(this.f);
            this.f18033d = iA;
            this.f18030a = iA;
            int iA2 = okhttp3.internal.b.a(this.f.k(), 255);
            this.f18031b = okhttp3.internal.b.a(this.f.k(), 255);
            if (Http2Reader.f18026a.a().isLoggable(Level.FINE)) {
                Http2Reader.f18026a.a().fine(Http2.f17962b.a(true, this.f18032c, this.f18030a, iA2, this.f18031b));
            }
            int iM = this.f.m() & Reader.READ_DONE;
            this.f18032c = iM;
            if (iA2 == 9) {
                if (iM != i) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iA2 + " != TYPE_CONTINUATION");
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.h$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lokhttp3/internal/http2/Http2Reader$Companion;", BuildConfig.FLAVOR, "()V", "logger", "Ljava/util/logging/Logger;", "getLogger", "()Ljava/util/logging/Logger;", "lengthWithoutPadding", BuildConfig.FLAVOR, "length", "flags", "padding", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final Logger a() {
            return Http2Reader.f;
        }

        public final int a(int i, int i2, int i3) throws IOException {
            if ((i2 & 8) != 0) {
                i--;
            }
            if (i3 <= i) {
                return i - i3;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i3 + " > remaining length " + i);
        }
    }

    static {
        Logger logger = Logger.getLogger(Http2.class.getName());
        j.b(logger, "Logger.getLogger(Http2::class.java.name)");
        f = logger;
    }
}
