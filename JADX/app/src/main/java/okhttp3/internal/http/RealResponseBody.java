package okhttp3.internal.http;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: renamed from: okhttp3.internal.e.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0004\u001a\u00020\u0005H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lokhttp3/internal/http/RealResponseBody;", "Lokhttp3/ResponseBody;", "contentTypeString", BuildConfig.FLAVOR, "contentLength", BuildConfig.FLAVOR, "source", "Lokio/BufferedSource;", "(Ljava/lang/String;JLokio/BufferedSource;)V", "contentType", "Lokhttp3/MediaType;", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class RealResponseBody extends ResponseBody {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BufferedSource f17912d;

    public RealResponseBody(String str, long j, BufferedSource bufferedSource) {
        j.d(bufferedSource, "source");
        this.f17910b = str;
        this.f17911c = j;
        this.f17912d = bufferedSource;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: b, reason: from getter */
    public long getF17911c() {
        return this.f17911c;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: a */
    public MediaType getF17725c() {
        String str = this.f17910b;
        if (str != null) {
            return MediaType.f18182a.b(str);
        }
        return null;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: c, reason: from getter */
    public BufferedSource getF17912d() {
        return this.f17912d;
    }
}
