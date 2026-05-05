package okio;

import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.d;
import kotlin.jvm.internal.j;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: b.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0090\u0001B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0000H\u0016J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0000H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\u0006\u0010\u0015\u001a\u00020\fJ\u0006\u0010\u0016\u001a\u00020\u0000J$\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\fH\u0007J\u0018\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\fJ \u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u0000H\u0016J\b\u0010!\u001a\u00020\u0000H\u0016J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\b\u0010&\u001a\u00020#H\u0016J\b\u0010'\u001a\u00020\u0012H\u0016J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\fH\u0087\u0002¢\u0006\u0002\b+J\u0015\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020\fH\u0007¢\u0006\u0002\b-J\b\u0010.\u001a\u00020/H\u0016J\u0018\u00100\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u001dH\u0002J\u000e\u00102\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dJ\u000e\u00103\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dJ\u000e\u00104\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dJ\u0010\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020)H\u0016J\u0018\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020\fH\u0016J \u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\fH\u0016J\u0010\u00105\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001dH\u0016J\u0018\u00105\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\fH\u0016J\u0010\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u001dH\u0016J\u0018\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\fH\u0016J\b\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020#H\u0016J\u0006\u0010?\u001a\u00020\u001dJ\b\u0010@\u001a\u00020\u0019H\u0016J\b\u0010A\u001a\u00020\u0001H\u0016J\u0018\u0010B\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001dH\u0016J(\u0010B\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0010\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020FH\u0016J\u0010\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020GH\u0016J \u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020G2\u0006\u0010\u001a\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0018\u0010D\u001a\u00020\f2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010H\u001a\u00020\f2\u0006\u0010E\u001a\u00020IH\u0016J\u0012\u0010J\u001a\u00020K2\b\b\u0002\u0010L\u001a\u00020KH\u0007J\b\u0010M\u001a\u00020)H\u0016J\b\u0010N\u001a\u00020GH\u0016J\u0010\u0010N\u001a\u00020G2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010O\u001a\u00020\u001dH\u0016J\u0010\u0010O\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010P\u001a\u00020\fH\u0016J\u000e\u0010Q\u001a\u00020\u00002\u0006\u0010R\u001a\u00020=J\u0016\u0010Q\u001a\u00020\u00002\u0006\u0010R\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\fJ \u0010Q\u001a\u00020\u00122\u0006\u0010R\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010S\u001a\u00020#H\u0002J\u0010\u0010T\u001a\u00020\u00122\u0006\u0010E\u001a\u00020GH\u0016J\u0018\u0010T\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010U\u001a\u00020\fH\u0016J\b\u0010V\u001a\u00020/H\u0016J\b\u0010W\u001a\u00020/H\u0016J\b\u0010X\u001a\u00020\fH\u0016J\b\u0010Y\u001a\u00020\fH\u0016J\b\u0010Z\u001a\u00020[H\u0016J\b\u0010\\\u001a\u00020[H\u0016J\u0010\u0010]\u001a\u00020\u001f2\u0006\u0010^\u001a\u00020_H\u0016J\u0018\u0010]\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010^\u001a\u00020_H\u0016J\u0012\u0010`\u001a\u00020K2\b\b\u0002\u0010L\u001a\u00020KH\u0007J\b\u0010a\u001a\u00020\u001fH\u0016J\u0010\u0010a\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010b\u001a\u00020/H\u0016J\n\u0010c\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010d\u001a\u00020\u001fH\u0016J\u0010\u0010d\u001a\u00020\u001f2\u0006\u0010e\u001a\u00020\fH\u0016J\u0010\u0010f\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010g\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010h\u001a\u00020/2\u0006\u0010i\u001a\u00020jH\u0016J\u0006\u0010k\u001a\u00020\u001dJ\u0006\u0010l\u001a\u00020\u001dJ\u0006\u0010m\u001a\u00020\u001dJ\r\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0002\bnJ\u0010\u0010o\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0006\u0010p\u001a\u00020\u001dJ\u000e\u0010p\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020/J\b\u0010q\u001a\u00020rH\u0016J\b\u0010s\u001a\u00020\u001fH\u0016J\u0015\u0010t\u001a\u00020\n2\u0006\u0010u\u001a\u00020/H\u0000¢\u0006\u0002\bvJ\u0010\u0010w\u001a\u00020/2\u0006\u0010x\u001a\u00020FH\u0016J\u0010\u0010w\u001a\u00020\u00002\u0006\u0010x\u001a\u00020GH\u0016J \u0010w\u001a\u00020\u00002\u0006\u0010x\u001a\u00020G2\u0006\u0010\u001a\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0018\u0010w\u001a\u00020\u00122\u0006\u0010x\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010w\u001a\u00020\u00002\u0006\u0010y\u001a\u00020\u001dH\u0016J \u0010w\u001a\u00020\u00002\u0006\u0010y\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0018\u0010w\u001a\u00020\u00002\u0006\u0010x\u001a\u00020z2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010{\u001a\u00020\f2\u0006\u0010x\u001a\u00020zH\u0016J\u0010\u0010|\u001a\u00020\u00002\u0006\u00106\u001a\u00020/H\u0016J\u0010\u0010}\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0010\u0010\u007f\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0012\u0010\u0080\u0001\u001a\u00020\u00002\u0007\u0010\u0081\u0001\u001a\u00020/H\u0016J\u0012\u0010\u0082\u0001\u001a\u00020\u00002\u0007\u0010\u0081\u0001\u001a\u00020/H\u0016J\u0011\u0010\u0083\u0001\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0011\u0010\u0084\u0001\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0012\u0010\u0085\u0001\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u00020/H\u0016J\u0012\u0010\u0087\u0001\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u00020/H\u0016J\u001a\u0010\u0088\u0001\u001a\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\u001f2\u0006\u0010^\u001a\u00020_H\u0016J,\u0010\u0088\u0001\u001a\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\u001f2\u0007\u0010\u008a\u0001\u001a\u00020/2\u0007\u0010\u008b\u0001\u001a\u00020/2\u0006\u0010^\u001a\u00020_H\u0016J\u001b\u0010\u008c\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\fH\u0007J\u0012\u0010\u008d\u0001\u001a\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\u001fH\u0016J$\u0010\u008d\u0001\u001a\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\u001f2\u0007\u0010\u008a\u0001\u001a\u00020/2\u0007\u0010\u008b\u0001\u001a\u00020/H\u0016J\u0012\u0010\u008e\u0001\u001a\u00020\u00002\u0007\u0010\u008f\u0001\u001a\u00020/H\u0016R\u0014\u0010\u0006\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R&\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8G@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0091\u0001"}, d2 = {"Lokio/Buffer;", "Lokio/BufferedSource;", "Lokio/BufferedSink;", BuildConfig.FLAVOR, "Ljava/nio/channels/ByteChannel;", "()V", "buffer", "getBuffer", "()Lokio/Buffer;", "head", "Lokio/Segment;", "<set-?>", BuildConfig.FLAVOR, "size", "()J", "setSize$okio", "(J)V", "clear", BuildConfig.FLAVOR, "clone", "close", "completeSegmentByteCount", "copy", "copyTo", "out", "Ljava/io/OutputStream;", "offset", "byteCount", "digest", "Lokio/ByteString;", "algorithm", BuildConfig.FLAVOR, "emit", "emitCompleteSegments", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "exhausted", "flush", "get", BuildConfig.FLAVOR, "pos", "getByte", "index", "-deprecated_getByte", "hashCode", BuildConfig.FLAVOR, "hmac", "key", "hmacSha1", "hmacSha256", "hmacSha512", "indexOf", "b", "fromIndex", "toIndex", "bytes", "indexOfElement", "targetBytes", "inputStream", "Ljava/io/InputStream;", "isOpen", "md5", "outputStream", "peek", "rangeEquals", "bytesOffset", "read", "sink", "Ljava/nio/ByteBuffer;", BuildConfig.FLAVOR, "readAll", "Lokio/Sink;", "readAndWriteUnsafe", "Lokio/Buffer$UnsafeCursor;", "unsafeCursor", "readByte", "readByteArray", "readByteString", "readDecimalLong", "readFrom", "input", "forever", "readFully", "readHexadecimalUnsignedLong", "readInt", "readIntLe", "readLong", "readLongLe", "readShort", BuildConfig.FLAVOR, "readShortLe", "readString", "charset", "Ljava/nio/charset/Charset;", "readUnsafe", "readUtf8", "readUtf8CodePoint", "readUtf8Line", "readUtf8LineStrict", "limit", "request", "require", "select", "options", "Lokio/Options;", "sha1", "sha256", "sha512", "-deprecated_size", "skip", "snapshot", "timeout", "Lokio/Timeout;", "toString", "writableSegment", "minimumCapacity", "writableSegment$okio", "write", "source", "byteString", "Lokio/Source;", "writeAll", "writeByte", "writeDecimalLong", "v", "writeHexadecimalUnsignedLong", "writeInt", "i", "writeIntLe", "writeLong", "writeLongLe", "writeShort", "s", "writeShortLe", "writeString", "string", "beginIndex", "endIndex", "writeTo", "writeUtf8", "writeUtf8CodePoint", "codePoint", "UnsafeCursor", "okio"}, k = 1, mv = {1, 4, 0})
public final class Buffer implements BufferedSink, BufferedSource, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Segment f3404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3405b;

    @Override // okio.BufferedSink, okio.BufferedSource
    public Buffer c() {
        return this;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Buffer f() {
        return this;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final void a(long j) {
        this.f3405b = j;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getF3405b() {
        return this.f3405b;
    }

    /* JADX INFO: renamed from: b.f$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J \u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, d2 = {"okio/Buffer$outputStream$1", "Ljava/io/OutputStream;", "close", BuildConfig.FLAVOR, "flush", "toString", BuildConfig.FLAVOR, "write", "data", BuildConfig.FLAVOR, "offset", BuildConfig.FLAVOR, "byteCount", "b", "okio"}, k = 1, mv = {1, 4, 0})
    public static final class b extends OutputStream {
        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        b() {
        }

        @Override // java.io.OutputStream
        public void write(int b2) {
            Buffer.this.c(b2);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int offset, int byteCount) {
            j.d(data, "data");
            Buffer.this.c(data, offset, byteCount);
        }

        public String toString() {
            return Buffer.this + ".outputStream()";
        }
    }

    public OutputStream d() {
        return new b();
    }

    @Override // okio.BufferedSource
    public boolean g() {
        return this.f3405b == 0;
    }

    @Override // okio.BufferedSource
    public void b(long j) throws EOFException {
        if (this.f3405b < j) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public boolean c(long j) {
        return this.f3405b >= j;
    }

    @Override // okio.BufferedSource
    public BufferedSource h() {
        return p.a(new PeekSource(this));
    }

    /* JADX INFO: renamed from: b.f$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"okio/Buffer$inputStream$1", "Ljava/io/InputStream;", "available", BuildConfig.FLAVOR, "close", BuildConfig.FLAVOR, "read", "sink", BuildConfig.FLAVOR, "offset", "byteCount", "toString", BuildConfig.FLAVOR, "okio"}, k = 1, mv = {1, 4, 0})
    public static final class a extends InputStream {
        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        a() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (Buffer.this.getF3405b() > 0) {
                return Buffer.this.k() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int offset, int byteCount) {
            j.d(sink, "sink");
            return Buffer.this.a(sink, offset, byteCount);
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(Buffer.this.getF3405b(), Reader.READ_DONE);
        }

        public String toString() {
            return Buffer.this + ".inputStream()";
        }
    }

    @Override // okio.BufferedSource
    public InputStream i() {
        return new a();
    }

    public short n() throws EOFException {
        return c.a(l());
    }

    public int o() throws EOFException {
        return c.a(m());
    }

    public String s() {
        return a(this.f3405b, Charsets.f17438a);
    }

    public String f(long j) throws EOFException {
        return a(j, Charsets.f17438a);
    }

    @Override // okio.BufferedSource
    public String a(Charset charset) {
        j.d(charset, "charset");
        return a(this.f3405b, charset);
    }

    public String a(long j, Charset charset) throws EOFException {
        j.d(charset, "charset");
        if (!(j >= 0 && j <= ((long) Reader.READ_DONE))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.f3405b < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return BuildConfig.FLAVOR;
        }
        Segment segment = this.f3404a;
        j.a(segment);
        if (((long) segment.f3443b) + j > segment.f3444c) {
            return new String(h(j), charset);
        }
        int i = (int) j;
        String str = new String(segment.f3442a, segment.f3443b, i, charset);
        segment.f3443b += i;
        this.f3405b -= j;
        if (segment.f3443b == segment.f3444c) {
            this.f3404a = segment.b();
            SegmentPool.a(segment);
        }
        return str;
    }

    @Override // okio.BufferedSource
    public String t() throws EOFException {
        return g(Long.MAX_VALUE);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) throws IOException {
        j.d(sink, "sink");
        Segment segment = this.f3404a;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), segment.f3444c - segment.f3443b);
        sink.put(segment.f3442a, segment.f3443b, iMin);
        segment.f3443b += iMin;
        this.f3405b -= (long) iMin;
        if (segment.f3443b == segment.f3444c) {
            this.f3404a = segment.b();
            SegmentPool.a(segment);
        }
        return iMin;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Buffer b(String str) {
        j.d(str, "string");
        return a(str, 0, str.length());
    }

    public Buffer a(String str, int i, int i2, Charset charset) {
        j.d(str, "string");
        j.d(charset, "charset");
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i).toString());
        }
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (!(i2 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
        }
        if (j.a(charset, Charsets.f17438a)) {
            return a(str, i, i2);
        }
        String strSubstring = str.substring(i, i2);
        j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        Objects.requireNonNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
        byte[] bytes = strSubstring.getBytes(charset);
        j.b(bytes, "(this as java.lang.String).getBytes(charset)");
        return c(bytes, 0, bytes.length);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) throws IOException {
        j.d(source, "source");
        int iRemaining = source.remaining();
        int i = iRemaining;
        while (i > 0) {
            Segment segmentH = h(1);
            int iMin = Math.min(i, 8192 - segmentH.f3444c);
            source.get(segmentH.f3442a, segmentH.f3444c, iMin);
            i -= iMin;
            segmentH.f3444c += iMin;
        }
        this.f3405b += (long) iRemaining;
        return iRemaining;
    }

    public long c(ByteString byteString) {
        j.d(byteString, "targetBytes");
        return a(byteString, 0L);
    }

    @Override // okio.Sink
    public Timeout a() {
        return Timeout.f3394c;
    }

    public String toString() {
        return z().toString();
    }

    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Buffer clone() {
        return x();
    }

    public final Buffer a(Buffer buffer, long j, long j2) {
        j.d(buffer, "out");
        c.a(getF3405b(), j, j2);
        if (j2 != 0) {
            buffer.a(buffer.getF3405b() + j2);
            Segment segment = this.f3404a;
            while (true) {
                j.a(segment);
                if (j < segment.f3444c - segment.f3443b) {
                    break;
                }
                j -= (long) (segment.f3444c - segment.f3443b);
                segment = segment.f;
            }
            while (j2 > 0) {
                j.a(segment);
                Segment segmentA = segment.a();
                segmentA.f3443b += (int) j;
                segmentA.f3444c = Math.min(segmentA.f3443b + ((int) j2), segmentA.f3444c);
                Segment segment2 = buffer.f3404a;
                if (segment2 == null) {
                    segmentA.g = segmentA;
                    segmentA.f = segmentA.g;
                    buffer.f3404a = segmentA.f;
                } else {
                    j.a(segment2);
                    Segment segment3 = segment2.g;
                    j.a(segment3);
                    segment3.a(segmentA);
                }
                j2 -= (long) (segmentA.f3444c - segmentA.f3443b);
                segment = segment.f;
                j = 0;
            }
        }
        return this;
    }

    public final long j() {
        long f3405b = getF3405b();
        if (f3405b == 0) {
            return 0L;
        }
        Segment segment = this.f3404a;
        j.a(segment);
        Segment segment2 = segment.g;
        j.a(segment2);
        if (segment2.f3444c < 8192 && segment2.e) {
            f3405b -= (long) (segment2.f3444c - segment2.f3443b);
        }
        return f3405b;
    }

    @Override // okio.BufferedSource
    public byte k() throws EOFException {
        if (getF3405b() == 0) {
            throw new EOFException();
        }
        Segment segment = this.f3404a;
        j.a(segment);
        int i = segment.f3443b;
        int i2 = segment.f3444c;
        int i3 = i + 1;
        byte b2 = segment.f3442a[i];
        a(getF3405b() - 1);
        if (i3 == i2) {
            this.f3404a = segment.b();
            SegmentPool.a(segment);
        } else {
            segment.f3443b = i3;
        }
        return b2;
    }

    public final byte d(long j) {
        c.a(getF3405b(), j, 1L);
        Segment segment = this.f3404a;
        if (segment == null) {
            Segment segment2 = (Segment) null;
            j.a(segment2);
            return segment2.f3442a[(int) ((((long) segment2.f3443b) + j) - (-1))];
        }
        if (getF3405b() - j < j) {
            long f3405b = getF3405b();
            while (f3405b > j) {
                segment = segment.g;
                j.a(segment);
                f3405b -= (long) (segment.f3444c - segment.f3443b);
            }
            j.a(segment);
            return segment.f3442a[(int) ((((long) segment.f3443b) + j) - f3405b)];
        }
        long j2 = 0;
        while (true) {
            long j3 = ((long) (segment.f3444c - segment.f3443b)) + j2;
            if (j3 > j) {
                j.a(segment);
                return segment.f3442a[(int) ((((long) segment.f3443b) + j) - j2)];
            }
            segment = segment.f;
            j.a(segment);
            j2 = j3;
        }
    }

    @Override // okio.BufferedSource
    public short l() throws EOFException {
        if (getF3405b() < 2) {
            throw new EOFException();
        }
        Segment segment = this.f3404a;
        j.a(segment);
        int i = segment.f3443b;
        int i2 = segment.f3444c;
        if (i2 - i < 2) {
            return (short) (((k() & 255) << 8) | (k() & 255));
        }
        byte[] bArr = segment.f3442a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        a(getF3405b() - 2);
        if (i4 == i2) {
            this.f3404a = segment.b();
            SegmentPool.a(segment);
        } else {
            segment.f3443b = i4;
        }
        return (short) i5;
    }

    @Override // okio.BufferedSource
    public int m() throws EOFException {
        if (getF3405b() < 4) {
            throw new EOFException();
        }
        Segment segment = this.f3404a;
        j.a(segment);
        int i = segment.f3443b;
        int i2 = segment.f3444c;
        if (i2 - i < 4) {
            return ((k() & 255) << 24) | ((k() & 255) << 16) | ((k() & 255) << 8) | (k() & 255);
        }
        byte[] bArr = segment.f3442a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        a(getF3405b() - 4);
        if (i8 == i2) {
            this.f3404a = segment.b();
            SegmentPool.a(segment);
        } else {
            segment.f3443b = i8;
        }
        return i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c6 A[EDGE_INSN: B:51:0x00c6->B:41:0x00c6 BREAK  A[LOOP:0: B:5:0x0011->B:53:?], SYNTHETIC] */
    @Override // okio.BufferedSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long p() throws java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.p():long");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2 A[EDGE_INSN: B:43:0x00b2->B:37:0x00b2 BREAK  A[LOOP:0: B:5:0x000d->B:45:?], SYNTHETIC] */
    @Override // okio.BufferedSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long q() throws java.io.EOFException {
        /*
            r15 = this;
            long r0 = r15.getF3405b()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Lbc
            r0 = 0
            r4 = r2
            r1 = 0
        Ld:
            b.x r6 = r15.f3404a
            kotlin.jvm.internal.j.a(r6)
            byte[] r7 = r6.f3442a
            int r8 = r6.f3443b
            int r9 = r6.f3444c
        L18:
            if (r8 >= r9) goto L9e
            r10 = r7[r8]
            r11 = 48
            byte r11 = (byte) r11
            if (r10 < r11) goto L29
            r12 = 57
            byte r12 = (byte) r12
            if (r10 > r12) goto L29
            int r11 = r10 - r11
            goto L43
        L29:
            r11 = 97
            byte r11 = (byte) r11
            if (r10 < r11) goto L38
            r12 = 102(0x66, float:1.43E-43)
            byte r12 = (byte) r12
            if (r10 > r12) goto L38
        L33:
            int r11 = r10 - r11
            int r11 = r11 + 10
            goto L43
        L38:
            r11 = 65
            byte r11 = (byte) r11
            if (r10 < r11) goto L7d
            r12 = 70
            byte r12 = (byte) r12
            if (r10 > r12) goto L7d
            goto L33
        L43:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L53
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L18
        L53:
            b.f r0 = new b.f
            r0.<init>()
            b.f r0 = r0.m(r4)
            b.f r0 = r0.c(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.s()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            throw r1
        L7d:
            if (r0 == 0) goto L81
            r1 = 1
            goto L9e
        L81:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = okio.c.a(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            throw r0
        L9e:
            if (r8 != r9) goto Laa
            b.x r7 = r6.b()
            r15.f3404a = r7
            okio.SegmentPool.a(r6)
            goto Lac
        Laa:
            r6.f3443b = r8
        Lac:
            if (r1 != 0) goto Lb2
            b.x r6 = r15.f3404a
            if (r6 != 0) goto Ld
        Lb2:
            long r1 = r15.getF3405b()
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.a(r1)
            return r4
        Lbc:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.q():long");
    }

    public ByteString r() {
        return e(getF3405b());
    }

    @Override // okio.BufferedSource
    public ByteString e(long j) throws EOFException {
        if (!(j >= 0 && j <= ((long) Reader.READ_DONE))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (getF3405b() < j) {
            throw new EOFException();
        }
        if (j >= 4096) {
            ByteString byteStringI = i((int) j);
            i(j);
            return byteStringI;
        }
        return new ByteString(h(j));
    }

    @Override // okio.BufferedSource
    public int a(Options options) throws EOFException {
        j.d(options, "options");
        int iA = okio.a.a.a(this, options, false, 2, null);
        if (iA == -1) {
            return -1;
        }
        i(options.getF3427c()[iA].j());
        return iA;
    }

    @Override // okio.BufferedSource
    public long a(Sink sink) throws IOException {
        j.d(sink, "sink");
        long f3405b = getF3405b();
        if (f3405b > 0) {
            sink.a_(this, f3405b);
        }
        return f3405b;
    }

    @Override // okio.BufferedSource
    public String g(long j) throws EOFException {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        byte b2 = (byte) 10;
        long jA = a(b2, 0L, j2);
        if (jA != -1) {
            return okio.a.a.a(this, jA);
        }
        if (j2 < getF3405b() && d(j2 - 1) == ((byte) 13) && d(j2) == b2) {
            return okio.a.a.a(this, j2);
        }
        Buffer buffer = new Buffer();
        a(buffer, 0L, Math.min(32, getF3405b()));
        throw new EOFException("\\n not found: limit=" + Math.min(getF3405b(), j) + " content=" + buffer.r().h() + (char) 8230);
    }

    public int u() throws EOFException {
        int i;
        int i2;
        int i3;
        if (getF3405b() == 0) {
            throw new EOFException();
        }
        byte bD = d(0L);
        if ((bD & 128) == 0) {
            i = bD & 127;
            i2 = 1;
            i3 = 0;
        } else if ((bD & 224) == 192) {
            i = bD & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bD & 240) == 224) {
            i = bD & 15;
            i2 = 3;
            i3 = RecyclerView.f.FLAG_MOVED;
        } else {
            if ((bD & 248) != 240) {
                i(1L);
                return 65533;
            }
            i = bD & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (getF3405b() < j) {
            throw new EOFException("size < " + i2 + ": " + getF3405b() + " (to read code point prefixed 0x" + c.a(bD) + ')');
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bD2 = d(j2);
            if ((bD2 & 192) != 128) {
                i(j2);
                return 65533;
            }
            i = (i << 6) | (bD2 & 63);
        }
        i(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 <= i && 57343 >= i) || i < i3) {
            return 65533;
        }
        return i;
    }

    public byte[] v() {
        return h(getF3405b());
    }

    @Override // okio.BufferedSource
    public byte[] h(long j) throws EOFException {
        if (!(j >= 0 && j <= ((long) Reader.READ_DONE))) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (getF3405b() < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        a(bArr);
        return bArr;
    }

    public void a(byte[] bArr) throws EOFException {
        j.d(bArr, "sink");
        int i = 0;
        while (i < bArr.length) {
            int iA = a(bArr, i, bArr.length - i);
            if (iA == -1) {
                throw new EOFException();
            }
            i += iA;
        }
    }

    public int a(byte[] bArr, int i, int i2) {
        j.d(bArr, "sink");
        c.a(bArr.length, i, i2);
        Segment segment = this.f3404a;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i2, segment.f3444c - segment.f3443b);
        d.a(segment.f3442a, bArr, i, segment.f3443b, segment.f3443b + iMin);
        segment.f3443b += iMin;
        a(getF3405b() - ((long) iMin));
        if (segment.f3443b != segment.f3444c) {
            return iMin;
        }
        this.f3404a = segment.b();
        SegmentPool.a(segment);
        return iMin;
    }

    public final void w() throws EOFException {
        i(getF3405b());
    }

    @Override // okio.BufferedSource
    public void i(long j) throws EOFException {
        while (j > 0) {
            Segment segment = this.f3404a;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, segment.f3444c - segment.f3443b);
            long j2 = iMin;
            a(getF3405b() - j2);
            j -= j2;
            segment.f3443b += iMin;
            if (segment.f3443b == segment.f3444c) {
                this.f3404a = segment.b();
                SegmentPool.a(segment);
            }
        }
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Buffer b(ByteString byteString) {
        j.d(byteString, "byteString");
        byteString.a(this, 0, byteString.j());
        return this;
    }

    public Buffer a(String str, int i, int i2) {
        int i3;
        j.d(str, "string");
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i).toString());
        }
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (!(i2 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                Segment segmentH = h(1);
                byte[] bArr = segmentH.f3442a;
                int i4 = segmentH.f3444c - i;
                int iMin = Math.min(i2, 8192 - i4);
                i3 = i + 1;
                bArr[i + i4] = (byte) cCharAt;
                while (i3 < iMin) {
                    char cCharAt2 = str.charAt(i3);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i3 + i4] = (byte) cCharAt2;
                    i3++;
                }
                int i5 = (i4 + i3) - segmentH.f3444c;
                segmentH.f3444c += i5;
                a(getF3405b() + ((long) i5));
            } else {
                if (cCharAt < 2048) {
                    Segment segmentH2 = h(2);
                    segmentH2.f3442a[segmentH2.f3444c] = (byte) ((cCharAt >> 6) | 192);
                    segmentH2.f3442a[segmentH2.f3444c + 1] = (byte) ((cCharAt & '?') | 128);
                    segmentH2.f3444c += 2;
                    a(getF3405b() + 2);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    Segment segmentH3 = h(3);
                    segmentH3.f3442a[segmentH3.f3444c] = (byte) ((cCharAt >> '\f') | 224);
                    segmentH3.f3442a[segmentH3.f3444c + 1] = (byte) ((63 & (cCharAt >> 6)) | 128);
                    segmentH3.f3442a[segmentH3.f3444c + 2] = (byte) ((cCharAt & '?') | 128);
                    segmentH3.f3444c += 3;
                    a(getF3405b() + 3);
                } else {
                    i3 = i + 1;
                    char cCharAt3 = i3 < i2 ? str.charAt(i3) : (char) 0;
                    if (cCharAt > 56319 || 56320 > cCharAt3 || 57343 < cCharAt3) {
                        c(63);
                    } else {
                        int i6 = (((cCharAt & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        Segment segmentH4 = h(4);
                        segmentH4.f3442a[segmentH4.f3444c] = (byte) ((i6 >> 18) | 240);
                        segmentH4.f3442a[segmentH4.f3444c + 1] = (byte) (((i6 >> 12) & 63) | 128);
                        segmentH4.f3442a[segmentH4.f3444c + 2] = (byte) (((i6 >> 6) & 63) | 128);
                        segmentH4.f3442a[segmentH4.f3444c + 3] = (byte) ((i6 & 63) | 128);
                        segmentH4.f3444c += 4;
                        a(getF3405b() + 4);
                        i += 2;
                    }
                }
                i++;
            }
            i = i3;
        }
        return this;
    }

    public Buffer a(int i) {
        if (i < 128) {
            c(i);
        } else if (i < 2048) {
            Segment segmentH = h(2);
            segmentH.f3442a[segmentH.f3444c] = (byte) ((i >> 6) | 192);
            segmentH.f3442a[segmentH.f3444c + 1] = (byte) ((i & 63) | 128);
            segmentH.f3444c += 2;
            a(getF3405b() + 2);
        } else if (55296 <= i && 57343 >= i) {
            c(63);
        } else if (i < 65536) {
            Segment segmentH2 = h(3);
            segmentH2.f3442a[segmentH2.f3444c] = (byte) ((i >> 12) | 224);
            segmentH2.f3442a[segmentH2.f3444c + 1] = (byte) (((i >> 6) & 63) | 128);
            segmentH2.f3442a[segmentH2.f3444c + 2] = (byte) ((i & 63) | 128);
            segmentH2.f3444c += 3;
            a(getF3405b() + 3);
        } else if (i <= 1114111) {
            Segment segmentH3 = h(4);
            segmentH3.f3442a[segmentH3.f3444c] = (byte) ((i >> 18) | 240);
            segmentH3.f3442a[segmentH3.f3444c + 1] = (byte) (((i >> 12) & 63) | 128);
            segmentH3.f3442a[segmentH3.f3444c + 2] = (byte) (((i >> 6) & 63) | 128);
            segmentH3.f3442a[segmentH3.f3444c + 3] = (byte) ((i & 63) | 128);
            segmentH3.f3444c += 4;
            a(getF3405b() + 4);
        } else {
            throw new IllegalArgumentException("Unexpected code point: 0x" + c.b(i));
        }
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Buffer c(byte[] bArr) {
        j.d(bArr, "source");
        return c(bArr, 0, bArr.length);
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Buffer c(byte[] bArr, int i, int i2) {
        j.d(bArr, "source");
        long j = i2;
        c.a(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            Segment segmentH = h(1);
            int iMin = Math.min(i3 - i, 8192 - segmentH.f3444c);
            int i4 = i + iMin;
            d.a(bArr, segmentH.f3442a, segmentH.f3444c, i, i4);
            segmentH.f3444c += iMin;
            i = i4;
        }
        a(getF3405b() + j);
        return this;
    }

    @Override // okio.BufferedSink
    public long a(Source source) throws IOException {
        j.d(source, "source");
        long j = 0;
        while (true) {
            long jA = source.a(this, 8192);
            if (jA == -1) {
                return j;
            }
            j += jA;
        }
    }

    public Buffer a(Source source, long j) throws IOException {
        j.d(source, "source");
        while (j > 0) {
            long jA = source.a(this, j);
            if (jA == -1) {
                throw new EOFException();
            }
            j -= jA;
        }
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Buffer c(int i) {
        Segment segmentH = h(1);
        byte[] bArr = segmentH.f3442a;
        int i2 = segmentH.f3444c;
        segmentH.f3444c = i2 + 1;
        bArr[i2] = (byte) i;
        a(getF3405b() + 1);
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Buffer e(int i) {
        Segment segmentH = h(2);
        byte[] bArr = segmentH.f3442a;
        int i2 = segmentH.f3444c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        segmentH.f3444c = i3 + 1;
        a(getF3405b() + 2);
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Buffer g(int i) {
        Segment segmentH = h(4);
        byte[] bArr = segmentH.f3442a;
        int i2 = segmentH.f3444c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        segmentH.f3444c = i5 + 1;
        a(getF3405b() + 4);
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Buffer k(long j) {
        if (j == 0) {
            return c(48);
        }
        boolean z = false;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return b("-9223372036854775808");
            }
            z = true;
        }
        if (j >= 100000000) {
            i = j < 1000000000000L ? j < 10000000000L ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        Segment segmentH = h(i);
        byte[] bArr = segmentH.f3442a;
        int i2 = segmentH.f3444c + i;
        while (j != 0) {
            long j2 = 10;
            i2--;
            bArr[i2] = okio.a.a.a()[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i2 - 1] = (byte) 45;
        }
        segmentH.f3444c += i;
        a(getF3405b() + ((long) i));
        return this;
    }

    @Override // okio.BufferedSink
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Buffer m(long j) {
        if (j == 0) {
            return c(48);
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        Segment segmentH = h(i);
        byte[] bArr = segmentH.f3442a;
        int i2 = segmentH.f3444c;
        for (int i3 = (segmentH.f3444c + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = okio.a.a.a()[(int) (15 & j)];
            j >>>= 4;
        }
        segmentH.f3444c += i;
        a(getF3405b() + ((long) i));
        return this;
    }

    public final Segment h(int i) {
        if (!(i >= 1 && i <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        Segment segment = this.f3404a;
        if (segment == null) {
            Segment segmentA = SegmentPool.a();
            this.f3404a = segmentA;
            segmentA.g = segmentA;
            segmentA.f = segmentA;
            return segmentA;
        }
        j.a(segment);
        Segment segment2 = segment.g;
        j.a(segment2);
        return (segment2.f3444c + i > 8192 || !segment2.e) ? segment2.a(SegmentPool.a()) : segment2;
    }

    @Override // okio.Sink
    public void a_(Buffer buffer, long j) {
        Segment segment;
        j.d(buffer, "source");
        if (!(buffer != this)) {
            throw new IllegalArgumentException("source == this".toString());
        }
        c.a(buffer.getF3405b(), 0L, j);
        while (j > 0) {
            Segment segment2 = buffer.f3404a;
            j.a(segment2);
            int i = segment2.f3444c;
            j.a(buffer.f3404a);
            if (j < i - r2.f3443b) {
                Segment segment3 = this.f3404a;
                if (segment3 != null) {
                    j.a(segment3);
                    segment = segment3.g;
                } else {
                    segment = null;
                }
                if (segment != null && segment.e) {
                    if ((((long) segment.f3444c) + j) - ((long) (segment.f3445d ? 0 : segment.f3443b)) <= 8192) {
                        Segment segment4 = buffer.f3404a;
                        j.a(segment4);
                        segment4.a(segment, (int) j);
                        buffer.a(buffer.getF3405b() - j);
                        a(getF3405b() + j);
                        return;
                    }
                }
                Segment segment5 = buffer.f3404a;
                j.a(segment5);
                buffer.f3404a = segment5.a((int) j);
            }
            Segment segment6 = buffer.f3404a;
            j.a(segment6);
            long j2 = segment6.f3444c - segment6.f3443b;
            buffer.f3404a = segment6.b();
            Segment segment7 = this.f3404a;
            if (segment7 == null) {
                this.f3404a = segment6;
                segment6.g = segment6;
                segment6.f = segment6.g;
            } else {
                j.a(segment7);
                Segment segment8 = segment7.g;
                j.a(segment8);
                segment8.a(segment6).c();
            }
            buffer.a(buffer.getF3405b() - j2);
            a(getF3405b() + j2);
            j -= j2;
        }
    }

    @Override // okio.Source
    public long a(Buffer buffer, long j) {
        j.d(buffer, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (getF3405b() == 0) {
            return -1L;
        }
        if (j > getF3405b()) {
            j = getF3405b();
        }
        buffer.a_(this, j);
        return j;
    }

    public long a(byte b2, long j, long j2) {
        int i;
        long f3405b = 0;
        if (!(0 <= j && j2 >= j)) {
            throw new IllegalArgumentException(("size=" + getF3405b() + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        if (j2 > getF3405b()) {
            j2 = getF3405b();
        }
        if (j == j2) {
            return -1L;
        }
        Segment segment = this.f3404a;
        if (segment == null) {
            return -1L;
        }
        if (getF3405b() - j < j) {
            f3405b = getF3405b();
            while (f3405b > j) {
                segment = segment.g;
                j.a(segment);
                f3405b -= (long) (segment.f3444c - segment.f3443b);
            }
            if (segment == null) {
                return -1L;
            }
            while (f3405b < j2) {
                byte[] bArr = segment.f3442a;
                int iMin = (int) Math.min(segment.f3444c, (((long) segment.f3443b) + j2) - f3405b);
                i = (int) ((((long) segment.f3443b) + j) - f3405b);
                while (i < iMin) {
                    if (bArr[i] != b2) {
                        i++;
                    }
                }
                f3405b += (long) (segment.f3444c - segment.f3443b);
                segment = segment.f;
                j.a(segment);
                j = f3405b;
            }
            return -1L;
        }
        while (true) {
            long j3 = ((long) (segment.f3444c - segment.f3443b)) + f3405b;
            if (j3 > j) {
                break;
            }
            segment = segment.f;
            j.a(segment);
            f3405b = j3;
        }
        if (segment == null) {
            return -1L;
        }
        while (f3405b < j2) {
            byte[] bArr2 = segment.f3442a;
            int iMin2 = (int) Math.min(segment.f3444c, (((long) segment.f3443b) + j2) - f3405b);
            i = (int) ((((long) segment.f3443b) + j) - f3405b);
            while (i < iMin2) {
                if (bArr2[i] != b2) {
                    i++;
                }
            }
            f3405b += (long) (segment.f3444c - segment.f3443b);
            segment = segment.f;
            j.a(segment);
            j = f3405b;
        }
        return -1L;
        return ((long) (i - segment.f3443b)) + f3405b;
    }

    public long a(ByteString byteString, long j) {
        int i;
        int i2;
        j.d(byteString, "targetBytes");
        long f3405b = 0;
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j).toString());
        }
        Segment segment = this.f3404a;
        if (segment == null) {
            return -1L;
        }
        if (getF3405b() - j < j) {
            f3405b = getF3405b();
            while (f3405b > j) {
                segment = segment.g;
                j.a(segment);
                f3405b -= (long) (segment.f3444c - segment.f3443b);
            }
            if (segment == null) {
                return -1L;
            }
            if (byteString.j() == 2) {
                byte bC = byteString.c(0);
                byte bC2 = byteString.c(1);
                while (f3405b < getF3405b()) {
                    byte[] bArr = segment.f3442a;
                    i = (int) ((((long) segment.f3443b) + j) - f3405b);
                    int i3 = segment.f3444c;
                    while (i < i3) {
                        byte b2 = bArr[i];
                        if (b2 == bC || b2 == bC2) {
                            i2 = segment.f3443b;
                        } else {
                            i++;
                        }
                    }
                    f3405b += (long) (segment.f3444c - segment.f3443b);
                    segment = segment.f;
                    j.a(segment);
                    j = f3405b;
                }
                return -1L;
            }
            byte[] bArrM = byteString.m();
            while (f3405b < getF3405b()) {
                byte[] bArr2 = segment.f3442a;
                i = (int) ((((long) segment.f3443b) + j) - f3405b);
                int i4 = segment.f3444c;
                while (i < i4) {
                    byte b3 = bArr2[i];
                    for (byte b4 : bArrM) {
                        if (b3 == b4) {
                            i2 = segment.f3443b;
                        }
                    }
                    i++;
                }
                f3405b += (long) (segment.f3444c - segment.f3443b);
                segment = segment.f;
                j.a(segment);
                j = f3405b;
            }
            return -1L;
        }
        while (true) {
            long j2 = ((long) (segment.f3444c - segment.f3443b)) + f3405b;
            if (j2 > j) {
                break;
            }
            segment = segment.f;
            j.a(segment);
            f3405b = j2;
        }
        if (segment == null) {
            return -1L;
        }
        if (byteString.j() == 2) {
            byte bC3 = byteString.c(0);
            byte bC4 = byteString.c(1);
            while (f3405b < getF3405b()) {
                byte[] bArr3 = segment.f3442a;
                i = (int) ((((long) segment.f3443b) + j) - f3405b);
                int i5 = segment.f3444c;
                while (i < i5) {
                    byte b5 = bArr3[i];
                    if (b5 == bC3 || b5 == bC4) {
                        i2 = segment.f3443b;
                    } else {
                        i++;
                    }
                }
                f3405b += (long) (segment.f3444c - segment.f3443b);
                segment = segment.f;
                j.a(segment);
                j = f3405b;
            }
            return -1L;
        }
        byte[] bArrM2 = byteString.m();
        while (f3405b < getF3405b()) {
            byte[] bArr4 = segment.f3442a;
            i = (int) ((((long) segment.f3443b) + j) - f3405b);
            int i6 = segment.f3444c;
            while (i < i6) {
                byte b6 = bArr4[i];
                for (byte b7 : bArrM2) {
                    if (b6 == b7) {
                        i2 = segment.f3443b;
                    }
                }
                i++;
            }
            f3405b += (long) (segment.f3444c - segment.f3443b);
            segment = segment.f;
            j.a(segment);
            j = f3405b;
        }
        return -1L;
        return ((long) (i - i2)) + f3405b;
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (!(other instanceof Buffer)) {
                return false;
            }
            Buffer buffer = (Buffer) other;
            if (getF3405b() != buffer.getF3405b()) {
                return false;
            }
            if (getF3405b() != 0) {
                Segment segment = this.f3404a;
                j.a(segment);
                Segment segment2 = buffer.f3404a;
                j.a(segment2);
                int i = segment.f3443b;
                int i2 = segment2.f3443b;
                long j = 0;
                while (j < getF3405b()) {
                    long jMin = Math.min(segment.f3444c - i, segment2.f3444c - i2);
                    long j2 = 0;
                    while (j2 < jMin) {
                        int i3 = i + 1;
                        int i4 = i2 + 1;
                        if (segment.f3442a[i] != segment2.f3442a[i2]) {
                            return false;
                        }
                        j2++;
                        i = i3;
                        i2 = i4;
                    }
                    if (i == segment.f3444c) {
                        segment = segment.f;
                        j.a(segment);
                        i = segment.f3443b;
                    }
                    if (i2 == segment2.f3444c) {
                        segment2 = segment2.f;
                        j.a(segment2);
                        i2 = segment2.f3443b;
                    }
                    j += jMin;
                }
            }
        }
        return true;
    }

    public int hashCode() {
        Segment segment = this.f3404a;
        if (segment == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = segment.f3444c;
            for (int i3 = segment.f3443b; i3 < i2; i3++) {
                i = (i * 31) + segment.f3442a[i3];
            }
            segment = segment.f;
            j.a(segment);
        } while (segment != this.f3404a);
        return i;
    }

    public final Buffer x() {
        Buffer buffer = new Buffer();
        if (getF3405b() != 0) {
            Segment segment = this.f3404a;
            j.a(segment);
            Segment segmentA = segment.a();
            buffer.f3404a = segmentA;
            segmentA.g = segmentA;
            segmentA.f = segmentA.g;
            for (Segment segment2 = segment.f; segment2 != segment; segment2 = segment2.f) {
                Segment segment3 = segmentA.g;
                j.a(segment3);
                j.a(segment2);
                segment3.a(segment2.a());
            }
            buffer.a(getF3405b());
        }
        return buffer;
    }

    public final ByteString z() {
        if (!(getF3405b() <= ((long) Reader.READ_DONE))) {
            throw new IllegalStateException(("size > Int.MAX_VALUE: " + getF3405b()).toString());
        }
        return i((int) getF3405b());
    }

    public final ByteString i(int i) {
        if (i == 0) {
            return ByteString.f3408a;
        }
        c.a(getF3405b(), 0L, i);
        Segment segment = this.f3404a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            j.a(segment);
            if (segment.f3444c == segment.f3443b) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += segment.f3444c - segment.f3443b;
            i4++;
            segment = segment.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        Segment segment2 = this.f3404a;
        int i5 = 0;
        while (i2 < i) {
            j.a(segment2);
            bArr[i5] = segment2.f3442a;
            i2 += segment2.f3444c - segment2.f3443b;
            iArr[i5] = Math.min(i2, i);
            iArr[bArr.length + i5] = segment2.f3443b;
            segment2.f3445d = true;
            i5++;
            segment2 = segment2.f;
        }
        return new SegmentedByteString(bArr, iArr);
    }
}
