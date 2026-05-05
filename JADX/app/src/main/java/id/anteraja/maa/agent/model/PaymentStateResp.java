package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lid/anteraja/maa/agent/model/PaymentStateResp;", "Ljava/io/Serializable;", "waybillNo", BuildConfig.FLAVOR, "bookingId", "status", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBookingId", "()Ljava/lang/String;", "getStatus", "getWaybillNo", "component1", "component2", "component3", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class PaymentStateResp implements Serializable {
    private final String bookingId;
    private final String status;
    private final String waybillNo;

    public static /* synthetic */ PaymentStateResp copy$default(PaymentStateResp paymentStateResp, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentStateResp.waybillNo;
        }
        if ((i & 2) != 0) {
            str2 = paymentStateResp.bookingId;
        }
        if ((i & 4) != 0) {
            str3 = paymentStateResp.status;
        }
        return paymentStateResp.copy(str, str2, str3);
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

    public final PaymentStateResp copy(String waybillNo, String bookingId, String status) {
        j.c(waybillNo, "waybillNo");
        j.c(bookingId, "bookingId");
        j.c(status, "status");
        return new PaymentStateResp(waybillNo, bookingId, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentStateResp)) {
            return false;
        }
        PaymentStateResp paymentStateResp = (PaymentStateResp) other;
        return j.a((Object) this.waybillNo, (Object) paymentStateResp.waybillNo) && j.a((Object) this.bookingId, (Object) paymentStateResp.bookingId) && j.a((Object) this.status, (Object) paymentStateResp.status);
    }

    public int hashCode() {
        String str = this.waybillNo;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.bookingId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.status;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "PaymentStateResp(waybillNo=" + this.waybillNo + ", bookingId=" + this.bookingId + ", status=" + this.status + ")";
    }

    public PaymentStateResp(String str, String str2, String str3) {
        j.c(str, "waybillNo");
        j.c(str2, "bookingId");
        j.c(str3, "status");
        this.waybillNo = str;
        this.bookingId = str2;
        this.status = str3;
    }

    public final String getWaybillNo() {
        return this.waybillNo;
    }

    public final String getBookingId() {
        return this.bookingId;
    }

    public final String getStatus() {
        return this.status;
    }
}
