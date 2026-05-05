package id.anteraja.maa.agent.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\t\u0010-\u001a\u00020.HÖ\u0001J\u0019\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020.HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0014\"\u0004\b)\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0014¨\u00064"}, d2 = {"Lid/anteraja/maa/agent/model/response/MonitorDlvTasklistUi;", "Landroid/os/Parcelable;", "waybillNo", BuildConfig.FLAVOR, "bookingId", "expectDeliveryTm", "orderClaimTm", "receiverName", "receiverPhone", "receiverAddress", "courierName", "status", "unMaskName", "unMaskPhone", "showExtraInfo", BuildConfig.FLAVOR, "startTimeMillis", BuildConfig.FLAVOR, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "getBookingId", "()Ljava/lang/String;", "getCourierName", "getExpectDeliveryTm", "getOrderClaimTm", "getReceiverAddress", "setReceiverAddress", "(Ljava/lang/String;)V", "getReceiverName", "setReceiverName", "getReceiverPhone", "getShowExtraInfo", "()Z", "setShowExtraInfo", "(Z)V", "getStartTimeMillis", "()J", "setStartTimeMillis", "(J)V", "getStatus", "setStatus", "getUnMaskName", "setUnMaskName", "getUnMaskPhone", "setUnMaskPhone", "getWaybillNo", "describeContents", BuildConfig.FLAVOR, "writeToParcel", BuildConfig.FLAVOR, "parcel", "Landroid/os/Parcel;", "flags", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MonitorDlvTasklistUi implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    private final String bookingId;
    private final String courierName;
    private final String expectDeliveryTm;
    private final String orderClaimTm;
    private String receiverAddress;
    private String receiverName;
    private final String receiverPhone;
    private boolean showExtraInfo;
    private long startTimeMillis;
    private String status;
    private String unMaskName;
    private String unMaskPhone;
    private final String waybillNo;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            j.c(parcel, "in");
            return new MonitorDlvTasklistUi(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new MonitorDlvTasklistUi[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        j.c(parcel, "parcel");
        parcel.writeString(this.waybillNo);
        parcel.writeString(this.bookingId);
        parcel.writeString(this.expectDeliveryTm);
        parcel.writeString(this.orderClaimTm);
        parcel.writeString(this.receiverName);
        parcel.writeString(this.receiverPhone);
        parcel.writeString(this.receiverAddress);
        parcel.writeString(this.courierName);
        parcel.writeString(this.status);
        parcel.writeString(this.unMaskName);
        parcel.writeString(this.unMaskPhone);
        parcel.writeInt(this.showExtraInfo ? 1 : 0);
        parcel.writeLong(this.startTimeMillis);
    }

    public MonitorDlvTasklistUi(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z, long j) {
        j.c(str, "waybillNo");
        j.c(str2, "bookingId");
        j.c(str5, "receiverName");
        j.c(str6, "receiverPhone");
        j.c(str7, "receiverAddress");
        this.waybillNo = str;
        this.bookingId = str2;
        this.expectDeliveryTm = str3;
        this.orderClaimTm = str4;
        this.receiverName = str5;
        this.receiverPhone = str6;
        this.receiverAddress = str7;
        this.courierName = str8;
        this.status = str9;
        this.unMaskName = str10;
        this.unMaskPhone = str11;
        this.showExtraInfo = z;
        this.startTimeMillis = j;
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

    public final String getOrderClaimTm() {
        return this.orderClaimTm;
    }

    public final String getReceiverName() {
        return this.receiverName;
    }

    public final void setReceiverName(String str) {
        j.c(str, "<set-?>");
        this.receiverName = str;
    }

    public final String getReceiverPhone() {
        return this.receiverPhone;
    }

    public final String getReceiverAddress() {
        return this.receiverAddress;
    }

    public final void setReceiverAddress(String str) {
        j.c(str, "<set-?>");
        this.receiverAddress = str;
    }

    public /* synthetic */ MonitorDlvTasklistUi(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z, long j, int i, g gVar) {
        this(str, str2, (i & 4) != 0 ? BuildConfig.FLAVOR : str3, (i & 8) != 0 ? BuildConfig.FLAVOR : str4, str5, str6, str7, (i & 128) != 0 ? (String) null : str8, (i & 256) != 0 ? (String) null : str9, (i & 512) != 0 ? (String) null : str10, (i & 1024) != 0 ? (String) null : str11, (i & RecyclerView.f.FLAG_MOVED) != 0 ? false : z, (i & 4096) != 0 ? 0L : j);
    }

    public final String getCourierName() {
        return this.courierName;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final String getUnMaskName() {
        return this.unMaskName;
    }

    public final void setUnMaskName(String str) {
        this.unMaskName = str;
    }

    public final String getUnMaskPhone() {
        return this.unMaskPhone;
    }

    public final void setUnMaskPhone(String str) {
        this.unMaskPhone = str;
    }

    public final boolean getShowExtraInfo() {
        return this.showExtraInfo;
    }

    public final void setShowExtraInfo(boolean z) {
        this.showExtraInfo = z;
    }

    public final long getStartTimeMillis() {
        return this.startTimeMillis;
    }

    public final void setStartTimeMillis(long j) {
        this.startTimeMillis = j;
    }
}
