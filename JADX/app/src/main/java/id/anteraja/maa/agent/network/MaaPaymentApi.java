package id.anteraja.maa.agent.network;

import c.c.a;
import c.c.f;
import c.c.j;
import c.c.o;
import c.c.t;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaPromoCodeResponseBody;
import id.anteraja.maa.agent.model.request.MaaPaymentBizaReqBody;
import id.anteraja.maa.agent.model.request.MaaPaymentRequestBody;
import id.anteraja.maa.agent.model.request.MaaRedeemPromoRequestBody;
import id.anteraja.maa.agent.model.response.MaaPaymentMethodsResponseBody;
import id.anteraja.maa.agent.model.response.MaaPaymentResponseBody;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoResponseBody;
import io.b.g;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.k, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H'J$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H'J.\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\f\u001a\u00020\r2\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H'J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\f\u001a\u00020\u0010H'J8\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\u00132\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H'J.\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\u0015\u001a\u00020\u00072\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H'¨\u0006\u0016"}, d2 = {"Lid/anteraja/maa/agent/network/MaaPaymentApi;", BuildConfig.FLAVOR, "getPaymentMethods", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/response/MaaPaymentMethodsResponseBody;", "reqHeaders", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "getPromoCodeList", "Lid/anteraja/maa/agent/model/MaaPromoCodeResponseBody;", "redeemPromo", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoResponseBody;", "reqBody", "Lid/anteraja/maa/agent/model/request/MaaRedeemPromoRequestBody;", "requestPaymentBiza", "Lid/anteraja/maa/agent/model/response/MaaPaymentResponseBody;", "Lid/anteraja/maa/agent/model/request/MaaPaymentBizaReqBody;", "requestPaymentInApps", "agentStaffId", "Lid/anteraja/maa/agent/model/request/MaaPaymentRequestBody;", "searchPromoCode", "searchKey", "agent_release"}, k = 1, mv = {1, 1, 15})
public interface MaaPaymentApi {
    @o(a = "biza/dropoff/confirmOrder")
    g<MaaPaymentResponseBody> a(@a MaaPaymentBizaReqBody maaPaymentBizaReqBody);

    @o(a = "promo/redeem")
    g<MaaRedeemPromoResponseBody> a(@a MaaRedeemPromoRequestBody maaRedeemPromoRequestBody, @j Map<String, String> map);

    @o(a = "task/dropoff/payment/initiateInApps")
    g<MaaPaymentResponseBody> a(@t(a = "agent_staff_id") String str, @a MaaPaymentRequestBody maaPaymentRequestBody, @j Map<String, String> map);

    @f(a = "promo")
    g<MaaPromoCodeResponseBody> a(@t(a = "search_key") String str, @j Map<String, String> map);

    @f(a = "promo")
    g<MaaPromoCodeResponseBody> a(@j Map<String, String> map);

    @f(a = "dropoff/payment/method")
    g<MaaPaymentMethodsResponseBody> b(@j Map<String, String> map);
}
