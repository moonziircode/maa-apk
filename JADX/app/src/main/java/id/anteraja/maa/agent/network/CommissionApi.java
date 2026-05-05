package id.anteraja.maa.agent.network;

import c.c.a;
import c.c.f;
import c.c.j;
import c.c.o;
import c.c.t;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.request.CommissionReport;
import id.anteraja.maa.agent.model.request.DailyCommReqBody;
import id.anteraja.maa.agent.model.request.SearchCmsnReqBody;
import id.anteraja.maa.agent.model.request.TodayAchievementReqBody;
import id.anteraja.maa.agent.model.response.DailyCmsnResp;
import id.anteraja.maa.agent.model.response.DisplayOutCmsnResp;
import id.anteraja.maa.agent.model.response.SearchCmsnResp;
import id.anteraja.maa.agent.model.response.TodayAchievementResp;
import io.b.g;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bH'J.\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\f2\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bH'J.\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\u000f2\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bH'J.\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u000b\u001a\u00020\u00122\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bH'J\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u000b\u001a\u00020\u0015H'¨\u0006\u0016"}, d2 = {"Lid/anteraja/maa/agent/network/CommissionApi;", BuildConfig.FLAVOR, "getCommissionDisplayOut", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/response/DisplayOutCmsnResp;", "agentId", BuildConfig.FLAVOR, "reqHeaders", BuildConfig.FLAVOR, "getDailyCommission", "Lid/anteraja/maa/agent/model/response/DailyCmsnResp;", "reqBody", "Lid/anteraja/maa/agent/model/request/DailyCommReqBody;", "getTodayAchievement", "Lid/anteraja/maa/agent/model/response/TodayAchievementResp;", "Lid/anteraja/maa/agent/model/request/TodayAchievementReqBody;", "searchCommission", "Lid/anteraja/maa/agent/model/response/SearchCmsnResp;", "Lid/anteraja/maa/agent/model/request/SearchCmsnReqBody;", "sendEmail", "Lid/anteraja/maa/agent/model/CommonResponse;", "Lid/anteraja/maa/agent/model/request/CommissionReport;", "agent_release"}, k = 1, mv = {1, 1, 15})
public interface CommissionApi {
    @o(a = "transaction-commission/sendEmail")
    g<CommonResponse> a(@a CommissionReport commissionReport);

    @o(a = "proxy-analytic/summary-and-daily")
    g<DailyCmsnResp> a(@a DailyCommReqBody dailyCommReqBody, @j Map<String, String> map);

    @o(a = "proxy-analytic/get_transaction_commission")
    g<SearchCmsnResp> a(@a SearchCmsnReqBody searchCmsnReqBody, @j Map<String, String> map);

    @o(a = "proxy-analytic/get_transaction_achievement_today_v1")
    g<TodayAchievementResp> a(@a TodayAchievementReqBody todayAchievementReqBody, @j Map<String, String> map);

    @f(a = "master-commission/toggle/get")
    g<DisplayOutCmsnResp> a(@t(a = "agent_id") String str, @j Map<String, String> map);
}
