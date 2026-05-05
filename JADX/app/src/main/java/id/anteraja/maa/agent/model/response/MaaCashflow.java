package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0002\u0010\bR.\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaCashflow;", "Ljava/io/Serializable;", "cashInPlace", BuildConfig.FLAVOR, "cashHistory", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/MaaCashflowDetails;", "Lkotlin/collections/ArrayList;", "(DLjava/util/ArrayList;)V", "getCashHistory", "()Ljava/util/ArrayList;", "setCashHistory", "(Ljava/util/ArrayList;)V", "getCashInPlace", "()D", "setCashInPlace", "(D)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCashflow implements Serializable {

    @c(a = "cash_history")
    private ArrayList<MaaCashflowDetails> cashHistory;

    @c(a = "cash_in_place")
    private double cashInPlace;

    public MaaCashflow(double d2, ArrayList<MaaCashflowDetails> arrayList) {
        j.c(arrayList, "cashHistory");
        this.cashInPlace = d2;
        this.cashHistory = arrayList;
    }

    public final double getCashInPlace() {
        return this.cashInPlace;
    }

    public final void setCashInPlace(double d2) {
        this.cashInPlace = d2;
    }

    public final ArrayList<MaaCashflowDetails> getCashHistory() {
        return this.cashHistory;
    }

    public final void setCashHistory(ArrayList<MaaCashflowDetails> arrayList) {
        j.c(arrayList, "<set-?>");
        this.cashHistory = arrayList;
    }
}
