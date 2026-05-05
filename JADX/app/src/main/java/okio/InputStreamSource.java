package okio;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: b.o, reason: from Kotlin metadata and from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lokio/InputStreamSource;", "Lokio/Source;", "input", "Ljava/io/InputStream;", "timeout", "Lokio/Timeout;", "(Ljava/io/InputStream;Lokio/Timeout;)V", "close", BuildConfig.FLAVOR, "read", BuildConfig.FLAVOR, "sink", "Lokio/Buffer;", "byteCount", "toString", BuildConfig.FLAVOR, "okio"}, k = 1, mv = {1, 4, 0})
final class source implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f3423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Timeout f3424b;

    public source(InputStream inputStream, Timeout timeout) {
        j.d(inputStream, "input");
        j.d(timeout, "timeout");
        this.f3423a = inputStream;
        this.f3424b = timeout;
    }

    @Override // okio.Source
    public long a(Buffer buffer, long j) throws IOException {
        j.d(buffer, "sink");
        if (j == 0) {
            return 0L;
        }
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        try {
            this.f3424b.ac_();
            Segment segmentH = buffer.h(1);
            int i = this.f3423a.read(segmentH.f3442a, segmentH.f3444c, (int) Math.min(j, 8192 - segmentH.f3444c));
            if (i == -1) {
                if (segmentH.f3443b != segmentH.f3444c) {
                    return -1L;
                }
                buffer.f3404a = segmentH.b();
                SegmentPool.a(segmentH);
                return -1L;
            }
            segmentH.f3444c += i;
            long j2 = i;
            buffer.a(buffer.getF3405b() + j2);
            return j2;
        } catch (AssertionError e) {
            if (p.a(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3423a.close();
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: a, reason: from getter */
    public Timeout getF3424b() {
        return this.f3424b;
    }

    public String toString() {
        return "source(" + this.f3423a + ')';
    }
}
