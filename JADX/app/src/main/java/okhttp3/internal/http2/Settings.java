package okhttp3.internal.http2;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: okhttp3.internal.g.m, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rJ\u0011\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0086\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0004J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004J\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0000J\u0019\u0010\t\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0086\u0002J\u0006\u0010\u001a\u001a\u00020\u0004R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lokhttp3/internal/http2/Settings;", BuildConfig.FLAVOR, "()V", "headerTableSize", BuildConfig.FLAVOR, "getHeaderTableSize", "()I", "initialWindowSize", "getInitialWindowSize", "set", "values", BuildConfig.FLAVOR, "clear", BuildConfig.FLAVOR, "get", "id", "getEnablePush", BuildConfig.FLAVOR, "defaultValue", "getMaxConcurrentStreams", "getMaxFrameSize", "getMaxHeaderListSize", "isSet", "merge", "other", "value", "size", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Settings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f18060a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f18062c = new int[10];

    public final int a() {
        if ((this.f18061b & 2) != 0) {
            return this.f18062c[1];
        }
        return -1;
    }

    public final int b() {
        if ((this.f18061b & 128) != 0) {
            return this.f18062c[7];
        }
        return 65535;
    }

    public final Settings a(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f18062c;
            if (i < iArr.length) {
                this.f18061b = (1 << i) | this.f18061b;
                iArr[i] = i2;
            }
        }
        return this;
    }

    public final boolean a(int i) {
        return ((1 << i) & this.f18061b) != 0;
    }

    public final int b(int i) {
        return this.f18062c[i];
    }

    public final int c() {
        return Integer.bitCount(this.f18061b);
    }

    public final int d() {
        return (this.f18061b & 16) != 0 ? this.f18062c[4] : Reader.READ_DONE;
    }

    public final int c(int i) {
        return (this.f18061b & 32) != 0 ? this.f18062c[5] : i;
    }

    public final void a(Settings settings) {
        j.d(settings, "other");
        for (int i = 0; i < 10; i++) {
            if (settings.a(i)) {
                a(i, settings.b(i));
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.m$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lokhttp3/internal/http2/Settings$Companion;", BuildConfig.FLAVOR, "()V", "COUNT", BuildConfig.FLAVOR, "DEFAULT_INITIAL_WINDOW_SIZE", "ENABLE_PUSH", "HEADER_TABLE_SIZE", "INITIAL_WINDOW_SIZE", "MAX_CONCURRENT_STREAMS", "MAX_FRAME_SIZE", "MAX_HEADER_LIST_SIZE", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
