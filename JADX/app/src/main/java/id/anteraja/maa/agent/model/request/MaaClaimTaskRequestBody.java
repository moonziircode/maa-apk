package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaClaimTaskRequest;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lid/anteraja/maa/agent/model/request/MaaClaimTaskRequestBody;", "Ljava/io/Serializable;", "agentId", BuildConfig.FLAVOR, "orders", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaClaimTaskRequest;", "(Ljava/lang/String;Ljava/util/List;)V", "getAgentId", "()Ljava/lang/String;", "setAgentId", "(Ljava/lang/String;)V", "getOrders", "()Ljava/util/List;", "setOrders", "(Ljava/util/List;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaClaimTaskRequestBody implements Serializable {

    @c(a = "agent_staff_id")
    private String agentId;
    private List<MaaClaimTaskRequest> orders;

    public MaaClaimTaskRequestBody(String str, List<MaaClaimTaskRequest> list) {
        j.c(str, "agentId");
        j.c(list, "orders");
        this.agentId = str;
        this.orders = list;
    }

    public final String getAgentId() {
        return this.agentId;
    }

    public final void setAgentId(String str) {
        j.c(str, "<set-?>");
        this.agentId = str;
    }

    public final List<MaaClaimTaskRequest> getOrders() {
        return this.orders;
    }

    public final void setOrders(List<MaaClaimTaskRequest> list) {
        j.c(list, "<set-?>");
        this.orders = list;
    }
}
