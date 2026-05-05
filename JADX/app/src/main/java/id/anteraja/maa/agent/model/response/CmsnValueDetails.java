package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\f\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lid/anteraja/maa/agent/model/response/CmsnValueDetails;", BuildConfig.FLAVOR, "agentNik", BuildConfig.FLAVOR, "productMitra", "awbNo", "cmsnFee", BuildConfig.FLAVOR, "trTime", "syncTm", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)V", "getAgentNik", "()Ljava/lang/String;", "getAwbNo", "getCmsnFee", "()D", "getProductMitra", "getSyncTm", "getTrTime", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CmsnValueDetails {

    @c(a = "agent_nik")
    private final String agentNik;

    @c(a = "waybill_no")
    private final String awbNo;

    @c(a = "commission_fee")
    private final double cmsnFee;

    @c(a = "product_mitra")
    private final String productMitra;

    @c(a = "sync_tm")
    private final String syncTm;

    @c(a = "transaction_finish_tm")
    private final String trTime;

    public CmsnValueDetails(String str, String str2, String str3, double d2, String str4, String str5) {
        j.c(str, "agentNik");
        j.c(str2, "productMitra");
        j.c(str3, "awbNo");
        j.c(str4, "trTime");
        j.c(str5, "syncTm");
        this.agentNik = str;
        this.productMitra = str2;
        this.awbNo = str3;
        this.cmsnFee = d2;
        this.trTime = str4;
        this.syncTm = str5;
    }

    public final String getAgentNik() {
        return this.agentNik;
    }

    public final String getProductMitra() {
        return this.productMitra;
    }

    public final String getAwbNo() {
        return this.awbNo;
    }

    public final double getCmsnFee() {
        return this.cmsnFee;
    }

    public final String getTrTime() {
        return this.trTime;
    }

    public final String getSyncTm() {
        return this.syncTm;
    }
}
