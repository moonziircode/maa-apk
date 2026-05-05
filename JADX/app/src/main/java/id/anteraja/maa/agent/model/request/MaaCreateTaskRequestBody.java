package id.anteraja.maa.agent.model.request;

import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.SenderRecipient;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b4\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0018R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR \u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R*\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001a\"\u0004\b1\u0010\u001cR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001a\"\u0004\b3\u0010\u001cR\"\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b4\u0010&\"\u0004\b5\u0010(R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001e\"\u0004\b7\u0010 R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u0010\u001cR\u001e\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010;\"\u0004\b?\u0010=R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010D\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lid/anteraja/maa/agent/model/request/MaaCreateTaskRequestBody;", "Ljava/io/Serializable;", "productCode", BuildConfig.FLAVOR, "deliveryPrice", BuildConfig.FLAVOR, "parcelTotalWeight", "agentStaffId", "shipperInfo", "Lid/anteraja/maa/agent/model/SenderRecipient;", "recipientInfo", "items", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "Lkotlin/collections/ArrayList;", "note", "useInsurance", BuildConfig.FLAVOR, "insuranceItemCategory", "itemValue", "insurancePrice", "packing", "packingPrice", "flightNumber", "(Ljava/lang/String;DDLjava/lang/String;Lid/anteraja/maa/agent/model/SenderRecipient;Lid/anteraja/maa/agent/model/SenderRecipient;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "getAgentStaffId", "()Ljava/lang/String;", "setAgentStaffId", "(Ljava/lang/String;)V", "getDeliveryPrice", "()D", "setDeliveryPrice", "(D)V", "getFlightNumber", "setFlightNumber", "getInsuranceItemCategory", "setInsuranceItemCategory", "getInsurancePrice", "()Ljava/lang/Double;", "setInsurancePrice", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getItemValue", "setItemValue", "getItems", "()Ljava/util/ArrayList;", "setItems", "(Ljava/util/ArrayList;)V", "getNote", "setNote", "getPacking", "setPacking", "getPackingPrice", "setPackingPrice", "getParcelTotalWeight", "setParcelTotalWeight", "getProductCode", "setProductCode", "getRecipientInfo", "()Lid/anteraja/maa/agent/model/SenderRecipient;", "setRecipientInfo", "(Lid/anteraja/maa/agent/model/SenderRecipient;)V", "getShipperInfo", "setShipperInfo", "getUseInsurance", "()Ljava/lang/Boolean;", "setUseInsurance", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCreateTaskRequestBody implements Serializable {

    @c(a = "agent_staff_id")
    private String agentStaffId;

    @c(a = "delivery_price")
    private double deliveryPrice;

    @c(a = "flight_number")
    private String flightNumber;

    @c(a = "insurance_item_category")
    private String insuranceItemCategory;

    @c(a = "insurance_price")
    private Double insurancePrice;

    @c(a = "item_value")
    private Double itemValue;
    private ArrayList<MaaDropoffItem> items;
    private String note;
    private String packing;

    @c(a = "packing_price")
    private Double packingPrice;

    @c(a = "parcel_total_weight")
    private double parcelTotalWeight;

    @c(a = "product_code")
    private String productCode;

    @c(a = "receiver_info")
    private SenderRecipient recipientInfo;

    @c(a = "shipper_info")
    private SenderRecipient shipperInfo;

    @c(a = "use_insurance")
    private Boolean useInsurance;

    public MaaCreateTaskRequestBody(String str, double d2, double d3, String str2, SenderRecipient senderRecipient, SenderRecipient senderRecipient2, ArrayList<MaaDropoffItem> arrayList, String str3, Boolean bool, String str4, Double d4, Double d5, String str5, Double d6, String str6) {
        j.c(str, "productCode");
        j.c(str2, "agentStaffId");
        j.c(senderRecipient, "shipperInfo");
        j.c(senderRecipient2, "recipientInfo");
        j.c(arrayList, "items");
        this.productCode = str;
        this.deliveryPrice = d2;
        this.parcelTotalWeight = d3;
        this.agentStaffId = str2;
        this.shipperInfo = senderRecipient;
        this.recipientInfo = senderRecipient2;
        this.items = arrayList;
        this.note = str3;
        this.useInsurance = bool;
        this.insuranceItemCategory = str4;
        this.itemValue = d4;
        this.insurancePrice = d5;
        this.packing = str5;
        this.packingPrice = d6;
        this.flightNumber = str6;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final void setProductCode(String str) {
        j.c(str, "<set-?>");
        this.productCode = str;
    }

    public final double getDeliveryPrice() {
        return this.deliveryPrice;
    }

    public final void setDeliveryPrice(double d2) {
        this.deliveryPrice = d2;
    }

    public final double getParcelTotalWeight() {
        return this.parcelTotalWeight;
    }

    public final void setParcelTotalWeight(double d2) {
        this.parcelTotalWeight = d2;
    }

    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    public final void setAgentStaffId(String str) {
        j.c(str, "<set-?>");
        this.agentStaffId = str;
    }

    public final SenderRecipient getShipperInfo() {
        return this.shipperInfo;
    }

    public final void setShipperInfo(SenderRecipient senderRecipient) {
        j.c(senderRecipient, "<set-?>");
        this.shipperInfo = senderRecipient;
    }

    public final SenderRecipient getRecipientInfo() {
        return this.recipientInfo;
    }

    public final void setRecipientInfo(SenderRecipient senderRecipient) {
        j.c(senderRecipient, "<set-?>");
        this.recipientInfo = senderRecipient;
    }

    public final ArrayList<MaaDropoffItem> getItems() {
        return this.items;
    }

    public final void setItems(ArrayList<MaaDropoffItem> arrayList) {
        j.c(arrayList, "<set-?>");
        this.items = arrayList;
    }

    public /* synthetic */ MaaCreateTaskRequestBody(String str, double d2, double d3, String str2, SenderRecipient senderRecipient, SenderRecipient senderRecipient2, ArrayList arrayList, String str3, Boolean bool, String str4, Double d4, Double d5, String str5, Double d6, String str6, int i, g gVar) {
        this(str, d2, d3, str2, senderRecipient, senderRecipient2, arrayList, (i & 128) != 0 ? (String) null : str3, (i & 256) != 0 ? (Boolean) null : bool, (i & 512) != 0 ? (String) null : str4, (i & 1024) != 0 ? (Double) null : d4, (i & RecyclerView.f.FLAG_MOVED) != 0 ? Double.valueOf(0.0d) : d5, (i & 4096) != 0 ? (String) null : str5, (i & 8192) != 0 ? Double.valueOf(0.0d) : d6, (i & 16384) != 0 ? (String) null : str6);
    }

    public final String getNote() {
        return this.note;
    }

    public final void setNote(String str) {
        this.note = str;
    }

    public final Boolean getUseInsurance() {
        return this.useInsurance;
    }

    public final void setUseInsurance(Boolean bool) {
        this.useInsurance = bool;
    }

    public final String getInsuranceItemCategory() {
        return this.insuranceItemCategory;
    }

    public final void setInsuranceItemCategory(String str) {
        this.insuranceItemCategory = str;
    }

    public final Double getItemValue() {
        return this.itemValue;
    }

    public final void setItemValue(Double d2) {
        this.itemValue = d2;
    }

    public final Double getInsurancePrice() {
        return this.insurancePrice;
    }

    public final void setInsurancePrice(Double d2) {
        this.insurancePrice = d2;
    }

    public final String getPacking() {
        return this.packing;
    }

    public final void setPacking(String str) {
        this.packing = str;
    }

    public final Double getPackingPrice() {
        return this.packingPrice;
    }

    public final void setPackingPrice(Double d2) {
        this.packingPrice = d2;
    }

    public final String getFlightNumber() {
        return this.flightNumber;
    }

    public final void setFlightNumber(String str) {
        this.flightNumber = str;
    }
}
