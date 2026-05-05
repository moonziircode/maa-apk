package id.anteraja.maa.agent.network;

import c.c.a;
import c.c.o;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.request.DeliveryTasklistReqBody;
import id.anteraja.maa.agent.model.response.DeliveryTasklistResponseBody;
import io.b.g;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'¨\u0006\b"}, d2 = {"Lid/anteraja/maa/agent/network/DeliveryApi;", BuildConfig.FLAVOR, "getDeliveryTasklist", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/response/DeliveryTasklistResponseBody;", "reqBody", "Lid/anteraja/maa/agent/model/request/DeliveryTasklistReqBody;", "getDeliveryTasklistReturn", "agent_release"}, k = 1, mv = {1, 1, 15})
public interface DeliveryApi {
    @o(a = "deliveryOrder/getReturnTasklistByChild")
    g<DeliveryTasklistResponseBody> a(@a DeliveryTasklistReqBody deliveryTasklistReqBody);

    @o(a = "deliveryOrder/getDeliveryTasklistByChild")
    g<DeliveryTasklistResponseBody> b(@a DeliveryTasklistReqBody deliveryTasklistReqBody);
}
