package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaInsuranceFee;", "Ljava/io/Serializable;", "insuranceFee", BuildConfig.FLAVOR, "mandatory", BuildConfig.FLAVOR, "(DLjava/lang/String;)V", "getInsuranceFee", "()D", "setInsuranceFee", "(D)V", "getMandatory", "()Ljava/lang/String;", "setMandatory", "(Ljava/lang/String;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaInsuranceFee implements Serializable {

    @c(a = "insurance_fee")
    private double insuranceFee;
    private String mandatory;

    public MaaInsuranceFee(double d2, String str) {
        j.c(str, "mandatory");
        this.insuranceFee = d2;
        this.mandatory = str;
    }

    public final double getInsuranceFee() {
        return this.insuranceFee;
    }

    public final void setInsuranceFee(double d2) {
        this.insuranceFee = d2;
    }

    public final String getMandatory() {
        return this.mandatory;
    }

    public final void setMandatory(String str) {
        j.c(str, "<set-?>");
        this.mandatory = str;
    }
}
