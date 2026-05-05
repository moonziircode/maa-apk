package id.anteraja.maa.agent.network;

import c.c.a;
import c.c.f;
import c.c.j;
import c.c.o;
import c.c.t;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.request.ClaimDeliveryReqBody;
import id.anteraja.maa.agent.model.request.ConfirmDeliveryReqBody;
import id.anteraja.maa.agent.model.request.ConfirmExceptionReqBody;
import id.anteraja.maa.agent.model.request.GetDataOrderReq;
import id.anteraja.maa.agent.model.request.HandOverRiderReq;
import id.anteraja.maa.agent.model.request.MonitoringDlvReqBody;
import id.anteraja.maa.agent.model.request.TitipHandOverReq;
import id.anteraja.maa.agent.model.request.TitipPickupAwbReqBody;
import id.anteraja.maa.agent.model.request.UmaxDlvInfoReqBody;
import id.anteraja.maa.agent.model.request.ValidateDeliveryReq;
import id.anteraja.maa.agent.model.request.ValidateRiderReq;
import id.anteraja.maa.agent.model.response.ClaimDeliveryResp;
import id.anteraja.maa.agent.model.response.DlvExcpRemarkCodeResp;
import id.anteraja.maa.agent.model.response.GetDataOrderResp;
import id.anteraja.maa.agent.model.response.MonitoringDeliveryResp;
import id.anteraja.maa.agent.model.response.SearchTasklistResp;
import id.anteraja.maa.agent.model.response.TasklistResponse;
import id.anteraja.maa.agent.model.response.TitipHandOverResp;
import id.anteraja.maa.agent.model.response.TitipPickupAwbResp;
import id.anteraja.maa.agent.model.response.UmaxDlvResp;
import id.anteraja.maa.agent.model.response.ValidateDeliveryResp;
import id.anteraja.maa.agent.model.response.ValidateRiderResp;
import io.b.g;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\tH'J\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000bH'J.\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000e2\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H'J\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0014H'J.\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0001\u0010\u0005\u001a\u00020\u0017H'J\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u001aH'J.\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u001d2\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H'J\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00032\b\b\u0001\u0010 \u001a\u00020!H'J.\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00032\b\b\u0001\u0010$\u001a\u00020%2\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H'J.\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020'2\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H'J.\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u00032\b\b\u0001\u0010*\u001a\u00020\u00112\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H'J\u0018\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u00032\b\b\u0001\u0010\u0005\u001a\u00020-H'J.\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u00032\b\b\u0001\u0010\u0005\u001a\u0002002\u0014\b\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H'¨\u00061"}, d2 = {"Lid/anteraja/maa/agent/network/BusinessApi;", BuildConfig.FLAVOR, "claimDelivery", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/response/ClaimDeliveryResp;", "reqBody", "Lid/anteraja/maa/agent/model/request/ClaimDeliveryReqBody;", "confirmDelivery", "Lid/anteraja/maa/agent/model/CommonResponse;", "Lid/anteraja/maa/agent/model/request/ConfirmDeliveryReqBody;", "confirmException", "Lid/anteraja/maa/agent/model/request/ConfirmExceptionReqBody;", "doHandOver", "Lid/anteraja/maa/agent/model/response/TitipHandOverResp;", "Lid/anteraja/maa/agent/model/request/TitipHandOverReq;", "reqHeaders", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "getDataOrder", "Lid/anteraja/maa/agent/model/response/GetDataOrderResp;", "Lid/anteraja/maa/agent/model/request/GetDataOrderReq;", "getMonitoringDelivery", "Lid/anteraja/maa/agent/model/response/MonitoringDeliveryResp;", "Lid/anteraja/maa/agent/model/request/MonitoringDlvReqBody;", "getPersonalInfo", "Lid/anteraja/maa/agent/model/response/UmaxDlvResp;", "Lid/anteraja/maa/agent/model/request/UmaxDlvInfoReqBody;", "getPickedUpAwbList", "Lid/anteraja/maa/agent/model/response/TitipPickupAwbResp;", "Lid/anteraja/maa/agent/model/request/TitipPickupAwbReqBody;", "getRemarkCode", "Lid/anteraja/maa/agent/model/response/DlvExcpRemarkCodeResp;", "opCode", BuildConfig.FLAVOR, "getTitipPickup", "Lid/anteraja/maa/agent/model/response/TasklistResponse;", "delay", BuildConfig.FLAVOR, "handOverRider", "Lid/anteraja/maa/agent/model/request/HandOverRiderReq;", "searchTask", "Lid/anteraja/maa/agent/model/response/SearchTasklistResp;", "key", "validateDelivery", "Lid/anteraja/maa/agent/model/response/ValidateDeliveryResp;", "Lid/anteraja/maa/agent/model/request/ValidateDeliveryReq;", "validateRider", "Lid/anteraja/maa/agent/model/response/ValidateRiderResp;", "Lid/anteraja/maa/agent/model/request/ValidateRiderReq;", "agent_release"}, k = 1, mv = {1, 1, 15})
public interface BusinessApi {
    @f(a = "master/remarkCode")
    g<DlvExcpRemarkCodeResp> a(@t(a = "opCode") int i);

    @o(a = "deliveryOrder/claimOrder")
    g<ClaimDeliveryResp> a(@a ClaimDeliveryReqBody claimDeliveryReqBody);

    @o(a = "deliveryOrder/confirmDelivery")
    g<CommonResponse> a(@a ConfirmDeliveryReqBody confirmDeliveryReqBody);

    @o(a = "deliveryOrder/confirmException")
    g<CommonResponse> a(@a ConfirmExceptionReqBody confirmExceptionReqBody);

    @o(a = "deliveryOrder/getDataOrder")
    g<GetDataOrderResp> a(@a GetDataOrderReq getDataOrderReq);

    @o(a = "titip-pickup/doHandoverToRider")
    g<CommonResponse> a(@a HandOverRiderReq handOverRiderReq, @j Map<String, String> map);

    @o(a = "titip-pickup/doHandover")
    g<TitipHandOverResp> a(@a TitipHandOverReq titipHandOverReq, @j Map<String, String> map);

    @o(a = "titip-pickup/getPickedUpListWaybill")
    g<TitipPickupAwbResp> a(@a TitipPickupAwbReqBody titipPickupAwbReqBody, @j Map<String, String> map);

    @o(a = "umax/getPersonalInfo")
    g<UmaxDlvResp> a(@a UmaxDlvInfoReqBody umaxDlvInfoReqBody);

    @o(a = "deliveryOrder/validateClaimOrder")
    g<ValidateDeliveryResp> a(@a ValidateDeliveryReq validateDeliveryReq);

    @o(a = "titip-pickup/validateRiderHandoverCode")
    g<ValidateRiderResp> a(@a ValidateRiderReq validateRiderReq, @j Map<String, String> map);

    @f(a = "task/search")
    g<SearchTasklistResp> a(@t(a = "key") String str, @j Map<String, String> map);

    @o(a = "deliveryOrder/getMonitoringTaskBy")
    g<MonitoringDeliveryResp> a(@j Map<String, String> map, @a MonitoringDlvReqBody monitoringDlvReqBody);

    @f(a = "task/titip")
    g<TasklistResponse> a(@t(a = "delay") boolean z, @j Map<String, String> map);
}
