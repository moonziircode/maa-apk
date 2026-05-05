package id.anteraja.maa.agent.network;

import c.c.a;
import c.c.f;
import c.c.h;
import c.c.j;
import c.c.o;
import c.c.t;
import c.c.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.MaaSettingsResponseBody;
import id.anteraja.maa.agent.model.NonFirebaseNotifResponse;
import id.anteraja.maa.agent.model.request.CashOpnameReq;
import id.anteraja.maa.agent.model.request.CashOpnameResp;
import id.anteraja.maa.agent.model.request.MaaCancelTerminateContractRequestBody;
import id.anteraja.maa.agent.model.request.MaaChangePasswordRequestBody;
import id.anteraja.maa.agent.model.request.MaaForgotPasswordRequestBody;
import id.anteraja.maa.agent.model.request.MaaPartnerSubmissionRequestBody;
import id.anteraja.maa.agent.model.request.MaaRatingRequestBody;
import id.anteraja.maa.agent.model.request.MaaTransferProofReqBody;
import id.anteraja.maa.agent.model.request.MaaVerifyOtpRequestBody;
import id.anteraja.maa.agent.model.response.AgentByParentResponse;
import id.anteraja.maa.agent.model.response.MaaCashInPlaceInfoResponseBody;
import id.anteraja.maa.agent.model.response.MaaCashflowResponseBody;
import id.anteraja.maa.agent.model.response.MaaCommisionDetailResponseBody;
import id.anteraja.maa.agent.model.response.MaaDocumentListResponse;
import id.anteraja.maa.agent.model.response.MaaEnableTransactionResponseBody;
import id.anteraja.maa.agent.model.response.MaaOtpResponseBody;
import id.anteraja.maa.agent.model.response.MaaPartnerResponseBody;
import id.anteraja.maa.agent.model.response.MaaPartnerSubmissionResponseBody;
import id.anteraja.maa.agent.model.response.MaaResponseBody;
import id.anteraja.maa.agent.model.response.MaaSakuajaBalanceResponseBody;
import id.anteraja.maa.agent.model.response.MaaSubmissionListResponseBody;
import id.anteraja.maa.agent.model.response.MaaSubmissionResp;
import id.anteraja.maa.agent.model.response.TotalTransactionResponseBody;
import io.b.g;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\t\u001a\u00020\nH'J\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\rH'J.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00102\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'JH\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\t\u001a\u00020\n2\u0018\b\u0001\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u00162\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'J.\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00182\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'J$\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00032\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'J.\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00032\b\b\u0001\u0010\t\u001a\u00020\n2\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'J.\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00032\b\b\u0001\u0010\t\u001a\u00020\n2\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'J.\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00032\b\b\u0001\u0010\t\u001a\u00020\n2\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'JN\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00122\b\b\u0001\u0010#\u001a\u00020$2\b\b\u0001\u0010%\u001a\u00020$2\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'J\"\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00032\b\b\u0001\u0010(\u001a\u00020\n2\b\b\u0001\u0010)\u001a\u00020\nH'JL\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00032\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0001\u0010,\u001a\u00020\n2\b\b\u0001\u0010#\u001a\u00020$2\b\b\u0001\u0010%\u001a\u00020$2\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'J\"\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u00032\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0005\u001a\u00020/H'J\u0018\u00100\u001a\b\u0012\u0004\u0012\u0002010\u00032\b\b\u0001\u00102\u001a\u00020$H'J:\u00103\u001a\b\u0012\u0004\u0012\u0002040\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00122\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'J.\u00105\u001a\b\u0012\u0004\u0012\u0002060\u00032\b\b\u0001\u0010\t\u001a\u00020\n2\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'JN\u00107\u001a\b\u0012\u0004\u0012\u0002080\u00032\b\b\u0001\u0010\t\u001a\u00020\n2\n\b\u0001\u00109\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010%\u001a\u00020$2\b\b\u0001\u0010#\u001a\u00020$2\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'J:\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00122\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'J\"\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010<\u001a\u00020\n2\b\b\u0001\u0010\u0005\u001a\u00020=H'J\u0018\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0005\u001a\u00020?H'J\"\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0005\u001a\u00020=H'J.\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\u00032\b\b\u0001\u0010\u0005\u001a\u00020C2\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'J.\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u00032\b\b\u0001\u0010F\u001a\u00020\n2\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'J.\u0010G\u001a\b\u0012\u0004\u0012\u0002040\u00032\b\b\u0001\u0010\u0005\u001a\u00020H2\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012H'¨\u0006I"}, d2 = {"Lid/anteraja/maa/agent/network/MaaAgentApi;", BuildConfig.FLAVOR, "cancelTerminateContract", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/response/MaaResponseBody;", "reqBody", "Lid/anteraja/maa/agent/model/request/MaaCancelTerminateContractRequestBody;", "cashInPlaceInfo", "Lid/anteraja/maa/agent/model/response/MaaCashInPlaceInfoResponseBody;", "agentStaffId", BuildConfig.FLAVOR, "cashOpname", "Lid/anteraja/maa/agent/model/request/CashOpnameResp;", "Lid/anteraja/maa/agent/model/request/CashOpnameReq;", "changePassword", "Lid/anteraja/maa/agent/model/CommonResponse;", "Lid/anteraja/maa/agent/model/request/MaaChangePasswordRequestBody;", "reqHeaders", BuildConfig.FLAVOR, "delSubmission", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/MaaSubmissionResp;", "Lkotlin/collections/ArrayList;", "forgotPassword", "Lid/anteraja/maa/agent/model/request/MaaForgotPasswordRequestBody;", "getAgentByParent", "Lid/anteraja/maa/agent/model/response/AgentByParentResponse;", "getAgentSettings", "Lid/anteraja/maa/agent/model/MaaSettingsResponseBody;", "getAgentStatus", "Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResponseBody;", "getBalanceSakuaja", "Lid/anteraja/maa/agent/model/response/MaaSakuajaBalanceResponseBody;", "getCommisionDetail", "Lid/anteraja/maa/agent/model/response/MaaCommisionDetailResponseBody;", "page", BuildConfig.FLAVOR, "size", "getDocumentList", "Lid/anteraja/maa/agent/model/response/MaaDocumentListResponse;", "mainBusiness", "category", "getHistoryCashInHand", "Lid/anteraja/maa/agent/model/response/MaaCashflowResponseBody;", "waybill", "getImageProof", "Lokhttp3/ResponseBody;", "Lid/anteraja/maa/agent/model/request/MaaTransferProofReqBody;", "getNonFirebaseNotification", "Lid/anteraja/maa/agent/model/NonFirebaseNotifResponse;", "day", "getOtp", "Lid/anteraja/maa/agent/model/response/MaaOtpResponseBody;", "getPartnerData", "Lid/anteraja/maa/agent/model/response/MaaPartnerResponseBody;", "getSubmissionList", "Lid/anteraja/maa/agent/model/response/MaaSubmissionListResponseBody;", "type", "logout", "opnameUpload", "detailId", "Lokhttp3/RequestBody;", "sendRating", "Lid/anteraja/maa/agent/model/request/MaaRatingRequestBody;", "setorCash", "submitSubmission", "Lid/anteraja/maa/agent/model/response/MaaPartnerSubmissionResponseBody;", "Lid/anteraja/maa/agent/model/request/MaaPartnerSubmissionRequestBody;", "totalTransfer", "Lid/anteraja/maa/agent/model/response/TotalTransactionResponseBody;", "transactionDate", "verifyOtp", "Lid/anteraja/maa/agent/model/request/MaaVerifyOtpRequestBody;", "agent_release"}, k = 1, mv = {1, 1, 15})
public interface MaaAgentApi {
    @f(a = "masterNotification/getDataByDaysBefore")
    g<NonFirebaseNotifResponse> a(@t(a = "day") int i);

