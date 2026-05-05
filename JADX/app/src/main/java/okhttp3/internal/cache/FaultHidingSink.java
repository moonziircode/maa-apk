package okhttp3.internal.cache;

import com.karumi.dexter.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.j;
import kotlin.v;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* JADX INFO: renamed from: okhttp3.internal.b.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0010\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lokhttp3/internal/cache/FaultHidingSink;", "Lokio/ForwardingSink;", "delegate", "Lokio/Sink;", "onException", "Lkotlin/Function1;", "Ljava/io/IOException;", BuildConfig.FLAVOR, "(Lokio/Sink;Lkotlin/jvm/functions/Function1;)V", "hasErrors", BuildConfig.FLAVOR, "getOnException", "()Lkotlin/jvm/functions/Function1;", "close", "flush", "write", "source", "Lokio/Buffer;", "byteCount", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
public class FaultHidingSink extends ForwardingSink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f17824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1<IOException, v> f17825b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FaultHidingSink(Sink sink, Function1<? super IOException, v> function1) {
        super(sink);
        j.d(sink, "delegate");
        j.d(function1, "onException");
        this.f17825b = function1;
    }

    @Override // okio.ForwardingSink, okio.Sink
    public void a_(Buffer buffer, long j) throws EOFException {
        j.d(buffer, "source");
        if (this.f17824a) {
            buffer.i(j);
            return;
        }
        try {
            super.a_(buffer, j);
        } catch (IOException e) {
            this.f17824a = true;
            this.f17825b.a(e);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
    public void flush() {
        if (this.f17824a) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.f17824a = true;
            this.f17825b.a(e);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f17824a) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.f17824a = true;
            this.f17825b.a(e);
        }
    }
}
