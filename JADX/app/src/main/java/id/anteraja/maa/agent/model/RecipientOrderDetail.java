package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b4\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0013J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010;\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010=\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010>\u001a\u0004\u0018\u00010\tHÆ\u0003J\u008c\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010@J\u0013\u0010A\u001a\u00020\u000b2\b\u0010B\u001a\u0004\u0018\u00010CHÖ\u0003J\t\u0010D\u001a\u00020EHÖ\u0001J\t\u0010F\u001a\u00020\tHÖ\u0001R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b$\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006G"}, d2 = {"Lid/anteraja/maa/agent/model/RecipientOrderDetail;", "Ljava/io/Serializable;", "recipient", "Lid/anteraja/maa/agent/model/SenderRecipient;", "item", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "service", "Lid/anteraja/maa/agent/model/MaaTariff;", "note", BuildConfig.FLAVOR, "useInsurance", BuildConfig.FLAVOR, "insuranceItemCategory", "itemValue", BuildConfig.FLAVOR, "insurancePrice", "errMsgRec", "errMsgItem", "errMsgService", "(Lid/anteraja/maa/agent/model/SenderRecipient;Lid/anteraja/maa/agent/model/MaaDropoffItem;Lid/anteraja/maa/agent/model/MaaTariff;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getErrMsgItem", "()Ljava/lang/String;", "setErrMsgItem", "(Ljava/lang/String;)V", "getErrMsgRec", "setErrMsgRec", "getErrMsgService", "setErrMsgService", "getInsuranceItemCategory", "getInsurancePrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getItem", "()Lid/anteraja/maa/agent/model/MaaDropoffItem;", "setItem", "(Lid/anteraja/maa/agent/model/MaaDropoffItem;)V", "getItemValue", "getNote", "setNote", "getRecipient", "()Lid/anteraja/maa/agent/model/SenderRecipient;", "setRecipient", "(Lid/anteraja/maa/agent/model/SenderRecipient;)V", "getService", "()Lid/anteraja/maa/agent/model/MaaTariff;", "setService", "(Lid/anteraja/maa/agent/model/MaaTariff;)V", "getUseInsurance", "()Ljava/lang/Boolean;", "setUseInsurance", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lid/anteraja/maa/agent/model/SenderRecipient;Lid/anteraja/maa/agent/model/MaaDropoffItem;Lid/anteraja/maa/agent/model/MaaTariff;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lid/anteraja/maa/agent/model/RecipientOrderDetail;", "equals", "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class RecipientOrderDetail implements Serializable {
    private String errMsgItem;
    private String errMsgRec;
    private String errMsgService;
    private final String insuranceItemCategory;
    private final Double insurancePrice;
    private MaaDropoffItem item;
    private final Double itemValue;
    private String note;
    private SenderRecipient recipient;
    private MaaTariff service;
    private Boolean useInsurance;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SenderRecipient getRecipient() {
        return this.recipient;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getErrMsgItem() {
        return this.errMsgItem;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getErrMsgService() {
        return this.errMsgService;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MaaDropoffItem getItem() {
        return this.item;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MaaTariff getService() {
        return this.service;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getUseInsurance() {
        return this.useInsurance;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getInsuranceItemCategory() {
        return this.insuranceItemCategory;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getItemValue() {
        return this.itemValue;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getInsurancePrice() {
        return this.insurancePrice;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getErrMsgRec() {
        return this.errMsgRec;
    }

    public final RecipientOrderDetail copy(SenderRecipient recipient, MaaDropoffItem item, MaaTariff service, String note, Boolean useInsurance, String insuranceItemCategory, Double itemValue, Double insurancePrice, String errMsgRec, String errMsgItem, String errMsgService) {
        j.c(recipient, "recipient");
        j.c(item, "item");
        j.c(service, "service");
        return new RecipientOrderDetail(recipient, item, service, note, useInsurance, insuranceItemCategory, itemValue, insurancePrice, errMsgRec, errMsgItem, errMsgService);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecipientOrderDetail)) {
            return false;
        }
        RecipientOrderDetail recipientOrderDetail = (RecipientOrderDetail) other;
        return j.a(this.recipient, recipientOrderDetail.recipient) && j.a(this.item, recipientOrderDetail.item) && j.a(this.service, recipientOrderDetail.service) && j.a((Object) this.note, (Object) recipientOrderDetail.note) && j.a(this.useInsurance, recipientOrderDetail.useInsurance) && j.a((Object) this.insuranceItemCategory, (Object) recipientOrderDetail.insuranceItemCategory) && j.a(this.itemValue, recipientOrderDetail.itemValue) && j.a(this.insurancePrice, recipientOrderDetail.insurancePrice) && j.a((Object) this.errMsgRec, (Object) recipientOrderDetail.errMsgRec) && j.a((Object) this.errMsgItem, (Object) recipientOrderDetail.errMsgItem) && j.a((Object) this.errMsgService, (Object) recipientOrderDetail.errMsgService);
    }

    public int hashCode() {
        SenderRecipient senderRecipient = this.recipient;
        int iHashCode = (senderRecipient != null ? senderRecipient.hashCode() : 0) * 31;
        MaaDropoffItem maaDropoffItem = this.item;
        int iHashCode2 = (iHashCode + (maaDropoffItem != null ? maaDropoffItem.hashCode() : 0)) * 31;
        MaaTariff maaTariff = this.service;
        int iHashCode3 = (iHashCode2 + (maaTariff != null ? maaTariff.hashCode() : 0)) * 31;
        String str = this.note;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        Boolean bool = this.useInsurance;
        int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str2 = this.insuranceItemCategory;
        int iHashCode6 = (iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Double d2 = this.itemValue;
        int iHashCode7 = (iHashCode6 + (d2 != null ? d2.hashCode() : 0)) * 31;
        Double d3 = this.insurancePrice;
        int iHashCode8 = (iHashCode7 + (d3 != null ? d3.hashCode() : 0)) * 31;
        String str3 = this.errMsgRec;
        int iHashCode9 = (iHashCode8 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.errMsgItem;
        int iHashCode10 = (iHashCode9 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.errMsgService;
        return iHashCode10 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "RecipientOrderDetail(recipient=" + this.recipient + ", item=" + this.item + ", service=" + this.service + ", note=" + this.note + ", useInsurance=" + this.useInsurance + ", insuranceItemCategory=" + this.insuranceItemCategory + ", itemValue=" + this.itemValue + ", insurancePrice=" + this.insurancePrice + ", errMsgRec=" + this.errMsgRec + ", errMsgItem=" + this.errMsgItem + ", errMsgService=" + this.errMsgService + ")";
    }

    public RecipientOrderDetail(SenderRecipient senderRecipient, MaaDropoffItem maaDropoffItem, MaaTariff maaTariff, String str, Boolean bool, String str2, Double d2, Double d3, String str3, String str4, String str5) {
        j.c(senderRecipient, "recipient");
        j.c(maaDropoffItem, "item");
        j.c(maaTariff, "service");
        this.recipient = senderRecipient;
        this.item = maaDropoffItem;
        this.service = maaTariff;
        this.note = str;
        this.useInsurance = bool;
        this.insuranceItemCategory = str2;
        this.itemValue = d2;
        this.insurancePrice = d3;
        this.errMsgRec = str3;
        this.errMsgItem = str4;
        this.errMsgService = str5;
    }

    public final SenderRecipient getRecipient() {
        return this.recipient;
    }

    public final void setRecipient(SenderRecipient senderRecipient) {
        j.c(senderRecipient, "<set-?>");
        this.recipient = senderRecipient;
    }

    public final MaaDropoffItem getItem() {
        return this.item;
    }

    public final void setItem(MaaDropoffItem maaDropoffItem) {
        j.c(maaDropoffItem, "<set-?>");
        this.item = maaDropoffItem;
    }

    public final MaaTariff getService() {
        return this.service;
    }

    public final void setService(MaaTariff maaTariff) {
        j.c(maaTariff, "<set-?>");
        this.service = maaTariff;
    }

    public final String getNote() {
        return this.note;
    }

    public final void setNote(String str) {
        this.note = str;
    }

    public /* synthetic */ RecipientOrderDetail(SenderRecipient senderRecipient, MaaDropoffItem maaDropoffItem, MaaTariff maaTariff, String str, Boolean bool, String str2, Double d2, Double d3, String str3, String str4, String str5, int i, g gVar) {
        this(senderRecipient, maaDropoffItem, maaTariff, str, (i & 16) != 0 ? (Boolean) null : bool, (i & 32) != 0 ? (String) null : str2, (i & 64) != 0 ? (Double) null : d2, (i & 128) != 0 ? Double.valueOf(0.0d) : d3, str3, str4, str5);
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

    public final Double getItemValue() {
        return this.itemValue;
    }

    public final Double getInsurancePrice() {
        return this.insurancePrice;
    }

    public final String getErrMsgRec() {
        return this.errMsgRec;
    }

    public final void setErrMsgRec(String str) {
        this.errMsgRec = str;
    }

    public final String getErrMsgItem() {
        return this.errMsgItem;
    }

    public final void setErrMsgItem(String str) {
        this.errMsgItem = str;
    }

    public final String getErrMsgService() {
        return this.errMsgService;
    }

    public final void setErrMsgService(String str) {
        this.errMsgService = str;
    }
}
