package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0014\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/model/DropoffTask;", "Ljava/io/Serializable;", "waybillNo", BuildConfig.FLAVOR, "bookingId", "taskCode", "clientCode", "shipperName", "service", "weight", BuildConfig.FLAVOR, "orderType", "orderStatus", "type", "paymentStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBookingId", "()Ljava/lang/String;", "getClientCode", "getOrderStatus", "getOrderType", "getPaymentStatus", "getService", "getShipperName", "getTaskCode", "getType", "getWaybillNo", "getWeight", "()Ljava/lang/Double;", "Ljava/lang/Double;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DropoffTask implements Serializable {

    @c(a = "booking_id")
    private final String bookingId;

    @c(a = "client_code")
    private final String clientCode;

    @c(a = "order_status")
    private final String orderStatus;

    @c(a = "order_type")
    private final String orderType;

    @c(a = "payment_status")
    private final String paymentStatus;
    private final String service;

    @c(a = "shipper_name")
    private final String shipperName;

    @c(a = "task_code")
    private final String taskCode;
    private final String type;

    @c(a = "waybill_no")
    private final String waybillNo;
    private final Double weight;

    public DropoffTask(String str, String str2, String str3, String str4, String str5, String str6, Double d2, String str7, String str8, String str9, String str10) {
        j.c(str, "waybillNo");
        j.c(str2, "bookingId");
        j.c(str3, "taskCode");
        j.c(str4, "clientCode");
        j.c(str5, "shipperName");
        j.c(str10, "paymentStatus");
        this.waybillNo = str;
        this.bookingId = str2;
        this.taskCode = str3;
        this.clientCode = str4;
        this.shipperName = str5;
        this.service = str6;
        this.weight = d2;
        this.orderType = str7;
        this.orderStatus = str8;
        this.type = str9;
        this.paymentStatus = str10;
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

    public final String getClientCode() {
        return this.clientCode;
    }

    public final String getShipperName() {
        return this.shipperName;
    }

    public final String getService() {
        return this.service;
    }

    public /* synthetic */ DropoffTask(String str, String str2, String str3, String str4, String str5, String str6, Double d2, String str7, String str8, String str9, String str10, int i, g gVar) {
        this(str, str2, str3, str4, str5, (i & 32) != 0 ? "-" : str6, (i & 64) != 0 ? Double.valueOf(0.0d) : d2, str7, str8, (i & 512) != 0 ? "DROPOFF" : str9, str10);
    }

    public final Double getWeight() {
        return this.weight;
    }

    public final String getOrderType() {
        return this.orderType;
    }

    public final String getOrderStatus() {
        return this.orderStatus;
    }

    public final String getType() {
        return this.type;
    }

    public final String getPaymentStatus() {
        return this.paymentStatus;
    }
}
