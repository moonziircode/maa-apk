package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0002\u0010\nR&\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/agent/model/request/CashOpnameReq;", "Ljava/io/Serializable;", "totalCash", BuildConfig.FLAVOR, "opTime", BuildConfig.FLAVOR, "opDetail", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/request/CashDetail;", "Lkotlin/collections/ArrayList;", "(ILjava/lang/String;Ljava/util/ArrayList;)V", "getOpDetail", "()Ljava/util/ArrayList;", "getOpTime", "()Ljava/lang/String;", "getTotalCash", "()I", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CashOpnameReq implements Serializable {

    @c(a = "cash_opname_details")
    private final ArrayList<CashDetail> opDetail;

    @c(a = "opname_timestamp")
    private final String opTime;

    @c(a = "total_cash")
    private final int totalCash;

    public CashOpnameReq(int i, String str, ArrayList<CashDetail> arrayList) {
        j.c(str, "opTime");
        j.c(arrayList, "opDetail");
        this.totalCash = i;
        this.opTime = str;
        this.opDetail = arrayList;
    }

    public final int getTotalCash() {
        return this.totalCash;
    }

    public final String getOpTime() {
        return this.opTime;
    }

    public final ArrayList<CashDetail> getOpDetail() {
        return this.opDetail;
    }
}
