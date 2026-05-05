package okhttp3.internal.http2;

import com.karumi.dexter.BuildConfig;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.s;
import kotlin.v;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: renamed from: okhttp3.internal.g.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \u0099\u00012\u00020\u0001:\b\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010P\u001a\u00020QJ\b\u0010R\u001a\u00020QH\u0016J'\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020T2\b\u0010V\u001a\u0004\u0018\u00010WH\u0000¢\u0006\u0002\bXJ\u0012\u0010Y\u001a\u00020Q2\b\u0010Z\u001a\u0004\u0018\u00010WH\u0002J\u0006\u0010[\u001a\u00020QJ\u0010\u0010\\\u001a\u0004\u0018\u00010B2\u0006\u0010]\u001a\u00020\u0012J\u000e\u0010^\u001a\u00020\t2\u0006\u0010_\u001a\u00020\u0006J&\u0010`\u001a\u00020B2\u0006\u0010a\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0c2\u0006\u0010e\u001a\u00020\tH\u0002J\u001c\u0010`\u001a\u00020B2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0c2\u0006\u0010e\u001a\u00020\tJ\u0006\u0010f\u001a\u00020\u0012J-\u0010g\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020\u00122\u0006\u0010l\u001a\u00020\tH\u0000¢\u0006\u0002\bmJ+\u0010n\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0c2\u0006\u0010l\u001a\u00020\tH\u0000¢\u0006\u0002\boJ#\u0010p\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0cH\u0000¢\u0006\u0002\bqJ\u001d\u0010r\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0006\u0010s\u001a\u00020TH\u0000¢\u0006\u0002\btJ$\u0010u\u001a\u00020B2\u0006\u0010a\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020d0c2\u0006\u0010e\u001a\u00020\tJ\u0015\u0010v\u001a\u00020\t2\u0006\u0010h\u001a\u00020\u0012H\u0000¢\u0006\u0002\bwJ\u0017\u0010x\u001a\u0004\u0018\u00010B2\u0006\u0010h\u001a\u00020\u0012H\u0000¢\u0006\u0002\byJ\r\u0010z\u001a\u00020QH\u0000¢\u0006\u0002\b{J\u000e\u0010|\u001a\u00020Q2\u0006\u0010}\u001a\u00020&J\u000e\u0010~\u001a\u00020Q2\u0006\u0010\u007f\u001a\u00020TJ\u001e\u0010\u0080\u0001\u001a\u00020Q2\t\b\u0002\u0010\u0081\u0001\u001a\u00020\t2\b\b\u0002\u0010E\u001a\u00020FH\u0007J\u0018\u0010\u0082\u0001\u001a\u00020Q2\u0007\u0010\u0083\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0003\b\u0084\u0001J,\u0010\u0085\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0007\u0010\u0086\u0001\u001a\u00020\t2\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u00012\u0006\u0010k\u001a\u00020\u0006J/\u0010\u0089\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0007\u0010\u0086\u0001\u001a\u00020\t2\r\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020d0cH\u0000¢\u0006\u0003\b\u008b\u0001J\u0007\u0010\u008c\u0001\u001a\u00020QJ\"\u0010\u008c\u0001\u001a\u00020Q2\u0007\u0010\u008d\u0001\u001a\u00020\t2\u0007\u0010\u008e\u0001\u001a\u00020\u00122\u0007\u0010\u008f\u0001\u001a\u00020\u0012J\u0007\u0010\u0090\u0001\u001a\u00020QJ\u001f\u0010\u0091\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0006\u0010\u007f\u001a\u00020TH\u0000¢\u0006\u0003\b\u0092\u0001J\u001f\u0010\u0093\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0006\u0010s\u001a\u00020TH\u0000¢\u0006\u0003\b\u0094\u0001J \u0010\u0095\u0001\u001a\u00020Q2\u0006\u0010h\u001a\u00020\u00122\u0007\u0010\u0096\u0001\u001a\u00020\u0006H\u0000¢\u0006\u0003\b\u0097\u0001R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001b\"\u0004\b$\u0010\u001dR\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010(\"\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001e\u00105\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0015\u00107\u001a\u000608R\u00020\u0000¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u000e\u0010;\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\u00020=X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R \u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020B0AX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u000e\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010G\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bH\u00104R\u001e\u0010I\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bJ\u00104R\u0011\u0010K\u001a\u00020L¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u000e\u0010O\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u009c\u0001"}, d2 = {"Lokhttp3/internal/http2/Http2Connection;", "Ljava/io/Closeable;", "builder", "Lokhttp3/internal/http2/Http2Connection$Builder;", "(Lokhttp3/internal/http2/Http2Connection$Builder;)V", "awaitPingsSent", BuildConfig.FLAVOR, "awaitPongsReceived", "client", BuildConfig.FLAVOR, "getClient$okhttp", "()Z", "connectionName", BuildConfig.FLAVOR, "getConnectionName$okhttp", "()Ljava/lang/String;", "currentPushRequests", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "degradedPingsSent", "degradedPongDeadlineNs", "degradedPongsReceived", "intervalPingsSent", "intervalPongsReceived", "isShutdown", "lastGoodStreamId", "getLastGoodStreamId$okhttp", "()I", "setLastGoodStreamId$okhttp", "(I)V", "listener", "Lokhttp3/internal/http2/Http2Connection$Listener;", "getListener$okhttp", "()Lokhttp3/internal/http2/Http2Connection$Listener;", "nextStreamId", "getNextStreamId$okhttp", "setNextStreamId$okhttp", "okHttpSettings", "Lokhttp3/internal/http2/Settings;", "getOkHttpSettings", "()Lokhttp3/internal/http2/Settings;", "peerSettings", "getPeerSettings", "setPeerSettings", "(Lokhttp3/internal/http2/Settings;)V", "pushObserver", "Lokhttp3/internal/http2/PushObserver;", "pushQueue", "Lokhttp3/internal/concurrent/TaskQueue;", "<set-?>", "readBytesAcknowledged", "getReadBytesAcknowledged", "()J", "readBytesTotal", "getReadBytesTotal", "readerRunnable", "Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;", "getReaderRunnable", "()Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;", "settingsListenerQueue", "socket", "Ljava/net/Socket;", "getSocket$okhttp", "()Ljava/net/Socket;", "streams", BuildConfig.FLAVOR, "Lokhttp3/internal/http2/Http2Stream;", "getStreams$okhttp", "()Ljava/util/Map;", "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "writeBytesMaximum", "getWriteBytesMaximum", "writeBytesTotal", "getWriteBytesTotal", "writer", "Lokhttp3/internal/http2/Http2Writer;", "getWriter", "()Lokhttp3/internal/http2/Http2Writer;", "writerQueue", "awaitPong", BuildConfig.FLAVOR, "close", "connectionCode", "Lokhttp3/internal/http2/ErrorCode;", "streamCode", "cause", "Ljava/io/IOException;", "close$okhttp", "failConnection", "e", "flush", "getStream", "id", "isHealthy", "nowNs", "newStream", "associatedStreamId", "requestHeaders", BuildConfig.FLAVOR, "Lokhttp3/internal/http2/Header;", "out", "openStreamCount", "pushDataLater", "streamId", "source", "Lokio/BufferedSource;", "byteCount", "inFinished", "pushDataLater$okhttp", "pushHeadersLater", "pushHeadersLater$okhttp", "pushRequestLater", "pushRequestLater$okhttp", "pushResetLater", "errorCode", "pushResetLater$okhttp", "pushStream", "pushedStream", "pushedStream$okhttp", "removeStream", "removeStream$okhttp", "sendDegradedPingLater", "sendDegradedPingLater$okhttp", "setSettings", "settings", "shutdown", "statusCode", "start", "sendConnectionPreface", "updateConnectionFlowControl", "read", "updateConnectionFlowControl$okhttp", "writeData", "outFinished", "buffer", "Lokio/Buffer;", "writeHeaders", "alternating", "writeHeaders$okhttp", "writePing", "reply", "payload1", "payload2", "writePingAndAwaitPong", "writeSynReset", "writeSynReset$okhttp", "writeSynResetLater", "writeSynResetLater$okhttp", "writeWindowUpdateLater", "unacknowledgedBytesRead", "writeWindowUpdateLater$okhttp", "Builder", "Companion", "Listener", "ReaderRunnable", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Http2Connection implements Closeable {
    private static final Settings D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f17965a = new c(null);
    private final Http2Writer A;
    private final e B;
    private final Set<Integer> C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f17966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f17967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Http2Stream> f17968d;
    private final String e;
    private int f;
    private int g;
    private boolean h;
    private final TaskRunner i;
    private final TaskQueue j;
    private final TaskQueue k;
    private final TaskQueue l;
    private final PushObserver m;
    private long n;
    private long o;
    private long p;
    private long q;
    private long r;
    private long s;
    private final Settings t;
    private Settings u;
    private long v;
    private long w;
    private long x;
    private long y;
    private final Socket z;

    public final boolean d(int i2) {
        return i2 != 0 && (i2 & 1) == 0;
    }

    public Http2Connection(b bVar) {
        kotlin.jvm.internal.j.d(bVar, "builder");
        boolean h2 = bVar.getH();
        this.f17966b = h2;
        this.f17967c = bVar.getE();
        this.f17968d = new LinkedHashMap();
        String strB = bVar.b();
        this.e = strB;
        this.g = bVar.getH() ? 3 : 2;
        TaskRunner i2 = bVar.getI();
        this.i = i2;
        TaskQueue taskQueueB = i2.b();
        this.j = taskQueueB;
        this.k = i2.b();
        this.l = i2.b();
        this.m = bVar.getF();
        Settings settings = new Settings();
        if (bVar.getH()) {
            settings.a(7, 16777216);
        }
        v vVar = v.f17480a;
        this.t = settings;
        this.u = D;
        this.y = r2.b();
        this.z = bVar.a();
        this.A = new Http2Writer(bVar.d(), h2);
        this.B = new e(this, new Http2Reader(bVar.c(), h2));
        this.C = new LinkedHashSet();
        if (bVar.getG() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(bVar.getG());
            String str = strB + " ping";
            taskQueueB.a(new a(str, str, this, nanos), nanos);
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getF17966b() {
        return this.f17966b;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final d getF17967c() {
        return this.f17967c;
    }

    public final Map<Integer, Http2Stream> c() {
        return this.f17968d;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final void a(int i2) {
        this.f = i2;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getG() {
        return this.g;
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.f$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/TaskQueue$schedule$2", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a extends Task {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f17969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Http2Connection f17970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f17971c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, Http2Connection http2Connection, long j) {
            super(str2, false, 2, null);
            this.f17969a = str;
            this.f17970b = http2Connection;
            this.f17971c = j;
        }

        @Override // okhttp3.internal.concurrent.Task
        public long a() {
            boolean z;
            synchronized (this.f17970b) {
                if (this.f17970b.o < this.f17970b.n) {
                    z = true;
                } else {
                    this.f17970b.n++;
                    z = false;
                }
            }
            if (z) {
                this.f17970b.a((IOException) null);
                return -1L;
            }
            this.f17970b.a(false, 1, 0);
            return this.f17971c;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.f$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\u0003H\u0016J8\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J(\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\fH\u0016J \u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0010H\u0016J.\u0010$\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\t\u0010)\u001a\u00020\u0003H\u0096\u0002J \u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\fH\u0016J(\u0010.\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\u0017H\u0016J&\u00102\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\f\u00104\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\u0018\u00105\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"H\u0016J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u00106\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00107\u001a\u00020\u0014H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u00068"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$ReaderRunnable;", "Lokhttp3/internal/http2/Http2Reader$Handler;", "Lkotlin/Function0;", BuildConfig.FLAVOR, "reader", "Lokhttp3/internal/http2/Http2Reader;", "(Lokhttp3/internal/http2/Http2Connection;Lokhttp3/internal/http2/Http2Reader;)V", "getReader$okhttp", "()Lokhttp3/internal/http2/Http2Reader;", "ackSettings", "alternateService", "streamId", BuildConfig.FLAVOR, "origin", BuildConfig.FLAVOR, "protocol", "Lokio/ByteString;", "host", "port", "maxAge", BuildConfig.FLAVOR, "applyAndAckSettings", "clearPrevious", BuildConfig.FLAVOR, "settings", "Lokhttp3/internal/http2/Settings;", "data", "inFinished", "source", "Lokio/BufferedSource;", "length", "goAway", "lastGoodStreamId", "errorCode", "Lokhttp3/internal/http2/ErrorCode;", "debugData", "headers", "associatedStreamId", "headerBlock", BuildConfig.FLAVOR, "Lokhttp3/internal/http2/Header;", "invoke", "ping", "ack", "payload1", "payload2", "priority", "streamDependency", "weight", "exclusive", "pushPromise", "promisedStreamId", "requestHeaders", "rstStream", "windowUpdate", "windowSizeIncrement", "okhttp"}, k = 1, mv = {1, 4, 0})
    public final class e implements Function0<v>, Http2Reader.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Http2Connection f17978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Http2Reader f17979b;

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void a(int i, int i2, int i3, boolean z) {
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void c() {
        }

        /* JADX INFO: renamed from: okhttp3.internal.g.f$e$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0006"}, d2 = {"okhttp3/internal/concurrent/TaskQueue$execute$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp", "okhttp3/internal/http2/Http2Connection$ReaderRunnable$$special$$inlined$execute$2", "okhttp3/internal/http2/Http2Connection$ReaderRunnable$$special$$inlined$synchronized$lambda$1"}, k = 1, mv = {1, 4, 0})
        public static final class a extends Task {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f17980a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f17981b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e f17982c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ s.d f17983d;
            final /* synthetic */ boolean e;
            final /* synthetic */ Settings f;
            final /* synthetic */ s.c g;
            final /* synthetic */ s.d h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z, String str2, boolean z2, e eVar, s.d dVar, boolean z3, Settings settings, s.c cVar, s.d dVar2) {
                super(str2, z2);
                this.f17980a = str;
                this.f17981b = z;
                this.f17982c = eVar;
                this.f17983d = dVar;
                this.e = z3;
                this.f = settings;
                this.g = cVar;
                this.h = dVar2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // okhttp3.internal.concurrent.Task
            public long a() {
                this.f17982c.f17978a.getF17967c().a(this.f17982c.f17978a, (Settings) this.f17983d.f17401a);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.g.f$e$b */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0005"}, d2 = {"okhttp3/internal/concurrent/TaskQueue$execute$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp", "okhttp3/internal/http2/Http2Connection$ReaderRunnable$$special$$inlined$execute$1"}, k = 1, mv = {1, 4, 0})
        public static final class b extends Task {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f17984a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f17985b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Http2Stream f17986c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e f17987d;
            final /* synthetic */ Http2Stream e;
            final /* synthetic */ int f;
            final /* synthetic */ List g;
            final /* synthetic */ boolean h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z, String str2, boolean z2, Http2Stream http2Stream, e eVar, Http2Stream http2Stream2, int i, List list, boolean z3) {
                super(str2, z2);
                this.f17984a = str;
                this.f17985b = z;
                this.f17986c = http2Stream;
                this.f17987d = eVar;
                this.e = http2Stream2;
                this.f = i;
                this.g = list;
                this.h = z3;
            }

            @Override // okhttp3.internal.concurrent.Task
            public long a() {
                try {
                    this.f17987d.f17978a.getF17967c().a(this.f17986c);
                    return -1L;
                } catch (IOException e) {
                    Platform.f18119b.a().a("Http2Connection.Listener failure for " + this.f17987d.f17978a.getE(), 4, e);
                    try {
                        this.f17986c.a(ErrorCode.PROTOCOL_ERROR, e);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.g.f$e$c */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/TaskQueue$execute$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
        public static final class c extends Task {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f17988a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f17989b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e f17990c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f17991d;
            final /* synthetic */ int e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z, String str2, boolean z2, e eVar, int i, int i2) {
                super(str2, z2);
                this.f17988a = str;
                this.f17989b = z;
                this.f17990c = eVar;
                this.f17991d = i;
                this.e = i2;
            }

            @Override // okhttp3.internal.concurrent.Task
            public long a() {
                this.f17990c.f17978a.a(true, this.f17991d, this.e);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.g.f$e$d */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/TaskQueue$execute$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
        public static final class d extends Task {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f17992a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f17993b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e f17994c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f17995d;
            final /* synthetic */ Settings e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, boolean z, String str2, boolean z2, e eVar, boolean z3, Settings settings) {
                super(str2, z2);
                this.f17992a = str;
                this.f17993b = z;
                this.f17994c = eVar;
                this.f17995d = z3;
                this.e = settings;
            }

            @Override // okhttp3.internal.concurrent.Task
            public long a() {
                this.f17994c.b(this.f17995d, this.e);
                return -1L;
            }
        }

        public e(Http2Connection http2Connection, Http2Reader http2Reader) {
            kotlin.jvm.internal.j.d(http2Reader, "reader");
            this.f17978a = http2Connection;
            this.f17979b = http2Reader;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ v a() {
            b();
            return v.f17480a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [okhttp3.internal.g.b] */
        /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r0v8, types: [okhttp3.internal.g.b] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void b() {
            ErrorCode errorCode;
            Http2Reader http2Reader = ErrorCode.INTERNAL_ERROR;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            IOException e = (IOException) null;
            try {
                try {
                    this.f17979b.a(this);
                    while (this.f17979b.a(false, (Http2Reader.c) this)) {
                    }
                    http2Reader = ErrorCode.NO_ERROR;
                    errorCode2 = ErrorCode.CANCEL;
                    errorCode = http2Reader;
                } catch (IOException e2) {
                    e = e2;
                    ErrorCode errorCode3 = ErrorCode.PROTOCOL_ERROR;
                    errorCode2 = ErrorCode.PROTOCOL_ERROR;
                    errorCode = errorCode3;
                }
            } finally {
                this.f17978a.a(http2Reader, errorCode2, e);
                okhttp3.internal.b.a(this.f17979b);
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void a(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException {
            kotlin.jvm.internal.j.d(bufferedSource, "source");
            if (this.f17978a.d(i)) {
                this.f17978a.a(i, bufferedSource, i2, z);
                return;
            }
            Http2Stream http2StreamB = this.f17978a.b(i);
            if (http2StreamB == null) {
                this.f17978a.a(i, ErrorCode.PROTOCOL_ERROR);
                long j = i2;
                this.f17978a.a(j);
                bufferedSource.i(j);
                return;
            }
            http2StreamB.a(bufferedSource, i2);
            if (z) {
                http2StreamB.a(okhttp3.internal.b.f17782b, true);
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void a(boolean z, int i, int i2, List<Header> list) {
            kotlin.jvm.internal.j.d(list, "headerBlock");
            if (this.f17978a.d(i)) {
                this.f17978a.a(i, list, z);
                return;
            }
            synchronized (this.f17978a) {
                Http2Stream http2StreamB = this.f17978a.b(i);
                if (http2StreamB == null) {
                    if (this.f17978a.h) {
                        return;
                    }
                    if (i <= this.f17978a.getF()) {
                        return;
                    }
                    if (i % 2 == this.f17978a.getG() % 2) {
                        return;
                    }
                    Http2Stream http2Stream = new Http2Stream(i, this.f17978a, false, z, okhttp3.internal.b.a(list));
                    this.f17978a.a(i);
                    this.f17978a.c().put(Integer.valueOf(i), http2Stream);
                    TaskQueue taskQueueB = this.f17978a.i.b();
                    String str = this.f17978a.getE() + '[' + i + "] onStream";
                    taskQueueB.a(new b(str, true, str, true, http2Stream, this, http2StreamB, i, list, z), 0L);
                    return;
                }
                v vVar = v.f17480a;
                http2StreamB.a(okhttp3.internal.b.a(list), z);
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void a(int i, ErrorCode errorCode) {
            kotlin.jvm.internal.j.d(errorCode, "errorCode");
            if (this.f17978a.d(i)) {
                this.f17978a.c(i, errorCode);
                return;
            }
            Http2Stream http2StreamC = this.f17978a.c(i);
            if (http2StreamC != null) {
                http2StreamC.b(errorCode);
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void a(boolean z, Settings settings) {
            kotlin.jvm.internal.j.d(settings, "settings");
            TaskQueue taskQueue = this.f17978a.j;
            String str = this.f17978a.getE() + " applyAndAckSettings";
            taskQueue.a(new d(str, true, str, true, this, z, settings), 0L);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void b(boolean z, Settings settings) {
            Http2Connection http2Connection;
            T t;
            T t2;
            TaskQueue taskQueue;
            String str;
            kotlin.jvm.internal.j.d(settings, "settings");
            s.c cVar = new s.c();
            s.d dVar = new s.d();
            s.d dVar2 = new s.d();
            synchronized (this.f17978a.getA()) {
                Http2Connection http2Connection2 = this.f17978a;
                synchronized (http2Connection2) {
                    try {
                        Settings u = this.f17978a.getU();
                        if (z) {
                            t = settings;
                        } else {
                            Settings settings2 = new Settings();
                            settings2.a(u);
                            settings2.a(settings);
                            v vVar = v.f17480a;
                            t = settings2;
                        }
                        dVar2.f17401a = t;
                        cVar.f17400a = ((long) ((Settings) dVar2.f17401a).b()) - ((long) u.b());
                        if (cVar.f17400a == 0 || this.f17978a.c().isEmpty()) {
                            t2 = 0;
                        } else {
                            Object[] array = this.f17978a.c().values().toArray(new Http2Stream[0]);
                            if (array == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                            t2 = (Http2Stream[]) array;
                        }
                        dVar.f17401a = t2;
                        this.f17978a.a((Settings) dVar2.f17401a);
                        taskQueue = this.f17978a.l;
                        str = this.f17978a.getE() + " onSettings";
                        http2Connection = http2Connection2;
                    } catch (Throwable th) {
                        th = th;
                        http2Connection = http2Connection2;
                    }
                    try {
                        taskQueue.a(new a(str, true, str, true, this, dVar2, z, settings, cVar, dVar), 0L);
                        v vVar2 = v.f17480a;
                        try {
                            this.f17978a.getA().a((Settings) dVar2.f17401a);
                        } catch (IOException e) {
                            this.f17978a.a(e);
                        }
                        v vVar3 = v.f17480a;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
            }
            if (((Http2Stream[]) dVar.f17401a) != null) {
                Http2Stream[] http2StreamArr = (Http2Stream[]) dVar.f17401a;
                kotlin.jvm.internal.j.a(http2StreamArr);
                for (Http2Stream http2Stream : http2StreamArr) {
                    synchronized (http2Stream) {
                        http2Stream.d(cVar.f17400a);
                        v vVar4 = v.f17480a;
                    }
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void a(boolean z, int i, int i2) {
            if (!z) {
                TaskQueue taskQueue = this.f17978a.j;
                String str = this.f17978a.getE() + " ping";
                taskQueue.a(new c(str, true, str, true, this, i, i2), 0L);
                return;
            }
            synchronized (this.f17978a) {
                if (i == 1) {
                    Http2Connection http2Connection = this.f17978a;
                    long j = http2Connection.o;
                    http2Connection.o = 1 + j;
                    Long.valueOf(j);
                } else if (i == 2) {
                    Http2Connection http2Connection2 = this.f17978a;
                    long j2 = http2Connection2.q;
                    http2Connection2.q = 1 + j2;
                    Long.valueOf(j2);
                } else {
                    if (i == 3) {
                        this.f17978a.r++;
                        Http2Connection http2Connection3 = this.f17978a;
                        if (http2Connection3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                        }
                        http2Connection3.notifyAll();
                    }
                    v vVar = v.f17480a;
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void a(int i, ErrorCode errorCode, ByteString byteString) {
            int i2;
            Http2Stream[] http2StreamArr;
            kotlin.jvm.internal.j.d(errorCode, "errorCode");
            kotlin.jvm.internal.j.d(byteString, "debugData");
            byteString.j();
            synchronized (this.f17978a) {
                Object[] array = this.f17978a.c().values().toArray(new Http2Stream[0]);
                if (array != null) {
                    http2StreamArr = (Http2Stream[]) array;
                    this.f17978a.h = true;
                    v vVar = v.f17480a;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            for (Http2Stream http2Stream : http2StreamArr) {
                if (http2Stream.getN() > i && http2Stream.l()) {
                    http2Stream.b(ErrorCode.REFUSED_STREAM);
                    this.f17978a.c(http2Stream.getN());
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void a(int i, long j) {
            if (i == 0) {
                synchronized (this.f17978a) {
                    Http2Connection http2Connection = this.f17978a;
                    http2Connection.y = http2Connection.getY() + j;
                    Http2Connection http2Connection2 = this.f17978a;
                    if (http2Connection2 != null) {
                        http2Connection2.notifyAll();
                        v vVar = v.f17480a;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                    }
                }
                return;
            }
            Http2Stream http2StreamB = this.f17978a.b(i);
            if (http2StreamB != null) {
                synchronized (http2StreamB) {
                    http2StreamB.d(j);
                    v vVar2 = v.f17480a;
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.c
        public void a(int i, int i2, List<Header> list) {
            kotlin.jvm.internal.j.d(list, "requestHeaders");
            this.f17978a.a(i2, list);
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.f$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/TaskQueue$execute$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class f extends Task {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f17996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f17997b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Http2Connection f17998c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f17999d;
        final /* synthetic */ Buffer e;
        final /* synthetic */ int f;
        final /* synthetic */ boolean g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z, String str2, boolean z2, Http2Connection http2Connection, int i, Buffer buffer, int i2, boolean z3) {
            super(str2, z2);
            this.f17996a = str;
            this.f17997b = z;
            this.f17998c = http2Connection;
            this.f17999d = i;
            this.e = buffer;
            this.f = i2;
            this.g = z3;
        }

        @Override // okhttp3.internal.concurrent.Task
        public long a() {
            try {
                boolean zA = this.f17998c.m.a(this.f17999d, this.e, this.f, this.g);
                if (zA) {
                    this.f17998c.getA().a(this.f17999d, ErrorCode.CANCEL);
                }
                if (!zA && !this.g) {
                    return -1L;
                }
                synchronized (this.f17998c) {
                    this.f17998c.C.remove(Integer.valueOf(this.f17999d));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.f$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/TaskQueue$execute$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class g extends Task {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f18000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f18001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Http2Connection f18002c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f18003d;
        final /* synthetic */ List e;
        final /* synthetic */ boolean f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z, String str2, boolean z2, Http2Connection http2Connection, int i, List list, boolean z3) {
            super(str2, z2);
            this.f18000a = str;
            this.f18001b = z;
            this.f18002c = http2Connection;
            this.f18003d = i;
            this.e = list;
            this.f = z3;
        }

        @Override // okhttp3.internal.concurrent.Task
        public long a() {
            boolean zA = this.f18002c.m.a(this.f18003d, this.e, this.f);
            if (zA) {
                try {
                    this.f18002c.getA().a(this.f18003d, ErrorCode.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zA && !this.f) {
                return -1L;
            }
            synchronized (this.f18002c) {
                this.f18002c.C.remove(Integer.valueOf(this.f18003d));
            }
            return -1L;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.f$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/TaskQueue$execute$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class h extends Task {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f18004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f18005b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Http2Connection f18006c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f18007d;
        final /* synthetic */ List e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z, String str2, boolean z2, Http2Connection http2Connection, int i, List list) {
            super(str2, z2);
            this.f18004a = str;
            this.f18005b = z;
            this.f18006c = http2Connection;
            this.f18007d = i;
            this.e = list;
        }

        @Override // okhttp3.internal.concurrent.Task
        public long a() {
            if (!this.f18006c.m.a(this.f18007d, this.e)) {
                return -1L;
            }
            try {
                this.f18006c.getA().a(this.f18007d, ErrorCode.CANCEL);
                synchronized (this.f18006c) {
                    this.f18006c.C.remove(Integer.valueOf(this.f18007d));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.f$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/TaskQueue$execute$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class i extends Task {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f18008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f18009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Http2Connection f18010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f18011d;
        final /* synthetic */ ErrorCode e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z, String str2, boolean z2, Http2Connection http2Connection, int i, ErrorCode errorCode) {
            super(str2, z2);
            this.f18008a = str;
            this.f18009b = z;
            this.f18010c = http2Connection;
            this.f18011d = i;
            this.e = errorCode;
        }

        @Override // okhttp3.internal.concurrent.Task
        public long a() {
            this.f18010c.m.a(this.f18011d, this.e);
            synchronized (this.f18010c) {
                this.f18010c.C.remove(Integer.valueOf(this.f18011d));
                v vVar = v.f17480a;
            }
            return -1L;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.f$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/TaskQueue$execute$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class j extends Task {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f18012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f18013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Http2Connection f18014c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, boolean z, String str2, boolean z2, Http2Connection http2Connection) {
            super(str2, z2);
            this.f18012a = str;
            this.f18013b = z;
            this.f18014c = http2Connection;
        }

        @Override // okhttp3.internal.concurrent.Task
        public long a() {
            this.f18014c.a(false, 2, 0);
            return -1L;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.f$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/TaskQueue$execute$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class k extends Task {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f18015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f18016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Http2Connection f18017c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f18018d;
        final /* synthetic */ ErrorCode e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z, String str2, boolean z2, Http2Connection http2Connection, int i, ErrorCode errorCode) {
            super(str2, z2);
            this.f18015a = str;
            this.f18016b = z;
            this.f18017c = http2Connection;
            this.f18018d = i;
            this.e = errorCode;
        }

        @Override // okhttp3.internal.concurrent.Task
        public long a() {
            try {
                this.f18017c.b(this.f18018d, this.e);
                return -1L;
            } catch (IOException e) {
                this.f18017c.a(e);
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.f$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/TaskQueue$execute$1", "Lokhttp3/internal/concurrent/Task;", "runOnce", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class l extends Task {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f18019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f18020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Http2Connection f18021c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f18022d;
        final /* synthetic */ long e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z, String str2, boolean z2, Http2Connection http2Connection, int i, long j) {
            super(str2, z2);
            this.f18019a = str;
            this.f18020b = z;
            this.f18021c = http2Connection;
            this.f18022d = i;
            this.e = j;
        }

        @Override // okhttp3.internal.concurrent.Task
        public long a() {
            try {
                this.f18021c.getA().a(this.f18022d, this.e);
                return -1L;
            } catch (IOException e) {
                this.f18021c.a(e);
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Settings getT() {
        return this.t;
    }

    public final void a(Settings settings) {
        kotlin.jvm.internal.j.d(settings, "<set-?>");
        this.u = settings;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Settings getU() {
        return this.u;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Http2Writer getA() {
        return this.A;
    }

    public final synchronized Http2Stream b(int i2) {
        return this.f17968d.get(Integer.valueOf(i2));
    }

    public final synchronized Http2Stream c(int i2) {
        Http2Stream http2StreamRemove;
        http2StreamRemove = this.f17968d.remove(Integer.valueOf(i2));
        notifyAll();
        return http2StreamRemove;
    }

    public final synchronized void a(long j2) {
        long j3 = this.v + j2;
        this.v = j3;
        long j4 = j3 - this.w;
        if (j4 >= this.t.b() / 2) {
            a(0, j4);
            this.w += j4;
        }
    }

    public final Http2Stream a(List<Header> list, boolean z) throws IOException {
        kotlin.jvm.internal.j.d(list, "requestHeaders");
        return b(0, list, z);
    }

    private final Http2Stream b(int i2, List<Header> list, boolean z) throws IOException {
        int i3;
        Http2Stream http2Stream;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.A) {
            synchronized (this) {
                if (this.g > 1073741823) {
                    a(ErrorCode.REFUSED_STREAM);
                }
                if (this.h) {
                    throw new ConnectionShutdownException();
                }
                i3 = this.g;
                this.g = i3 + 2;
                http2Stream = new Http2Stream(i3, this, z3, false, null);
                z2 = !z || this.x >= this.y || http2Stream.getF18037d() >= http2Stream.getE();
                if (http2Stream.k()) {
                    this.f17968d.put(Integer.valueOf(i3), http2Stream);
                }
                v vVar = v.f17480a;
            }
            if (i2 == 0) {
                this.A.a(z3, i3, list);
            } else {
                if (!(true ^ this.f17966b)) {
                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs".toString());
                }
                this.A.a(i2, i3, list);
            }
            v vVar2 = v.f17480a;
        }
        if (z2) {
            this.A.b();
        }
        return http2Stream;
    }

    public final void a(int i2, boolean z, List<Header> list) throws IOException {
        kotlin.jvm.internal.j.d(list, "alternating");
        this.A.a(z, i2, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r5 - r3), r8.A.c());
        r6 = r3;
        r8.x += r6;
        r4 = kotlin.v.f17480a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r9, boolean r10, okio.Buffer r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto Ld
            okhttp3.internal.g.j r12 = r8.A
            r12.a(r10, r9, r11, r0)
            return
        Ld:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L73
            monitor-enter(r8)
        L12:
            long r3 = r8.x     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            long r5 = r8.y     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 < 0) goto L37
            java.util.Map<java.lang.Integer, okhttp3.internal.g.i> r3 = r8.f17968d     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            boolean r3 = r3.containsKey(r4)     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            if (r3 == 0) goto L2d
            r3 = r8
            java.lang.Object r3 = (java.lang.Object) r3     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            r3.wait()     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            goto L12
        L2d:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            java.lang.Throwable r9 = (java.lang.Throwable) r9     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            throw r9     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
        L37:
            long r5 = r5 - r3
            long r3 = java.lang.Math.min(r12, r5)     // Catch: java.lang.Throwable -> L60
            int r4 = (int) r3     // Catch: java.lang.Throwable -> L60
            okhttp3.internal.g.j r3 = r8.A     // Catch: java.lang.Throwable -> L60
            int r3 = r3.getF18049c()     // Catch: java.lang.Throwable -> L60
            int r3 = java.lang.Math.min(r4, r3)     // Catch: java.lang.Throwable -> L60
            long r4 = r8.x     // Catch: java.lang.Throwable -> L60
            long r6 = (long) r3     // Catch: java.lang.Throwable -> L60
            long r4 = r4 + r6
            r8.x = r4     // Catch: java.lang.Throwable -> L60
            kotlin.v r4 = kotlin.v.f17480a     // Catch: java.lang.Throwable -> L60
            monitor-exit(r8)
            long r12 = r12 - r6
            okhttp3.internal.g.j r4 = r8.A
            if (r10 == 0) goto L5b
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto L5b
            r5 = 1
            goto L5c
        L5b:
            r5 = 0
        L5c:
            r4.a(r5, r9, r11, r3)
            goto Ld
        L60:
            r9 = move-exception
            goto L71
        L62:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L60
            r9.interrupt()     // Catch: java.lang.Throwable -> L60
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L60
            r9.<init>()     // Catch: java.lang.Throwable -> L60
            java.lang.Throwable r9 = (java.lang.Throwable) r9     // Catch: java.lang.Throwable -> L60
            throw r9     // Catch: java.lang.Throwable -> L60
        L71:
            monitor-exit(r8)
            throw r9
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.a(int, boolean, b.f, long):void");
    }

    public final void a(int i2, ErrorCode errorCode) {
        kotlin.jvm.internal.j.d(errorCode, "errorCode");
        TaskQueue taskQueue = this.j;
        String str = this.e + '[' + i2 + "] writeSynReset";
        taskQueue.a(new k(str, true, str, true, this, i2, errorCode), 0L);
    }

    public final void b(int i2, ErrorCode errorCode) throws IOException {
        kotlin.jvm.internal.j.d(errorCode, "statusCode");
        this.A.a(i2, errorCode);
    }

    public final void a(int i2, long j2) {
        TaskQueue taskQueue = this.j;
        String str = this.e + '[' + i2 + "] windowUpdate";
        taskQueue.a(new l(str, true, str, true, this, i2, j2), 0L);
    }

    public final void a(boolean z, int i2, int i3) {
        try {
            this.A.a(z, i2, i3);
        } catch (IOException e2) {
            a(e2);
        }
    }

    public final void k() throws IOException {
        this.A.b();
    }

    public final void a(ErrorCode errorCode) throws IOException {
        kotlin.jvm.internal.j.d(errorCode, "statusCode");
        synchronized (this.A) {
            synchronized (this) {
                if (this.h) {
                    return;
                }
                this.h = true;
                int i2 = this.f;
                v vVar = v.f17480a;
                this.A.a(i2, errorCode, okhttp3.internal.b.f17781a);
                v vVar2 = v.f17480a;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a(ErrorCode.NO_ERROR, ErrorCode.CANCEL, (IOException) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(IOException iOException) {
        a(ErrorCode.PROTOCOL_ERROR, ErrorCode.PROTOCOL_ERROR, iOException);
    }

    public static /* synthetic */ void a(Http2Connection http2Connection, boolean z, TaskRunner taskRunner, int i2, Object obj) throws IOException {
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            taskRunner = TaskRunner.f17837a;
        }
        http2Connection.a(z, taskRunner);
    }

    public final void a(boolean z, TaskRunner taskRunner) throws IOException {
        kotlin.jvm.internal.j.d(taskRunner, "taskRunner");
        if (z) {
            this.A.a();
            this.A.b(this.t);
            if (this.t.b() != 65535) {
                this.A.a(0, r9 - 65535);
            }
        }
        TaskQueue taskQueueB = taskRunner.b();
        String str = this.e;
        taskQueueB.a(new TaskQueue.a(this.B, str, true, str, true), 0L);
    }

    public final synchronized boolean b(long j2) {
        if (this.h) {
            return false;
        }
        if (this.q < this.p) {
            if (j2 >= this.s) {
                return false;
            }
        }
        return true;
    }

    public final void l() {
        synchronized (this) {
            long j2 = this.q;
            long j3 = this.p;
            if (j2 < j3) {
                return;
            }
            this.p = j3 + 1;
            this.s = System.nanoTime() + ((long) 1000000000);
            v vVar = v.f17480a;
            TaskQueue taskQueue = this.j;
            String str = this.e + " ping";
            taskQueue.a(new j(str, true, str, true, this), 0L);
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.f$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u00107\u001a\u000208J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001eJ.\u0010)\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\b\b\u0002\u00109\u001a\u00020\f2\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u0010#\u001a\u00020$H\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u000200X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106¨\u0006:"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$Builder;", BuildConfig.FLAVOR, "client", BuildConfig.FLAVOR, "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "(ZLokhttp3/internal/concurrent/TaskRunner;)V", "getClient$okhttp", "()Z", "setClient$okhttp", "(Z)V", "connectionName", BuildConfig.FLAVOR, "getConnectionName$okhttp", "()Ljava/lang/String;", "setConnectionName$okhttp", "(Ljava/lang/String;)V", "listener", "Lokhttp3/internal/http2/Http2Connection$Listener;", "getListener$okhttp", "()Lokhttp3/internal/http2/Http2Connection$Listener;", "setListener$okhttp", "(Lokhttp3/internal/http2/Http2Connection$Listener;)V", "pingIntervalMillis", BuildConfig.FLAVOR, "getPingIntervalMillis$okhttp", "()I", "setPingIntervalMillis$okhttp", "(I)V", "pushObserver", "Lokhttp3/internal/http2/PushObserver;", "getPushObserver$okhttp", "()Lokhttp3/internal/http2/PushObserver;", "setPushObserver$okhttp", "(Lokhttp3/internal/http2/PushObserver;)V", "sink", "Lokio/BufferedSink;", "getSink$okhttp", "()Lokio/BufferedSink;", "setSink$okhttp", "(Lokio/BufferedSink;)V", "socket", "Ljava/net/Socket;", "getSocket$okhttp", "()Ljava/net/Socket;", "setSocket$okhttp", "(Ljava/net/Socket;)V", "source", "Lokio/BufferedSource;", "getSource$okhttp", "()Lokio/BufferedSource;", "setSource$okhttp", "(Lokio/BufferedSource;)V", "getTaskRunner$okhttp", "()Lokhttp3/internal/concurrent/TaskRunner;", "build", "Lokhttp3/internal/http2/Http2Connection;", "peerName", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Socket f17972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f17973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public BufferedSource f17974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public BufferedSink f17975d;
        private d e;
        private PushObserver f;
        private int g;
        private boolean h;
        private final TaskRunner i;

        public b(boolean z, TaskRunner taskRunner) {
            kotlin.jvm.internal.j.d(taskRunner, "taskRunner");
            this.h = z;
            this.i = taskRunner;
            this.e = d.f17976b;
            this.f = PushObserver.f18058a;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getH() {
            return this.h;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final TaskRunner getI() {
            return this.i;
        }

        public final Socket a() {
            Socket socket = this.f17972a;
            if (socket == null) {
                kotlin.jvm.internal.j.b("socket");
            }
            return socket;
        }

        public final String b() {
            String str = this.f17973b;
            if (str == null) {
                kotlin.jvm.internal.j.b("connectionName");
            }
            return str;
        }

        public final BufferedSource c() {
            BufferedSource bufferedSource = this.f17974c;
            if (bufferedSource == null) {
                kotlin.jvm.internal.j.b("source");
            }
            return bufferedSource;
        }

        public final BufferedSink d() {
            BufferedSink bufferedSink = this.f17975d;
            if (bufferedSink == null) {
                kotlin.jvm.internal.j.b("sink");
            }
            return bufferedSink;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final d getE() {
            return this.e;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final PushObserver getF() {
            return this.f;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getG() {
            return this.g;
        }

        public final b a(Socket socket, String str, BufferedSource bufferedSource, BufferedSink bufferedSink) throws IOException {
            String str2;
            kotlin.jvm.internal.j.d(socket, "socket");
            kotlin.jvm.internal.j.d(str, "peerName");
            kotlin.jvm.internal.j.d(bufferedSource, "source");
            kotlin.jvm.internal.j.d(bufferedSink, "sink");
            b bVar = this;
            bVar.f17972a = socket;
            if (bVar.h) {
                str2 = okhttp3.internal.b.g + ' ' + str;
            } else {
                str2 = "MockWebServer " + str;
            }
            bVar.f17973b = str2;
            bVar.f17974c = bufferedSource;
            bVar.f17975d = bufferedSink;
            return bVar;
        }

        public final b a(d dVar) {
            kotlin.jvm.internal.j.d(dVar, "listener");
            b bVar = this;
            bVar.e = dVar;
            return bVar;
        }

        public final b a(int i) {
            b bVar = this;
            bVar.g = i;
            return bVar;
        }

        public final Http2Connection h() {
            return new Http2Connection(this);
        }
    }

    public final void a(int i2, List<Header> list) {
        kotlin.jvm.internal.j.d(list, "requestHeaders");
        synchronized (this) {
            if (this.C.contains(Integer.valueOf(i2))) {
                a(i2, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.C.add(Integer.valueOf(i2));
            TaskQueue taskQueue = this.k;
            String str = this.e + '[' + i2 + "] onRequest";
            taskQueue.a(new h(str, true, str, true, this, i2, list), 0L);
        }
    }

    public final void a(int i2, List<Header> list, boolean z) {
        kotlin.jvm.internal.j.d(list, "requestHeaders");
        TaskQueue taskQueue = this.k;
        String str = this.e + '[' + i2 + "] onHeaders";
        taskQueue.a(new g(str, true, str, true, this, i2, list, z), 0L);
    }

    public final void a(int i2, BufferedSource bufferedSource, int i3, boolean z) throws IOException {
        kotlin.jvm.internal.j.d(bufferedSource, "source");
        Buffer buffer = new Buffer();
        long j2 = i3;
        bufferedSource.b(j2);
        bufferedSource.a(buffer, j2);
        TaskQueue taskQueue = this.k;
        String str = this.e + '[' + i2 + "] onData";
        taskQueue.a(new f(str, true, str, true, this, i2, buffer, i3, z), 0L);
    }

    public final void c(int i2, ErrorCode errorCode) {
        kotlin.jvm.internal.j.d(errorCode, "errorCode");
        TaskQueue taskQueue = this.k;
        String str = this.e + '[' + i2 + "] onReset";
        taskQueue.a(new i(str, true, str, true, this, i2, errorCode), 0L);
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.f$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\r"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$Listener;", BuildConfig.FLAVOR, "()V", "onSettings", BuildConfig.FLAVOR, "connection", "Lokhttp3/internal/http2/Http2Connection;", "settings", "Lokhttp3/internal/http2/Settings;", "onStream", "stream", "Lokhttp3/internal/http2/Http2Stream;", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static abstract class d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f17977c = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f17976b = new b();

        public void a(Http2Connection http2Connection, Settings settings) {
            kotlin.jvm.internal.j.d(http2Connection, "connection");
            kotlin.jvm.internal.j.d(settings, "settings");
        }

        public abstract void a(Http2Stream http2Stream) throws IOException;

        /* JADX INFO: renamed from: okhttp3.internal.g.f$d$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$Listener$Companion;", BuildConfig.FLAVOR, "()V", "REFUSE_INCOMING_STREAMS", "Lokhttp3/internal/http2/Http2Connection$Listener;", "okhttp"}, k = 1, mv = {1, 4, 0})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
                this();
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.g.f$d$b */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"okhttp3/internal/http2/Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1", "Lokhttp3/internal/http2/Http2Connection$Listener;", "onStream", BuildConfig.FLAVOR, "stream", "Lokhttp3/internal/http2/Http2Stream;", "okhttp"}, k = 1, mv = {1, 4, 0})
        public static final class b extends d {
            b() {
            }

            @Override // okhttp3.internal.http2.Http2Connection.d
            public void a(Http2Stream http2Stream) throws IOException {
                kotlin.jvm.internal.j.d(http2Stream, "stream");
                http2Stream.a(ErrorCode.REFUSED_STREAM, (IOException) null);
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.f$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lokhttp3/internal/http2/Http2Connection$Companion;", BuildConfig.FLAVOR, "()V", "AWAIT_PING", BuildConfig.FLAVOR, "DEFAULT_SETTINGS", "Lokhttp3/internal/http2/Settings;", "getDEFAULT_SETTINGS", "()Lokhttp3/internal/http2/Settings;", "DEGRADED_PING", "DEGRADED_PONG_TIMEOUT_NS", "INTERVAL_PING", "OKHTTP_CLIENT_WINDOW_SIZE", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final Settings a() {
            return Http2Connection.D;
        }
    }

    static {
        Settings settings = new Settings();
        settings.a(7, 65535);
        settings.a(5, 16384);
        D = settings;
    }

    public final void a(ErrorCode errorCode, ErrorCode errorCode2, IOException iOException) {
        int i2;
        kotlin.jvm.internal.j.d(errorCode, "connectionCode");
        kotlin.jvm.internal.j.d(errorCode2, "streamCode");
        if (!okhttp3.internal.b.f || !Thread.holdsLock(this)) {
            try {
                a(errorCode);
            } catch (IOException unused) {
            }
            Http2Stream[] http2StreamArr = (Http2Stream[]) null;
            synchronized (this) {
                if (!this.f17968d.isEmpty()) {
                    Object[] array = this.f17968d.values().toArray(new Http2Stream[0]);
                    if (array != null) {
                        http2StreamArr = (Http2Stream[]) array;
                        this.f17968d.clear();
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                }
                v vVar = v.f17480a;
            }
            if (http2StreamArr != null) {
                for (Http2Stream http2Stream : http2StreamArr) {
                    try {
                        http2Stream.a(errorCode2, iOException);
                    } catch (IOException unused2) {
                    }
                }
            }
            try {
                this.A.close();
            } catch (IOException unused3) {
            }
            try {
                this.z.close();
            } catch (IOException unused4) {
            }
            this.j.f();
            this.k.f();
            this.l.f();
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.jvm.internal.j.b(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }
}
