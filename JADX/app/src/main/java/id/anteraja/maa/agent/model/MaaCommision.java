package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/model/MaaCommision;", "Ljava/io/Serializable;", "value", BuildConfig.FLAVOR, "type", BuildConfig.FLAVOR, "awb", "weight", "orderDate", "commissionType", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "getAwb", "()Ljava/lang/String;", "setAwb", "(Ljava/lang/String;)V", "getCommissionType", "setCommissionType", "getOrderDate", "setOrderDate", "getType", "setType", "getValue", "()D", "setValue", "(D)V", "getWeight", "()Ljava/lang/Double;", "setWeight", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCommision implements Serializable {
    private String awb;
    private String commissionType;
    private String orderDate;
    private String type;
    private double value;
    private Double weight;

    public MaaCommision(double d2, String str, String str2, Double d3, String str3, String str4) {
        j.c(str, "type");
        j.c(str3, "orderDate");
        j.c(str4, "commissionType");
        this.value = d2;
        this.type = str;
        this.awb = str2;
        this.weight = d3;
        this.orderDate = str3;
        this.commissionType = str4;
    }

    public final double getValue() {
        return this.value;
    }

    public final void setValue(double d2) {
        this.value = d2;
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String str) {
        j.c(str, "<set-?>");
        this.type = str;
    }

    public final String getAwb() {
        return this.awb;
    }

    public final void setAwb(String str) {
        this.awb = str;
    }

    public final Double getWeight() {
        return this.weight;
    }

    public final void setWeight(Double d2) {
        this.weight = d2;
    }

    public final String getOrderDate() {
        return this.orderDate;
    }

    public final void setOrderDate(String str) {
        j.c(str, "<set-?>");
        this.orderDate = str;
    }

    public final String getCommissionType() {
        return this.commissionType;
    }

    public final void setCommissionType(String str) {
        j.c(str, "<set-?>");
        this.commissionType = str;
    }
}
