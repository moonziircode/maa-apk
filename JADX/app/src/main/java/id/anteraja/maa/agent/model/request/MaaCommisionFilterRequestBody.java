package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nR\u001e\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001e\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014¨\u0006\u001b"}, d2 = {"Lid/anteraja/maa/agent/model/request/MaaCommisionFilterRequestBody;", BuildConfig.FLAVOR, "id", BuildConfig.FLAVOR, "start", "end", "dropoffFilter", BuildConfig.FLAVOR, "pickupFilter", "deliveryFilter", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "getDeliveryFilter", "()Z", "setDeliveryFilter", "(Z)V", "getDropoffFilter", "setDropoffFilter", "getEnd", "()Ljava/lang/String;", "setEnd", "(Ljava/lang/String;)V", "getId", "setId", "getPickupFilter", "setPickupFilter", "getStart", "setStart", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCommisionFilterRequestBody {

    @c(a = "delivery")
    private boolean deliveryFilter;

    @c(a = "dropoff")
    private boolean dropoffFilter;

    @c(a = "endDt")
    private String end;
    private String id;

    @c(a = "pickup")
    private boolean pickupFilter;

    @c(a = "startDt")
    private String start;

    public MaaCommisionFilterRequestBody(String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        j.c(str, "id");
        j.c(str2, "start");
        j.c(str3, "end");
        this.id = str;
        this.start = str2;
        this.end = str3;
        this.dropoffFilter = z;
        this.pickupFilter = z2;
        this.deliveryFilter = z3;
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        j.c(str, "<set-?>");
        this.id = str;
    }

    public final String getStart() {
        return this.start;
    }

    public final void setStart(String str) {
        j.c(str, "<set-?>");
        this.start = str;
    }

    public final String getEnd() {
        return this.end;
    }

    public final void setEnd(String str) {
        j.c(str, "<set-?>");
        this.end = str;
    }

    public final boolean getDropoffFilter() {
        return this.dropoffFilter;
    }

    public final void setDropoffFilter(boolean z) {
        this.dropoffFilter = z;
    }

    public final boolean getPickupFilter() {
        return this.pickupFilter;
    }

    public final void setPickupFilter(boolean z) {
        this.pickupFilter = z;
    }

    public final boolean getDeliveryFilter() {
        return this.deliveryFilter;
    }

    public final void setDeliveryFilter(boolean z) {
        this.deliveryFilter = z;
    }
}
