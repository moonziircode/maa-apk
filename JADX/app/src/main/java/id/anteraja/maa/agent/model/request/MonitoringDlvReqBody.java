package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\u0018\u00002\u00020\u0001BE\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/model/request/MonitoringDlvReqBody;", BuildConfig.FLAVOR, "agentStaffId", BuildConfig.FLAVOR, "ageNumberOfDay", BuildConfig.FLAVOR, "status", "sort", "page", "pageSize", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;II)V", "getAgeNumberOfDay", "()Ljava/lang/Integer;", "setAgeNumberOfDay", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getAgentStaffId", "()Ljava/lang/String;", "setAgentStaffId", "(Ljava/lang/String;)V", "getPage", "()I", "setPage", "(I)V", "getPageSize", "setPageSize", "getSort", "setSort", "getStatus", "setStatus", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MonitoringDlvReqBody {
    private Integer ageNumberOfDay;
    private String agentStaffId;
    private int page;
    private int pageSize;
    private String sort;
    private String status;

    public MonitoringDlvReqBody() {
        this(null, null, null, null, 0, 0, 63, null);
    }

    public MonitoringDlvReqBody(String str, Integer num, String str2, String str3, int i, int i2) {
        j.c(str2, "status");
        j.c(str3, "sort");
        this.agentStaffId = str;
        this.ageNumberOfDay = num;
        this.status = str2;
        this.sort = str3;
        this.page = i;
        this.pageSize = i2;
    }

    public /* synthetic */ MonitoringDlvReqBody(String str, Integer num, String str2, String str3, int i, int i2, int i3, g gVar) {
        this((i3 & 1) != 0 ? (String) null : str, (i3 & 2) != 0 ? (Integer) null : num, (i3 & 4) != 0 ? "ALL" : str2, (i3 & 8) != 0 ? "DESC" : str3, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 10 : i2);
    }

    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    public final void setAgentStaffId(String str) {
        this.agentStaffId = str;
    }

    public final Integer getAgeNumberOfDay() {
        return this.ageNumberOfDay;
    }

    public final void setAgeNumberOfDay(Integer num) {
        this.ageNumberOfDay = num;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String str) {
        j.c(str, "<set-?>");
        this.status = str;
    }

    public final String getSort() {
        return this.sort;
    }

    public final void setSort(String str) {
        j.c(str, "<set-?>");
        this.sort = str;
    }

    public final int getPage() {
        return this.page;
    }

    public final void setPage(int i) {
        this.page = i;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final void setPageSize(int i) {
        this.pageSize = i;
    }
}
