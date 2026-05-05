package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00030\bj\b\u0012\u0004\u0012\u00020\u0003`\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00030\bj\b\u0012\u0004\u0012\u00020\u0003`\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/agent/model/request/ConfirmDeliveryReqBody;", BuildConfig.FLAVOR, "agentStaffId", BuildConfig.FLAVOR, "waybillNo", "receiverName", "receiverType", "listImage", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "getAgentStaffId", "()Ljava/lang/String;", "getListImage", "()Ljava/util/ArrayList;", "getReceiverName", "getReceiverType", "getWaybillNo", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ConfirmDeliveryReqBody {
    private final String agentStaffId;
    private final ArrayList<String> listImage;
    private final String receiverName;
    private final String receiverType;
    private final String waybillNo;

    public ConfirmDeliveryReqBody(String str, String str2, String str3, String str4, ArrayList<String> arrayList) {
        j.c(str, "agentStaffId");
        j.c(str2, "waybillNo");
        j.c(str3, "receiverName");
        j.c(str4, "receiverType");
        j.c(arrayList, "listImage");
        this.agentStaffId = str;
        this.waybillNo = str2;
        this.receiverName = str3;
        this.receiverType = str4;
        this.listImage = arrayList;
    }

    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    public final String getWaybillNo() {
        return this.waybillNo;
    }

    public final String getReceiverName() {
        return this.receiverName;
    }

    public final String getReceiverType() {
        return this.receiverType;
    }

    public final ArrayList<String> getListImage() {
        return this.listImage;
    }
}
