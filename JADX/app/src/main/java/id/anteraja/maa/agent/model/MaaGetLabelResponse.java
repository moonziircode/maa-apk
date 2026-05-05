package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b4\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003¢\u0006\u0002\u0010\u001cR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001eR\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0016\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001eR\u0016\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001eR\u0016\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001eR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001eR\u0016\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001eR\u0016\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001eR\u0016\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001eR\u0016\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001e¨\u00067"}, d2 = {"Lid/anteraja/maa/agent/model/MaaGetLabelResponse;", "Ljava/io/Serializable;", "customerAccount", BuildConfig.FLAVOR, "recipientAddress", "recipientCityAddress", "recipientPostCode", "recipientDeptCode", "recipientTeamCode", "recipientIataCode", "recipientRouteLabel", "recipientStagingCode", "itemDescription", "errorMessage", "printFlag", "printIcon", "proCode", "goodsNumber", "paymentType", "shipperAddress", "shipperCityCode", "shipperDeptCode", "shipperTeamCode", "shipperIataCode", "shipperRoutelabel", "waybill", "weight", "twoDimensionCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCustomerAccount", "()Ljava/lang/String;", "getErrorMessage", "getGoodsNumber", "getItemDescription", "getPaymentType", "getPrintFlag", "getPrintIcon", "getProCode", "getRecipientAddress", "getRecipientCityAddress", "getRecipientDeptCode", "getRecipientIataCode", "getRecipientPostCode", "getRecipientRouteLabel", "getRecipientStagingCode", "getRecipientTeamCode", "getShipperAddress", "getShipperCityCode", "getShipperDeptCode", "getShipperIataCode", "getShipperRoutelabel", "getShipperTeamCode", "getTwoDimensionCode", "getWaybill", "getWeight", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaGetLabelResponse implements Serializable {

    @c(a = "customer_account")
    private final String customerAccount;

    @c(a = "error_message")
    private final String errorMessage;

    @c(a = "goods_number")
    private final String goodsNumber;

    @c(a = "item_description")
    private final String itemDescription;

    @c(a = "payment_type")
    private final String paymentType;

    @c(a = "print_flag")
    private final String printFlag;

    @c(a = "print_icon")
    private final String printIcon;

    @c(a = "pro_code")
    private final String proCode;

    @c(a = "receiver_address")
    private final String recipientAddress;

    @c(a = "receiver_city_code")
    private final String recipientCityAddress;

    @c(a = "receiver_dept_code")
    private final String recipientDeptCode;

    @c(a = "receiver_iata_code")
    private final String recipientIataCode;

    @c(a = "receiver_postcode")
    private final String recipientPostCode;

    @c(a = "receiver_route_label")
    private final String recipientRouteLabel;

    @c(a = "receiver_staging_code")
    private final String recipientStagingCode;

    @c(a = "receiver_team_code")
    private final String recipientTeamCode;

    @c(a = "shipper_address")
    private final String shipperAddress;

    @c(a = "shipper_city_code")
    private final String shipperCityCode;

    @c(a = "shipper_dept_code")
    private final String shipperDeptCode;

    @c(a = "shipper_iata_code")
    private final String shipperIataCode;

    @c(a = "shipper_route_label")
    private final String shipperRoutelabel;

    @c(a = "shipper_team_code")
    private final String shipperTeamCode;

    @c(a = "two_dimension_code")
    private final String twoDimensionCode;

    @c(a = "waybill")
    private final String waybill;

    @c(a = "weight")
    private final String weight;

    public MaaGetLabelResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25) {
        j.c(str, "customerAccount");
        j.c(str2, "recipientAddress");
        j.c(str3, "recipientCityAddress");
        j.c(str4, "recipientPostCode");
        j.c(str5, "recipientDeptCode");
        j.c(str6, "recipientTeamCode");
        j.c(str7, "recipientIataCode");
        j.c(str8, "recipientRouteLabel");
        j.c(str9, "recipientStagingCode");
        j.c(str10, "itemDescription");
        j.c(str11, "errorMessage");
        j.c(str12, "printFlag");
        j.c(str13, "printIcon");
        j.c(str14, "proCode");
        j.c(str15, "goodsNumber");
        j.c(str16, "paymentType");
        j.c(str17, "shipperAddress");
        j.c(str18, "shipperCityCode");
        j.c(str19, "shipperDeptCode");
        j.c(str20, "shipperTeamCode");
        j.c(str21, "shipperIataCode");
        j.c(str23, "waybill");
        j.c(str24, "weight");
        j.c(str25, "twoDimensionCode");
        this.customerAccount = str;
        this.recipientAddress = str2;
        this.recipientCityAddress = str3;
        this.recipientPostCode = str4;
        this.recipientDeptCode = str5;
        this.recipientTeamCode = str6;
        this.recipientIataCode = str7;
        this.recipientRouteLabel = str8;
        this.recipientStagingCode = str9;
        this.itemDescription = str10;
        this.errorMessage = str11;
        this.printFlag = str12;
        this.printIcon = str13;
        this.proCode = str14;
        this.goodsNumber = str15;
        this.paymentType = str16;
        this.shipperAddress = str17;
        this.shipperCityCode = str18;
        this.shipperDeptCode = str19;
        this.shipperTeamCode = str20;
        this.shipperIataCode = str21;
        this.shipperRoutelabel = str22;
        this.waybill = str23;
        this.weight = str24;
        this.twoDimensionCode = str25;
    }

    public final String getCustomerAccount() {
        return this.customerAccount;
    }

    public final String getRecipientAddress() {
        return this.recipientAddress;
    }

    public final String getRecipientCityAddress() {
        return this.recipientCityAddress;
    }

    public final String getRecipientPostCode() {
        return this.recipientPostCode;
    }

    public final String getRecipientDeptCode() {
        return this.recipientDeptCode;
    }

    public final String getRecipientTeamCode() {
        return this.recipientTeamCode;
    }

    public final String getRecipientIataCode() {
        return this.recipientIataCode;
    }

    public final String getRecipientRouteLabel() {
        return this.recipientRouteLabel;
    }

    public final String getRecipientStagingCode() {
        return this.recipientStagingCode;
    }

    public final String getItemDescription() {
        return this.itemDescription;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getPrintFlag() {
        return this.printFlag;
    }

    public final String getPrintIcon() {
        return this.printIcon;
    }

    public final String getProCode() {
        return this.proCode;
    }

    public final String getGoodsNumber() {
        return this.goodsNumber;
    }

    public final String getPaymentType() {
        return this.paymentType;
    }

    public final String getShipperAddress() {
        return this.shipperAddress;
    }

    public final String getShipperCityCode() {
        return this.shipperCityCode;
    }

    public final String getShipperDeptCode() {
        return this.shipperDeptCode;
    }

    public final String getShipperTeamCode() {
        return this.shipperTeamCode;
    }

    public final String getShipperIataCode() {
        return this.shipperIataCode;
    }

    public final String getShipperRoutelabel() {
        return this.shipperRoutelabel;
    }

    public final String getWaybill() {
        return this.waybill;
    }

    public final String getWeight() {
        return this.weight;
    }

    public final String getTwoDimensionCode() {
        return this.twoDimensionCode;
    }
}
