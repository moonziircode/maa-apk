package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaTask;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n¢\u0006\u0002\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000f¨\u0006\u001a"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaHistoryResp;", "Ljava/io/Serializable;", "summary", "Lid/anteraja/maa/agent/model/response/MaaSummary;", "total", BuildConfig.FLAVOR, "count", "tasks", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "(Lid/anteraja/maa/agent/model/response/MaaSummary;IILjava/util/ArrayList;)V", "getCount", "()I", "setCount", "(I)V", "getSummary", "()Lid/anteraja/maa/agent/model/response/MaaSummary;", "setSummary", "(Lid/anteraja/maa/agent/model/response/MaaSummary;)V", "getTasks", "()Ljava/util/ArrayList;", "setTasks", "(Ljava/util/ArrayList;)V", "getTotal", "setTotal", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistoryResp implements Serializable {
    private int count;
    private MaaSummary summary;
    private ArrayList<MaaTask> tasks;
    private int total;

    public MaaHistoryResp(MaaSummary maaSummary, int i, int i2, ArrayList<MaaTask> arrayList) {
        j.c(maaSummary, "summary");
        j.c(arrayList, "tasks");
        this.summary = maaSummary;
        this.total = i;
        this.count = i2;
        this.tasks = arrayList;
    }

    public final MaaSummary getSummary() {
        return this.summary;
    }

    public final void setSummary(MaaSummary maaSummary) {
        j.c(maaSummary, "<set-?>");
        this.summary = maaSummary;
    }

    public final int getTotal() {
        return this.total;
    }

    public final void setTotal(int i) {
        this.total = i;
    }

    public final int getCount() {
        return this.count;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final ArrayList<MaaTask> getTasks() {
        return this.tasks;
    }

    public final void setTasks(ArrayList<MaaTask> arrayList) {
        j.c(arrayList, "<set-?>");
        this.tasks = arrayList;
    }
}
