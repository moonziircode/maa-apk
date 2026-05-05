package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0002\u0010\nR!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/agent/model/response/SummaryClaimDlv;", BuildConfig.FLAVOR, "totalTask", BuildConfig.FLAVOR, "totalFailedTask", "totalSuccessTask", "orders", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/DlvOrderInfo;", "Lkotlin/collections/ArrayList;", "(IIILjava/util/ArrayList;)V", "getOrders", "()Ljava/util/ArrayList;", "getTotalFailedTask", "()I", "getTotalSuccessTask", "getTotalTask", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class SummaryClaimDlv {
    private final ArrayList<DlvOrderInfo> orders;

    @c(a = "total_failed_task")
    private final int totalFailedTask;

    @c(a = "total_success_task")
    private final int totalSuccessTask;

    @c(a = "total_task")
    private final int totalTask;

    public SummaryClaimDlv(int i, int i2, int i3, ArrayList<DlvOrderInfo> arrayList) {
        j.c(arrayList, "orders");
        this.totalTask = i;
        this.totalFailedTask = i2;
        this.totalSuccessTask = i3;
        this.orders = arrayList;
    }

    public final int getTotalTask() {
        return this.totalTask;
    }

    public final int getTotalFailedTask() {
        return this.totalFailedTask;
    }

    public final int getTotalSuccessTask() {
        return this.totalSuccessTask;
    }

    public final ArrayList<DlvOrderInfo> getOrders() {
        return this.orders;
    }
}
