package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/request/CommissionReport;", BuildConfig.FLAVOR, "commission_type", BuildConfig.FLAVOR, "product_type", "period_start_tm", "period_end_tm", "email_type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCommission_type", "()Ljava/lang/String;", "getEmail_type", "getPeriod_end_tm", "getPeriod_start_tm", "getProduct_type", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CommissionReport {
    private final String commission_type;
    private final String email_type;
    private final String period_end_tm;
    private final String period_start_tm;
    private final String product_type;

    public CommissionReport(String str, String str2, String str3, String str4, String str5) {
        j.c(str, "commission_type");
        j.c(str3, "period_start_tm");
        j.c(str4, "period_end_tm");
        j.c(str5, "email_type");
        this.commission_type = str;
        this.product_type = str2;
        this.period_start_tm = str3;
        this.period_end_tm = str4;
        this.email_type = str5;
    }

    public final String getCommission_type() {
        return this.commission_type;
    }

    public final String getProduct_type() {
        return this.product_type;
    }

    public final String getPeriod_start_tm() {
        return this.period_start_tm;
    }

    public final String getPeriod_end_tm() {
        return this.period_end_tm;
    }

    public final String getEmail_type() {
        return this.email_type;
    }
}