    @o(a = "cash-movement/opName/save")
    g<CashOpnameResp> a(@a CashOpnameReq cashOpnameReq);

    @o(a = "submission-update")
    g<MaaResponseBody> a(@a MaaCancelTerminateContractRequestBody maaCancelTerminateContractRequestBody);

    @o(a = "change-password")
    g<CommonResponse> a(@a MaaChangePasswordRequestBody maaChangePasswordRequestBody, @j Map<String, String> map);

    @o(a = "forget")
    g<CommonResponse> a(@a MaaForgotPasswordRequestBody maaForgotPasswordRequestBody, @j Map<String, String> map);

    @o(a = "submission")
    g<MaaPartnerSubmissionResponseBody> a(@a MaaPartnerSubmissionRequestBody maaPartnerSubmissionRequestBody, @j Map<String, String> map);

    @o(a = "rating")
    g<CommonResponse> a(@a MaaRatingRequestBody maaRatingRequestBody);

    @o(a = "otp/validate")
    g<MaaOtpResponseBody> a(@a MaaVerifyOtpRequestBody maaVerifyOtpRequestBody, @j Map<String, String> map);

    @f(a = "cash-movement/history/get-current-cash-amount")
    g<MaaCashInPlaceInfoResponseBody> a(@t(a = "agent_staff_id") String str);

