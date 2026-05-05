package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lid/anteraja/maa/agent/model/request/UmaxDlvInfoReqBody;", BuildConfig.FLAVOR, "agentStaffId", BuildConfig.FLAVOR, "listWaybillNo", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "getAgentStaffId", "()Ljava/lang/String;", "getListWaybillNo", "()Ljava/util/ArrayList;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class UmaxDlvInfoReqBody {
    private final String agentStaffId;
    private final ArrayList<String> listWaybillNo;

    public UmaxDlvInfoReqBody(String str, ArrayList<String> arrayList) {
        j.c(str, "agentStaffId");
        j.c(arrayList, "listWaybillNo");
        this.agentStaffId = str;
        this.listWaybillNo = arrayList;
    }

    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    public final ArrayList<String> getListWaybillNo() {
        return this.listWaybillNo;
    }
}
