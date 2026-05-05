package okio;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: b.k, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\r\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0013\u0010\u0002\u001a\u00020\u00018\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0011"}, d2 = {"Lokio/ForwardingSource;", "Lokio/Source;", "delegate", "(Lokio/Source;)V", "()Lokio/Source;", "close", BuildConfig.FLAVOR, "-deprecated_delegate", "read", BuildConfig.FLAVOR, "sink", "Lokio/Buffer;", "byteCount", "timeout", "Lokio/Timeout;", "toString", BuildConfig.FLAVOR, "okio"}, k = 1, mv = {1, 4, 0})
public abstract class ForwardingSource implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Source f3413a;

    public ForwardingSource(Source source) {
        j.d(source, "delegate");
        this.f3413a = source;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Source getF3413a() {
        return this.f3413a;
    }

    @Override // okio.Source
    public long a(Buffer buffer, long j) throws IOException {
        j.d(buffer, "sink");
        return this.f3413a.a(buffer, j);
    }

    @Override // okio.Source
    public Timeout a() {
        return this.f3413a.a();
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3413a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f3413a + ')';
    }
}
