package kotlinx.coroutines.internal;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.Result;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"ANDROID_DETECTED", BuildConfig.FLAVOR, "getANDROID_DETECTED", "()Z", "kotlinx-coroutines-core"}, k = 2, mv = {1, 4, 0})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f17623a;

    static {
        Object objE;
        try {
            Result.a aVar = Result.f17473a;
            objE = Result.e(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f17473a;
            objE = Result.e(kotlin.p.a(th));
        }
        f17623a = Result.a(objE);
    }

    public static final boolean a() {
        return f17623a;
    }
}
