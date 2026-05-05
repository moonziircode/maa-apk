package okio;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.v;

/* JADX INFO: renamed from: b.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001b\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u0004J\u0012\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\fH\u0014J%\u0010\u0016\u001a\u0002H\u0017\"\u0004\b\u0000\u0010\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00170\u0019H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001d"}, d2 = {"Lokio/AsyncTimeout;", "Lokio/Timeout;", "()V", "inQueue", BuildConfig.FLAVOR, "next", "timeoutAt", BuildConfig.FLAVOR, "access$newTimeoutException", "Ljava/io/IOException;", "cause", "enter", BuildConfig.FLAVOR, "exit", "newTimeoutException", "remainingNanos", "now", "sink", "Lokio/Sink;", "source", "Lokio/Source;", "timedOut", "withTimeout", "T", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Companion", "Watchdog", "okio"}, k = 1, mv = {1, 4, 0})
public class AsyncTimeout extends Timeout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f3398b = new a(null);
    private static final long g;
    private static final long h;
    private static AsyncTimeout i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3399a;
    private AsyncTimeout e;
    private long f;

    protected void a() {
    }

    public final void Y_() {
        if (!(!this.f3399a)) {
            throw new IllegalStateException("Unbalanced enter/exit".toString());
        }
        long jAa_ = getE();
        boolean zAd_ = getF3396a();
        if (jAa_ != 0 || zAd_) {
            this.f3399a = true;
            f3398b.a(this, jAa_, zAd_);
        }
    }

    public final boolean Z_() {
        if (!this.f3399a) {
            return false;
        }
        this.f3399a = false;
        return f3398b.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long b(long j) {
        return this.f - j;
    }

    /* JADX INFO: renamed from: b.d$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"okio/AsyncTimeout$sink$1", "Lokio/Sink;", "close", BuildConfig.FLAVOR, "flush", "timeout", "Lokio/AsyncTimeout;", "toString", BuildConfig.FLAVOR, "write", "source", "Lokio/Buffer;", "byteCount", BuildConfig.FLAVOR, "okio"}, k = 1, mv = {1, 4, 0})
    public static final class c implements Sink {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Sink f3401b;

        c(Sink sink) {
            this.f3401b = sink;
        }

        @Override // okio.Sink
        public void a_(Buffer buffer, long j) throws IOException {
            j.d(buffer, "source");
            okio.c.a(buffer.getF3405b(), 0L, j);
            while (true) {
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                Segment segment = buffer.f3404a;
                j.a(segment);
                while (true) {
                    if (j2 >= 65536) {
                        break;
                    }
                    j2 += (long) (segment.f3444c - segment.f3443b);
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    } else {
                        segment = segment.f;
                        j.a(segment);
                    }
                }
                AsyncTimeout asyncTimeout = AsyncTimeout.this;
                asyncTimeout.Y_();
                try {
                    this.f3401b.a_(buffer, j2);
                    v vVar = v.f17480a;
                    if (asyncTimeout.Z_()) {
                        throw asyncTimeout.b((IOException) null);
                    }
                    j -= j2;
                } catch (IOException e) {
                    e = e;
                    if (asyncTimeout.Z_()) {
                        e = asyncTimeout.b(e);
                    }
                    throw e;
                } finally {
                    asyncTimeout.Z_();
                }
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            AsyncTimeout asyncTimeout = AsyncTimeout.this;
            asyncTimeout.Y_();
            try {
                this.f3401b.flush();
                v vVar = v.f17480a;
                if (asyncTimeout.Z_()) {
                    throw asyncTimeout.b((IOException) null);
                }
            } catch (IOException e) {
                e = e;
                if (asyncTimeout.Z_()) {
                    e = asyncTimeout.b(e);
                }
                throw e;
            } finally {
                asyncTimeout.Z_();
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            AsyncTimeout asyncTimeout = AsyncTimeout.this;
            asyncTimeout.Y_();
            try {
                this.f3401b.close();
                v vVar = v.f17480a;
                if (asyncTimeout.Z_()) {
                    throw asyncTimeout.b((IOException) null);
                }
            } catch (IOException e) {
                e = e;
                if (asyncTimeout.Z_()) {
                    e = asyncTimeout.b(e);
                }
                throw e;
            } finally {
                asyncTimeout.Z_();
            }
        }

        @Override // okio.Sink
        /* JADX INFO: renamed from: b, reason: from getter and merged with bridge method [inline-methods] */
        public AsyncTimeout a() {
            return AsyncTimeout.this;
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f3401b + ')';
        }
    }

    public final Sink a(Sink sink) {
        j.d(sink, "sink");
        return new c(sink);
    }

    /* JADX INFO: renamed from: b.d$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"okio/AsyncTimeout$source$1", "Lokio/Source;", "close", BuildConfig.FLAVOR, "read", BuildConfig.FLAVOR, "sink", "Lokio/Buffer;", "byteCount", "timeout", "Lokio/AsyncTimeout;", "toString", BuildConfig.FLAVOR, "okio"}, k = 1, mv = {1, 4, 0})
    public static final class d implements Source {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Source f3403b;

        d(Source source) {
            this.f3403b = source;
        }

        @Override // okio.Source
        public long a(Buffer buffer, long j) throws IOException {
            j.d(buffer, "sink");
            AsyncTimeout asyncTimeout = AsyncTimeout.this;
            asyncTimeout.Y_();
            try {
                long jA = this.f3403b.a(buffer, j);
                if (asyncTimeout.Z_()) {
                    throw asyncTimeout.b((IOException) null);
                }
                return jA;
            } catch (IOException e) {
                e = e;
                if (asyncTimeout.Z_()) {
                    e = asyncTimeout.b(e);
                }
                throw e;
            } finally {
                asyncTimeout.Z_();
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            AsyncTimeout asyncTimeout = AsyncTimeout.this;
            asyncTimeout.Y_();
            try {
                this.f3403b.close();
                v vVar = v.f17480a;
                if (asyncTimeout.Z_()) {
                    throw asyncTimeout.b((IOException) null);
                }
            } catch (IOException e) {
                e = e;
                if (asyncTimeout.Z_()) {
                    e = asyncTimeout.b(e);
                }
                throw e;
            } finally {
                asyncTimeout.Z_();
            }
        }

        @Override // okio.Source
        /* JADX INFO: renamed from: b, reason: from getter and merged with bridge method [inline-methods] */
        public AsyncTimeout a() {
            return AsyncTimeout.this;
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f3403b + ')';
        }
    }

    public final Source a(Source source) {
        j.d(source, "source");
        return new d(source);
    }

    public final IOException b(IOException iOException) {
        return a(iOException);
    }

    protected IOException a(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: renamed from: b.d$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lokio/AsyncTimeout$Watchdog;", "Ljava/lang/Thread;", "()V", "run", BuildConfig.FLAVOR, "okio"}, k = 1, mv = {1, 4, 0})
    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AsyncTimeout asyncTimeoutA;
            while (true) {
                try {
                    synchronized (AsyncTimeout.class) {
                        asyncTimeoutA = AsyncTimeout.f3398b.a();
                        if (asyncTimeoutA == AsyncTimeout.i) {
                            AsyncTimeout.i = (AsyncTimeout) null;
                            return;
                        }
                        v vVar = v.f17480a;
                    }
                    if (asyncTimeoutA != null) {
                        asyncTimeoutA.a();
                    }
                } catch (InterruptedException unused) {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b.d$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0002J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lokio/AsyncTimeout$Companion;", BuildConfig.FLAVOR, "()V", "IDLE_TIMEOUT_MILLIS", BuildConfig.FLAVOR, "IDLE_TIMEOUT_NANOS", "TIMEOUT_WRITE_SIZE", BuildConfig.FLAVOR, "head", "Lokio/AsyncTimeout;", "awaitTimeout", "awaitTimeout$okio", "cancelScheduledTimeout", BuildConfig.FLAVOR, "node", "scheduleTimeout", BuildConfig.FLAVOR, "timeoutNanos", "hasDeadline", "okio"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(AsyncTimeout asyncTimeout, long j, boolean z) {
            synchronized (AsyncTimeout.class) {
                if (AsyncTimeout.i == null) {
                    AsyncTimeout.i = new AsyncTimeout();
                    new b().start();
                }
                long jNanoTime = System.nanoTime();
                if (j != 0 && z) {
                    asyncTimeout.f = Math.min(j, asyncTimeout.c() - jNanoTime) + jNanoTime;
                } else if (j != 0) {
                    asyncTimeout.f = j + jNanoTime;
                } else if (z) {
                    asyncTimeout.f = asyncTimeout.c();
                } else {
                    throw new AssertionError();
                }
                long jB = asyncTimeout.b(jNanoTime);
                AsyncTimeout asyncTimeout2 = AsyncTimeout.i;
                j.a(asyncTimeout2);
                while (asyncTimeout2.e != null) {
                    AsyncTimeout asyncTimeout3 = asyncTimeout2.e;
                    j.a(asyncTimeout3);
                    if (jB < asyncTimeout3.b(jNanoTime)) {
                        break;
                    }
                    asyncTimeout2 = asyncTimeout2.e;
                    j.a(asyncTimeout2);
                }
                asyncTimeout.e = asyncTimeout2.e;
                asyncTimeout2.e = asyncTimeout;
                if (asyncTimeout2 == AsyncTimeout.i) {
                    AsyncTimeout.class.notify();
                }
                v vVar = v.f17480a;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean a(AsyncTimeout asyncTimeout) {
            synchronized (AsyncTimeout.class) {
                for (AsyncTimeout asyncTimeout2 = AsyncTimeout.i; asyncTimeout2 != null; asyncTimeout2 = asyncTimeout2.e) {
                    if (asyncTimeout2.e == asyncTimeout) {
                        asyncTimeout2.e = asyncTimeout.e;
                        asyncTimeout.e = (AsyncTimeout) null;
                        return false;
                    }
                }
                return true;
            }
        }

        public final AsyncTimeout a() throws InterruptedException {
            AsyncTimeout asyncTimeout = AsyncTimeout.i;
            j.a(asyncTimeout);
            AsyncTimeout asyncTimeout2 = asyncTimeout.e;
            if (asyncTimeout2 != null) {
                long jB = asyncTimeout2.b(System.nanoTime());
                if (jB <= 0) {
                    AsyncTimeout asyncTimeout3 = AsyncTimeout.i;
                    j.a(asyncTimeout3);
                    asyncTimeout3.e = asyncTimeout2.e;
                    asyncTimeout2.e = (AsyncTimeout) null;
                    return asyncTimeout2;
                }
                long j = jB / 1000000;
                AsyncTimeout.class.wait(j, (int) (jB - (1000000 * j)));
                return null;
            }
            long jNanoTime = System.nanoTime();
            AsyncTimeout.class.wait(AsyncTimeout.g);
            AsyncTimeout asyncTimeout4 = AsyncTimeout.i;
            j.a(asyncTimeout4);
            if (asyncTimeout4.e != null || System.nanoTime() - jNanoTime < AsyncTimeout.h) {
                return null;
            }
            return AsyncTimeout.i;
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        g = millis;
        h = TimeUnit.MILLISECONDS.toNanos(millis);
    }
}
