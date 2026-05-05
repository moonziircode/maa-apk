package c;

import java.io.IOException;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes.dex */
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f3541a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HttpUrl f3543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f3544d;
    private HttpUrl.a e;
    private final Request.a f;
    private MediaType g;
    private final boolean h;
    private MultipartBody.a i;
    private FormBody.a j;
    private RequestBody k;

    l(String str, HttpUrl httpUrl, String str2, Headers headers, MediaType mediaType, boolean z, boolean z2, boolean z3) {
        this.f3542b = str;
        this.f3543c = httpUrl;
        this.f3544d = str2;
        Request.a aVar = new Request.a();
        this.f = aVar;
        this.g = mediaType;
        this.h = z;
        if (headers != null) {
            aVar.a(headers);
        }
        if (z2) {
            this.j = new FormBody.a();
        } else if (z3) {
            MultipartBody.a aVar2 = new MultipartBody.a();
            this.i = aVar2;
            aVar2.a(MultipartBody.e);
        }
    }

    void a(Object obj) {
        this.f3544d = obj.toString();
    }

    void a(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            MediaType mediaTypeB = MediaType.b(str2);
            if (mediaTypeB == null) {
                throw new IllegalArgumentException("Malformed content type: " + str2);
            }
            this.g = mediaTypeB;
            return;
        }
        this.f.b(str, str2);
    }

    void a(String str, String str2, boolean z) {
        String str3 = this.f3544d;
        if (str3 == null) {
            throw new AssertionError();
        }
        this.f3544d = str3.replace("{" + str + "}", a(str2, z));
    }

    private static String a(String str, boolean z) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt < 127 && " \"<>^`{}|\\?#".indexOf(iCodePointAt) == -1 && (z || (iCodePointAt != 47 && iCodePointAt != 37))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                Buffer buffer = new Buffer();
                buffer.a(str, 0, iCharCount);
                a(buffer, str, iCharCount, length, z);
                return buffer.s();
            }
        }
        return str;
    }

    private static void a(Buffer buffer, String str, int i, int i2, boolean z) {
        Buffer buffer2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (buffer2 == null) {
                        buffer2 = new Buffer();
                    }
                    buffer2.a(iCodePointAt);
                    while (!buffer2.g()) {
                        int iK = buffer2.k() & 255;
                        buffer.c(37);
                        char[] cArr = f3541a;
                        buffer.c((int) cArr[(iK >> 4) & 15]);
                        buffer.c((int) cArr[iK & 15]);
                    }
                } else {
                    buffer.a(iCodePointAt);
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    void b(String str, String str2, boolean z) {
        String str3 = this.f3544d;
        if (str3 != null) {
            HttpUrl.a aVarB = this.f3543c.b(str3);
            this.e = aVarB;
            if (aVarB == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f3543c + ", Relative: " + this.f3544d);
            }
            this.f3544d = null;
        }
        if (z) {
            this.e.b(str, str2);
        } else {
            this.e.a(str, str2);
        }
    }

    void c(String str, String str2, boolean z) {
        if (z) {
            this.j.b(str, str2);
        } else {
            this.j.a(str, str2);
        }
    }

    void a(Headers headers, RequestBody requestBody) {
        this.i.a(headers, requestBody);
    }

    void a(MultipartBody.c cVar) {
        this.i.a(cVar);
    }

    void a(RequestBody requestBody) {
        this.k = requestBody;
    }

    Request a() {
        HttpUrl httpUrlA;
        HttpUrl.a aVar = this.e;
        if (aVar != null) {
            httpUrlA = aVar.c();
        } else {
            httpUrlA = this.f3543c.a(this.f3544d);
            if (httpUrlA == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f3543c + ", Relative: " + this.f3544d);
            }
        }
        RequestBody aVar2 = this.k;
        if (aVar2 == null) {
            FormBody.a aVar3 = this.j;
            if (aVar3 != null) {
                aVar2 = aVar3.a();
            } else {
                MultipartBody.a aVar4 = this.i;
                if (aVar4 != null) {
                    aVar2 = aVar4.a();
                } else if (this.h) {
                    aVar2 = RequestBody.a((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = this.g;
        if (mediaType != null) {
            if (aVar2 != null) {
                aVar2 = new a(aVar2, mediaType);
            } else {
                this.f.b("Content-Type", mediaType.getF18183b());
            }
        }
        return this.f.a(httpUrlA).a(this.f3542b, aVar2).a();
    }

    private static class a extends RequestBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RequestBody f3545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaType f3546b;

        a(RequestBody requestBody, MediaType mediaType) {
            this.f3545a = requestBody;
            this.f3546b = mediaType;
        }

        @Override // okhttp3.RequestBody
        /* JADX INFO: renamed from: a */
        public MediaType getH() {
            return this.f3546b;
        }

        @Override // okhttp3.RequestBody
        public long b() throws IOException {
            return this.f3545a.b();
        }

        @Override // okhttp3.RequestBody
        public void a(BufferedSink bufferedSink) throws IOException {
            this.f3545a.a(bufferedSink);
        }
    }
}
