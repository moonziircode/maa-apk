package okio;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: b.t, reason: from Kotlin metadata and from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lokio/OutputStreamSink;", "Lokio/Sink;", "out", "Ljava/io/OutputStream;", "timeout", "Lokio/Timeout;", "(Ljava/io/OutputStream;Lokio/Timeout;)V", "close", BuildConfig.FLAVOR, "flush", "toString", BuildConfig.FLAVOR, "write", "source", "Lokio/Buffer;", "byteCount", BuildConfig.FLAVOR, "okio"}, k = 1, mv = {1, 4, 0})
final class sink implements Sink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f3429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Timeout f3430b;

    public sink(OutputStream outputStream, Timeout timeout) {
        j.d(outputStream, "out");
        j.d(timeout, "timeout");
        this.f3429a = outputStream;
        this.f3430b = timeout;
    }

    @Override // okio.Sink
    public void a_(Buffer buffer, long j) throws IOException {
        j.d(buffer, "source");
        c.a(buffer.getF3405b(), 0L, j);
        while (j > 0) {
            this.f3430b.ac_();
            Segment segment = buffer.f3404a;
            j.a(segment);
            int iMin = (int) Math.min(j, segment.f3444c - segment.f3443b);
            this.f3429a.write(segment.f3442a, segment.f3443b, iMin);
            segment.f3443b += iMin;
            long j2 = iMin;
            j -= j2;
            buffer.a(buffer.getF3405b() - j2);
            if (segment.f3443b == segment.f3444c) {
                buffer.f3404a = segment.b();
                SegmentPool.a(segment);
            }
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.f3429a.flush();
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3429a.close();
    }

    @Override // okio.Sink
    /* JADX INFO: renamed from: a, reason: from getter */
    public Timeout getF3430b() {
        return this.f3430b;
    }

    public String toString() {
        return "sink(" + this.f3429a + ')';
    }
}
