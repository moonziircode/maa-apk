package id.anteraja.maa.network;

import c.c.a;
import c.c.j;
import c.c.o;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.request.CheckUpdateReq;
import id.anteraja.maa.agent.model.response.CheckUpdateResp;
import id.anteraja.maa.model.VersionResponse;
import io.b.g;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.d.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH'J:\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH'¨\u0006\f"}, d2 = {"Lid/anteraja/maa/network/MaaMainApi;", BuildConfig.FLAVOR, "checkUpdate", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/response/CheckUpdateResp;", "requestBody", "Lid/anteraja/maa/agent/model/request/CheckUpdateReq;", "reqHeaders", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "getVersion", "Lid/anteraja/maa/model/VersionResponse;", "app_release"}, k = 1, mv = {1, 1, 15})
public interface MaaMainApi {
    @o(a = "jv/app/client/upgrade")
    g<CheckUpdateResp> a(@a CheckUpdateReq checkUpdateReq, @j Map<String, String> map);

    @o(a = "common/config")
    g<VersionResponse> a(@a Map<String, String> map, @j Map<String, String> map2);
}
