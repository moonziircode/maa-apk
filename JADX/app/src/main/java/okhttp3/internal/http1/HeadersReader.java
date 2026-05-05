package okhttp3.internal.http1;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import okhttp3.Headers;
import okio.BufferedSource;

/* JADX INFO: renamed from: okhttp3.internal.f.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lokhttp3/internal/http1/HeadersReader;", BuildConfig.FLAVOR, "source", "Lokio/BufferedSource;", "(Lokio/BufferedSource;)V", "headerLimit", BuildConfig.FLAVOR, "getSource", "()Lokio/BufferedSource;", "readHeaders", "Lokhttp3/Headers;", "readLine", BuildConfig.FLAVOR, "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class HeadersReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17920a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f17921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BufferedSource f17922c;

    public HeadersReader(BufferedSource bufferedSource) {
        j.d(bufferedSource, "source");
        this.f17922c = bufferedSource;
        this.f17921b = 262144;
    }

    public final String a() throws IOException {
        String strG = this.f17922c.g(this.f17921b);
        this.f17921b -= (long) strG.length();
        return strG;
    }

    public final Headers b() throws IOException {
        Headers.a aVar = new Headers.a();
        while (true) {
            String strA = a();
            if (!(strA.length() == 0)) {
                aVar.a(strA);
            } else {
                return aVar.b();
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.f.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/http1/HeadersReader$Companion;", BuildConfig.FLAVOR, "()V", "HEADER_LIMIT", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
