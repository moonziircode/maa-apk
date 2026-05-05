package id.anteraja.maa.agent.network;

import c.c.f;
import c.c.j;
import c.c.t;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.response.MaaHistoryTaskResponseBody;
import io.b.g;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.j, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\u0094\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u00062\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0014\b\u0001\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0011H'¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/agent/network/MaaHistoryApi;", BuildConfig.FLAVOR, "getSudahSerah", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/response/MaaHistoryTaskResponseBody;", "agentStaffId", BuildConfig.FLAVOR, "state", "page", "size", "key", "sort", "serviceType", "paymentMethod", "createdFrom", "createdTo", "reqHeaders", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public interface MaaHistoryApi {
    @f(a = "task/dropoff")
    g<MaaHistoryTaskResponseBody> a(@t(a = "agent_staff_id") String str, @t(a = "state") String str2, @t(a = "page") String str3, @t(a = "size") String str4, @t(a = "key") String str5, @t(a = "sort") String str6, @t(a = "service_type") String str7, @t(a = "payment_method") String str8, @t(a = "created_at_from") String str9, @t(a = "created_at_to") String str10, @j Map<String, String> map);
}
