package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lid/anteraja/maa/agent/model/request/TaskDetail;", "Ljava/io/Serializable;", "taskCode", BuildConfig.FLAVOR, "basePrice", BuildConfig.FLAVOR, "totalPrice", "promoAmount", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getBasePrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPromoAmount", "getTaskCode", "()Ljava/lang/String;", "getTotalPrice", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TaskDetail implements Serializable {

    @c(a = "base_price")
    private final Double basePrice;

    @c(a = "promo_amount")
    private final Double promoAmount;

    @c(a = "task_code")
    private final String taskCode;

    @c(a = "total_price")
    private final Double totalPrice;

    public TaskDetail(String str, Double d2, Double d3, Double d4) {
        j.c(str, "taskCode");
        this.taskCode = str;
        this.basePrice = d2;
        this.totalPrice = d3;
        this.promoAmount = d4;
    }

    public final String getTaskCode() {
        return this.taskCode;
    }

    public final Double getBasePrice() {
        return this.basePrice;
    }

    public final Double getTotalPrice() {
        return this.totalPrice;
    }

    public final Double getPromoAmount() {
        return this.promoAmount;
    }
}
