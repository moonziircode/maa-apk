package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bF\u0018\u00002\u00020\u0001Bá\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010!\u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020$\u0012\u0006\u0010%\u001a\u00020$\u0012\b\u0010&\u001a\u0004\u0018\u00010'\u0012\u0006\u0010(\u001a\u00020\u001f\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001f\u0012\u0016\u0010*\u001a\u0012\u0012\u0004\u0012\u00020,0+j\b\u0012\u0004\u0012\u00020,`-\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010/\u001a\u0004\u0018\u000100¢\u0006\u0002\u00101R\u001e\u0010\u001d\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00103R\u001e\u0010!\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u00103R \u0010/\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u00103R\"\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010E\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u00103R\"\u0010)\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010E\u001a\u0004\bG\u0010B\"\u0004\bH\u0010DR*\u0010*\u001a\u0012\u0012\u0004\u0012\u00020,0+j\b\u0012\u0004\u0012\u00020,`-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001e\u0010\u001c\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u00103\"\u0004\bN\u00105R\"\u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010E\u001a\u0004\bO\u0010B\"\u0004\bP\u0010DR\u001e\u0010(\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u00108\"\u0004\bR\u0010:R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u00103R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u00103R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u00103R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u00103R\u001e\u0010\"\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u00103\"\u0004\b\\\u00105R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u00103R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u00103R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u00103R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b`\u00103R\u001e\u0010#\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u00103R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bf\u00103R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bg\u00103R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bh\u00103R\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bi\u00103R\u0016\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bj\u00103R\u0016\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bk\u00103R\u0016\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bl\u00103R\u001e\u0010%\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010b\"\u0004\bn\u0010dR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bo\u00103R\u0016\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bp\u00103R \u0010.\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u00103\"\u0004\br\u00105R\u0016\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bs\u00103R\u0016\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bt\u00103R\u0016\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bu\u00103¨\u0006v"}, d2 = {"Lid/anteraja/maa/agent/model/LabelResponse;", "Ljava/io/Serializable;", "customerAccount", BuildConfig.FLAVOR, "recipientAddress", "recipientCityAddress", "recipientPostCode", "recipientDeptCode", "recipientTeamCode", "recipientIataCode", "recipientRouteLabel", "recipientStagingCode", "itemDescription", "errorMessage", "printFlag", "printIcon", "proCode", "goodsNumber", "paymentType", "shipperAddress", "shipperCityCode", "shipperDeptCode", "shipperTeamCode", "shipperIataCode", "shipperRoutelabel", "waybill", "weight", "twoDimensionCode", "orderSource", "clientName", "packingPrice", BuildConfig.FLAVOR, "insurancePrice", "deliveryPrice", "productCode", "recipientInfo", "Lid/anteraja/maa/agent/model/SenderRecipient;", "shipperInfo", "payment", "Lid/anteraja/maa/agent/model/MaaPayment;", "parcelTotalWeight", "itemValue", "items", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "Lkotlin/collections/ArrayList;", "sourceOrderNo", "extInfo", "Lid/anteraja/maa/agent/model/ExtInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;DLjava/lang/String;Lid/anteraja/maa/agent/model/SenderRecipient;Lid/anteraja/maa/agent/model/SenderRecipient;Lid/anteraja/maa/agent/model/MaaPayment;DLjava/lang/Double;Ljava/util/ArrayList;Ljava/lang/String;Lid/anteraja/maa/agent/model/ExtInfo;)V", "getClientName", "()Ljava/lang/String;", "setClientName", "(Ljava/lang/String;)V", "getCustomerAccount", "getDeliveryPrice", "()D", "setDeliveryPrice", "(D)V", "getErrorMessage", "getExtInfo", "()Lid/anteraja/maa/agent/model/ExtInfo;", "setExtInfo", "(Lid/anteraja/maa/agent/model/ExtInfo;)V", "getGoodsNumber", "getInsurancePrice", "()Ljava/lang/Double;", "setInsurancePrice", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getItemDescription", "getItemValue", "setItemValue", "getItems", "()Ljava/util/ArrayList;", "setItems", "(Ljava/util/ArrayList;)V", "getOrderSource", "setOrderSource", "getPackingPrice", "setPackingPrice", "getParcelTotalWeight", "setParcelTotalWeight", "getPayment", "()Lid/anteraja/maa/agent/model/MaaPayment;", "setPayment", "(Lid/anteraja/maa/agent/model/MaaPayment;)V", "getPaymentType", "getPrintFlag", "getPrintIcon", "getProCode", "getProductCode", "setProductCode", "getRecipientAddress", "getRecipientCityAddress", "getRecipientDeptCode", "getRecipientIataCode", "getRecipientInfo", "()Lid/anteraja/maa/agent/model/SenderRecipient;", "setRecipientInfo", "(Lid/anteraja/maa/agent/model/SenderRecipient;)V", "getRecipientPostCode", "getRecipientRouteLabel", "getRecipientStagingCode", "getRecipientTeamCode", "getShipperAddress", "getShipperCityCode", "getShipperDeptCode", "getShipperIataCode", "getShipperInfo", "setShipperInfo", "getShipperRoutelabel", "getShipperTeamCode", "getSourceOrderNo", "setSourceOrderNo", "getTwoDimensionCode", "getWaybill", "getWeight", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class LabelResponse implements Serializable {

    @c(a = "client_name")
    private String clientName;

    @c(a = "customer_account")
    private final String customerAccount;

    @c(a = "delivery_price")
    private double deliveryPrice;

    @c(a = "error_message")
    private final String errorMessage;

    @c(a = "ext_info")
    private ExtInfo extInfo;

    @c(a = "goods_number")
    private final String goodsNumber;

    @c(a = "insurance_price")
    private Double insurancePrice;

    @c(a = "item_description")
    private final String itemDescription;

    @c(a = "item_value")
    private Double itemValue;
    private ArrayList<MaaDropoffItem> items;

    @c(a = "order_source")
    private String orderSource;

    @c(a = "packing_price")
    private Double packingPrice;

    @c(a = "parcel_total_weight")
    private double parcelTotalWeight;
    private MaaPayment payment;

    @c(a = "payment_type")
    private final String paymentType;

    @c(a = "print_flag")
    private final String printFlag;

    @c(a = "print_icon")
    private final String printIcon;

    @c(a = "pro_code")
    private final String proCode;

    @c(a = "product_code")
    private String productCode;

    @c(a = "receiver_address")
    private final String recipientAddress;

    @c(a = "receiver_city_code")
    private final String recipientCityAddress;

    @c(a = "receiver_dept_code")
    private final String recipientDeptCode;

    @c(a = "receiver_iata_code")
    private final String recipientIataCode;

    @c(a = "recipient_info")
    private SenderRecipient recipientInfo;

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

    @c(a = "shipper_info")
    private SenderRecipient shipperInfo;

    @c(a = "shipper_route_label")
    private final String shipperRoutelabel;

    @c(a = "shipper_team_code")
    private final String shipperTeamCode;

    @c(a = "source_order_no")
    private String sourceOrderNo;

    @c(a = "two_dimension_code")
    private final String twoDimensionCode;

    @c(a = "waybill")
    private final String waybill;

    @c(a = "weight")
    private final String weight;

    public LabelResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, Double d2, Double d3, double d4, String str28, SenderRecipient senderRecipient, SenderRecipient senderRecipient2, MaaPayment maaPayment, double d5, Double d6, ArrayList<MaaDropoffItem> arrayList, String str29, ExtInfo extInfo) {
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
        j.c(str26, "orderSource");
        j.c(str27, "clientName");
        j.c(str28, "productCode");
        j.c(senderRecipient, "recipientInfo");
        j.c(senderRecipient2, "shipperInfo");
        j.c(arrayList, "items");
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
        this.orderSource = str26;
        this.clientName = str27;
        this.packingPrice = d2;
        this.insurancePrice = d3;
        this.deliveryPrice = d4;
        this.productCode = str28;
        this.recipientInfo = senderRecipient;
        this.shipperInfo = senderRecipient2;
        this.payment = maaPayment;
        this.parcelTotalWeight = d5;
        this.itemValue = d6;
        this.items = arrayList;
        this.sourceOrderNo = str29;
        this.extInfo = extInfo;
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

    public final String getOrderSource() {
        return this.orderSource;
    }

    public final void setOrderSource(String str) {
        j.c(str, "<set-?>");
        this.orderSource = str;
    }

    public final String getClientName() {
        return this.clientName;
    }

    public final void setClientName(String str) {
        j.c(str, "<set-?>");
        this.clientName = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LabelResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, Double d2, Double d3, double d4, String str28, SenderRecipient senderRecipient, SenderRecipient senderRecipient2, MaaPayment maaPayment, double d5, Double d6, ArrayList arrayList, String str29, ExtInfo extInfo, int i, int i2, g gVar) {
        int i3 = i & 134217728;
        Double dValueOf = Double.valueOf(0.0d);
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, i3 != 0 ? dValueOf : d2, (i & SQLiteDatabase.CREATE_IF_NECESSARY) != 0 ? dValueOf : d3, d4, str28, senderRecipient, senderRecipient2, maaPayment, d5, (i2 & 8) != 0 ? (Double) null : d6, arrayList, str29, extInfo);
    }

    public final Double getPackingPrice() {
        return this.packingPrice;
    }

    public final void setPackingPrice(Double d2) {
        this.packingPrice = d2;
    }

    public final Double getInsurancePrice() {
        return this.insurancePrice;
    }

    public final void setInsurancePrice(Double d2) {
        this.insurancePrice = d2;
    }

    public final double getDeliveryPrice() {
        return this.deliveryPrice;
    }

    public final void setDeliveryPrice(double d2) {
        this.deliveryPrice = d2;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final void setProductCode(String str) {
        j.c(str, "<set-?>");
        this.productCode = str;
    }

    public final SenderRecipient getRecipientInfo() {
        return this.recipientInfo;
    }

    public final void setRecipientInfo(SenderRecipient senderRecipient) {
        j.c(senderRecipient, "<set-?>");
        this.recipientInfo = senderRecipient;
    }

    public final SenderRecipient getShipperInfo() {
        return this.shipperInfo;
    }

    public final void setShipperInfo(SenderRecipient senderRecipient) {
        j.c(senderRecipient, "<set-?>");
        this.shipperInfo = senderRecipient;
    }

    public final MaaPayment getPayment() {
        return this.payment;
    }

    public final void setPayment(MaaPayment maaPayment) {
        this.payment = maaPayment;
    }

    public final double getParcelTotalWeight() {
        return this.parcelTotalWeight;
    }

    public final void setParcelTotalWeight(double d2) {
        this.parcelTotalWeight = d2;
    }

    public final Double getItemValue() {
        return this.itemValue;
    }

    public final void setItemValue(Double d2) {
        this.itemValue = d2;
    }

    public final ArrayList<MaaDropoffItem> getItems() {
        return this.items;
    }

    public final void setItems(ArrayList<MaaDropoffItem> arrayList) {
        j.c(arrayList, "<set-?>");
        this.items = arrayList;
    }

    public final String getSourceOrderNo() {
        return this.sourceOrderNo;
    }

    public final void setSourceOrderNo(String str) {
        this.sourceOrderNo = str;
    }

    public final ExtInfo getExtInfo() {
        return this.extInfo;
    }

    public final void setExtInfo(ExtInfo extInfo) {
        this.extInfo = extInfo;
    }
}
