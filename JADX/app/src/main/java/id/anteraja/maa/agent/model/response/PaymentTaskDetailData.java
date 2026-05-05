package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.SenderRecipientPayment;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\u0002\u0010\u0012J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0090\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R!\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001a\u0010\u0016R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u001e\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014¨\u00068"}, d2 = {"Lid/anteraja/maa/agent/model/response/PaymentTaskDetailData;", "Ljava/io/Serializable;", "waybillNo", BuildConfig.FLAVOR, "bookingId", "taskCode", "parcelTotalWeight", BuildConfig.FLAVOR, "shipperInfo", "Lid/anteraja/maa/agent/model/SenderRecipientPayment;", "recipientInfo", "productCode", "productName", "deliveryPrice", "items", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lid/anteraja/maa/agent/model/SenderRecipientPayment;Lid/anteraja/maa/agent/model/SenderRecipientPayment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/ArrayList;)V", "getBookingId", "()Ljava/lang/String;", "getDeliveryPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getItems", "()Ljava/util/ArrayList;", "getParcelTotalWeight", "getProductCode", "getProductName", "getRecipientInfo", "()Lid/anteraja/maa/agent/model/SenderRecipientPayment;", "setRecipientInfo", "(Lid/anteraja/maa/agent/model/SenderRecipientPayment;)V", "getShipperInfo", "setShipperInfo", "getTaskCode", "getWaybillNo", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lid/anteraja/maa/agent/model/SenderRecipientPayment;Lid/anteraja/maa/agent/model/SenderRecipientPayment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/ArrayList;)Lid/anteraja/maa/agent/model/response/PaymentTaskDetailData;", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class PaymentTaskDetailData implements Serializable {

    @c(a = "booking_id")
    private final String bookingId;

    @c(a = "delivery_price")
    private final Double deliveryPrice;
    private final ArrayList<MaaDropoffItem> items;

    @c(a = "parcel_total_weight")
    private final Double parcelTotalWeight;

    @c(a = "product_code")
    private final String productCode;

    @c(a = "product_name")
    private final String productName;

    @c(a = "receiver_info")
    private SenderRecipientPayment recipientInfo;

    @c(a = "shipper_info")
    private SenderRecipientPayment shipperInfo;

    @c(a = "task_code")
    private final String taskCode;

    @c(a = "waybill_no")
    private final String waybillNo;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWaybillNo() {
        return this.waybillNo;
    }

    public final ArrayList<MaaDropoffItem> component10() {
        return this.items;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBookingId() {
        return this.bookingId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTaskCode() {
        return this.taskCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getParcelTotalWeight() {
        return this.parcelTotalWeight;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SenderRecipientPayment getShipperInfo() {
        return this.shipperInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SenderRecipientPayment getRecipientInfo() {
        return this.recipientInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getDeliveryPrice() {
        return this.deliveryPrice;
    }

    public final PaymentTaskDetailData copy(String waybillNo, String bookingId, String taskCode, Double parcelTotalWeight, SenderRecipientPayment shipperInfo, SenderRecipientPayment recipientInfo, String productCode, String productName, Double deliveryPrice, ArrayList<MaaDropoffItem> items) {
        j.c(shipperInfo, "shipperInfo");
        j.c(recipientInfo, "recipientInfo");
        j.c(items, "items");
        return new PaymentTaskDetailData(waybillNo, bookingId, taskCode, parcelTotalWeight, shipperInfo, recipientInfo, productCode, productName, deliveryPrice, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentTaskDetailData)) {
            return false;
        }
        PaymentTaskDetailData paymentTaskDetailData = (PaymentTaskDetailData) other;
        return j.a((Object) this.waybillNo, (Object) paymentTaskDetailData.waybillNo) && j.a((Object) this.bookingId, (Object) paymentTaskDetailData.bookingId) && j.a((Object) this.taskCode, (Object) paymentTaskDetailData.taskCode) && j.a(this.parcelTotalWeight, paymentTaskDetailData.parcelTotalWeight) && j.a(this.shipperInfo, paymentTaskDetailData.shipperInfo) && j.a(this.recipientInfo, paymentTaskDetailData.recipientInfo) && j.a((Object) this.productCode, (Object) paymentTaskDetailData.productCode) && j.a((Object) this.productName, (Object) paymentTaskDetailData.productName) && j.a(this.deliveryPrice, paymentTaskDetailData.deliveryPrice) && j.a(this.items, paymentTaskDetailData.items);
    }

    public int hashCode() {
        String str = this.waybillNo;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.bookingId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.taskCode;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Double d2 = this.parcelTotalWeight;
        int iHashCode4 = (iHashCode3 + (d2 != null ? d2.hashCode() : 0)) * 31;
        SenderRecipientPayment senderRecipientPayment = this.shipperInfo;
        int iHashCode5 = (iHashCode4 + (senderRecipientPayment != null ? senderRecipientPayment.hashCode() : 0)) * 31;
        SenderRecipientPayment senderRecipientPayment2 = this.recipientInfo;
        int iHashCode6 = (iHashCode5 + (senderRecipientPayment2 != null ? senderRecipientPayment2.hashCode() : 0)) * 31;
        String str4 = this.productCode;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.productName;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Double d3 = this.deliveryPrice;
        int iHashCode9 = (iHashCode8 + (d3 != null ? d3.hashCode() : 0)) * 31;
        ArrayList<MaaDropoffItem> arrayList = this.items;
        return iHashCode9 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "PaymentTaskDetailData(waybillNo=" + this.waybillNo + ", bookingId=" + this.bookingId + ", taskCode=" + this.taskCode + ", parcelTotalWeight=" + this.parcelTotalWeight + ", shipperInfo=" + this.shipperInfo + ", recipientInfo=" + this.recipientInfo + ", productCode=" + this.productCode + ", productName=" + this.productName + ", deliveryPrice=" + this.deliveryPrice + ", items=" + this.items + ")";
    }

    public PaymentTaskDetailData(String str, String str2, String str3, Double d2, SenderRecipientPayment senderRecipientPayment, SenderRecipientPayment senderRecipientPayment2, String str4, String str5, Double d3, ArrayList<MaaDropoffItem> arrayList) {
        j.c(senderRecipientPayment, "shipperInfo");
        j.c(senderRecipientPayment2, "recipientInfo");
        j.c(arrayList, "items");
        this.waybillNo = str;
        this.bookingId = str2;
        this.taskCode = str3;
        this.parcelTotalWeight = d2;
        this.shipperInfo = senderRecipientPayment;
        this.recipientInfo = senderRecipientPayment2;
        this.productCode = str4;
        this.productName = str5;
        this.deliveryPrice = d3;
        this.items = arrayList;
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

    public final Double getParcelTotalWeight() {
        return this.parcelTotalWeight;
    }

    public final SenderRecipientPayment getShipperInfo() {
        return this.shipperInfo;
    }

    public final void setShipperInfo(SenderRecipientPayment senderRecipientPayment) {
        j.c(senderRecipientPayment, "<set-?>");
        this.shipperInfo = senderRecipientPayment;
    }

    public final SenderRecipientPayment getRecipientInfo() {
        return this.recipientInfo;
    }

    public final void setRecipientInfo(SenderRecipientPayment senderRecipientPayment) {
        j.c(senderRecipientPayment, "<set-?>");
        this.recipientInfo = senderRecipientPayment;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final Double getDeliveryPrice() {
        return this.deliveryPrice;
    }

    public final ArrayList<MaaDropoffItem> getItems() {
        return this.items;
    }
}
