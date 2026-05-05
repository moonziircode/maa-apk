package okhttp3;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: renamed from: okhttp3.aa, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lokhttp3/Protocol;", BuildConfig.FLAVOR, "protocol", BuildConfig.FLAVOR, "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "HTTP_1_0", "HTTP_1_1", "SPDY_3", "HTTP_2", "H2_PRIOR_KNOWLEDGE", "QUIC", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public enum Protocol {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");

    public static final a g = new a(null);
    private final String i;

    Protocol(String str) {
        this.i = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.i;
    }

    /* JADX INFO: renamed from: okhttp3.aa$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lokhttp3/Protocol$Companion;", BuildConfig.FLAVOR, "()V", "get", "Lokhttp3/Protocol;", "protocol", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final Protocol a(String str) throws IOException {
            kotlin.jvm.internal.j.d(str, "protocol");
            if (kotlin.jvm.internal.j.a((Object) str, (Object) Protocol.HTTP_1_0.i)) {
                return Protocol.HTTP_1_0;
            }
            if (kotlin.jvm.internal.j.a((Object) str, (Object) Protocol.HTTP_1_1.i)) {
                return Protocol.HTTP_1_1;
            }
            if (kotlin.jvm.internal.j.a((Object) str, (Object) Protocol.H2_PRIOR_KNOWLEDGE.i)) {
                return Protocol.H2_PRIOR_KNOWLEDGE;
            }
            if (kotlin.jvm.internal.j.a((Object) str, (Object) Protocol.HTTP_2.i)) {
                return Protocol.HTTP_2;
            }
            if (kotlin.jvm.internal.j.a((Object) str, (Object) Protocol.SPDY_3.i)) {
                return Protocol.SPDY_3;
            }
            if (kotlin.jvm.internal.j.a((Object) str, (Object) Protocol.QUIC.i)) {
                return Protocol.QUIC;
            }
            throw new IOException("Unexpected protocol: " + str);
        }
    }
}
