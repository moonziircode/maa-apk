package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaDropoffItem$$ExternalSynthetic0;
import id.anteraja.maa.agent.model.MaaRecipient;
import id.anteraja.maa.agent.model.MaaShipper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\t\u00104\u001a\u00020\rHÆ\u0003J\u0019\u00105\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011HÆ\u0003J\u0081\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001e\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR!\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001dR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017¨\u0006="}, d2 = {"Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;", BuildConfig.FLAVOR, "waybillNo", BuildConfig.FLAVOR, "sourceOrderNo", "productCode", "clientCode", "totWeight", BuildConfig.FLAVOR, "dlvPrice", "shipperInfo", "Lid/anteraja/maa/agent/model/MaaShipper;", "recipientInfo", "Lid/anteraja/maa/agent/model/MaaRecipient;", "items", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "Lkotlin/collections/ArrayList;", "claimMsg", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLid/anteraja/maa/agent/model/MaaShipper;Lid/anteraja/maa/agent/model/MaaRecipient;Ljava/util/ArrayList;Ljava/lang/String;)V", "getClaimMsg", "()Ljava/lang/String;", "setClaimMsg", "(Ljava/lang/String;)V", "getClientCode", "setClientCode", "getDlvPrice", "()D", "setDlvPrice", "(D)V", "getItems", "()Ljava/util/ArrayList;", "getProductCode", "setProductCode", "getRecipientInfo", "()Lid/anteraja/maa/agent/model/MaaRecipient;", "getShipperInfo", "()Lid/anteraja/maa/agent/model/MaaShipper;", "getSourceOrderNo", "setSourceOrderNo", "getTotWeight", "setTotWeight", "getWaybillNo", "setWaybillNo", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class TaskBulkyDetail {
    private String claimMsg;

    @c(a = "client")
    private String clientCode;

    @c(a = "delivery_price")
    private double dlvPrice;
    private final ArrayList<MaaDropoffItem> items;

    @c(a = "product_code")
    private String productCode;

    @c(a = "receiver_info")
    private final MaaRecipient recipientInfo;

    @c(a = "shipper_info")
    private final MaaShipper shipperInfo;

    @c(a = "source_order_no")
    private String sourceOrderNo;

    @c(a = "parcel_total_weight")
    private double totWeight;

    @c(a = "waybill_no")
    private String waybillNo;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWaybillNo() {
        return this.waybillNo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getClaimMsg() {
        return this.claimMsg;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSourceOrderNo() {
        return this.sourceOrderNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClientCode() {
        return this.clientCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getTotWeight() {
        return this.totWeight;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getDlvPrice() {
        return this.dlvPrice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MaaShipper getShipperInfo() {
        return this.shipperInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MaaRecipient getRecipientInfo() {
        return this.recipientInfo;
    }

    public final ArrayList<MaaDropoffItem> component9() {
        return this.items;
    }

    public final TaskBulkyDetail copy(String waybillNo, String sourceOrderNo, String productCode, String clientCode, double totWeight, double dlvPrice, MaaShipper shipperInfo, MaaRecipient recipientInfo, ArrayList<MaaDropoffItem> items, String claimMsg) {
        j.c(productCode, "productCode");
        j.c(clientCode, "clientCode");
        j.c(shipperInfo, "shipperInfo");
        j.c(recipientInfo, "recipientInfo");
        j.c(items, "items");
        j.c(claimMsg, "claimMsg");
        return new TaskBulkyDetail(waybillNo, sourceOrderNo, productCode, clientCode, totWeight, dlvPrice, shipperInfo, recipientInfo, items, claimMsg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskBulkyDetail)) {
            return false;
        }
        TaskBulkyDetail taskBulkyDetail = (TaskBulkyDetail) other;
        return j.a((Object) this.waybillNo, (Object) taskBulkyDetail.waybillNo) && j.a((Object) this.sourceOrderNo, (Object) taskBulkyDetail.sourceOrderNo) && j.a((Object) this.productCode, (Object) taskBulkyDetail.productCode) && j.a((Object) this.clientCode, (Object) taskBulkyDetail.clientCode) && Double.compare(this.totWeight, taskBulkyDetail.totWeight) == 0 && Double.compare(this.dlvPrice, taskBulkyDetail.dlvPrice) == 0 && j.a(this.shipperInfo, taskBulkyDetail.shipperInfo) && j.a(this.recipientInfo, taskBulkyDetail.recipientInfo) && j.a(this.items, taskBulkyDetail.items) && j.a((Object) this.claimMsg, (Object) taskBulkyDetail.claimMsg);
    }

    public int hashCode() {
        String str = this.waybillNo;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.sourceOrderNo;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.productCode;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.clientCode;
        int iHashCode4 = (((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.totWeight)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.dlvPrice)) * 31;
        MaaShipper maaShipper = this.shipperInfo;
        int iHashCode5 = (iHashCode4 + (maaShipper != null ? maaShipper.hashCode() : 0)) * 31;
        MaaRecipient maaRecipient = this.recipientInfo;
        int iHashCode6 = (iHashCode5 + (maaRecipient != null ? maaRecipient.hashCode() : 0)) * 31;
        ArrayList<MaaDropoffItem> arrayList = this.items;
        int iHashCode7 = (iHashCode6 + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        String str5 = this.claimMsg;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "TaskBulkyDetail(waybillNo=" + this.waybillNo + ", sourceOrderNo=" + this.sourceOrderNo + ", productCode=" + this.productCode + ", clientCode=" + this.clientCode + ", totWeight=" + this.totWeight + ", dlvPrice=" + this.dlvPrice + ", shipperInfo=" + this.shipperInfo + ", recipientInfo=" + this.recipientInfo + ", items=" + this.items + ", claimMsg=" + this.claimMsg + ")";
    }

    public TaskBulkyDetail(String str, String str2, String str3, String str4, double d2, double d3, MaaShipper maaShipper, MaaRecipient maaRecipient, ArrayList<MaaDropoffItem> arrayList, String str5) {
        j.c(str3, "productCode");
        j.c(str4, "clientCode");
        j.c(maaShipper, "shipperInfo");
        j.c(maaRecipient, "recipientInfo");
        j.c(arrayList, "items");
        j.c(str5, "claimMsg");
        this.waybillNo = str;
        this.sourceOrderNo = str2;
        this.productCode = str3;
        this.clientCode = str4;
        this.totWeight = d2;
        this.dlvPrice = d3;
        this.shipperInfo = maaShipper;
        this.recipientInfo = maaRecipient;
        this.items = arrayList;
        this.claimMsg = str5;
    }

    public final String getWaybillNo() {
        return this.waybillNo;
    }

    public final void setWaybillNo(String str) {
        this.waybillNo = str;
    }

    public final String getSourceOrderNo() {
        return this.sourceOrderNo;
    }

    public final void setSourceOrderNo(String str) {
        this.sourceOrderNo = str;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final void setProductCode(String str) {
        j.c(str, "<set-?>");
        this.productCode = str;
    }

    public final String getClientCode() {
        return this.clientCode;
    }

    public final void setClientCode(String str) {
        j.c(str, "<set-?>");
        this.clientCode = str;
    }

    public final double getTotWeight() {
        return this.totWeight;
    }

    public final void setTotWeight(double d2) {
        this.totWeight = d2;
    }

    public final double getDlvPrice() {
        return this.dlvPrice;
    }

    public final void setDlvPrice(double d2) {
        this.dlvPrice = d2;
    }

    public final MaaShipper getShipperInfo() {
        return this.shipperInfo;
    }

    public final MaaRecipient getRecipientInfo() {
        return this.recipientInfo;
    }

    public final ArrayList<MaaDropoffItem> getItems() {
        return this.items;
    }

    public final String getClaimMsg() {
        return this.claimMsg;
    }

    public final void setClaimMsg(String str) {
        j.c(str, "<set-?>");
        this.claimMsg = str;
    }
}
