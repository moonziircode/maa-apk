package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/MaaRentPlaceCommision;", "Ljava/io/Serializable;", "value", BuildConfig.FLAVOR, "rentMonth", BuildConfig.FLAVOR, "(DLjava/lang/String;)V", "getRentMonth", "()Ljava/lang/String;", "setRentMonth", "(Ljava/lang/String;)V", "getValue", "()D", "setValue", "(D)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRentPlaceCommision implements Serializable {

    @c(a = "current_month")
    private String rentMonth;
    private double value;

    public MaaRentPlaceCommision(double d2, String str) {
        j.c(str, "rentMonth");
        this.value = d2;
        this.rentMonth = str;
    }

    public final double getValue() {
        return this.value;
    }

    public final void setValue(double d2) {
        this.value = d2;
    }

    public final String getRentMonth() {
        return this.rentMonth;
    }

    public final void setRentMonth(String str) {
        j.c(str, "<set-?>");
        this.rentMonth = str;
    }
}
