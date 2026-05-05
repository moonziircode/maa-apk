package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006&"}, d2 = {"Lid/anteraja/maa/agent/model/SenderRecipient;", "Ljava/io/Serializable;", "name", BuildConfig.FLAVOR, "phone", "address", "districtCode", "postcode", "geoloc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "getDistrictCode", "setDistrictCode", "getGeoloc", "setGeoloc", "getName", "setName", "getPhone", "setPhone", "getPostcode", "setPostcode", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class SenderRecipient implements Serializable {
    private String address;

    @c(a = "district_code")
    private String districtCode;
    private String geoloc;
    private String name;
    private String phone;
    private String postcode;

    public static /* synthetic */ SenderRecipient copy$default(SenderRecipient senderRecipient, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = senderRecipient.name;
        }
        if ((i & 2) != 0) {
            str2 = senderRecipient.phone;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = senderRecipient.address;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = senderRecipient.districtCode;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = senderRecipient.postcode;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = senderRecipient.geoloc;
        }
        return senderRecipient.copy(str, str7, str8, str9, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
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
    public final String getGeoloc() {
        return this.geoloc;
    }

    public final SenderRecipient copy(String name, String phone, String address, String districtCode, String postcode, String geoloc) {
        j.c(name, "name");
        j.c(phone, "phone");
        j.c(address, "address");
        j.c(districtCode, "districtCode");
        j.c(postcode, "postcode");
        return new SenderRecipient(name, phone, address, districtCode, postcode, geoloc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SenderRecipient)) {
            return false;
        }
        SenderRecipient senderRecipient = (SenderRecipient) other;
        return j.a((Object) this.name, (Object) senderRecipient.name) && j.a((Object) this.phone, (Object) senderRecipient.phone) && j.a((Object) this.address, (Object) senderRecipient.address) && j.a((Object) this.districtCode, (Object) senderRecipient.districtCode) && j.a((Object) this.postcode, (Object) senderRecipient.postcode) && j.a((Object) this.geoloc, (Object) senderRecipient.geoloc);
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
        String str6 = this.geoloc;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "SenderRecipient(name=" + this.name + ", phone=" + this.phone + ", address=" + this.address + ", districtCode=" + this.districtCode + ", postcode=" + this.postcode + ", geoloc=" + this.geoloc + ")";
    }

    public SenderRecipient(String str, String str2, String str3, String str4, String str5, String str6) {
        j.c(str, "name");
        j.c(str2, "phone");
        j.c(str3, "address");
        j.c(str4, "districtCode");
        j.c(str5, "postcode");
        this.name = str;
        this.phone = str2;
        this.address = str3;
        this.districtCode = str4;
        this.postcode = str5;
        this.geoloc = str6;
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

    public final String getGeoloc() {
        return this.geoloc;
    }

    public final void setGeoloc(String str) {
        this.geoloc = str;
    }
}
