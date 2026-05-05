package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lid/anteraja/maa/agent/model/response/CashInPlaceResp;", "Ljava/io/Serializable;", "cashInPlace", BuildConfig.FLAVOR, "initialCashInplace", "(DD)V", "getCashInPlace", "()D", "setCashInPlace", "(D)V", "getInitialCashInplace", "setInitialCashInplace", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CashInPlaceResp implements Serializable {

    @c(a = "cash_in_place")
    private double cashInPlace;

    @c(a = "inital_cash_in_place")
    private double initialCashInplace;

    public CashInPlaceResp(double d2, double d3) {
        this.cashInPlace = d2;
        this.initialCashInplace = d3;
    }

    public final double getCashInPlace() {
        return this.cashInPlace;
    }

    public final void setCashInPlace(double d2) {
        this.cashInPlace = d2;
    }

    public final double getInitialCashInplace() {
        return this.initialCashInplace;
    }

    public final void setInitialCashInplace(double d2) {
        this.initialCashInplace = d2;
    }
}
