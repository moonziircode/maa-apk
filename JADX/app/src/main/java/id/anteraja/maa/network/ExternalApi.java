package id.anteraja.maa.network;

import c.b;
import c.c.f;
import c.c.w;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.d.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/network/ExternalApi;", BuildConfig.FLAVOR, "getDatabaseZip", "Lretrofit2/Call;", "Lokhttp3/ResponseBody;", "app_release"}, k = 1, mv = {1, 1, 15})
public interface ExternalApi {
    @f(a = "database.zip")
    @w
    b<ResponseBody> a();
}
