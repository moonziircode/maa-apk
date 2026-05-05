package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.TempRemarksData;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lid/anteraja/maa/agent/model/request/MaaSetRemarksRequestBody;", "Ljava/io/Serializable;", "agentStaffId", BuildConfig.FLAVOR, "remarkCode", BuildConfig.FLAVOR, "remarkData", "Lid/anteraja/maa/agent/model/TempRemarksData;", "(Ljava/lang/String;ILid/anteraja/maa/agent/model/TempRemarksData;)V", "getAgentStaffId", "()Ljava/lang/String;", "setAgentStaffId", "(Ljava/lang/String;)V", "getRemarkCode", "()I", "setRemarkCode", "(I)V", "getRemarkData", "()Lid/anteraja/maa/agent/model/TempRemarksData;", "setRemarkData", "(Lid/anteraja/maa/agent/model/TempRemarksData;)V", "component1", "component2", "component3", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaSetRemarksRequestBody implements Serializable {

    @c(a = "agent_staff_id")
    private String agentStaffId;

    @c(a = "remark_code")
    private int remarkCode;

    @c(a = "remark_data")
    private TempRemarksData remarkData;

    public static /* synthetic */ MaaSetRemarksRequestBody copy$default(MaaSetRemarksRequestBody maaSetRemarksRequestBody, String str, int i, TempRemarksData tempRemarksData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = maaSetRemarksRequestBody.agentStaffId;
        }
        if ((i2 & 2) != 0) {
            i = maaSetRemarksRequestBody.remarkCode;
        }
        if ((i2 & 4) != 0) {
            tempRemarksData = maaSetRemarksRequestBody.remarkData;
        }
        return maaSetRemarksRequestBody.copy(str, i, tempRemarksData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRemarkCode() {
        return this.remarkCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TempRemarksData getRemarkData() {
        return this.remarkData;
    }

    public final MaaSetRemarksRequestBody copy(String agentStaffId, int remarkCode, TempRemarksData remarkData) {
        j.c(agentStaffId, "agentStaffId");
        return new MaaSetRemarksRequestBody(agentStaffId, remarkCode, remarkData);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof MaaSetRemarksRequestBody) {
                MaaSetRemarksRequestBody maaSetRemarksRequestBody = (MaaSetRemarksRequestBody) other;
                if (j.a((Object) this.agentStaffId, (Object) maaSetRemarksRequestBody.agentStaffId)) {
                    if (!(this.remarkCode == maaSetRemarksRequestBody.remarkCode) || !j.a(this.remarkData, maaSetRemarksRequestBody.remarkData)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.agentStaffId;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.remarkCode) * 31;
        TempRemarksData tempRemarksData = this.remarkData;
        return iHashCode + (tempRemarksData != null ? tempRemarksData.hashCode() : 0);
    }

    public String toString() {
        return "MaaSetRemarksRequestBody(agentStaffId=" + this.agentStaffId + ", remarkCode=" + this.remarkCode + ", remarkData=" + this.remarkData + ")";
    }

    public MaaSetRemarksRequestBody(String str, int i, TempRemarksData tempRemarksData) {
        j.c(str, "agentStaffId");
        this.agentStaffId = str;
        this.remarkCode = i;
        this.remarkData = tempRemarksData;
    }

    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    public final void setAgentStaffId(String str) {
        j.c(str, "<set-?>");
        this.agentStaffId = str;
    }

    public final int getRemarkCode() {
        return this.remarkCode;
    }

    public final void setRemarkCode(int i) {
        this.remarkCode = i;
    }

    public /* synthetic */ MaaSetRemarksRequestBody(String str, int i, TempRemarksData tempRemarksData, int i2, g gVar) {
        this(str, i, (i2 & 4) != 0 ? (TempRemarksData) null : tempRemarksData);
    }

    public final TempRemarksData getRemarkData() {
        return this.remarkData;
    }

    public final void setRemarkData(TempRemarksData tempRemarksData) {
        this.remarkData = tempRemarksData;
    }
}
