package okhttp3;

import com.karumi.dexter.BuildConfig;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.text.Charsets;
import okio.BufferedSink;
import okio.ByteString;
import okio.Source;

/* JADX INFO: renamed from: okhttp3.ac, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000f"}, d2 = {"Lokhttp3/RequestBody;", BuildConfig.FLAVOR, "()V", "contentLength", BuildConfig.FLAVOR, "contentType", "Lokhttp3/MediaType;", "isDuplex", BuildConfig.FLAVOR, "isOneShot", "writeTo", BuildConfig.FLAVOR, "sink", "Lokio/BufferedSink;", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public abstract class RequestBody {
    public static final a g = new a(null);

    public static final RequestBody a(MediaType mediaType, ByteString byteString) {
        return g.a(mediaType, byteString);
    }

    public static final RequestBody a(MediaType mediaType, byte[] bArr) {
        return a.a(g, mediaType, bArr, 0, 0, 12, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    public abstract MediaType getF17707b();

    public abstract void a(BufferedSink bufferedSink) throws IOException;

    public long b() throws IOException {
        return -1L;
    }

    public boolean d() {
        return false;
    }

    public boolean e() {
        return false;
    }

    /* JADX INFO: renamed from: okhttp3.ac$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J.\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u000eH\u0007J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u000fH\u0007J\u001d\u0010\u0010\u001a\u00020\u0004*\u00020\b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003J1\u0010\u0011\u001a\u00020\u0004*\u00020\n2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0002\b\u0003J\u001d\u0010\u0011\u001a\u00020\u0004*\u00020\u000e2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003J\u001d\u0010\u0011\u001a\u00020\u0004*\u00020\u000f2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\b\u0003¨\u0006\u0012"}, d2 = {"Lokhttp3/RequestBody$Companion;", BuildConfig.FLAVOR, "()V", "create", "Lokhttp3/RequestBody;", "contentType", "Lokhttp3/MediaType;", "file", "Ljava/io/File;", "content", BuildConfig.FLAVOR, "offset", BuildConfig.FLAVOR, "byteCount", BuildConfig.FLAVOR, "Lokio/ByteString;", "asRequestBody", "toRequestBody", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public static /* synthetic */ RequestBody a(a aVar, String str, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = (MediaType) null;
            }
            return aVar.a(str, mediaType);
        }

        public final RequestBody a(String str, MediaType mediaType) {
            kotlin.jvm.internal.j.d(str, "$this$toRequestBody");
            Charset charsetA = Charsets.f17438a;
            if (mediaType != null && (charsetA = MediaType.a(mediaType, null, 1, null)) == null) {
                charsetA = Charsets.f17438a;
                mediaType = MediaType.f18182a.b(mediaType + "; charset=utf-8");
            }
            byte[] bytes = str.getBytes(charsetA);
            kotlin.jvm.internal.j.b(bytes, "(this as java.lang.String).getBytes(charset)");
            return a(bytes, mediaType, 0, bytes.length);
        }

        /* JADX INFO: renamed from: okhttp3.ac$a$b */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"okhttp3/RequestBody$Companion$toRequestBody$1", "Lokhttp3/RequestBody;", "contentLength", BuildConfig.FLAVOR, "contentType", "Lokhttp3/MediaType;", "writeTo", BuildConfig.FLAVOR, "sink", "Lokio/BufferedSink;", "okhttp"}, k = 1, mv = {1, 4, 0})
        public static final class b extends RequestBody {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ByteString f17704a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MediaType f17705b;

            b(ByteString byteString, MediaType mediaType) {
                this.f17704a = byteString;
                this.f17705b = mediaType;
            }

            @Override // okhttp3.RequestBody
            /* JADX INFO: renamed from: a, reason: from getter */
            public MediaType getF17707b() {
                return this.f17705b;
            }

            @Override // okhttp3.RequestBody
            public long b() {
                return this.f17704a.j();
            }

            @Override // okhttp3.RequestBody
            public void a(BufferedSink bufferedSink) throws IOException {
                kotlin.jvm.internal.j.d(bufferedSink, "sink");
                bufferedSink.b(this.f17704a);
            }
        }

        public final RequestBody a(ByteString byteString, MediaType mediaType) {
            kotlin.jvm.internal.j.d(byteString, "$this$toRequestBody");
            return new b(byteString, mediaType);
        }

        public static /* synthetic */ RequestBody a(a aVar, byte[] bArr, MediaType mediaType, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                mediaType = (MediaType) null;
            }
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = bArr.length;
            }
            return aVar.a(bArr, mediaType, i, i2);
        }

        /* JADX INFO: renamed from: okhttp3.ac$a$c */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"okhttp3/RequestBody$Companion$toRequestBody$2", "Lokhttp3/RequestBody;", "contentLength", BuildConfig.FLAVOR, "contentType", "Lokhttp3/MediaType;", "writeTo", BuildConfig.FLAVOR, "sink", "Lokio/BufferedSink;", "okhttp"}, k = 1, mv = {1, 4, 0})
        public static final class c extends RequestBody {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ byte[] f17706a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MediaType f17707b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f17708c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f17709d;

            c(byte[] bArr, MediaType mediaType, int i, int i2) {
                this.f17706a = bArr;
                this.f17707b = mediaType;
                this.f17708c = i;
                this.f17709d = i2;
            }

            @Override // okhttp3.RequestBody
            /* JADX INFO: renamed from: a, reason: from getter */
            public MediaType getF17707b() {
                return this.f17707b;
            }

            @Override // okhttp3.RequestBody
            public long b() {
                return this.f17708c;
            }

            @Override // okhttp3.RequestBody
            public void a(BufferedSink bufferedSink) throws IOException {
                kotlin.jvm.internal.j.d(bufferedSink, "sink");
                bufferedSink.c(this.f17706a, this.f17709d, this.f17708c);
            }
        }

        public final RequestBody a(byte[] bArr, MediaType mediaType, int i, int i2) {
            kotlin.jvm.internal.j.d(bArr, "$this$toRequestBody");
            okhttp3.internal.b.a(bArr.length, i, i2);
            return new c(bArr, mediaType, i2, i);
        }

        /* JADX INFO: renamed from: okhttp3.ac$a$a, reason: collision with other inner class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"okhttp3/RequestBody$Companion$asRequestBody$1", "Lokhttp3/RequestBody;", "contentLength", BuildConfig.FLAVOR, "contentType", "Lokhttp3/MediaType;", "writeTo", BuildConfig.FLAVOR, "sink", "Lokio/BufferedSink;", "okhttp"}, k = 1, mv = {1, 4, 0})
        public static final class C0270a extends RequestBody {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ File f17702a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MediaType f17703b;

            C0270a(File file, MediaType mediaType) {
                this.f17702a = file;
                this.f17703b = mediaType;
            }

            @Override // okhttp3.RequestBody
            /* JADX INFO: renamed from: a, reason: from getter */
            public MediaType getF17707b() {
                return this.f17703b;
            }

            @Override // okhttp3.RequestBody
            public long b() {
                return this.f17702a.length();
            }

            @Override // okhttp3.RequestBody
            public void a(BufferedSink bufferedSink) throws FileNotFoundException {
                kotlin.jvm.internal.j.d(bufferedSink, "sink");
                Source sourceB = okio.p.b(this.f17702a);
                Throwable th = (Throwable) null;
                try {
                    bufferedSink.a(sourceB);
                    kotlin.io.b.a(sourceB, th);
                } finally {
                }
            }
        }

        public final RequestBody a(File file, MediaType mediaType) {
            kotlin.jvm.internal.j.d(file, "$this$asRequestBody");
            return new C0270a(file, mediaType);
        }

        public final RequestBody a(MediaType mediaType, ByteString byteString) {
            kotlin.jvm.internal.j.d(byteString, "content");
            return a(byteString, mediaType);
        }

        public static /* synthetic */ RequestBody a(a aVar, MediaType mediaType, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                i = 0;
            }
            if ((i3 & 8) != 0) {
                i2 = bArr.length;
            }
            return aVar.a(mediaType, bArr, i, i2);
        }

        public final RequestBody a(MediaType mediaType, byte[] bArr, int i, int i2) {
            kotlin.jvm.internal.j.d(bArr, "content");
            return a(bArr, mediaType, i, i2);
        }

        public final RequestBody a(MediaType mediaType, File file) {
            kotlin.jvm.internal.j.d(file, "file");
            return a(file, mediaType);
        }
    }
}
