package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003Ji\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006*"}, d2 = {"Lid/anteraja/maa/agent/model/MaaTariff;", "Ljava/io/Serializable;", "productCode", BuildConfig.FLAVOR, "productName", "duration", "deliveryPrice", BuildConfig.FLAVOR, "weight", "pickupStart", "pickupEnd", "notes", "status", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeliveryPrice", "()D", "getDuration", "()Ljava/lang/String;", "getNotes", "getPickupEnd", "getPickupStart", "getProductCode", "getProductName", "getStatus", "getWeight", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaTariff implements Serializable {

    @c(a = "delivery_price")
    private final double deliveryPrice;

    @c(a = "duration")
    private final String duration;
    private final String notes;

    @c(a = "pickup_end")
    private final String pickupEnd;

    @c(a = "pickup_start")
    private final String pickupStart;

    @c(a = "product_code")
    private final String productCode;

    @c(a = "product_name")
    private final String productName;
    private final String status;

    @c(a = "weight")
    private final double weight;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getDeliveryPrice() {
        return this.deliveryPrice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPickupStart() {
        return this.pickupStart;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPickupEnd() {
        return this.pickupEnd;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final MaaTariff copy(String productCode, String productName, String duration, double deliveryPrice, double weight, String pickupStart, String pickupEnd, String notes, String status) {
        j.c(productCode, "productCode");
        j.c(productName, "productName");
        j.c(duration, "duration");
        j.c(status, "status");
        return new MaaTariff(productCode, productName, duration, deliveryPrice, weight, pickupStart, pickupEnd, notes, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaaTariff)) {
            return false;
        }
        MaaTariff maaTariff = (MaaTariff) other;
        return j.a((Object) this.productCode, (Object) maaTariff.productCode) && j.a((Object) this.productName, (Object) maaTariff.productName) && j.a((Object) this.duration, (Object) maaTariff.duration) && Double.compare(this.deliveryPrice, maaTariff.deliveryPrice) == 0 && Double.compare(this.weight, maaTariff.weight) == 0 && j.a((Object) this.pickupStart, (Object) maaTariff.pickupStart) && j.a((Object) this.pickupEnd, (Object) maaTariff.pickupEnd) && j.a((Object) this.notes, (Object) maaTariff.notes) && j.a((Object) this.status, (Object) maaTariff.status);
    }

    public int hashCode() {
        String str = this.productCode;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.productName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.duration;
        int iHashCode3 = (((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.deliveryPrice)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.weight)) * 31;
        String str4 = this.pickupStart;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.pickupEnd;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.notes;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.status;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "MaaTariff(productCode=" + this.productCode + ", productName=" + this.productName + ", duration=" + this.duration + ", deliveryPrice=" + this.deliveryPrice + ", weight=" + this.weight + ", pickupStart=" + this.pickupStart + ", pickupEnd=" + this.pickupEnd + ", notes=" + this.notes + ", status=" + this.status + ")";
    }

    public MaaTariff(String str, String str2, String str3, double d2, double d3, String str4, String str5, String str6, String str7) {
        j.c(str, "productCode");
        j.c(str2, "productName");
        j.c(str3, "duration");
        j.c(str7, "status");
        this.productCode = str;
        this.productName = str2;
        this.duration = str3;
        this.deliveryPrice = d2;
        this.weight = d3;
        this.pickupStart = str4;
        this.pickupEnd = str5;
        this.notes = str6;
        this.status = str7;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final double getDeliveryPrice() {
        return this.deliveryPrice;
    }

    public final double getWeight() {
        return this.weight;
    }

    public final String getPickupStart() {
        return this.pickupStart;
    }

    public final String getPickupEnd() {
        return this.pickupEnd;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final String getStatus() {
        return this.status;
    }
}
