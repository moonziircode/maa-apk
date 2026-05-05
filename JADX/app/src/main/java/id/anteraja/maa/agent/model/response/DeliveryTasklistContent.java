package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\r¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/agent/model/response/DeliveryTasklistContent;", BuildConfig.FLAVOR, "waybillNo", BuildConfig.FLAVOR, "bookingId", "expectDeliveryTm", "orderClaimTm", "receiverName", "receiverPhone", "receiverAddress", "courierName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBookingId", "()Ljava/lang/String;", "getCourierName", "getExpectDeliveryTm", "getOrderClaimTm", "getReceiverAddress", "setReceiverAddress", "(Ljava/lang/String;)V", "getReceiverName", "setReceiverName", "getReceiverPhone", "getWaybillNo", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryTasklistContent {
    private final String bookingId;
    private final String courierName;
    private final String expectDeliveryTm;
    private final String orderClaimTm;
    private String receiverAddress;
    private String receiverName;
    private final String receiverPhone;
    private final String waybillNo;

    public DeliveryTasklistContent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        j.c(str, "waybillNo");
        j.c(str2, "bookingId");
        j.c(str5, "receiverName");
        j.c(str6, "receiverPhone");
        j.c(str7, "receiverAddress");
        this.waybillNo = str;
        this.bookingId = str2;
        this.expectDeliveryTm = str3;
        this.orderClaimTm = str4;
        this.receiverName = str5;
        this.receiverPhone = str6;
        this.receiverAddress = str7;
        this.courierName = str8;
    }

    public final String getWaybillNo() {
        return this.waybillNo;
    }

    public final String getBookingId() {
        return this.bookingId;
    }

    public final String getExpectDeliveryTm() {
        return this.expectDeliveryTm;
    }

    public final String getOrderClaimTm() {
        return this.orderClaimTm;
    }

    public final String getReceiverName() {
        return this.receiverName;
    }

    public final void setReceiverName(String str) {
        j.c(str, "<set-?>");
        this.receiverName = str;
    }

    public final String getReceiverPhone() {
        return this.receiverPhone;
    }

    public final String getReceiverAddress() {
        return this.receiverAddress;
    }

    public final void setReceiverAddress(String str) {
        j.c(str, "<set-?>");
        this.receiverAddress = str;
    }

    public /* synthetic */ DeliveryTasklistContent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, g gVar) {
        this(str, str2, (i & 4) != 0 ? BuildConfig.FLAVOR : str3, (i & 8) != 0 ? BuildConfig.FLAVOR : str4, str5, str6, str7, (i & 128) != 0 ? (String) null : str8);
    }

    public final String getCourierName() {
        return this.courierName;
    }
}
