package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lid/anteraja/maa/agent/model/request/TitipHandOverReq;", BuildConfig.FLAVOR, "storeId", BuildConfig.FLAVOR, "storeStaffId", "courierId", "airWaybills", BuildConfig.FLAVOR, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAirWaybills", "()Ljava/util/List;", "getCourierId", "()Ljava/lang/String;", "getStoreId", "getStoreStaffId", "component1", "component2", "component3", "component4", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class TitipHandOverReq {
    private final List<String> airWaybills;
    private final String courierId;
    private final String storeId;
    private final String storeStaffId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TitipHandOverReq copy$default(TitipHandOverReq titipHandOverReq, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titipHandOverReq.storeId;
        }
        if ((i & 2) != 0) {
            str2 = titipHandOverReq.storeStaffId;
        }
        if ((i & 4) != 0) {
            str3 = titipHandOverReq.courierId;
        }
        if ((i & 8) != 0) {
            list = titipHandOverReq.airWaybills;
        }
        return titipHandOverReq.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStoreStaffId() {
        return this.storeStaffId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCourierId() {
        return this.courierId;
    }

    public final List<String> component4() {
        return this.airWaybills;
    }

    public final TitipHandOverReq copy(String storeId, String storeStaffId, String courierId, List<String> airWaybills) {
        j.c(storeId, "storeId");
        j.c(storeStaffId, "storeStaffId");
        j.c(courierId, "courierId");
        j.c(airWaybills, "airWaybills");
        return new TitipHandOverReq(storeId, storeStaffId, courierId, airWaybills);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitipHandOverReq)) {
            return false;
        }
        TitipHandOverReq titipHandOverReq = (TitipHandOverReq) other;
        return j.a((Object) this.storeId, (Object) titipHandOverReq.storeId) && j.a((Object) this.storeStaffId, (Object) titipHandOverReq.storeStaffId) && j.a((Object) this.courierId, (Object) titipHandOverReq.courierId) && j.a(this.airWaybills, titipHandOverReq.airWaybills);
    }

    public int hashCode() {
        String str = this.storeId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.storeStaffId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.courierId;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<String> list = this.airWaybills;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "TitipHandOverReq(storeId=" + this.storeId + ", storeStaffId=" + this.storeStaffId + ", courierId=" + this.courierId + ", airWaybills=" + this.airWaybills + ")";
    }

    public TitipHandOverReq(String str, String str2, String str3, List<String> list) {
        j.c(str, "storeId");
        j.c(str2, "storeStaffId");
        j.c(str3, "courierId");
        j.c(list, "airWaybills");
        this.storeId = str;
        this.storeStaffId = str2;
        this.courierId = str3;
        this.airWaybills = list;
    }

    public final String getStoreId() {
        return this.storeId;
    }

    public final String getStoreStaffId() {
        return this.storeStaffId;
    }

    public final String getCourierId() {
        return this.courierId;
    }

    public final List<String> getAirWaybills() {
        return this.airWaybills;
    }
}
