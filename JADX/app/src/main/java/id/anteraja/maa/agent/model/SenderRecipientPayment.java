package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jq\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011¨\u00066"}, d2 = {"Lid/anteraja/maa/agent/model/SenderRecipientPayment;", "Ljava/io/Serializable;", "name", BuildConfig.FLAVOR, "phone", "address", "districtCode", "postcode", "districtName", "cityName", "proviceName", "zip", "geoloc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "getCityName", "setCityName", "getDistrictCode", "setDistrictCode", "getDistrictName", "setDistrictName", "getGeoloc", "setGeoloc", "getName", "setName", "getPhone", "setPhone", "getPostcode", "setPostcode", "getProviceName", "setProviceName", "getZip", "setZip", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class SenderRecipientPayment implements Serializable {
    private String address;

    @c(a = "city_name")
    private String cityName;

    @c(a = "district_code")
    private String districtCode;

    @c(a = "district_name")
    private String districtName;
    private String geoloc;
    private String name;
    private String phone;
    private String postcode;

    @c(a = "provice_name")
    private String proviceName;

    @c(a = "zip")
    private String zip;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGeoloc() {
        return this.geoloc;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDistrictCode() {
        return this.districtCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPostcode() {
        return this.postcode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDistrictName() {
        return this.districtName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCityName() {
        return this.cityName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getProviceName() {
        return this.proviceName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getZip() {
        return this.zip;
    }

    public final SenderRecipientPayment copy(String name, String phone, String address, String districtCode, String postcode, String districtName, String cityName, String proviceName, String zip, String geoloc) {
        j.c(name, "name");
        j.c(phone, "phone");
        j.c(address, "address");
        j.c(districtCode, "districtCode");
        j.c(postcode, "postcode");
        j.c(districtName, "districtName");
        j.c(cityName, "cityName");
        j.c(proviceName, "proviceName");
        return new SenderRecipientPayment(name, phone, address, districtCode, postcode, districtName, cityName, proviceName, zip, geoloc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SenderRecipientPayment)) {
            return false;
        }
        SenderRecipientPayment senderRecipientPayment = (SenderRecipientPayment) other;
        return j.a((Object) this.name, (Object) senderRecipientPayment.name) && j.a((Object) this.phone, (Object) senderRecipientPayment.phone) && j.a((Object) this.address, (Object) senderRecipientPayment.address) && j.a((Object) this.districtCode, (Object) senderRecipientPayment.districtCode) && j.a((Object) this.postcode, (Object) senderRecipientPayment.postcode) && j.a((Object) this.districtName, (Object) senderRecipientPayment.districtName) && j.a((Object) this.cityName, (Object) senderRecipientPayment.cityName) && j.a((Object) this.proviceName, (Object) senderRecipientPayment.proviceName) && j.a((Object) this.zip, (Object) senderRecipientPayment.zip) && j.a((Object) this.geoloc, (Object) senderRecipientPayment.geoloc);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.phone;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.address;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.districtCode;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.postcode;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.districtName;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.cityName;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.proviceName;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.zip;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.geoloc;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "SenderRecipientPayment(name=" + this.name + ", phone=" + this.phone + ", address=" + this.address + ", districtCode=" + this.districtCode + ", postcode=" + this.postcode + ", districtName=" + this.districtName + ", cityName=" + this.cityName + ", proviceName=" + this.proviceName + ", zip=" + this.zip + ", geoloc=" + this.geoloc + ")";
    }

    public SenderRecipientPayment(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        j.c(str, "name");
        j.c(str2, "phone");
        j.c(str3, "address");
        j.c(str4, "districtCode");
        j.c(str5, "postcode");
        j.c(str6, "districtName");
        j.c(str7, "cityName");
        j.c(str8, "proviceName");
        this.name = str;
        this.phone = str2;
        this.address = str3;
        this.districtCode = str4;
        this.postcode = str5;
        this.districtName = str6;
        this.cityName = str7;
        this.proviceName = str8;
        this.zip = str9;
        this.geoloc = str10;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        j.c(str, "<set-?>");
        this.name = str;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final void setPhone(String str) {
        j.c(str, "<set-?>");
        this.phone = str;
    }

    public final String getAddress() {
        return this.address;
    }

    public final void setAddress(String str) {
        j.c(str, "<set-?>");
        this.address = str;
    }

    public final String getDistrictCode() {
        return this.districtCode;
    }

    public final void setDistrictCode(String str) {
        j.c(str, "<set-?>");
        this.districtCode = str;
    }

    public final String getPostcode() {
        return this.postcode;
    }

    public final void setPostcode(String str) {
        j.c(str, "<set-?>");
        this.postcode = str;
    }

    public final String getDistrictName() {
        return this.districtName;
    }

    public final void setDistrictName(String str) {
        j.c(str, "<set-?>");
        this.districtName = str;
    }

    public final String getCityName() {
        return this.cityName;
    }

    public final void setCityName(String str) {
        j.c(str, "<set-?>");
        this.cityName = str;
    }

    public final String getProviceName() {
        return this.proviceName;
    }

    public final void setProviceName(String str) {
        j.c(str, "<set-?>");
        this.proviceName = str;
    }

    public final String getZip() {
        return this.zip;
    }

    public final void setZip(String str) {
        this.zip = str;
    }

    public final String getGeoloc() {
        return this.geoloc;
    }

    public final void setGeoloc(String str) {
        this.geoloc = str;
    }
}
