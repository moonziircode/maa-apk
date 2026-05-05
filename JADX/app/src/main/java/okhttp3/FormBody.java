package okhttp3;

import com.karumi.dexter.BuildConfig;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import okhttp3.HttpUrl;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: renamed from: okhttp3.s, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB#\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bJ\r\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\b\u0012J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bJ\u001a\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\t¨\u0006\u001d"}, d2 = {"Lokhttp3/FormBody;", "Lokhttp3/RequestBody;", "encodedNames", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "encodedValues", "(Ljava/util/List;Ljava/util/List;)V", "size", BuildConfig.FLAVOR, "()I", "contentLength", BuildConfig.FLAVOR, "contentType", "Lokhttp3/MediaType;", "encodedName", "index", "encodedValue", "name", "-deprecated_size", "value", "writeOrCountBytes", "sink", "Lokio/BufferedSink;", "countBytes", BuildConfig.FLAVOR, "writeTo", BuildConfig.FLAVOR, "Builder", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class FormBody extends RequestBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f18155a = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final MediaType f18156d = MediaType.f18182a.a("application/x-www-form-urlencoded");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f18157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f18158c;

    public FormBody(List<String> list, List<String> list2) {
        kotlin.jvm.internal.j.d(list, "encodedNames");
        kotlin.jvm.internal.j.d(list2, "encodedValues");
        this.f18157b = okhttp3.internal.b.b(list);
        this.f18158c = okhttp3.internal.b.b(list2);
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: a */
    public MediaType getH() {
        return f18156d;
    }

    @Override // okhttp3.RequestBody
    public long b() {
        return a((BufferedSink) null, true);
    }

    @Override // okhttp3.RequestBody
    public void a(BufferedSink bufferedSink) throws IOException {
        kotlin.jvm.internal.j.d(bufferedSink, "sink");
        a(bufferedSink, false);
    }

    private final long a(BufferedSink bufferedSink, boolean z) throws EOFException {
        Buffer f3438a;
        if (z) {
            f3438a = new Buffer();
        } else {
            kotlin.jvm.internal.j.a(bufferedSink);
            f3438a = bufferedSink.getF3438a();
        }
        int size = this.f18157b.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                f3438a.c(38);
            }
            f3438a.b(this.f18157b.get(i));
            f3438a.c(61);
            f3438a.b(this.f18158c.get(i));
        }
        if (!z) {
            return 0L;
        }
        long f3405b = f3438a.getF3405b();
        f3438a.w();
        return f3405b;
    }

    /* JADX INFO: renamed from: okhttp3.s$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007J\u0016\u0010\f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u000eR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lokhttp3/FormBody$Builder;", BuildConfig.FLAVOR, "charset", "Ljava/nio/charset/Charset;", "(Ljava/nio/charset/Charset;)V", "names", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "values", "add", "name", "value", "addEncoded", "build", "Lokhttp3/FormBody;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f18159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<String> f18160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Charset f18161c;

        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public a(Charset charset) {
            this.f18161c = charset;
            this.f18159a = new ArrayList();
            this.f18160b = new ArrayList();
        }

        public /* synthetic */ a(Charset charset, int i, kotlin.jvm.internal.g gVar) {
            this((i & 1) != 0 ? (Charset) null : charset);
        }

        public final a a(String str, String str2) {
            kotlin.jvm.internal.j.d(str, "name");
            kotlin.jvm.internal.j.d(str2, "value");
            a aVar = this;
            aVar.f18159a.add(HttpUrl.b.a(HttpUrl.f18172a, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, aVar.f18161c, 91, null));
            aVar.f18160b.add(HttpUrl.b.a(HttpUrl.f18172a, str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, aVar.f18161c, 91, null));
            return aVar;
        }

        public final a b(String str, String str2) {
            kotlin.jvm.internal.j.d(str, "name");
            kotlin.jvm.internal.j.d(str2, "value");
            a aVar = this;
            aVar.f18159a.add(HttpUrl.b.a(HttpUrl.f18172a, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, aVar.f18161c, 83, null));
            aVar.f18160b.add(HttpUrl.b.a(HttpUrl.f18172a, str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, aVar.f18161c, 83, null));
            return aVar;
        }

        public final FormBody a() {
            return new FormBody(this.f18159a, this.f18160b);
        }
    }

    /* JADX INFO: renamed from: okhttp3.s$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lokhttp3/FormBody$Companion;", BuildConfig.FLAVOR, "()V", "CONTENT_TYPE", "Lokhttp3/MediaType;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
