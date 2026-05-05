package okio;

import com.karumi.dexter.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: b.n, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\u0016\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010\u0014\u001a\u00020\u000bJ\b\u0010\u0015\u001a\u00020\rH\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lokio/InflaterSource;", "Lokio/Source;", "source", "inflater", "Ljava/util/zip/Inflater;", "(Lokio/Source;Ljava/util/zip/Inflater;)V", "Lokio/BufferedSource;", "(Lokio/BufferedSource;Ljava/util/zip/Inflater;)V", "bufferBytesHeldByInflater", BuildConfig.FLAVOR, "closed", BuildConfig.FLAVOR, "close", BuildConfig.FLAVOR, "read", BuildConfig.FLAVOR, "sink", "Lokio/Buffer;", "byteCount", "readOrInflate", "refill", "releaseBytesAfterInflate", "timeout", "Lokio/Timeout;", "okio"}, k = 1, mv = {1, 4, 0})
public final class InflaterSource implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BufferedSource f3421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Inflater f3422d;

    public InflaterSource(BufferedSource bufferedSource, Inflater inflater) {
        j.d(bufferedSource, "source");
        j.d(inflater, "inflater");
        this.f3421c = bufferedSource;
        this.f3422d = inflater;
    }

    @Override // okio.Source
    public long a(Buffer buffer, long j) throws IOException {
        j.d(buffer, "sink");
        do {
            long jB = b(buffer, j);
            if (jB > 0) {
                return jB;
            }
            if (this.f3422d.finished() || this.f3422d.needsDictionary()) {
                return -1L;
            }
        } while (!this.f3421c.g());
        throw new EOFException("source exhausted prematurely");
    }

    public final long b(Buffer buffer, long j) throws IOException {
        j.d(buffer, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(!this.f3420b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j == 0) {
            return 0L;
        }
        try {
            Segment segmentH = buffer.h(1);
            int iMin = (int) Math.min(j, 8192 - segmentH.f3444c);
            b();
            int iInflate = this.f3422d.inflate(segmentH.f3442a, segmentH.f3444c, iMin);
            c();
            if (iInflate > 0) {
                segmentH.f3444c += iInflate;
                long j2 = iInflate;
                buffer.a(buffer.getF3405b() + j2);
                return j2;
            }
            if (segmentH.f3443b == segmentH.f3444c) {
                buffer.f3404a = segmentH.b();
                SegmentPool.a(segmentH);
            }
            return 0L;
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }

    public final boolean b() throws IOException {
        if (!this.f3422d.needsInput()) {
            return false;
        }
        if (this.f3421c.g()) {
            return true;
        }
        Segment segment = this.f3421c.c().f3404a;
        j.a(segment);
        this.f3419a = segment.f3444c - segment.f3443b;
        this.f3422d.setInput(segment.f3442a, segment.f3443b, this.f3419a);
        return false;
    }

    private final void c() throws IOException {
        int i = this.f3419a;
        if (i == 0) {
            return;
        }
        int remaining = i - this.f3422d.getRemaining();
        this.f3419a -= remaining;
        this.f3421c.i(remaining);
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: a */
    public Timeout getF3424b() {
        return this.f3421c.getF3424b();
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f3420b) {
            return;
        }
        this.f3422d.end();
        this.f3420b = true;
        this.f3421c.close();
    }
}
