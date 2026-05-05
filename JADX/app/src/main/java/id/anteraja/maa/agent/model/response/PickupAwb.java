package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/agent/model/response/PickupAwb;", BuildConfig.FLAVOR, "waybillNo", BuildConfig.FLAVOR, "bookingId", "status", "errorMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBookingId", "()Ljava/lang/String;", "getErrorMessage", "getStatus", "getWaybillNo", "component1", "component2", "component3", "component4", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class PickupAwb {
    private final String bookingId;
    private final String errorMessage;
    private final String status;
    private final String waybillNo;

    public static /* synthetic */ PickupAwb copy$default(PickupAwb pickupAwb, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pickupAwb.waybillNo;
        }
        if ((i & 2) != 0) {
            str2 = pickupAwb.bookingId;
        }
        if ((i & 4) != 0) {
            str3 = pickupAwb.status;
        }
        if ((i & 8) != 0) {
            str4 = pickupAwb.errorMessage;
        }
        return pickupAwb.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWaybillNo() {
        return this.waybillNo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBookingId() {
        return this.bookingId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final PickupAwb copy(String waybillNo, String bookingId, String status, String errorMessage) {
        j.c(waybillNo, "waybillNo");
        j.c(bookingId, "bookingId");
        return new PickupAwb(waybillNo, bookingId, status, errorMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupAwb)) {
            return false;
        }
        PickupAwb pickupAwb = (PickupAwb) other;
        return j.a((Object) this.waybillNo, (Object) pickupAwb.waybillNo) && j.a((Object) this.bookingId, (Object) pickupAwb.bookingId) && j.a((Object) this.status, (Object) pickupAwb.status) && j.a((Object) this.errorMessage, (Object) pickupAwb.errorMessage);
    }

    public int hashCode() {
        String str = this.waybillNo;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.bookingId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.status;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.errorMessage;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "PickupAwb(waybillNo=" + this.waybillNo + ", bookingId=" + this.bookingId + ", status=" + this.status + ", errorMessage=" + this.errorMessage + ")";
    }

    public PickupAwb(String str, String str2, String str3, String str4) {
        j.c(str, "waybillNo");
        j.c(str2, "bookingId");
        this.waybillNo = str;
        this.bookingId = str2;
        this.status = str3;
        this.errorMessage = str4;
    }

    public final String getWaybillNo() {
        return this.waybillNo;
    }

    public final String getBookingId() {
        return this.bookingId;
    }

    public /* synthetic */ PickupAwb(String str, String str2, String str3, String str4, int i, g gVar) {
        this(str, str2, (i & 4) != 0 ? (String) null : str3, (i & 8) != 0 ? (String) null : str4);
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }
}
