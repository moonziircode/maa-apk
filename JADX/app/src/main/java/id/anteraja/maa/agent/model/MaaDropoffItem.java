package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b,\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u00102\u001a\u00020\tHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u00104\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u00106\u001a\u00020\u000eHÆ\u0003Jt\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u00108J\u0013\u00109\u001a\u00020\u000e2\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020\u0007HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R\u001e\u0010\f\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b&\u0010\u001a\"\u0004\b'\u0010\u001cR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010\n\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b,\u0010\u001a\"\u0004\b-\u0010\u001c¨\u0006>"}, d2 = {"Lid/anteraja/maa/agent/model/MaaDropoffItem;", "Ljava/io/Serializable;", "itemName", BuildConfig.FLAVOR, "itemDesc", "itemCategory", "declaredValue", BuildConfig.FLAVOR, "weight", BuildConfig.FLAVOR, "width", "height", "length", "fragile", BuildConfig.FLAVOR, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;DLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Z)V", "getDeclaredValue", "()Ljava/lang/Integer;", "setDeclaredValue", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getFragile", "()Z", "setFragile", "(Z)V", "getHeight", "()Ljava/lang/Double;", "setHeight", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getItemCategory", "()Ljava/lang/String;", "setItemCategory", "(Ljava/lang/String;)V", "getItemDesc", "setItemDesc", "getItemName", "setItemName", "getLength", "setLength", "getWeight", "()D", "setWeight", "(D)V", "getWidth", "setWidth", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;DLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Z)Lid/anteraja/maa/agent/model/MaaDropoffItem;", "equals", "other", BuildConfig.FLAVOR, "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaDropoffItem implements Serializable {

    @c(a = "declared_value")
    private Integer declaredValue;
    private boolean fragile;
    private Double height;

    @c(a = "item_category")
    private String itemCategory;

    @c(a = "item_desc")
    private String itemDesc;

    @c(a = "item_name")
    private String itemName;
    private Double length;
    private double weight;
    private Double width;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemDesc() {
        return this.itemDesc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItemCategory() {
        return this.itemCategory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getDeclaredValue() {
        return this.declaredValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getLength() {
        return this.length;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getFragile() {
        return this.fragile;
    }

    public final MaaDropoffItem copy(String itemName, String itemDesc, String itemCategory, Integer declaredValue, double weight, Double width, Double height, Double length, boolean fragile) {
        j.c(itemName, "itemName");
        return new MaaDropoffItem(itemName, itemDesc, itemCategory, declaredValue, weight, width, height, length, fragile);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof MaaDropoffItem) {
                MaaDropoffItem maaDropoffItem = (MaaDropoffItem) other;
                if (j.a((Object) this.itemName, (Object) maaDropoffItem.itemName) && j.a((Object) this.itemDesc, (Object) maaDropoffItem.itemDesc) && j.a((Object) this.itemCategory, (Object) maaDropoffItem.itemCategory) && j.a(this.declaredValue, maaDropoffItem.declaredValue) && Double.compare(this.weight, maaDropoffItem.weight) == 0 && j.a(this.width, maaDropoffItem.width) && j.a(this.height, maaDropoffItem.height) && j.a(this.length, maaDropoffItem.length)) {
                    if (this.fragile == maaDropoffItem.fragile) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.itemName;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.itemDesc;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.itemCategory;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num = this.declaredValue;
        int iHashCode4 = (((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.weight)) * 31;
        Double d2 = this.width;
        int iHashCode5 = (iHashCode4 + (d2 != null ? d2.hashCode() : 0)) * 31;
        Double d3 = this.height;
        int iHashCode6 = (iHashCode5 + (d3 != null ? d3.hashCode() : 0)) * 31;
        Double d4 = this.length;
        int iHashCode7 = (iHashCode6 + (d4 != null ? d4.hashCode() : 0)) * 31;
        boolean z = this.fragile;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode7 + r1;
    }

    public String toString() {
        return "MaaDropoffItem(itemName=" + this.itemName + ", itemDesc=" + this.itemDesc + ", itemCategory=" + this.itemCategory + ", declaredValue=" + this.declaredValue + ", weight=" + this.weight + ", width=" + this.width + ", height=" + this.height + ", length=" + this.length + ", fragile=" + this.fragile + ")";
    }

    public MaaDropoffItem(String str, String str2, String str3, Integer num, double d2, Double d3, Double d4, Double d5, boolean z) {
        j.c(str, "itemName");
        this.itemName = str;
        this.itemDesc = str2;
        this.itemCategory = str3;
        this.declaredValue = num;
        this.weight = d2;
        this.width = d3;
        this.height = d4;
        this.length = d5;
        this.fragile = z;
    }

    public final String getItemName() {
        return this.itemName;
    }

    public final void setItemName(String str) {
        j.c(str, "<set-?>");
        this.itemName = str;
    }

    public /* synthetic */ MaaDropoffItem(String str, String str2, String str3, Integer num, double d2, Double d3, Double d4, Double d5, boolean z, int i, g gVar) {
        this(str, (i & 2) != 0 ? (String) null : str2, str3, (i & 8) != 0 ? (Integer) null : num, d2, d3, d4, d5, z);
    }

    public final String getItemDesc() {
        return this.itemDesc;
    }

    public final void setItemDesc(String str) {
        this.itemDesc = str;
    }

    public final String getItemCategory() {
        return this.itemCategory;
    }

    public final void setItemCategory(String str) {
        this.itemCategory = str;
    }

    public final Integer getDeclaredValue() {
        return this.declaredValue;
    }

    public final void setDeclaredValue(Integer num) {
        this.declaredValue = num;
    }

    public final double getWeight() {
        return this.weight;
    }

    public final void setWeight(double d2) {
        this.weight = d2;
    }

    public final Double getWidth() {
        return this.width;
    }

    public final void setWidth(Double d2) {
        this.width = d2;
    }

    public final Double getHeight() {
        return this.height;
    }

    public final void setHeight(Double d2) {
        this.height = d2;
    }

    public final Double getLength() {
        return this.length;
    }

    public final void setLength(Double d2) {
        this.length = d2;
    }

    public final boolean getFragile() {
        return this.fragile;
    }

    public final void setFragile(boolean z) {
        this.fragile = z;
    }
}
