package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import id.anteraja.maa.common.model.MaaPaymentMethod;
import id.anteraja.maa.common.model.MaaService;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B5\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005¢\u0006\u0002\u0010\bR&\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaHistoryFilter;", "Ljava/io/Serializable;", "serviceType", "Ljava/util/ArrayList;", "Lid/anteraja/maa/common/model/MaaService;", "Lkotlin/collections/ArrayList;", "paymentMethod", "Lid/anteraja/maa/common/model/MaaPaymentMethod;", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getPaymentMethod", "()Ljava/util/ArrayList;", "getServiceType", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistoryFilter implements Serializable {

    @c(a = "payment_method")
    private final ArrayList<MaaPaymentMethod> paymentMethod;

    @c(a = "service_type")
    private final ArrayList<MaaService> serviceType;

    public MaaHistoryFilter(ArrayList<MaaService> arrayList, ArrayList<MaaPaymentMethod> arrayList2) {
        j.c(arrayList, "serviceType");
        j.c(arrayList2, "paymentMethod");
        this.serviceType = arrayList;
        this.paymentMethod = arrayList2;
    }

    public final ArrayList<MaaService> getServiceType() {
        return this.serviceType;
    }

    public final ArrayList<MaaPaymentMethod> getPaymentMethod() {
        return this.paymentMethod;
    }
}
