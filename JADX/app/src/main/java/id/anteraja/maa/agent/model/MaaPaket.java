package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b/\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0002\u0010\u0011J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u000fHÆ\u0003J\t\u00104\u001a\u00020\u000fHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u008b\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001J\u0013\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010AHÖ\u0003J\t\u0010B\u001a\u00020CHÖ\u0001J\t\u0010D\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001a\u0010\u0010\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010\u0015R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010\u0015R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u0010\u001d¨\u0006E"}, d2 = {"Lid/anteraja/maa/agent/model/MaaPaket;", "Ljava/io/Serializable;", "status", BuildConfig.FLAVOR, "awb", "sender", "senderAddress", "senderPhone", "recipient", "recipientAddress", "recipientPhone", "item", "type", "dimension", "weight", BuildConfig.FLAVOR, "price", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DD)V", "getAwb", "()Ljava/lang/String;", "setAwb", "(Ljava/lang/String;)V", "getDimension", "setDimension", "getItem", "setItem", "getPrice", "()D", "setPrice", "(D)V", "getRecipient", "setRecipient", "getRecipientAddress", "setRecipientAddress", "getRecipientPhone", "setRecipientPhone", "getSender", "setSender", "getSenderAddress", "setSenderAddress", "getSenderPhone", "setSenderPhone", "getStatus", "setStatus", "getType", "setType", "getWeight", "setWeight", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaPaket implements Serializable {
    private String awb;
    private String dimension;
    private String item;
    private double price;
    private String recipient;
    private String recipientAddress;
    private String recipientPhone;
    private String sender;
    private String senderAddress;
    private String senderPhone;
    private String status;
    private String type;
    private double weight;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDimension() {
        return this.dimension;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAwb() {
        return this.awb;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSender() {
        return this.sender;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSenderAddress() {
        return this.senderAddress;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSenderPhone() {
        return this.senderPhone;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRecipient() {
        return this.recipient;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRecipientAddress() {
        return this.recipientAddress;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRecipientPhone() {
        return this.recipientPhone;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getItem() {
        return this.item;
    }

    public final MaaPaket copy(String status, String awb, String sender, String senderAddress, String senderPhone, String recipient, String recipientAddress, String recipientPhone, String item, String type, String dimension, double weight, double price) {
        j.c(status, "status");
        j.c(awb, "awb");
        j.c(sender, "sender");
        j.c(senderAddress, "senderAddress");
        j.c(senderPhone, "senderPhone");
        j.c(recipient, "recipient");
        j.c(recipientAddress, "recipientAddress");
        j.c(recipientPhone, "recipientPhone");
        j.c(item, "item");
        j.c(type, "type");
        j.c(dimension, "dimension");
        return new MaaPaket(status, awb, sender, senderAddress, senderPhone, recipient, recipientAddress, recipientPhone, item, type, dimension, weight, price);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaaPaket)) {
            return false;
        }
        MaaPaket maaPaket = (MaaPaket) other;
        return j.a((Object) this.status, (Object) maaPaket.status) && j.a((Object) this.awb, (Object) maaPaket.awb) && j.a((Object) this.sender, (Object) maaPaket.sender) && j.a((Object) this.senderAddress, (Object) maaPaket.senderAddress) && j.a((Object) this.senderPhone, (Object) maaPaket.senderPhone) && j.a((Object) this.recipient, (Object) maaPaket.recipient) && j.a((Object) this.recipientAddress, (Object) maaPaket.recipientAddress) && j.a((Object) this.recipientPhone, (Object) maaPaket.recipientPhone) && j.a((Object) this.item, (Object) maaPaket.item) && j.a((Object) this.type, (Object) maaPaket.type) && j.a((Object) this.dimension, (Object) maaPaket.dimension) && Double.compare(this.weight, maaPaket.weight) == 0 && Double.compare(this.price, maaPaket.price) == 0;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.awb;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.sender;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.senderAddress;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.senderPhone;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.recipient;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.recipientAddress;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.recipientPhone;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.item;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.type;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.dimension;
        return ((((iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.weight)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.price);
    }

    public String toString() {
        return "MaaPaket(status=" + this.status + ", awb=" + this.awb + ", sender=" + this.sender + ", senderAddress=" + this.senderAddress + ", senderPhone=" + this.senderPhone + ", recipient=" + this.recipient + ", recipientAddress=" + this.recipientAddress + ", recipientPhone=" + this.recipientPhone + ", item=" + this.item + ", type=" + this.type + ", dimension=" + this.dimension + ", weight=" + this.weight + ", price=" + this.price + ")";
    }

    public MaaPaket(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, double d2, double d3) {
        j.c(str, "status");
        j.c(str2, "awb");
        j.c(str3, "sender");
        j.c(str4, "senderAddress");
        j.c(str5, "senderPhone");
        j.c(str6, "recipient");
        j.c(str7, "recipientAddress");
        j.c(str8, "recipientPhone");
        j.c(str9, "item");
        j.c(str10, "type");
        j.c(str11, "dimension");
        this.status = str;
        this.awb = str2;
        this.sender = str3;
        this.senderAddress = str4;
        this.senderPhone = str5;
        this.recipient = str6;
        this.recipientAddress = str7;
        this.recipientPhone = str8;
        this.item = str9;
        this.type = str10;
        this.dimension = str11;
        this.weight = d2;
        this.price = d3;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String str) {
        j.c(str, "<set-?>");
        this.status = str;
    }

    public final String getAwb() {
        return this.awb;
    }

    public final void setAwb(String str) {
        j.c(str, "<set-?>");
        this.awb = str;
    }

    public final String getSender() {
        return this.sender;
    }

    public final void setSender(String str) {
        j.c(str, "<set-?>");
        this.sender = str;
    }

    public final String getSenderAddress() {
        return this.senderAddress;
    }

    public final void setSenderAddress(String str) {
        j.c(str, "<set-?>");
        this.senderAddress = str;
    }

    public final String getSenderPhone() {
        return this.senderPhone;
    }

    public final void setSenderPhone(String str) {
        j.c(str, "<set-?>");
        this.senderPhone = str;
    }

    public final String getRecipient() {
        return this.recipient;
    }

    public final void setRecipient(String str) {
        j.c(str, "<set-?>");
        this.recipient = str;
    }

    public final String getRecipientAddress() {
        return this.recipientAddress;
    }

    public final void setRecipientAddress(String str) {
        j.c(str, "<set-?>");
        this.recipientAddress = str;
    }

    public final String getRecipientPhone() {
        return this.recipientPhone;
    }

    public final void setRecipientPhone(String str) {
        j.c(str, "<set-?>");
        this.recipientPhone = str;
    }

    public final String getItem() {
        return this.item;
    }

    public final void setItem(String str) {
        j.c(str, "<set-?>");
        this.item = str;
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String str) {
        j.c(str, "<set-?>");
        this.type = str;
    }

    public final String getDimension() {
        return this.dimension;
    }

    public final void setDimension(String str) {
        j.c(str, "<set-?>");
        this.dimension = str;
    }

    public final double getWeight() {
        return this.weight;
    }

    public final void setWeight(double d2) {
        this.weight = d2;
    }

    public /* synthetic */ MaaPaket(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, double d2, double d3, int i, g gVar) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, d2, (i & 4096) != 0 ? 0.0d : d3);
    }

    public final double getPrice() {
        return this.price;
    }

    public final void setPrice(double d2) {
        this.price = d2;
    }
}
