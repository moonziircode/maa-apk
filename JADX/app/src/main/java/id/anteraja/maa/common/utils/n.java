package id.anteraja.maa.common.utils;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.common.a;
import id.anteraja.maa.common.app.CommonLib;
import java.net.SocketTimeoutException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¨\u0006\u0004"}, d2 = {"timeoutExceptionChecker", BuildConfig.FLAVOR, "e", BuildConfig.FLAVOR, "common_release"}, k = 2, mv = {1, 1, 15})
public final class n {
    public static final String a(Throwable th) {
        if (th instanceof SocketTimeoutException) {
            return CommonLib.f16471b.a().getString(a.d.f16461a);
        }
        return null;
    }
}
