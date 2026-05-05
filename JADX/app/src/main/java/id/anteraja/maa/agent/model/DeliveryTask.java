package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lid/anteraja/maa/agent/model/DeliveryTask;", BuildConfig.FLAVOR, "bookedCode", BuildConfig.FLAVOR, "waybill", "receiver", "address", "weight", "itemType", "itemCount", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "getBookedCode", "getItemCount", "getItemType", "getReceiver", "getWaybill", "getWeight", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryTask {
    private final String address;
    private final String bookedCode;
    private final String itemCount;
    private final String itemType;
    private final String receiver;
    private final String waybill;
    private final String weight;

    public DeliveryTask(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        j.c(str, "bookedCode");
        j.c(str2, "waybill");
        j.c(str3, "receiver");
        j.c(str4, "address");
        j.c(str5, "weight");
        j.c(str6, "itemType");
        j.c(str7, "itemCount");
        this.bookedCode = str;
        this.waybill = str2;
        this.receiver = str3;
        this.address = str4;
        this.weight = str5;
        this.itemType = str6;
        this.itemCount = str7;
    }

    public final String getBookedCode() {
        return this.bookedCode;
    }

    public final String getWaybill() {
        return this.waybill;
    }

    public final String getReceiver() {
        return this.receiver;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getWeight() {
        return this.weight;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final String getItemCount() {
        return this.itemCount;
    }
}
