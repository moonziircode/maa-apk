package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/model/request/ValidateDeliveryReq;", BuildConfig.FLAVOR, "waybillNo", BuildConfig.FLAVOR, "bookingId", "(Ljava/lang/String;Ljava/lang/String;)V", "getBookingId", "()Ljava/lang/String;", "getWaybillNo", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ValidateDeliveryReq {
    private final String bookingId;
    private final String waybillNo;

    public ValidateDeliveryReq(String str, String str2) {
        j.c(str, "waybillNo");
        j.c(str2, "bookingId");
        this.waybillNo = str;
        this.bookingId = str2;
    }

    public final String getWaybillNo() {
        return this.waybillNo;
    }

    public final String getBookingId() {
        return this.bookingId;
    }
}
