package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/agent/model/response/PickupAwbList;", BuildConfig.FLAVOR, "airWaybills", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/PickupAwb;", "(Ljava/util/List;)V", "getAirWaybills", "()Ljava/util/List;", "component1", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class PickupAwbList {
    private final List<PickupAwb> airWaybills;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PickupAwbList copy$default(PickupAwbList pickupAwbList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = pickupAwbList.airWaybills;
        }
        return pickupAwbList.copy(list);
    }

    public final List<PickupAwb> component1() {
        return this.airWaybills;
    }

    public final PickupAwbList copy(List<PickupAwb> airWaybills) {
        j.c(airWaybills, "airWaybills");
        return new PickupAwbList(airWaybills);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof PickupAwbList) && j.a(this.airWaybills, ((PickupAwbList) other).airWaybills);
        }
        return true;
    }

    public int hashCode() {
        List<PickupAwb> list = this.airWaybills;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "PickupAwbList(airWaybills=" + this.airWaybills + ")";
    }

    public PickupAwbList(List<PickupAwb> list) {
        j.c(list, "airWaybills");
        this.airWaybills = list;
    }

    public final List<PickupAwb> getAirWaybills() {
        return this.airWaybills;
    }
}
