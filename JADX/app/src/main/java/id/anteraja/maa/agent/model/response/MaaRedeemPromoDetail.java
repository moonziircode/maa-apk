package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.request.TaskDetail;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0002\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;", "Ljava/io/Serializable;", "promoCode", BuildConfig.FLAVOR, "totalPromo", BuildConfig.FLAVOR, "task", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/request/TaskDetail;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;DLjava/util/ArrayList;)V", "getPromoCode", "()Ljava/lang/String;", "getTask", "()Ljava/util/ArrayList;", "getTotalPromo", "()D", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRedeemPromoDetail implements Serializable {

    @c(a = "promo_code")
    private final String promoCode;
    private final ArrayList<TaskDetail> task;

    @c(a = "total_promo")
    private final double totalPromo;

    public MaaRedeemPromoDetail(String str, double d2, ArrayList<TaskDetail> arrayList) {
        j.c(str, "promoCode");
        j.c(arrayList, "task");
        this.promoCode = str;
        this.totalPromo = d2;
        this.task = arrayList;
    }

    public final String getPromoCode() {
        return this.promoCode;
    }

    public final double getTotalPromo() {
        return this.totalPromo;
    }

    public final ArrayList<TaskDetail> getTask() {
        return this.task;
    }
}
