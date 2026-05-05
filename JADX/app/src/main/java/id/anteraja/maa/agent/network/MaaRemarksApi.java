package id.anteraja.maa.agent.network;

import c.c.f;
import c.c.j;
import c.c.s;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.response.MaaGetRemarksResponseBody;
import io.b.g;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.l, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bH'¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/network/MaaRemarksApi;", BuildConfig.FLAVOR, "getRemarks", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/response/MaaGetRemarksResponseBody;", "type", BuildConfig.FLAVOR, "reqHeaders", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public interface MaaRemarksApi {
    @f(a = "remark/{type}")
    g<MaaGetRemarksResponseBody> a(@s(a = "type") String str, @j Map<String, String> map);
}
