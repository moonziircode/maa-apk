package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\f\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lid/anteraja/maa/agent/model/SearchTask;", "Ljava/io/Serializable;", "type", BuildConfig.FLAVOR, "waybillNo", "bookingId", "taskCode", "orderStatus", "service", "weight", BuildConfig.FLAVOR, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getBookingId", "()Ljava/lang/String;", "getOrderStatus", "getService", "getTaskCode", "getType", "getWaybillNo", "getWeight", "()Ljava/lang/Double;", "Ljava/lang/Double;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class SearchTask implements Serializable {

    @c(a = "booking_id")
    private final String bookingId;

    @c(a = "order_status")
    private final String orderStatus;
    private final String service;

    @c(a = "task_code")
    private final String taskCode;
    private final String type;

    @c(a = "waybill_no")
    private final String waybillNo;
    private final Double weight;

    public SearchTask(String str, String str2, String str3, String str4, String str5, String str6, Double d2) {
        j.c(str, "type");
        j.c(str2, "waybillNo");
        j.c(str3, "bookingId");
        j.c(str4, "taskCode");
        this.type = str;
        this.waybillNo = str2;
        this.bookingId = str3;
        this.taskCode = str4;
        this.orderStatus = str5;
        this.service = str6;
        this.weight = d2;
    }

    public final String getType() {
        return this.type;
    }

    public final String getWaybillNo() {
        return this.waybillNo;
    }

    public final String getBookingId() {
        return this.bookingId;
    }

    public final String getTaskCode() {
        return this.taskCode;
    }

    public final String getOrderStatus() {
        return this.orderStatus;
    }

    public final String getService() {
        return this.service;
    }

    public /* synthetic */ SearchTask(String str, String str2, String str3, String str4, String str5, String str6, Double d2, int i, g gVar) {
        this(str, str2, str3, str4, str5, (i & 32) != 0 ? "-" : str6, (i & 64) != 0 ? Double.valueOf(0.0d) : d2);
    }

    public final Double getWeight() {
        return this.weight;
    }
}
