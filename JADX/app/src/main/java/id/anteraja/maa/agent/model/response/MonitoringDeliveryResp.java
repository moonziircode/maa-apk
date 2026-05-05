package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fR!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lid/anteraja/maa/agent/model/response/MonitoringDeliveryResp;", BuildConfig.FLAVOR, "status", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "content", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/MonitorDlvTasksContent;", "Lkotlin/collections/ArrayList;", "paginationInfo", "Lid/anteraja/maa/agent/model/response/PageInfo;", "(ILjava/lang/String;Ljava/util/ArrayList;Lid/anteraja/maa/agent/model/response/PageInfo;)V", "getContent", "()Ljava/util/ArrayList;", "getInfo", "()Ljava/lang/String;", "getPaginationInfo", "()Lid/anteraja/maa/agent/model/response/PageInfo;", "getStatus", "()I", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MonitoringDeliveryResp {
    private final ArrayList<MonitorDlvTasksContent> content;
    private final String info;
    private final PageInfo paginationInfo;
    private final int status;

    public MonitoringDeliveryResp(int i, String str, ArrayList<MonitorDlvTasksContent> arrayList, PageInfo pageInfo) {
        j.c(str, "info");
        j.c(arrayList, "content");
        j.c(pageInfo, "paginationInfo");
        this.status = i;
        this.info = str;
        this.content = arrayList;
        this.paginationInfo = pageInfo;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getInfo() {
        return this.info;
    }

    public final ArrayList<MonitorDlvTasksContent> getContent() {
        return this.content;
    }

    public final PageInfo getPaginationInfo() {
        return this.paginationInfo;
    }
}
