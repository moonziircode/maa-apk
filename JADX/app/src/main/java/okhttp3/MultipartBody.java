package okhttp3;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import okhttp3.Headers;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;

/* JADX INFO: renamed from: okhttp3.y, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0003\"#$B%\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\r\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\b\u0015J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0012J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\b\u0018J\r\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0002\b\u0019J\r\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\b\u001aJ\u001a\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0014¨\u0006%"}, d2 = {"Lokhttp3/MultipartBody;", "Lokhttp3/RequestBody;", "boundaryByteString", "Lokio/ByteString;", "type", "Lokhttp3/MediaType;", "parts", BuildConfig.FLAVOR, "Lokhttp3/MultipartBody$Part;", "(Lokio/ByteString;Lokhttp3/MediaType;Ljava/util/List;)V", "boundary", BuildConfig.FLAVOR, "()Ljava/lang/String;", "contentLength", BuildConfig.FLAVOR, "contentType", "()Ljava/util/List;", "size", BuildConfig.FLAVOR, "()I", "()Lokhttp3/MediaType;", "-deprecated_boundary", "part", "index", "-deprecated_parts", "-deprecated_size", "-deprecated_type", "writeOrCountBytes", "sink", "Lokio/BufferedSink;", "countBytes", BuildConfig.FLAVOR, "writeTo", BuildConfig.FLAVOR, "Builder", "Companion", "Part", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class MultipartBody extends RequestBody {
    private static final byte[] o;
    private final MediaType h;
    private long i;
    private final ByteString j;
    private final MediaType k;
    private final List<c> l;
    public static final b f = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MediaType f18186a = MediaType.f18182a.a("multipart/mixed");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MediaType f18187b = MediaType.f18182a.a("multipart/alternative");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final MediaType f18188c = MediaType.f18182a.a("multipart/digest");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final MediaType f18189d = MediaType.f18182a.a("multipart/parallel");
    public static final MediaType e = MediaType.f18182a.a("multipart/form-data");
    private static final byte[] m = {(byte) 58, (byte) 32};
    private static final byte[] n = {(byte) 13, (byte) 10};

    public MultipartBody(ByteString byteString, MediaType mediaType, List<c> list) {
        kotlin.jvm.internal.j.d(byteString, "boundaryByteString");
        kotlin.jvm.internal.j.d(mediaType, "type");
        kotlin.jvm.internal.j.d(list, "parts");
        this.j = byteString;
        this.k = mediaType;
        this.l = list;
        this.h = MediaType.f18182a.a(mediaType + "; boundary=" + c());
        this.i = -1L;
    }

    public final String c() {
        return this.j.c();
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: a, reason: from getter */
    public MediaType getH() {
        return this.h;
    }

    @Override // okhttp3.RequestBody
    public long b() throws IOException {
        long j = this.i;
        if (j != -1) {
            return j;
        }
        long jA = a((BufferedSink) null, true);
        this.i = jA;
        return jA;
    }

    @Override // okhttp3.RequestBody
    public void a(BufferedSink bufferedSink) throws IOException {
        kotlin.jvm.internal.j.d(bufferedSink, "sink");
        a(bufferedSink, false);
    }

    private final long a(BufferedSink bufferedSink, boolean z) throws IOException {
        Buffer buffer = (Buffer) null;
        if (z) {
            buffer = new Buffer();
            bufferedSink = buffer;
        }
        int size = this.l.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            c cVar = this.l.get(i);
            Headers f18194b = cVar.getF18194b();
            RequestBody f18195c = cVar.getF18195c();
            kotlin.jvm.internal.j.a(bufferedSink);
            bufferedSink.c(o);
            bufferedSink.b(this.j);
            bufferedSink.c(n);
            if (f18194b != null) {
                int iA = f18194b.a();
                for (int i2 = 0; i2 < iA; i2++) {
                    bufferedSink.b(f18194b.a(i2)).c(m).b(f18194b.b(i2)).c(n);
                }
            }
            MediaType h = f18195c.getH();
            if (h != null) {
                bufferedSink.b("Content-Type: ").b(h.getF18183b()).c(n);
            }
            long jB = f18195c.b();
            if (jB != -1) {
                bufferedSink.b("Content-Length: ").k(jB).c(n);
            } else if (z) {
                kotlin.jvm.internal.j.a(buffer);
                buffer.w();
                return -1L;
            }
            byte[] bArr = n;
            bufferedSink.c(bArr);
            if (z) {
                j += jB;
            } else {
                f18195c.a(bufferedSink);
            }
            bufferedSink.c(bArr);
        }
        kotlin.jvm.internal.j.a(bufferedSink);
        byte[] bArr2 = o;
        bufferedSink.c(bArr2);
        bufferedSink.b(this.j);
        bufferedSink.c(bArr2);
        bufferedSink.c(n);
        if (!z) {
            return j;
        }
        kotlin.jvm.internal.j.a(buffer);
        long f3405b = j + buffer.getF3405b();
        buffer.w();
        return f3405b;
    }

    /* JADX INFO: renamed from: okhttp3.y$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0019\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\r\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\b\tJ\u000f\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b\nR\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\b¨\u0006\f"}, d2 = {"Lokhttp3/MultipartBody$Part;", BuildConfig.FLAVOR, "headers", "Lokhttp3/Headers;", "body", "Lokhttp3/RequestBody;", "(Lokhttp3/Headers;Lokhttp3/RequestBody;)V", "()Lokhttp3/RequestBody;", "()Lokhttp3/Headers;", "-deprecated_body", "-deprecated_headers", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f18193a = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Headers f18194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final RequestBody f18195c;

        private c(Headers headers, RequestBody requestBody) {
            this.f18194b = headers;
            this.f18195c = requestBody;
        }

        public /* synthetic */ c(Headers headers, RequestBody requestBody, kotlin.jvm.internal.g gVar) {
            this(headers, requestBody);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Headers getF18194b() {
            return this.f18194b;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final RequestBody getF18195c() {
            return this.f18195c;
        }

        /* JADX INFO: renamed from: okhttp3.y$c$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0007J\"\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\u000e"}, d2 = {"Lokhttp3/MultipartBody$Part$Companion;", BuildConfig.FLAVOR, "()V", "create", "Lokhttp3/MultipartBody$Part;", "headers", "Lokhttp3/Headers;", "body", "Lokhttp3/RequestBody;", "createFormData", "name", BuildConfig.FLAVOR, "value", "filename", "okhttp"}, k = 1, mv = {1, 4, 0})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
                this();
            }

            public final c a(Headers headers, RequestBody requestBody) {
                kotlin.jvm.internal.j.d(requestBody, "body");
                kotlin.jvm.internal.g gVar = null;
                if (!((headers != null ? headers.a("Content-Type") : null) == null)) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
                }
                if (!((headers != null ? headers.a("Content-Length") : null) == null)) {
                    throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
                }
                return new c(headers, requestBody, gVar);
            }

            public final c a(String str, String str2) {
                kotlin.jvm.internal.j.d(str, "name");
                kotlin.jvm.internal.j.d(str2, "value");
                return a(str, null, RequestBody.a.a(RequestBody.g, str2, null, 1, null));
            }

            public final c a(String str, String str2, RequestBody requestBody) {
                kotlin.jvm.internal.j.d(str, "name");
                kotlin.jvm.internal.j.d(requestBody, "body");
                StringBuilder sb = new StringBuilder();
                sb.append("form-data; name=");
                MultipartBody.f.a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    MultipartBody.f.a(sb, str2);
                }
                String string = sb.toString();
                kotlin.jvm.internal.j.b(string, "StringBuilder().apply(builderAction).toString()");
                return a(new Headers.a().b("Content-Disposition", string).b(), requestBody);
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.y$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003J \u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lokhttp3/MultipartBody$Builder;", BuildConfig.FLAVOR, "boundary", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "Lokio/ByteString;", "parts", BuildConfig.FLAVOR, "Lokhttp3/MultipartBody$Part;", "type", "Lokhttp3/MediaType;", "addFormDataPart", "name", "value", "filename", "body", "Lokhttp3/RequestBody;", "addPart", "headers", "Lokhttp3/Headers;", "part", "build", "Lokhttp3/MultipartBody;", "setType", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteString f18190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MediaType f18191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<c> f18192c;

        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public a(String str) {
            kotlin.jvm.internal.j.d(str, "boundary");
            this.f18190a = ByteString.f3409b.a(str);
            this.f18191b = MultipartBody.f18186a;
            this.f18192c = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i, kotlin.jvm.internal.g gVar) {
            if ((i & 1) != 0) {
                str = UUID.randomUUID().toString();
                kotlin.jvm.internal.j.b(str, "UUID.randomUUID().toString()");
            }
            this(str);
        }

        public final a a(MediaType mediaType) {
            kotlin.jvm.internal.j.d(mediaType, "type");
            a aVar = this;
            if (!kotlin.jvm.internal.j.a((Object) mediaType.getF18184c(), (Object) "multipart")) {
                throw new IllegalArgumentException(("multipart != " + mediaType).toString());
            }
            aVar.f18191b = mediaType;
            return aVar;
        }

        public final a a(Headers headers, RequestBody requestBody) {
            kotlin.jvm.internal.j.d(requestBody, "body");
            a aVar = this;
            aVar.a(c.f18193a.a(headers, requestBody));
            return aVar;
        }

        public final a a(String str, String str2) {
            kotlin.jvm.internal.j.d(str, "name");
            kotlin.jvm.internal.j.d(str2, "value");
            a aVar = this;
            aVar.a(c.f18193a.a(str, str2));
            return aVar;
        }

        public final a a(String str, String str2, RequestBody requestBody) {
            kotlin.jvm.internal.j.d(str, "name");
            kotlin.jvm.internal.j.d(requestBody, "body");
            a aVar = this;
            aVar.a(c.f18193a.a(str, str2, requestBody));
            return aVar;
        }

        public final a a(c cVar) {
            kotlin.jvm.internal.j.d(cVar, "part");
            a aVar = this;
            aVar.f18192c.add(cVar);
            return aVar;
        }

        public final MultipartBody a() {
            if (!(!this.f18192c.isEmpty())) {
                throw new IllegalStateException("Multipart body must have at least one part.".toString());
            }
            return new MultipartBody(this.f18190a, this.f18191b, okhttp3.internal.b.b(this.f18192c));
        }
    }

    /* JADX INFO: renamed from: okhttp3.y$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\r\u001a\u00020\u000e*\u00060\u000fj\u0002`\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lokhttp3/MultipartBody$Companion;", BuildConfig.FLAVOR, "()V", "ALTERNATIVE", "Lokhttp3/MediaType;", "COLONSPACE", BuildConfig.FLAVOR, "CRLF", "DASHDASH", "DIGEST", "FORM", "MIXED", "PARALLEL", "appendQuotedString", BuildConfig.FLAVOR, "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "key", BuildConfig.FLAVOR, "appendQuotedString$okhttp", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(StringBuilder sb, String str) {
            kotlin.jvm.internal.j.d(sb, "$this$appendQuotedString");
            kotlin.jvm.internal.j.d(str, "key");
            sb.append('\"');
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt == '\n') {
                    sb.append("%0A");
                } else if (cCharAt == '\r') {
                    sb.append("%0D");
                } else if (cCharAt == '\"') {
                    sb.append("%22");
                } else {
                    sb.append(cCharAt);
                }
            }
            sb.append('\"');
        }
    }

    static {
        byte b2 = (byte) 45;
        o = new byte[]{b2, b2};
    }
}