    @o(a = "cash-movement/history/download-image-proof")
    @w
    g<ResponseBody> a(@t(a = "agent_staff_id") String str, @a MaaTransferProofReqBody maaTransferProofReqBody);

    @f(a = "document/list")
    g<MaaDocumentListResponse> a(@t(a = "main_business_code") String str, @t(a = "category") String str2);

    @f(a = "submission")
    g<MaaSubmissionListResponseBody> a(@t(a = "agent_staff_id") String str, @t(a = "type") String str2, @t(a = "size") int i, @t(a = "page") int i2, @j Map<String, String> map);

    @h(a = "DELETE", b = "submission", c = true)
    g<MaaResponseBody> a(@t(a = "agent_staff_id") String str, @a ArrayList<MaaSubmissionResp> arrayList, @j Map<String, String> map);

    @f(a = "partner")
    g<MaaPartnerResponseBody> a(@t(a = "agent_staff_id") String str, @j Map<String, String> map);

    @o(a = "cash-movement/transfer")
    g<MaaResponseBody> a(@t(a = "agent_staff_id") String str, @a RequestBody requestBody);

    @f(a = "getAgentByParent")
    g<AgentByParentResponse> a(@j Map<String, String> map);

    @o(a = "commission")
    g<MaaCommisionDetailResponseBody> a(@a Map<String, String> map, @t(a = "page") int i, @t(a = "size") int i2, @j Map<String, String> map2);

    @o(a = "otp")
    g<MaaOtpResponseBody> a(@a Map<String, String> map, @j Map<String, String> map2);

    @f(a = "cash-movement/history")
    g<MaaCashflowResponseBody> b(@t(a = "agent_staff_id") String str, @t(a = "waybill") String str2, @t(a = "page") int i, @t(a = "size") int i2, @j Map<String, String> map);

    @f(a = "status")
    g<MaaEnableTransactionResponseBody> b(@t(a = "agent_staff_id") String str, @j Map<String, String> map);

    @o(a = "cash-movement/opName/uploadImage")
    g<CommonResponse> b(@t(a = "detail_id") String str, @a RequestBody requestBody);

    @o(a = "logout")
    g<CommonResponse> b(@a Map<String, String> map, @j Map<String, String> map2);

    @f(a = "settings")
    g<MaaSettingsResponseBody> c(@t(a = "agent_staff_id") String str, @j Map<String, String> map);

    @f(a = "wallet/saku")
    g<MaaSakuajaBalanceResponseBody> d(@t(a = "agent_staff_id") String str, @j Map<String, String> map);

    @o(a = "cash-movement/totalTransfer")
    g<TotalTransactionResponseBody> e(@t(a = "transaction_date") String str, @j Map<String, String> map);
}
