package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001d"}, d2 = {"Lid/anteraja/maa/agent/model/response/BulkySummary;", "Ljava/io/Serializable;", "totTask", BuildConfig.FLAVOR, "totFailTask", "totSuccessTask", "orders", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/CompleteBulkyResponse;", "Lkotlin/collections/ArrayList;", "(IIILjava/util/ArrayList;)V", "getOrders", "()Ljava/util/ArrayList;", "getTotFailTask", "()I", "getTotSuccessTask", "getTotTask", "component1", "component2", "component3", "component4", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", "toString", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class BulkySummary implements Serializable {
    private final ArrayList<CompleteBulkyResponse> orders;

    @c(a = "total_failed_task")
    private final int totFailTask;

    @c(a = "total_success_task")
    private final int totSuccessTask;

    @c(a = "total_task")
    private final int totTask;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BulkySummary copy$default(BulkySummary bulkySummary, int i, int i2, int i3, ArrayList arrayList, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = bulkySummary.totTask;
        }
        if ((i4 & 2) != 0) {
            i2 = bulkySummary.totFailTask;
        }
        if ((i4 & 4) != 0) {
            i3 = bulkySummary.totSuccessTask;
        }
        if ((i4 & 8) != 0) {
            arrayList = bulkySummary.orders;
        }
        return bulkySummary.copy(i, i2, i3, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotTask() {
        return this.totTask;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotFailTask() {
        return this.totFailTask;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotSuccessTask() {
        return this.totSuccessTask;
    }

    public final ArrayList<CompleteBulkyResponse> component4() {
        return this.orders;
    }

    public final BulkySummary copy(int totTask, int totFailTask, int totSuccessTask, ArrayList<CompleteBulkyResponse> orders) {
        j.c(orders, "orders");
        return new BulkySummary(totTask, totFailTask, totSuccessTask, orders);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof BulkySummary) {
                BulkySummary bulkySummary = (BulkySummary) other;
                if (this.totTask == bulkySummary.totTask) {
                    if (this.totFailTask == bulkySummary.totFailTask) {
                        if (!(this.totSuccessTask == bulkySummary.totSuccessTask) || !j.a(this.orders, bulkySummary.orders)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = ((((this.totTask * 31) + this.totFailTask) * 31) + this.totSuccessTask) * 31;
        ArrayList<CompleteBulkyResponse> arrayList = this.orders;
        return i + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "BulkySummary(totTask=" + this.totTask + ", totFailTask=" + this.totFailTask + ", totSuccessTask=" + this.totSuccessTask + ", orders=" + this.orders + ")";
    }

    public BulkySummary(int i, int i2, int i3, ArrayList<CompleteBulkyResponse> arrayList) {
        j.c(arrayList, "orders");
        this.totTask = i;
        this.totFailTask = i2;
        this.totSuccessTask = i3;
        this.orders = arrayList;
    }

    public final int getTotTask() {
        return this.totTask;
    }

    public final int getTotFailTask() {
        return this.totFailTask;
    }

    public final int getTotSuccessTask() {
        return this.totSuccessTask;
    }

    public final ArrayList<CompleteBulkyResponse> getOrders() {
        return this.orders;
    }
}
