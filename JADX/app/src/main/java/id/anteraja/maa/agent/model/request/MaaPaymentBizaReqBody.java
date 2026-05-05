package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lid/anteraja/maa/agent/model/request/MaaPaymentBizaReqBody;", BuildConfig.FLAVOR, "pic", BuildConfig.FLAVOR, "task", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/request/TaskDetail;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "getPic", "()Ljava/lang/String;", "getTask", "()Ljava/util/ArrayList;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPaymentBizaReqBody {
    private final String pic;
    private final ArrayList<TaskDetail> task;

    public MaaPaymentBizaReqBody(String str, ArrayList<TaskDetail> arrayList) {
        j.c(str, "pic");
        j.c(arrayList, "task");
        this.pic = str;
        this.task = arrayList;
    }

    public final String getPic() {
        return this.pic;
    }

    public final ArrayList<TaskDetail> getTask() {
        return this.task;
    }
}
