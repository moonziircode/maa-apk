package okio;

import com.karumi.dexter.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: b.m, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J \u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lokio/GzipSource;", "Lokio/Source;", "source", "(Lokio/Source;)V", "crc", "Ljava/util/zip/CRC32;", "inflater", "Ljava/util/zip/Inflater;", "inflaterSource", "Lokio/InflaterSource;", "section", BuildConfig.FLAVOR, "Lokio/RealBufferedSource;", "checkEqual", BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "expected", BuildConfig.FLAVOR, "actual", "close", "consumeHeader", "consumeTrailer", "read", BuildConfig.FLAVOR, "sink", "Lokio/Buffer;", "byteCount", "timeout", "Lokio/Timeout;", "updateCrc", "buffer", "offset", "okio"}, k = 1, mv = {1, 4, 0})
public final class GzipSource implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f3415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final buffer f3416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Inflater f3417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InflaterSource f3418d;
    private final CRC32 e;

    public GzipSource(Source source) {
        j.d(source, "source");
        buffer bufferVar = new buffer(source);
        this.f3416b = bufferVar;
        Inflater inflater = new Inflater(true);
        this.f3417c = inflater;
        this.f3418d = new InflaterSource(bufferVar, inflater);
        this.e = new CRC32();
    }

    @Override // okio.Source
    public long a(Buffer buffer, long j) throws IOException {
        j.d(buffer, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (j == 0) {
            return 0L;
        }
        if (this.f3415a == 0) {
            b();
            this.f3415a = (byte) 1;
        }
        if (this.f3415a == 1) {
            long f3405b = buffer.getF3405b();
            long jA = this.f3418d.a(buffer, j);
            if (jA != -1) {
                a(buffer, f3405b, jA);
                return jA;
            }
            this.f3415a = (byte) 2;
        }
        if (this.f3415a == 2) {
            c();
            this.f3415a = (byte) 3;
            if (!this.f3416b.g()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    private final void b() throws IOException {
        this.f3416b.b(10L);
        byte bD = this.f3416b.f3438a.d(3L);
        boolean z = ((bD >> 1) & 1) == 1;
        if (z) {
            a(this.f3416b.f3438a, 0L, 10L);
        }
        a("ID1ID2", 8075, this.f3416b.l());
        this.f3416b.i(8L);
        if (((bD >> 2) & 1) == 1) {
            this.f3416b.b(2L);
            if (z) {
                a(this.f3416b.f3438a, 0L, 2L);
            }
            long jN = this.f3416b.f3438a.n();
            this.f3416b.b(jN);
            if (z) {
                a(this.f3416b.f3438a, 0L, jN);
            }
            this.f3416b.i(jN);
        }
        if (((bD >> 3) & 1) == 1) {
            long jA = this.f3416b.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z) {
                a(this.f3416b.f3438a, 0L, jA + 1);
            }
            this.f3416b.i(jA + 1);
        }
        if (((bD >> 4) & 1) == 1) {
            long jA2 = this.f3416b.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z) {
                a(this.f3416b.f3438a, 0L, jA2 + 1);
            }
            this.f3416b.i(jA2 + 1);
        }
        if (z) {
            a("FHCRC", this.f3416b.b(), (short) this.e.getValue());
            this.e.reset();
        }
    }

    private final void c() throws IOException {
        a("CRC", this.f3416b.d(), (int) this.e.getValue());
        a("ISIZE", this.f3416b.d(), (int) this.f3417c.getBytesWritten());
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: a */
    public Timeout getF3424b() {
        return this.f3416b.getF3424b();
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3418d.close();
    }

    private final void a(Buffer buffer, long j, long j2) {
        Segment segment = buffer.f3404a;
        j.a(segment);
        while (j >= segment.f3444c - segment.f3443b) {
            j -= (long) (segment.f3444c - segment.f3443b);
            segment = segment.f;
            j.a(segment);
        }
        while (j2 > 0) {
            int i = (int) (((long) segment.f3443b) + j);
            int iMin = (int) Math.min(segment.f3444c - i, j2);
            this.e.update(segment.f3442a, i, iMin);
            j2 -= (long) iMin;
            segment = segment.f;
            j.a(segment);
            j = 0;
        }
    }

    private final void a(String str, int i, int i2) throws IOException {
        if (i2 == i) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3));
        j.b(str2, "java.lang.String.format(this, *args)");
        throw new IOException(str2);
    }
}
