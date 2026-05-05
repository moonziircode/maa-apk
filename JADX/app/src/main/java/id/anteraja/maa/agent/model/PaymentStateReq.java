package id.anteraja.maa.agent.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lid/anteraja/maa/agent/model/PaymentStateReq;", "Landroid/os/Parcelable;", "bookingId", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "getBookingId", "()Ljava/lang/String;", "component1", "copy", "describeContents", BuildConfig.FLAVOR, "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", "toString", "writeToParcel", BuildConfig.FLAVOR, "parcel", "Landroid/os/Parcel;", "flags", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class PaymentStateReq implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    private final String bookingId;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            j.c(parcel, "in");
            return new PaymentStateReq(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new PaymentStateReq[i];
        }
    }

    public static /* synthetic */ PaymentStateReq copy$default(PaymentStateReq paymentStateReq, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentStateReq.bookingId;
        }
        return paymentStateReq.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookingId() {
        return this.bookingId;
    }

    public final PaymentStateReq copy(String bookingId) {
        j.c(bookingId, "bookingId");
        return new PaymentStateReq(bookingId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof PaymentStateReq) && j.a((Object) this.bookingId, (Object) ((PaymentStateReq) other).bookingId);
        }
        return true;
    }

    public int hashCode() {
        String str = this.bookingId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "PaymentStateReq(bookingId=" + this.bookingId + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        j.c(parcel, "parcel");
        parcel.writeString(this.bookingId);
    }

    public PaymentStateReq(String str) {
        j.c(str, "bookingId");
        this.bookingId = str;
    }

    public final String getBookingId() {
        return this.bookingId;
    }
}
