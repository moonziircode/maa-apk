package okhttp3;

import com.karumi.dexter.BuildConfig;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.text.Charsets;
import okio.Buffer;
import okio.BufferedSource;

/* JADX INFO: renamed from: okhttp3.ae, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u0000 !2\u00020\u0001:\u0002 !B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\u0004J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J@\u0010\u0010\u001a\u0002H\u0011\"\b\b\u0000\u0010\u0011*\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002H\u00110\u00142\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u0002H\u0011\u0012\u0004\u0012\u00020\u00170\u0014H\u0082\b¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u001aH&J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J\b\u0010\u001d\u001a\u00020\u0015H&J\u0006\u0010\u001e\u001a\u00020\u001fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lokhttp3/ResponseBody;", "Ljava/io/Closeable;", "()V", "reader", "Ljava/io/Reader;", "byteStream", "Ljava/io/InputStream;", "byteString", "Lokio/ByteString;", "bytes", BuildConfig.FLAVOR, "charStream", "charset", "Ljava/nio/charset/Charset;", "close", BuildConfig.FLAVOR, "consumeSource", "T", BuildConfig.FLAVOR, "consumer", "Lkotlin/Function1;", "Lokio/BufferedSource;", "sizeMapper", BuildConfig.FLAVOR, "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "contentLength", BuildConfig.FLAVOR, "contentType", "Lokhttp3/MediaType;", "source", "string", BuildConfig.FLAVOR, "BomAwareReader", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public abstract class ResponseBody implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17718a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Reader f17719b;

    public static final ResponseBody a(MediaType mediaType, long j, BufferedSource bufferedSource) {
        return f17718a.a(mediaType, j, bufferedSource);
    }

    /* JADX INFO: renamed from: a */
    public abstract MediaType getF17725c();

    /* JADX INFO: renamed from: b */
    public abstract long getF17726d();

    /* JADX INFO: renamed from: c */
    public abstract BufferedSource getF17724b();

    public final InputStream e() {
        return getF17724b().i();
    }

    public final Reader f() {
        Reader reader = this.f17719b;
        if (reader != null) {
            return reader;
        }
        a aVar = new a(getF17724b(), d());
        this.f17719b = aVar;
        return aVar;
    }

    public final String g() throws IOException {
        BufferedSource f17724b = getF17724b();
        Throwable th = (Throwable) null;
        try {
            BufferedSource bufferedSource = f17724b;
            String strA = bufferedSource.a(okhttp3.internal.b.a(bufferedSource, d()));
            kotlin.io.b.a(f17724b, th);
            return strA;
        } finally {
        }
    }

    private final Charset d() {
        Charset charsetA;
        MediaType f17725c = getF17725c();
        return (f17725c == null || (charsetA = f17725c.a(Charsets.f17438a)) == null) ? Charsets.f17438a : charsetA;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        okhttp3.internal.b.a((Closeable) getF17724b());
    }

    /* JADX INFO: renamed from: okhttp3.ae$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lokhttp3/ResponseBody$BomAwareReader;", "Ljava/io/Reader;", "source", "Lokio/BufferedSource;", "charset", "Ljava/nio/charset/Charset;", "(Lokio/BufferedSource;Ljava/nio/charset/Charset;)V", "closed", BuildConfig.FLAVOR, "delegate", "close", BuildConfig.FLAVOR, "read", BuildConfig.FLAVOR, "cbuf", BuildConfig.FLAVOR, "off", "len", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a extends Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f17720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Reader f17721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final BufferedSource f17722c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Charset f17723d;

        public a(BufferedSource bufferedSource, Charset charset) {
            kotlin.jvm.internal.j.d(bufferedSource, "source");
            kotlin.jvm.internal.j.d(charset, "charset");
            this.f17722c = bufferedSource;
            this.f17723d = charset;
        }

        @Override // java.io.Reader
        public int read(char[] cbuf, int off, int len) throws IOException {
            kotlin.jvm.internal.j.d(cbuf, "cbuf");
            if (this.f17720a) {
                throw new IOException("Stream closed");
            }
            InputStreamReader inputStreamReader = this.f17721b;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.f17722c.i(), okhttp3.internal.b.a(this.f17722c, this.f17723d));
                this.f17721b = inputStreamReader;
            }
            return inputStreamReader.read(cbuf, off, len);
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f17720a = true;
            Reader reader = this.f17721b;
            if (reader != null) {
                reader.close();
            } else {
                this.f17722c.close();
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.ae$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\"\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000bH\u0007J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\fH\u0007J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\rH\u0007J'\u0010\u000e\u001a\u00020\u0004*\u00020\u000b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\b\u0003J\u001d\u0010\u000f\u001a\u00020\u0004*\u00020\b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003J\u001d\u0010\u000f\u001a\u00020\u0004*\u00020\f2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003J\u001d\u0010\u000f\u001a\u00020\u0004*\u00020\r2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003¨\u0006\u0010"}, d2 = {"Lokhttp3/ResponseBody$Companion;", BuildConfig.FLAVOR, "()V", "create", "Lokhttp3/ResponseBody;", "contentType", "Lokhttp3/MediaType;", "content", BuildConfig.FLAVOR, "contentLength", BuildConfig.FLAVOR, "Lokio/BufferedSource;", BuildConfig.FLAVOR, "Lokio/ByteString;", "asResponseBody", "toResponseBody", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public static /* synthetic */ ResponseBody a(b bVar, byte[] bArr, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = (MediaType) null;
            }
            return bVar.a(bArr, mediaType);
        }

        public final ResponseBody a(byte[] bArr, MediaType mediaType) {
            kotlin.jvm.internal.j.d(bArr, "$this$toResponseBody");
            return a(new Buffer().c(bArr), mediaType, bArr.length);
        }

        /* JADX INFO: renamed from: okhttp3.ae$b$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"okhttp3/ResponseBody$Companion$asResponseBody$1", "Lokhttp3/ResponseBody;", "contentLength", BuildConfig.FLAVOR, "contentType", "Lokhttp3/MediaType;", "source", "Lokio/BufferedSource;", "okhttp"}, k = 1, mv = {1, 4, 0})
        public static final class a extends ResponseBody {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ BufferedSource f17724b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ MediaType f17725c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f17726d;

            a(BufferedSource bufferedSource, MediaType mediaType, long j) {
                this.f17724b = bufferedSource;
                this.f17725c = mediaType;
                this.f17726d = j;
            }

            @Override // okhttp3.ResponseBody
            /* JADX INFO: renamed from: a, reason: from getter */
            public MediaType getF17725c() {
                return this.f17725c;
            }

            @Override // okhttp3.ResponseBody
            /* JADX INFO: renamed from: b, reason: from getter */
            public long getF17726d() {
                return this.f17726d;
            }

            @Override // okhttp3.ResponseBody
            /* JADX INFO: renamed from: c, reason: from getter */
            public BufferedSource getF17724b() {
                return this.f17724b;
            }
        }

        public final ResponseBody a(BufferedSource bufferedSource, MediaType mediaType, long j) {
            kotlin.jvm.internal.j.d(bufferedSource, "$this$asResponseBody");
            return new a(bufferedSource, mediaType, j);
        }

        public final ResponseBody a(MediaType mediaType, long j, BufferedSource bufferedSource) {
            kotlin.jvm.internal.j.d(bufferedSource, "content");
            return a(bufferedSource, mediaType, j);
        }
    }
}
