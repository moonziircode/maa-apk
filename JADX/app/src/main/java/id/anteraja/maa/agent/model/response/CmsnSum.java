package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaDropoffItem$$ExternalSynthetic0;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003Jc\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006)"}, d2 = {"Lid/anteraja/maa/agent/model/response/CmsnSum;", BuildConfig.FLAVOR, "agentNik", BuildConfig.FLAVOR, "ttWaybillDropoff", BuildConfig.FLAVOR, "ttWaybillTitip", "ttWaybillNoAll", "ttCmsnDropoff", "ttCmsnTitip", "ttCmsnNonApp", "ttCmsnAll", "syncTm", "(Ljava/lang/String;DDDDDDDLjava/lang/String;)V", "getAgentNik", "()Ljava/lang/String;", "getSyncTm", "getTtCmsnAll", "()D", "getTtCmsnDropoff", "getTtCmsnNonApp", "getTtCmsnTitip", "getTtWaybillDropoff", "getTtWaybillNoAll", "getTtWaybillTitip", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class CmsnSum {

    @c(a = "agent_nik")
    private final String agentNik;

    @c(a = "sync_tm")
    private final String syncTm;

    @c(a = "total_commission_fee_all_product")
    private final double ttCmsnAll;

    @c(a = "total_commission_fee_no_drop_off")
    private final double ttCmsnDropoff;

    @c(a = "total_commission_fee_non_app")
    private final double ttCmsnNonApp;

    @c(a = "total_commission_fee_titip_pickup")
    private final double ttCmsnTitip;

    @c(a = "total_waybill_no_drop_off")
    private final double ttWaybillDropoff;

    @c(a = "total_waybill_no_all_product")
    private final double ttWaybillNoAll;

    @c(a = "total_waybill_no_titip_pickup")
    private final double ttWaybillTitip;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAgentNik() {
        return this.agentNik;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getTtWaybillDropoff() {
        return this.ttWaybillDropoff;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getTtWaybillTitip() {
        return this.ttWaybillTitip;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getTtWaybillNoAll() {
        return this.ttWaybillNoAll;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getTtCmsnDropoff() {
        return this.ttCmsnDropoff;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getTtCmsnTitip() {
        return this.ttCmsnTitip;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getTtCmsnNonApp() {
        return this.ttCmsnNonApp;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getTtCmsnAll() {
        return this.ttCmsnAll;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSyncTm() {
        return this.syncTm;
    }

    public final CmsnSum copy(String agentNik, double ttWaybillDropoff, double ttWaybillTitip, double ttWaybillNoAll, double ttCmsnDropoff, double ttCmsnTitip, double ttCmsnNonApp, double ttCmsnAll, String syncTm) {
        j.c(agentNik, "agentNik");
        j.c(syncTm, "syncTm");
        return new CmsnSum(agentNik, ttWaybillDropoff, ttWaybillTitip, ttWaybillNoAll, ttCmsnDropoff, ttCmsnTitip, ttCmsnNonApp, ttCmsnAll, syncTm);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CmsnSum)) {
            return false;
        }
        CmsnSum cmsnSum = (CmsnSum) other;
        return j.a((Object) this.agentNik, (Object) cmsnSum.agentNik) && Double.compare(this.ttWaybillDropoff, cmsnSum.ttWaybillDropoff) == 0 && Double.compare(this.ttWaybillTitip, cmsnSum.ttWaybillTitip) == 0 && Double.compare(this.ttWaybillNoAll, cmsnSum.ttWaybillNoAll) == 0 && Double.compare(this.ttCmsnDropoff, cmsnSum.ttCmsnDropoff) == 0 && Double.compare(this.ttCmsnTitip, cmsnSum.ttCmsnTitip) == 0 && Double.compare(this.ttCmsnNonApp, cmsnSum.ttCmsnNonApp) == 0 && Double.compare(this.ttCmsnAll, cmsnSum.ttCmsnAll) == 0 && j.a((Object) this.syncTm, (Object) cmsnSum.syncTm);
    }

    public int hashCode() {
        String str = this.agentNik;
        int iHashCode = (((((((((((((((str != null ? str.hashCode() : 0) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.ttWaybillDropoff)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.ttWaybillTitip)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.ttWaybillNoAll)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.ttCmsnDropoff)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.ttCmsnTitip)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.ttCmsnNonApp)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.ttCmsnAll)) * 31;
        String str2 = this.syncTm;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CmsnSum(agentNik=" + this.agentNik + ", ttWaybillDropoff=" + this.ttWaybillDropoff + ", ttWaybillTitip=" + this.ttWaybillTitip + ", ttWaybillNoAll=" + this.ttWaybillNoAll + ", ttCmsnDropoff=" + this.ttCmsnDropoff + ", ttCmsnTitip=" + this.ttCmsnTitip + ", ttCmsnNonApp=" + this.ttCmsnNonApp + ", ttCmsnAll=" + this.ttCmsnAll + ", syncTm=" + this.syncTm + ")";
    }

    public CmsnSum(String str, double d2, double d3, double d4, double d5, double d6, double d7, double d8, String str2) {
        j.c(str, "agentNik");
        j.c(str2, "syncTm");
        this.agentNik = str;
        this.ttWaybillDropoff = d2;
        this.ttWaybillTitip = d3;
        this.ttWaybillNoAll = d4;
        this.ttCmsnDropoff = d5;
        this.ttCmsnTitip = d6;
        this.ttCmsnNonApp = d7;
        this.ttCmsnAll = d8;
        this.syncTm = str2;
    }

    public final String getAgentNik() {
        return this.agentNik;
    }

    public final double getTtWaybillDropoff() {
        return this.ttWaybillDropoff;
    }

    public final double getTtWaybillTitip() {
        return this.ttWaybillTitip;
    }

    public final double getTtWaybillNoAll() {
        return this.ttWaybillNoAll;
    }

    public final double getTtCmsnDropoff() {
        return this.ttCmsnDropoff;
    }

    public final double getTtCmsnTitip() {
        return this.ttCmsnTitip;
    }

    public final double getTtCmsnNonApp() {
        return this.ttCmsnNonApp;
    }

    public final double getTtCmsnAll() {
        return this.ttCmsnAll;
    }

    public final String getSyncTm() {
        return this.syncTm;
    }
}
