package okio;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: b.w, reason: from Kotlin metadata and from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\rH\u0016J\b\u0010\u001e\u001a\u00020\u0001H\u0016J\u0018\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J(\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0016J\u0010\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020'H\u0016J \u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020'2\u0006\u0010 \u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0016J\u0018\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0012H\u0016J\u0010\u0010(\u001a\u00020\u00122\u0006\u0010%\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\u0014H\u0016J\b\u0010+\u001a\u00020'H\u0016J\u0010\u0010+\u001a\u00020'2\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010,\u001a\u00020\u0018H\u0016J\u0010\u0010,\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010-\u001a\u00020\u0012H\u0016J\u0010\u0010.\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020'H\u0016J\u0018\u0010.\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010/\u001a\u00020\u0012H\u0016J\b\u00100\u001a\u00020\"H\u0016J\b\u00101\u001a\u00020\"H\u0016J\b\u00102\u001a\u00020\u0012H\u0016J\b\u00103\u001a\u00020\u0012H\u0016J\b\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u000205H\u0016J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0016J\u0018\u00107\u001a\u0002082\u0006\u0010#\u001a\u00020\u00122\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u000208H\u0016J\u0010\u0010;\u001a\u0002082\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010<\u001a\u00020\"H\u0016J\n\u0010=\u001a\u0004\u0018\u000108H\u0016J\b\u0010>\u001a\u000208H\u0016J\u0010\u0010>\u001a\u0002082\u0006\u0010?\u001a\u00020\u0012H\u0016J\u0010\u0010@\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u0012H\u0016J\u0010\u0010A\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0012H\u0016J\u0010\u0010B\u001a\u00020\"2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010E\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010F\u001a\u00020GH\u0016J\b\u0010H\u001a\u000208H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068Ö\u0002X\u0096\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lokio/RealBufferedSource;", "Lokio/BufferedSource;", "source", "Lokio/Source;", "(Lokio/Source;)V", "buffer", "Lokio/Buffer;", "getBuffer$annotations", "()V", "getBuffer", "()Lokio/Buffer;", "bufferField", "closed", BuildConfig.FLAVOR, "close", BuildConfig.FLAVOR, "exhausted", "indexOf", BuildConfig.FLAVOR, "b", BuildConfig.FLAVOR, "fromIndex", "toIndex", "bytes", "Lokio/ByteString;", "indexOfElement", "targetBytes", "inputStream", "Ljava/io/InputStream;", "isOpen", "peek", "rangeEquals", "offset", "bytesOffset", BuildConfig.FLAVOR, "byteCount", "read", "sink", "Ljava/nio/ByteBuffer;", BuildConfig.FLAVOR, "readAll", "Lokio/Sink;", "readByte", "readByteArray", "readByteString", "readDecimalLong", "readFully", "readHexadecimalUnsignedLong", "readInt", "readIntLe", "readLong", "readLongLe", "readShort", BuildConfig.FLAVOR, "readShortLe", "readString", BuildConfig.FLAVOR, "charset", "Ljava/nio/charset/Charset;", "readUtf8", "readUtf8CodePoint", "readUtf8Line", "readUtf8LineStrict", "limit", "request", "require", "select", "options", "Lokio/Options;", "skip", "timeout", "Lokio/Timeout;", "toString", "okio"}, k = 1, mv = {1, 4, 0})
public final class buffer implements BufferedSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Buffer f3438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Source f3440c;

    public buffer(Source source) {
        j.d(source, "source");
        this.f3440c = source;
        this.f3438a = new Buffer();
    }

    @Override // okio.BufferedSource
    /* JADX INFO: renamed from: c, reason: from getter */
    public Buffer getF3438a() {
        return this.f3438a;
    }

    @Override // okio.BufferedSource
    public String t() {
        return g(Long.MAX_VALUE);
    }

    public long a(byte b2) {
        return a(b2, 0L, Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: b.w$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"okio/RealBufferedSource$inputStream$1", "Ljava/io/InputStream;", "available", BuildConfig.FLAVOR, "close", BuildConfig.FLAVOR, "read", "data", BuildConfig.FLAVOR, "offset", "byteCount", "toString", BuildConfig.FLAVOR, "okio"}, k = 1, mv = {1, 4, 0})
    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (buffer.this.f3439b) {
                throw new IOException("closed");
            }
            if (buffer.this.f3438a.getF3405b() == 0 && buffer.this.f3440c.a(buffer.this.f3438a, 8192) == -1) {
                return -1;
            }
            return buffer.this.f3438a.k() & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int offset, int byteCount) throws IOException {
            j.d(data, "data");
            if (buffer.this.f3439b) {
                throw new IOException("closed");
            }
            c.a(data.length, offset, byteCount);
            if (buffer.this.f3438a.getF3405b() == 0 && buffer.this.f3440c.a(buffer.this.f3438a, 8192) == -1) {
                return -1;
            }
            return buffer.this.f3438a.a(data, offset, byteCount);
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            if (buffer.this.f3439b) {
                throw new IOException("closed");
            }
            return (int) Math.min(buffer.this.f3438a.getF3405b(), Reader.READ_DONE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            buffer.this.close();
        }

        public String toString() {
            return buffer.this + ".inputStream()";
        }
    }

    @Override // okio.BufferedSource
    public InputStream i() {
        return new a();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f3439b;
    }

    @Override // okio.Source
    public long a(Buffer buffer, long j) {
        j.d(buffer, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(true ^ this.f3439b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.f3438a.getF3405b() == 0 && this.f3440c.a(this.f3438a, 8192) == -1) {
            return -1L;
        }
        return this.f3438a.a(buffer, Math.min(j, this.f3438a.getF3405b()));
    }

    @Override // okio.BufferedSource
    public boolean g() {
        if (!this.f3439b) {
            return this.f3438a.g() && this.f3440c.a(this.f3438a, (long) 8192) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // okio.BufferedSource
    public void b(long j) throws EOFException {
        if (!c(j)) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public boolean c(long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(!this.f3439b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (this.f3438a.getF3405b() < j) {
            if (this.f3440c.a(this.f3438a, 8192) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.BufferedSource
    public byte k() throws EOFException {
        b(1L);
        return this.f3438a.k();
    }

    @Override // okio.BufferedSource
    public ByteString e(long j) throws EOFException {
        b(j);
        return this.f3438a.e(j);
    }

    @Override // okio.BufferedSource
    public int a(Options options) throws EOFException {
        j.d(options, "options");
        if (!(!this.f3439b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            int iA = okio.a.a.a(this.f3438a, options, true);
            if (iA != -2) {
                if (iA != -1) {
                    this.f3438a.i(options.getF3427c()[iA].j());
                    return iA;
                }
            } else if (this.f3440c.a(this.f3438a, 8192) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // okio.BufferedSource
    public byte[] h(long j) throws EOFException {
        b(j);
        return this.f3438a.h(j);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        j.d(sink, "sink");
        if (this.f3438a.getF3405b() == 0 && this.f3440c.a(this.f3438a, 8192) == -1) {
            return -1;
        }
        return this.f3438a.read(sink);
    }

    @Override // okio.BufferedSource
    public long a(Sink sink) throws IOException {
        j.d(sink, "sink");
        long j = 0;
        while (this.f3440c.a(this.f3438a, 8192) != -1) {
            long j2 = this.f3438a.j();
            if (j2 > 0) {
                j += j2;
                sink.a_(this.f3438a, j2);
            }
        }
        if (this.f3438a.getF3405b() <= 0) {
            return j;
        }
        long f3405b = j + this.f3438a.getF3405b();
        Buffer buffer = this.f3438a;
        sink.a_(buffer, buffer.getF3405b());
        return f3405b;
    }

    @Override // okio.BufferedSource
    public String a(Charset charset) throws IOException {
        j.d(charset, "charset");
        this.f3438a.a(this.f3440c);
        return this.f3438a.a(charset);
    }

    @Override // okio.BufferedSource
    public String g(long j) throws EOFException {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        byte b2 = (byte) 10;
        long jA = a(b2, 0L, j2);
        if (jA != -1) {
            return okio.a.a.a(this.f3438a, jA);
        }
        if (j2 < Long.MAX_VALUE && c(j2) && this.f3438a.d(j2 - 1) == ((byte) 13) && c(1 + j2) && this.f3438a.d(j2) == b2) {
            return okio.a.a.a(this.f3438a, j2);
        }
        Buffer buffer = new Buffer();
        Buffer buffer2 = this.f3438a;
        buffer2.a(buffer, 0L, Math.min(32, buffer2.getF3405b()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f3438a.getF3405b(), j) + " content=" + buffer.r().h() + "…");
    }

    @Override // okio.BufferedSource
    public short l() throws EOFException {
        b(2L);
        return this.f3438a.l();
    }

    public short b() throws EOFException {
        b(2L);
        return this.f3438a.n();
    }

    @Override // okio.BufferedSource
    public int m() throws EOFException {
        b(4L);
        return this.f3438a.m();
    }

    public int d() throws EOFException {
        b(4L);
        return this.f3438a.o();
    }

    @Override // okio.BufferedSource
    public long p() throws EOFException {
        byte bD;
        b(1L);
        long j = 0;
        while (true) {
            long j2 = j + 1;
            if (!c(j2)) {
                break;
            }
            bD = this.f3438a.d(j);
            if ((bD < ((byte) 48) || bD > ((byte) 57)) && !(j == 0 && bD == ((byte) 45))) {
                break;
            }
            j = j2;
        }
        if (j == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9] or '-' character but was 0x");
            String string = Integer.toString(bD, kotlin.text.a.a(kotlin.text.a.a(16)));
            j.b(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb.append(string);
            throw new NumberFormatException(sb.toString());
        }
        return this.f3438a.p();
    }

    @Override // okio.BufferedSource
    public long q() throws EOFException {
        byte bD;
        b(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!c(i2)) {
                break;
            }
            bD = this.f3438a.d(i);
            if ((bD < ((byte) 48) || bD > ((byte) 57)) && ((bD < ((byte) 97) || bD > ((byte) R.styleable.AppCompatTheme_textAppearanceListItemSecondary)) && (bD < ((byte) 65) || bD > ((byte) 70)))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9a-fA-F] character but was 0x");
            String string = Integer.toString(bD, kotlin.text.a.a(kotlin.text.a.a(16)));
            j.b(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb.append(string);
            throw new NumberFormatException(sb.toString());
        }
        return this.f3438a.q();
    }

    @Override // okio.BufferedSource
    public void i(long j) throws EOFException {
        if (!(!this.f3439b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j > 0) {
            if (this.f3438a.getF3405b() == 0 && this.f3440c.a(this.f3438a, 8192) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.f3438a.getF3405b());
            this.f3438a.i(jMin);
            j -= jMin;
        }
    }

    public long a(byte b2, long j, long j2) {
        if (!(!this.f3439b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!(0 <= j && j2 >= j)) {
            throw new IllegalArgumentException(("fromIndex=" + j + " toIndex=" + j2).toString());
        }
        while (j < j2) {
            long jA = this.f3438a.a(b2, j, j2);
            if (jA != -1) {
                return jA;
            }
            long f3405b = this.f3438a.getF3405b();
            if (f3405b >= j2 || this.f3440c.a(this.f3438a, 8192) == -1) {
                return -1L;
            }
            j = Math.max(j, f3405b);
        }
        return -1L;
    }

    @Override // okio.BufferedSource
    public BufferedSource h() {
        return p.a(new PeekSource(this));
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f3439b) {
            return;
        }
        this.f3439b = true;
        this.f3440c.close();
        this.f3438a.w();
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: a */
    public Timeout getF3424b() {
        return this.f3440c.getF3424b();
    }

    public String toString() {
        return "buffer(" + this.f3440c + ')';
    }
}
