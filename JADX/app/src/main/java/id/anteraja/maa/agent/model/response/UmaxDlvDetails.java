package id.anteraja.maa.agent.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015J\t\u0010)\u001a\u00020*HÖ\u0001J\u0019\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020*HÖ\u0001R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u00060"}, d2 = {"Lid/anteraja/maa/agent/model/response/UmaxDlvDetails;", "Landroid/os/Parcelable;", "reasonUnmaskFailed", BuildConfig.FLAVOR, "waybillNo", "bookingid", "clientCode", "cmdmCode", "hub", "weight", BuildConfig.FLAVOR, "shipperName", "shipperPhone", "shipperEmail", "receiverName", "receiverPhone", "receiverEmail", "address", "serviceCode", "unmaskFailed", BuildConfig.FLAVOR, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getAddress", "()Ljava/lang/String;", "getBookingid", "getClientCode", "getCmdmCode", "getHub", "getReasonUnmaskFailed", "getReceiverEmail", "getReceiverName", "getReceiverPhone", "getServiceCode", "getShipperEmail", "getShipperName", "getShipperPhone", "getUnmaskFailed", "()Z", "getWaybillNo", "getWeight", "()D", "describeContents", BuildConfig.FLAVOR, "writeToParcel", BuildConfig.FLAVOR, "parcel", "Landroid/os/Parcel;", "flags", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class UmaxDlvDetails implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    private final String address;
    private final String bookingid;
    private final String clientCode;
    private final String cmdmCode;
    private final String hub;
    private final String reasonUnmaskFailed;
    private final String receiverEmail;
    private final String receiverName;
    private final String receiverPhone;
    private final String serviceCode;
    private final String shipperEmail;
    private final String shipperName;
    private final String shipperPhone;
    private final boolean unmaskFailed;
    private final String waybillNo;
    private final double weight;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            j.c(parcel, "in");
            return new UmaxDlvDetails(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new UmaxDlvDetails[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        j.c(parcel, "parcel");
        parcel.writeString(this.reasonUnmaskFailed);
        parcel.writeString(this.waybillNo);
        parcel.writeString(this.bookingid);
        parcel.writeString(this.clientCode);
        parcel.writeString(this.cmdmCode);
        parcel.writeString(this.hub);
        parcel.writeDouble(this.weight);
        parcel.writeString(this.shipperName);
        parcel.writeString(this.shipperPhone);
        parcel.writeString(this.shipperEmail);
        parcel.writeString(this.receiverName);
        parcel.writeString(this.receiverPhone);
        parcel.writeString(this.receiverEmail);
        parcel.writeString(this.address);
        parcel.writeString(this.serviceCode);
        parcel.writeInt(this.unmaskFailed ? 1 : 0);
    }

    public UmaxDlvDetails(String str, String str2, String str3, String str4, String str5, String str6, double d2, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, boolean z) {
        j.c(str2, "waybillNo");
        j.c(str3, "bookingid");
        j.c(str4, "clientCode");
        j.c(str7, "shipperName");
        j.c(str8, "shipperPhone");
        j.c(str10, "receiverName");
        j.c(str11, "receiverPhone");
        j.c(str13, "address");
        j.c(str14, "serviceCode");
        this.reasonUnmaskFailed = str;
        this.waybillNo = str2;
        this.bookingid = str3;
        this.clientCode = str4;
        this.cmdmCode = str5;
        this.hub = str6;
        this.weight = d2;
        this.shipperName = str7;
        this.shipperPhone = str8;
        this.shipperEmail = str9;
        this.receiverName = str10;
        this.receiverPhone = str11;
        this.receiverEmail = str12;
        this.address = str13;
        this.serviceCode = str14;
        this.unmaskFailed = z;
    }

    public final String getReasonUnmaskFailed() {
        return this.reasonUnmaskFailed;
    }

    public final String getWaybillNo() {
        return this.waybillNo;
    }

    public final String getBookingid() {
        return this.bookingid;
    }

    public final String getClientCode() {
        return this.clientCode;
    }

    public final String getCmdmCode() {
        return this.cmdmCode;
    }

    public final String getHub() {
        return this.hub;
    }

    public final double getWeight() {
        return this.weight;
    }

    public final String getShipperName() {
        return this.shipperName;
    }

    public final String getShipperPhone() {
        return this.shipperPhone;
    }

    public final String getShipperEmail() {
        return this.shipperEmail;
    }

    public final String getReceiverName() {
        return this.receiverName;
    }

    public final String getReceiverPhone() {
        return this.receiverPhone;
    }

    public final String getReceiverEmail() {
        return this.receiverEmail;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getServiceCode() {
        return this.serviceCode;
    }

    public final boolean getUnmaskFailed() {
        return this.unmaskFailed;
    }
}
