package okhttp3.logging;

import com.karumi.dexter.BuildConfig;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.ranges.d;
import okio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"isProbablyUtf8", BuildConfig.FLAVOR, "Lokio/Buffer;", "okhttp-logging-interceptor"}, k = 2, mv = {1, 4, 0})
public final class b {
    public static final boolean a(Buffer buffer) {
        j.d(buffer, "$this$isProbablyUtf8");
        try {
            Buffer buffer2 = new Buffer();
            buffer.a(buffer2, 0L, d.b(buffer.getF3405b(), 64L));
            for (int i = 0; i < 16; i++) {
                if (buffer2.g()) {
                    return true;
                }
                int iU = buffer2.u();
                if (Character.isISOControl(iU) && !Character.isWhitespace(iU)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
