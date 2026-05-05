package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003Je\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0006HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006'"}, d2 = {"Lid/anteraja/maa/agent/model/response/RiderTaskDetails;", BuildConfig.FLAVOR, "storeStaffId", BuildConfig.FLAVOR, "taskNo", "totalDropOffAwb", BuildConfig.FLAVOR, "totalTitipPickupAwb", "listDropOffAwb", BuildConfig.FLAVOR, "listTitipPickupAwb", "riderAppsType", "extInfo", "(Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getExtInfo", "()Ljava/lang/String;", "getListDropOffAwb", "()Ljava/util/List;", "getListTitipPickupAwb", "getRiderAppsType", "getStoreStaffId", "getTaskNo", "getTotalDropOffAwb", "()I", "getTotalTitipPickupAwb", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class RiderTaskDetails {
    private final String extInfo;
    private final List<String> listDropOffAwb;
    private final List<String> listTitipPickupAwb;
    private final String riderAppsType;
    private final String storeStaffId;
    private final String taskNo;
    private final int totalDropOffAwb;
    private final int totalTitipPickupAwb;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStoreStaffId() {
        return this.storeStaffId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTaskNo() {
        return this.taskNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalDropOffAwb() {
        return this.totalDropOffAwb;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTotalTitipPickupAwb() {
        return this.totalTitipPickupAwb;
    }

    public final List<String> component5() {
        return this.listDropOffAwb;
    }

    public final List<String> component6() {
        return this.listTitipPickupAwb;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRiderAppsType() {
        return this.riderAppsType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getExtInfo() {
        return this.extInfo;
    }

    public final RiderTaskDetails copy(String storeStaffId, String taskNo, int totalDropOffAwb, int totalTitipPickupAwb, List<String> listDropOffAwb, List<String> listTitipPickupAwb, String riderAppsType, String extInfo) {
        j.c(storeStaffId, "storeStaffId");
        j.c(taskNo, "taskNo");
        j.c(listDropOffAwb, "listDropOffAwb");
        j.c(listTitipPickupAwb, "listTitipPickupAwb");
        j.c(riderAppsType, "riderAppsType");
        j.c(extInfo, "extInfo");
        return new RiderTaskDetails(storeStaffId, taskNo, totalDropOffAwb, totalTitipPickupAwb, listDropOffAwb, listTitipPickupAwb, riderAppsType, extInfo);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof RiderTaskDetails) {
                RiderTaskDetails riderTaskDetails = (RiderTaskDetails) other;
                if (j.a((Object) this.storeStaffId, (Object) riderTaskDetails.storeStaffId) && j.a((Object) this.taskNo, (Object) riderTaskDetails.taskNo)) {
                    if (this.totalDropOffAwb == riderTaskDetails.totalDropOffAwb) {
                        if (!(this.totalTitipPickupAwb == riderTaskDetails.totalTitipPickupAwb) || !j.a(this.listDropOffAwb, riderTaskDetails.listDropOffAwb) || !j.a(this.listTitipPickupAwb, riderTaskDetails.listTitipPickupAwb) || !j.a((Object) this.riderAppsType, (Object) riderTaskDetails.riderAppsType) || !j.a((Object) this.extInfo, (Object) riderTaskDetails.extInfo)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.storeStaffId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.taskNo;
        int iHashCode2 = (((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.totalDropOffAwb) * 31) + this.totalTitipPickupAwb) * 31;
        List<String> list = this.listDropOffAwb;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        List<String> list2 = this.listTitipPickupAwb;
        int iHashCode4 = (iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str3 = this.riderAppsType;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.extInfo;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "RiderTaskDetails(storeStaffId=" + this.storeStaffId + ", taskNo=" + this.taskNo + ", totalDropOffAwb=" + this.totalDropOffAwb + ", totalTitipPickupAwb=" + this.totalTitipPickupAwb + ", listDropOffAwb=" + this.listDropOffAwb + ", listTitipPickupAwb=" + this.listTitipPickupAwb + ", riderAppsType=" + this.riderAppsType + ", extInfo=" + this.extInfo + ")";
    }

    public RiderTaskDetails(String str, String str2, int i, int i2, List<String> list, List<String> list2, String str3, String str4) {
        j.c(str, "storeStaffId");
        j.c(str2, "taskNo");
        j.c(list, "listDropOffAwb");
        j.c(list2, "listTitipPickupAwb");
        j.c(str3, "riderAppsType");
        j.c(str4, "extInfo");
        this.storeStaffId = str;
        this.taskNo = str2;
        this.totalDropOffAwb = i;
        this.totalTitipPickupAwb = i2;
        this.listDropOffAwb = list;
        this.listTitipPickupAwb = list2;
        this.riderAppsType = str3;
        this.extInfo = str4;
    }

    public final String getStoreStaffId() {
        return this.storeStaffId;
    }

    public final String getTaskNo() {
        return this.taskNo;
    }

    public final int getTotalDropOffAwb() {
        return this.totalDropOffAwb;
    }

    public final int getTotalTitipPickupAwb() {
        return this.totalTitipPickupAwb;
    }

    public final List<String> getListDropOffAwb() {
        return this.listDropOffAwb;
    }

    public final List<String> getListTitipPickupAwb() {
        return this.listTitipPickupAwb;
    }

    public final String getRiderAppsType() {
        return this.riderAppsType;
    }

    public final String getExtInfo() {
        return this.extInfo;
    }
}
