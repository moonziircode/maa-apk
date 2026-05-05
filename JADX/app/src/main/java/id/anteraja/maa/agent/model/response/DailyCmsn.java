package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaDropoffItem$$ExternalSynthetic0;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006&"}, d2 = {"Lid/anteraja/maa/agent/model/response/DailyCmsn;", BuildConfig.FLAVOR, "agentId", BuildConfig.FLAVOR, "agentNik", "ttWaybillNo", BuildConfig.FLAVOR, "trStartDt", "ttCmsnFee", "ttServiceFee", "ttParcelWeight", "syncTm", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;DDDLjava/lang/String;)V", "getAgentId", "()Ljava/lang/String;", "getAgentNik", "getSyncTm", "getTrStartDt", "getTtCmsnFee", "()D", "getTtParcelWeight", "getTtServiceFee", "getTtWaybillNo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class DailyCmsn {

    @c(a = "agent_id")
    private final String agentId;

    @c(a = "agent_nik")
    private final String agentNik;

    @c(a = "sync_tm")
    private final String syncTm;

    @c(a = "transaction_start_dt")
    private final String trStartDt;

    @c(a = "total_commission_fee")
    private final double ttCmsnFee;

    @c(a = "total_parcel_weight")
    private final double ttParcelWeight;

    @c(a = "total_service_fee")
    private final double ttServiceFee;

    @c(a = "total_waybill_no")
    private final double ttWaybillNo;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAgentId() {
        return this.agentId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAgentNik() {
        return this.agentNik;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getTtWaybillNo() {
        return this.ttWaybillNo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTrStartDt() {
        return this.trStartDt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getTtCmsnFee() {
        return this.ttCmsnFee;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getTtServiceFee() {
        return this.ttServiceFee;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getTtParcelWeight() {
        return this.ttParcelWeight;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSyncTm() {
        return this.syncTm;
    }

    public final DailyCmsn copy(String agentId, String agentNik, double ttWaybillNo, String trStartDt, double ttCmsnFee, double ttServiceFee, double ttParcelWeight, String syncTm) {
        j.c(agentId, "agentId");
        j.c(agentNik, "agentNik");
        j.c(trStartDt, "trStartDt");
        j.c(syncTm, "syncTm");
        return new DailyCmsn(agentId, agentNik, ttWaybillNo, trStartDt, ttCmsnFee, ttServiceFee, ttParcelWeight, syncTm);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyCmsn)) {
            return false;
        }
        DailyCmsn dailyCmsn = (DailyCmsn) other;
        return j.a((Object) this.agentId, (Object) dailyCmsn.agentId) && j.a((Object) this.agentNik, (Object) dailyCmsn.agentNik) && Double.compare(this.ttWaybillNo, dailyCmsn.ttWaybillNo) == 0 && j.a((Object) this.trStartDt, (Object) dailyCmsn.trStartDt) && Double.compare(this.ttCmsnFee, dailyCmsn.ttCmsnFee) == 0 && Double.compare(this.ttServiceFee, dailyCmsn.ttServiceFee) == 0 && Double.compare(this.ttParcelWeight, dailyCmsn.ttParcelWeight) == 0 && j.a((Object) this.syncTm, (Object) dailyCmsn.syncTm);
    }

    public int hashCode() {
        String str = this.agentId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.agentNik;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.ttWaybillNo)) * 31;
        String str3 = this.trStartDt;
        int iHashCode3 = (((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.ttCmsnFee)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.ttServiceFee)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.ttParcelWeight)) * 31;
        String str4 = this.syncTm;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "DailyCmsn(agentId=" + this.agentId + ", agentNik=" + this.agentNik + ", ttWaybillNo=" + this.ttWaybillNo + ", trStartDt=" + this.trStartDt + ", ttCmsnFee=" + this.ttCmsnFee + ", ttServiceFee=" + this.ttServiceFee + ", ttParcelWeight=" + this.ttParcelWeight + ", syncTm=" + this.syncTm + ")";
    }

    public DailyCmsn(String str, String str2, double d2, String str3, double d3, double d4, double d5, String str4) {
        j.c(str, "agentId");
        j.c(str2, "agentNik");
        j.c(str3, "trStartDt");
        j.c(str4, "syncTm");
        this.agentId = str;
        this.agentNik = str2;
        this.ttWaybillNo = d2;
        this.trStartDt = str3;
        this.ttCmsnFee = d3;
        this.ttServiceFee = d4;
        this.ttParcelWeight = d5;
        this.syncTm = str4;
    }

    public final String getAgentId() {
        return this.agentId;
    }

    public final String getAgentNik() {
        return this.agentNik;
    }

    public final double getTtWaybillNo() {
        return this.ttWaybillNo;
    }

    public final String getTrStartDt() {
        return this.trStartDt;
    }

    public final double getTtCmsnFee() {
        return this.ttCmsnFee;
    }

    public final double getTtServiceFee() {
        return this.ttServiceFee;
    }

    public final double getTtParcelWeight() {
        return this.ttParcelWeight;
    }

    public final String getSyncTm() {
        return this.syncTm;
    }
}
