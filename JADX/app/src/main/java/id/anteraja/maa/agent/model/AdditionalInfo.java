package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lid/anteraja/maa/agent/model/AdditionalInfo;", "Ljava/io/Serializable;", "amount", BuildConfig.FLAVOR, "approval_nik", "waybill", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "getApproval_nik", "getWaybill", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class AdditionalInfo implements Serializable {
    private final String amount;
    private final String approval_nik;
    private final String waybill;

    public AdditionalInfo(String str, String str2, String str3) {
        j.c(str, "amount");
        this.amount = str;
        this.approval_nik = str2;
        this.waybill = str3;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getApproval_nik() {
        return this.approval_nik;
    }

    public final String getWaybill() {
        return this.waybill;
    }
}
