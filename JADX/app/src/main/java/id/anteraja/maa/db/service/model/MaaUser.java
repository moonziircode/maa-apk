package id.anteraja.maa.db.service.model;

import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b9\b\u0007\u0018\u00002\u00020\u0001B¡\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010 R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0016\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0016\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0016\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0016\u0010\u0011\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0016\u0010\u0018\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0016\u0010\u0014\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0016\u0010\u001b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0016\u0010\u001c\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u0016\u0010\u0017\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\"R\u0016\u0010\u001a\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\"R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\"R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"R\u0016\u0010\u0016\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\"R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\"R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\"R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\"R\u0016\u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\"R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\"R\u0016\u0010\u0019\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\"R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\"¨\u0006>"}, d2 = {"Lid/anteraja/maa/db/service/model/MaaUser;", "Ljava/io/Serializable;", "id", BuildConfig.FLAVOR, "userId", BuildConfig.FLAVOR, "phoneNo", "isParent", "agentShopName", "email", "agentNik", "agentId", "agentStaffId", "agentShopAddress", "agentShopDistrict", "agentShopDistrictName", "agentShopCity", "agentShopPostcode", "name", "insurance", "cashEnabled", "packingServiceEnabled", "mainBusiness", "flightCodeEnabled", "bizaOrderEnabled", "ratingEnabled", "hasChangedPassword", "claimBulkyEnabled", "createOrderEnabled", "mitraTitipPickupEnabled", "mitraDispatchDeliveryEnabled", "jointPoint", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAgentId", "()Ljava/lang/String;", "getAgentNik", "getAgentShopAddress", "getAgentShopCity", "getAgentShopDistrict", "getAgentShopDistrictName", "getAgentShopName", "getAgentShopPostcode", "getAgentStaffId", "getBizaOrderEnabled", "getCashEnabled", "getClaimBulkyEnabled", "getCreateOrderEnabled", "getEmail", "getFlightCodeEnabled", "getHasChangedPassword", "getId", "()I", "getInsurance", "getJointPoint", "getMainBusiness", "getMitraDispatchDeliveryEnabled", "getMitraTitipPickupEnabled", "getName", "getPackingServiceEnabled", "getPhoneNo", "getRatingEnabled", "getUserId", "db_release"}, k = 1, mv = {1, 1, 15})
public final class MaaUser implements Serializable {

    @c(a = "agent_id")
    private final String agentId;

    @c(a = "agent_nik")
    private final String agentNik;

    @c(a = "agent_shop_address")
    private final String agentShopAddress;

    @c(a = "agent_shop_city")
    private final String agentShopCity;

    @c(a = "agent_shop_district")
    private final String agentShopDistrict;

    @c(a = "agent_shop_district_name")
    private final String agentShopDistrictName;

    @c(a = "agent_shop_name")
    private final String agentShopName;

    @c(a = "agent_shop_postcode")
    private final String agentShopPostcode;

    @c(a = "agent_staff_id")
    private final String agentStaffId;

    @c(a = "biza_order_enabled")
    private final String bizaOrderEnabled;

    @c(a = "cash_enabled")
    private final String cashEnabled;

    @c(a = "claim_bulky_enabled")
    private final String claimBulkyEnabled;

    @c(a = "create_order_enabled")
    private final String createOrderEnabled;
    private final String email;

    @c(a = "flight_code_field_enabled")
    private final String flightCodeEnabled;

    @c(a = "has_change_password")
    private final String hasChangedPassword;
    private final int id;
    private final String insurance;

    @c(a = "is_parent")
    private final String isParent;

    @c(a = "joint_point")
    private final String jointPoint;

    @c(a = "main_business_code")
    private final String mainBusiness;

    @c(a = "mitra_dispatch_delivery_enabled")
    private final String mitraDispatchDeliveryEnabled;

    @c(a = "mitra_titip_pickup_enabled")
    private final String mitraTitipPickupEnabled;
    private final String name;

    @c(a = "packing_service_enabled")
    private final String packingServiceEnabled;

    @c(a = "phone")
    private final String phoneNo;

    @c(a = "rating_enabled")
    private final String ratingEnabled;

    @c(a = "user_id")
    private final String userId;

    public MaaUser(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27) {
        j.c(str, "userId");
        j.c(str2, "phoneNo");
        j.c(str3, "isParent");
        j.c(str4, "agentShopName");
        j.c(str5, "email");
        j.c(str6, "agentNik");
        j.c(str7, "agentId");
        j.c(str8, "agentStaffId");
        j.c(str9, "agentShopAddress");
        j.c(str10, "agentShopDistrict");
        j.c(str11, "agentShopDistrictName");
        j.c(str12, "agentShopCity");
        j.c(str13, "agentShopPostcode");
        j.c(str14, "name");
        j.c(str15, "insurance");
        j.c(str16, "cashEnabled");
        j.c(str17, "packingServiceEnabled");
        j.c(str18, "mainBusiness");
        j.c(str19, "flightCodeEnabled");
        j.c(str20, "bizaOrderEnabled");
        j.c(str21, "ratingEnabled");
        j.c(str22, "hasChangedPassword");
        j.c(str23, "claimBulkyEnabled");
        j.c(str24, "createOrderEnabled");
        this.id = i;
        this.userId = str;
        this.phoneNo = str2;
        this.isParent = str3;
        this.agentShopName = str4;
        this.email = str5;
        this.agentNik = str6;
        this.agentId = str7;
        this.agentStaffId = str8;
        this.agentShopAddress = str9;
        this.agentShopDistrict = str10;
        this.agentShopDistrictName = str11;
        this.agentShopCity = str12;
        this.agentShopPostcode = str13;
        this.name = str14;
        this.insurance = str15;
        this.cashEnabled = str16;
        this.packingServiceEnabled = str17;
        this.mainBusiness = str18;
        this.flightCodeEnabled = str19;
        this.bizaOrderEnabled = str20;
        this.ratingEnabled = str21;
        this.hasChangedPassword = str22;
        this.claimBulkyEnabled = str23;
        this.createOrderEnabled = str24;
        this.mitraTitipPickupEnabled = str25;
        this.mitraDispatchDeliveryEnabled = str26;
        this.jointPoint = str27;
    }

    public final int getId() {
        return this.id;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getPhoneNo() {
        return this.phoneNo;
    }

    /* JADX INFO: renamed from: isParent, reason: from getter */
    public final String getIsParent() {
        return this.isParent;
    }

    public final String getAgentShopName() {
        return this.agentShopName;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getAgentNik() {
        return this.agentNik;
    }

    public final String getAgentId() {
        return this.agentId;
    }

    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    public final String getAgentShopAddress() {
        return this.agentShopAddress;
    }

    public final String getAgentShopDistrict() {
        return this.agentShopDistrict;
    }

    public final String getAgentShopDistrictName() {
        return this.agentShopDistrictName;
    }

    public final String getAgentShopCity() {
        return this.agentShopCity;
    }

    public final String getAgentShopPostcode() {
        return this.agentShopPostcode;
    }

    public final String getName() {
        return this.name;
    }

    public final String getInsurance() {
        return this.insurance;
    }

    public final String getCashEnabled() {
        return this.cashEnabled;
    }

    public final String getPackingServiceEnabled() {
        return this.packingServiceEnabled;
    }

    public final String getMainBusiness() {
        return this.mainBusiness;
    }

    public final String getFlightCodeEnabled() {
        return this.flightCodeEnabled;
    }

    public final String getBizaOrderEnabled() {
        return this.bizaOrderEnabled;
    }

    public final String getRatingEnabled() {
        return this.ratingEnabled;
    }

    public final String getHasChangedPassword() {
        return this.hasChangedPassword;
    }

    public final String getClaimBulkyEnabled() {
        return this.claimBulkyEnabled;
    }

    public final String getCreateOrderEnabled() {
        return this.createOrderEnabled;
    }

    public final String getMitraTitipPickupEnabled() {
        return this.mitraTitipPickupEnabled;
    }

    public final String getMitraDispatchDeliveryEnabled() {
        return this.mitraDispatchDeliveryEnabled;
    }

    public /* synthetic */ MaaUser(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, int i2, g gVar) {
        this(i, (i2 & 2) != 0 ? BuildConfig.FLAVOR : str, (i2 & 4) != 0 ? BuildConfig.FLAVOR : str2, (i2 & 8) != 0 ? "false" : str3, (i2 & 16) != 0 ? BuildConfig.FLAVOR : str4, (i2 & 32) != 0 ? BuildConfig.FLAVOR : str5, (i2 & 64) != 0 ? BuildConfig.FLAVOR : str6, (i2 & 128) != 0 ? BuildConfig.FLAVOR : str7, (i2 & 256) != 0 ? BuildConfig.FLAVOR : str8, (i2 & 512) != 0 ? BuildConfig.FLAVOR : str9, (i2 & 1024) != 0 ? BuildConfig.FLAVOR : str10, (i2 & RecyclerView.f.FLAG_MOVED) != 0 ? BuildConfig.FLAVOR : str11, (i2 & 4096) != 0 ? BuildConfig.FLAVOR : str12, (i2 & 8192) != 0 ? BuildConfig.FLAVOR : str13, (i2 & 16384) != 0 ? BuildConfig.FLAVOR : str14, (i2 & 32768) != 0 ? BuildConfig.FLAVOR : str15, (i2 & 65536) != 0 ? BuildConfig.FLAVOR : str16, (i2 & 131072) != 0 ? BuildConfig.FLAVOR : str17, (i2 & 262144) != 0 ? BuildConfig.FLAVOR : str18, (i2 & 524288) != 0 ? BuildConfig.FLAVOR : str19, (i2 & 1048576) != 0 ? BuildConfig.FLAVOR : str20, (i2 & 2097152) != 0 ? BuildConfig.FLAVOR : str21, (i2 & 4194304) != 0 ? BuildConfig.FLAVOR : str22, (i2 & 8388608) != 0 ? "true" : str23, (i2 & 16777216) != 0 ? BuildConfig.FLAVOR : str24, (i2 & 33554432) != 0 ? "false" : str25, (i2 & 67108864) == 0 ? str26 : "false", (i2 & 134217728) != 0 ? (String) null : str27);
    }

    public final String getJointPoint() {
        return this.jointPoint;
    }
}
