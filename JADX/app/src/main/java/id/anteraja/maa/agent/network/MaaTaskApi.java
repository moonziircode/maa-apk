package id.anteraja.maa.agent.network;

import c.c.a;
import c.c.f;
import c.c.j;
import c.c.o;
import c.c.t;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.DeleteAddressReq;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.agent.model.MaaAddressRespBody;
import id.anteraja.maa.agent.model.PaymentStateReq;
import id.anteraja.maa.agent.model.PaymentStateRespBody;
import id.anteraja.maa.agent.model.request.MaaCommisionFilterRequestBody;
import id.anteraja.maa.agent.model.response.MaaCommisionDetailResponseBody;
import id.anteraja.maa.agent.model.response.MaaHistoryFilterResponseBody;
import io.b.g;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.n, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH'JL\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\f\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\t2\b\b\u0001\u0010\u000e\u001a\u00020\t2\b\b\u0001\u0010\u000f\u001a\u00020\t2\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH'JB\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00122\b\b\u0001\u0010\r\u001a\u00020\u00132\b\b\u0001\u0010\u000e\u001a\u00020\u00132\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH'J$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00032\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH'J>\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\u0018\b\u0001\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a2\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH'J\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u001cH'J.\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u001c2\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH'¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/network/MaaTaskApi;", BuildConfig.FLAVOR, "deleteAddress", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/CommonResponse;", "reqBody", "Lid/anteraja/maa/agent/model/DeleteAddressReq;", "reqHeaders", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "getAddressBook", "Lid/anteraja/maa/agent/model/MaaAddressRespBody;", "type", "page", "size", "searchKey", "getCommisionFilter", "Lid/anteraja/maa/agent/model/response/MaaCommisionDetailResponseBody;", "Lid/anteraja/maa/agent/model/request/MaaCommisionFilterRequestBody;", BuildConfig.FLAVOR, "getFilterOptions", "Lid/anteraja/maa/agent/model/response/MaaHistoryFilterResponseBody;", "paymentCheck", "Lid/anteraja/maa/agent/model/PaymentStateRespBody;", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/PaymentStateReq;", "Lkotlin/collections/ArrayList;", "saveAddress", "Lid/anteraja/maa/agent/model/MaaAddress;", "updateAddress", "agent_release"}, k = 1, mv = {1, 1, 15})
public interface MaaTaskApi {
    @o(a = "addressbook/delete")
    g<CommonResponse> a(@a DeleteAddressReq deleteAddressReq, @j Map<String, String> map);

    @o(a = "addressbook/save")
    g<CommonResponse> a(@a MaaAddress maaAddress);

    @o(a = "addressbook/edit")
    g<CommonResponse> a(@a MaaAddress maaAddress, @j Map<String, String> map);

    @o(a = "FilterComissionById")
    g<MaaCommisionDetailResponseBody> a(@a MaaCommisionFilterRequestBody maaCommisionFilterRequestBody, @t(a = "page") int i, @t(a = "size") int i2, @j Map<String, String> map);

    @f(a = "addressbook/list")
    g<MaaAddressRespBody> a(@t(a = "customer_type") String str, @t(a = "page") String str2, @t(a = "size") String str3, @t(a = "search_key") String str4, @j Map<String, String> map);

    @o(a = "order/payment/check")
    g<PaymentStateRespBody> a(@a ArrayList<PaymentStateReq> arrayList, @j Map<String, String> map);

    @f(a = "list-filter")
    g<MaaHistoryFilterResponseBody> a(@j Map<String, String> map);
}
