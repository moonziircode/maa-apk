package okhttp3;

import com.karumi.dexter.BuildConfig;
import java.nio.charset.Charset;
import kotlin.Metadata;
import okio.ByteString;

/* JADX INFO: renamed from: okhttp3.o, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lokhttp3/Credentials;", BuildConfig.FLAVOR, "()V", "basic", BuildConfig.FLAVOR, "username", "password", "charset", "Ljava/nio/charset/Charset;", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Credentials {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Credentials f18146a = new Credentials();

    private Credentials() {
    }

    public static final String a(String str, String str2, Charset charset) {
        kotlin.jvm.internal.j.d(str, "username");
        kotlin.jvm.internal.j.d(str2, "password");
        kotlin.jvm.internal.j.d(charset, "charset");
        return "Basic " + ByteString.f3409b.a(str + ':' + str2, charset).d();
    }
}
