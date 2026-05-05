package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\""}, d2 = {"Lid/anteraja/maa/agent/model/AddressInfo;", "Ljava/io/Serializable;", "address", BuildConfig.FLAVOR, "postcode", "districtCode", "districtName", "cityName", "provinceName", "geoloc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "getCityName", "getDistrictCode", "getDistrictName", "getGeoloc", "getPostcode", "getProvinceName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class AddressInfo implements Serializable {

    @c(a = "customer_address")
    private final String address;

    @c(a = "city_name")
    private final String cityName;

    @c(a = "district_code")
    private final String districtCode;

    @c(a = "district_name")
    private final String districtName;
    private final String geoloc;

    @c(a = "customer_postcode")
    private final String postcode;

    @c(a = "province_name")
    private final String provinceName;

    public static /* synthetic */ AddressInfo copy$default(AddressInfo addressInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = addressInfo.address;
        }
        if ((i & 2) != 0) {
            str2 = addressInfo.postcode;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = addressInfo.districtCode;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = addressInfo.districtName;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = addressInfo.cityName;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = addressInfo.provinceName;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = addressInfo.geoloc;
        }
        return addressInfo.copy(str, str8, str9, str10, str11, str12, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPostcode() {
        return this.postcode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDistrictCode() {
        return this.districtCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDistrictName() {
        return this.districtName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCityName() {
        return this.cityName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProvinceName() {
        return this.provinceName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGeoloc() {
        return this.geoloc;
    }

    public final AddressInfo copy(String address, String postcode, String districtCode, String districtName, String cityName, String provinceName, String geoloc) {
        j.c(address, "address");
        j.c(postcode, "postcode");
        j.c(districtCode, "districtCode");
        j.c(districtName, "districtName");
        j.c(cityName, "cityName");
        j.c(provinceName, "provinceName");
        return new AddressInfo(address, postcode, districtCode, districtName, cityName, provinceName, geoloc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressInfo)) {
            return false;
        }
        AddressInfo addressInfo = (AddressInfo) other;
        return j.a((Object) this.address, (Object) addressInfo.address) && j.a((Object) this.postcode, (Object) addressInfo.postcode) && j.a((Object) this.districtCode, (Object) addressInfo.districtCode) && j.a((Object) this.districtName, (Object) addressInfo.districtName) && j.a((Object) this.cityName, (Object) addressInfo.cityName) && j.a((Object) this.provinceName, (Object) addressInfo.provinceName) && j.a((Object) this.geoloc, (Object) addressInfo.geoloc);
    }

    public int hashCode() {
        String str = this.address;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.postcode;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.districtCode;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.districtName;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.cityName;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.provinceName;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.geoloc;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "AddressInfo(address=" + this.address + ", postcode=" + this.postcode + ", districtCode=" + this.districtCode + ", districtName=" + this.districtName + ", cityName=" + this.cityName + ", provinceName=" + this.provinceName + ", geoloc=" + this.geoloc + ")";
    }

    public AddressInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        j.c(str, "address");
        j.c(str2, "postcode");
        j.c(str3, "districtCode");
        j.c(str4, "districtName");
        j.c(str5, "cityName");
        j.c(str6, "provinceName");
        this.address = str;
        this.postcode = str2;
        this.districtCode = str3;
        this.districtName = str4;
        this.cityName = str5;
        this.provinceName = str6;
        this.geoloc = str7;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getPostcode() {
        return this.postcode;
    }

    public final String getDistrictCode() {
        return this.districtCode;
    }

    public final String getDistrictName() {
        return this.districtName;
    }

    public final String getCityName() {
        return this.cityName;
    }

    public final String getProvinceName() {
        return this.provinceName;
    }

    public /* synthetic */ AddressInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, g gVar) {
        this(str, str2, str3, (i & 8) != 0 ? BuildConfig.FLAVOR : str4, (i & 16) != 0 ? BuildConfig.FLAVOR : str5, (i & 32) != 0 ? BuildConfig.FLAVOR : str6, (i & 64) != 0 ? BuildConfig.FLAVOR : str7);
    }

    public final String getGeoloc() {
        return this.geoloc;
    }
}
