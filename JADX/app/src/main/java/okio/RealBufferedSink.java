package okio;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: b.v, reason: from Kotlin metadata and from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0001H\u0016J\b\u0010\u0011\u001a\u00020\u0001H\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001eH\u0016J \u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001bH\u0016J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\u001a\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#H\u0016J \u0010\u001a\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001bH\u0016J\u0018\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020$2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010%\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020$H\u0016J\u0010\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020\u001bH\u0016J\u0010\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020!H\u0016J\u0010\u0010*\u001a\u00020\u00012\u0006\u0010)\u001a\u00020!H\u0016J\u0010\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u001bH\u0016J\u0010\u0010-\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u001bH\u0016J\u0010\u0010.\u001a\u00020\u00012\u0006\u0010)\u001a\u00020!H\u0016J\u0010\u0010/\u001a\u00020\u00012\u0006\u0010)\u001a\u00020!H\u0016J\u0010\u00100\u001a\u00020\u00012\u0006\u00101\u001a\u00020\u001bH\u0016J\u0010\u00102\u001a\u00020\u00012\u0006\u00101\u001a\u00020\u001bH\u0016J\u0018\u00103\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u00192\u0006\u00105\u001a\u000206H\u0016J(\u00103\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u001b2\u0006\u00105\u001a\u000206H\u0016J\u0010\u00109\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u0019H\u0016J \u00109\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u001bH\u0016J\u0010\u0010:\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\u001bH\u0016R\u001b\u0010\u0005\u001a\u00020\u00068Ö\u0002X\u0096\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lokio/RealBufferedSink;", "Lokio/BufferedSink;", "sink", "Lokio/Sink;", "(Lokio/Sink;)V", "buffer", "Lokio/Buffer;", "getBuffer$annotations", "()V", "getBuffer", "()Lokio/Buffer;", "bufferField", "closed", BuildConfig.FLAVOR, "close", BuildConfig.FLAVOR, "emit", "emitCompleteSegments", "flush", "isOpen", "outputStream", "Ljava/io/OutputStream;", "timeout", "Lokio/Timeout;", "toString", BuildConfig.FLAVOR, "write", BuildConfig.FLAVOR, "source", "Ljava/nio/ByteBuffer;", BuildConfig.FLAVOR, "offset", "byteCount", BuildConfig.FLAVOR, "byteString", "Lokio/ByteString;", "Lokio/Source;", "writeAll", "writeByte", "b", "writeDecimalLong", "v", "writeHexadecimalUnsignedLong", "writeInt", "i", "writeIntLe", "writeLong", "writeLongLe", "writeShort", "s", "writeShortLe", "writeString", "string", "charset", "Ljava/nio/charset/Charset;", "beginIndex", "endIndex", "writeUtf8", "writeUtf8CodePoint", "codePoint", "okio"}, k = 1, mv = {1, 4, 0})
public final class buffer implements BufferedSink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Buffer f3435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Sink f3437c;

    public buffer(Sink sink) {
        j.d(sink, "sink");
        this.f3437c = sink;
        this.f3435a = new Buffer();
    }

    @Override // okio.BufferedSink, okio.BufferedSource
    /* JADX INFO: renamed from: c, reason: from getter */
    public Buffer getF3435a() {
        return this.f3435a;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) throws IOException {
        j.d(source, "source");
        if (!(!this.f3436b)) {
            throw new IllegalStateException("closed".toString());
        }
        int iWrite = this.f3435a.write(source);
        f();
        return iWrite;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f3436b;
    }

    @Override // okio.Sink
    public void a_(Buffer buffer, long j) throws IOException {
        j.d(buffer, "source");
        if (!(!this.f3436b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3435a.a_(buffer, j);
        f();
    }

    @Override // okio.BufferedSink
    public BufferedSink b(ByteString byteString) {
        j.d(byteString, "byteString");
        if (!(!this.f3436b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3435a.b(byteString);
        return f();
    }

    @Override // okio.BufferedSink
    public BufferedSink b(String str) {
        j.d(str, "string");
        if (!(!this.f3436b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3435a.b(str);
        return f();
    }

    @Override // okio.BufferedSink
    public BufferedSink c(byte[] bArr) {
        j.d(bArr, "source");
        if (!(!this.f3436b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3435a.c(bArr);
        return f();
    }

    @Override // okio.BufferedSink
    public BufferedSink c(byte[] bArr, int i, int i2) {
        j.d(bArr, "source");
        if (!(!this.f3436b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3435a.c(bArr, i, i2);
        return f();
    }

    @Override // okio.BufferedSink
    public long a(Source source) throws IOException {
        j.d(source, "source");
        long j = 0;
        while (true) {
            long jA = source.a(this.f3435a, 8192);
            if (jA == -1) {
                return j;
            }
            j += jA;
            f();
        }
    }

    @Override // okio.BufferedSink
    public BufferedSink c(int i) {
        if (!(!this.f3436b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3435a.c(i);
        return f();
    }

    @Override // okio.BufferedSink
    public BufferedSink e(int i) {
        if (!(!this.f3436b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3435a.e(i);
        return f();
    }

    @Override // okio.BufferedSink
    public BufferedSink g(int i) {
        if (!(!this.f3436b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3435a.g(i);
        return f();
    }

    @Override // okio.BufferedSink
    public BufferedSink k(long j) {
        if (!(!this.f3436b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3435a.k(j);
        return f();
    }

    @Override // okio.BufferedSink
    public BufferedSink m(long j) {
        if (!(!this.f3436b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3435a.m(j);
        return f();
    }

    @Override // okio.BufferedSink
    public BufferedSink f() throws IOException {
        if (!(!this.f3436b)) {
            throw new IllegalStateException("closed".toString());
        }
        long j = this.f3435a.j();
        if (j > 0) {
            this.f3437c.a_(this.f3435a, j);
        }
        return this;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (!(!this.f3436b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.f3435a.getF3405b() > 0) {
            Sink sink = this.f3437c;
            Buffer buffer = this.f3435a;
            sink.a_(buffer, buffer.getF3405b());
        }
        this.f3437c.flush();
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f3436b) {
            return;
        }
        Throwable th = (Throwable) null;
        try {
            if (this.f3435a.getF3405b() > 0) {
                Sink sink = this.f3437c;
                Buffer buffer = this.f3435a;
                sink.a_(buffer, buffer.getF3405b());
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f3437c.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f3436b = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: a */
    public Timeout getF3430b() {
        return this.f3437c.getF3430b();
    }

    public String toString() {
        return "buffer(" + this.f3437c + ')';
    }
}
