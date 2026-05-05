package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u0006!"}, d2 = {"Lid/anteraja/maa/agent/model/response/GetDataOrderContent;", BuildConfig.FLAVOR, "waybillNo", BuildConfig.FLAVOR, "bookingId", "expectDeliveryTm", "serviceCode", "shipperName", "shipperPhone", "shipperAddress", "receiverName", "receiverPhone", "receiverAddress", "totalWeight", BuildConfig.FLAVOR, "receiverGeoloc", "Lid/anteraja/maa/agent/model/response/GeolocInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLid/anteraja/maa/agent/model/response/GeolocInfo;)V", "getBookingId", "()Ljava/lang/String;", "getExpectDeliveryTm", "getReceiverAddress", "getReceiverGeoloc", "()Lid/anteraja/maa/agent/model/response/GeolocInfo;", "getReceiverName", "getReceiverPhone", "getServiceCode", "getShipperAddress", "getShipperName", "getShipperPhone", "getTotalWeight", "()D", "getWaybillNo", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class GetDataOrderContent {
    private final String bookingId;
    private final String expectDeliveryTm;
    private final String receiverAddress;
    private final GeolocInfo receiverGeoloc;
    private final String receiverName;
    private final String receiverPhone;
    private final String serviceCode;
    private final String shipperAddress;
    private final String shipperName;
    private final String shipperPhone;
    private final double totalWeight;
    private final String waybillNo;

    public GetDataOrderContent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, double d2, GeolocInfo geolocInfo) {
        j.c(str, "waybillNo");
        j.c(str2, "bookingId");
        j.c(str3, "expectDeliveryTm");
        j.c(str4, "serviceCode");
        j.c(str5, "shipperName");
        j.c(str6, "shipperPhone");
        j.c(str7, "shipperAddress");
        j.c(str8, "receiverName");
        j.c(str9, "receiverPhone");
        j.c(str10, "receiverAddress");
        this.waybillNo = str;
        this.bookingId = str2;
        this.expectDeliveryTm = str3;
        this.serviceCode = str4;
        this.shipperName = str5;
        this.shipperPhone = str6;
        this.shipperAddress = str7;
        this.receiverName = str8;
        this.receiverPhone = str9;
        this.receiverAddress = str10;
        this.totalWeight = d2;
        this.receiverGeoloc = geolocInfo;
    }

    public final String getWaybillNo() {
        return this.waybillNo;
    }

    public final String getBookingId() {
        return this.bookingId;
    }

    public final String getExpectDeliveryTm() {
        return this.expectDeliveryTm;
    }

    public final String getServiceCode() {
        return this.serviceCode;
    }

    public final String getShipperName() {
        return this.shipperName;
    }

    public final String getShipperPhone() {
        return this.shipperPhone;
    }

    public final String getShipperAddress() {
        return this.shipperAddress;
    }

    public final String getReceiverName() {
        return this.receiverName;
    }

    public final String getReceiverPhone() {
        return this.receiverPhone;
    }

    public final String getReceiverAddress() {
        return this.receiverAddress;
    }

    public final double getTotalWeight() {
        return this.totalWeight;
    }

    public final GeolocInfo getReceiverGeoloc() {
        return this.receiverGeoloc;
    }
}
