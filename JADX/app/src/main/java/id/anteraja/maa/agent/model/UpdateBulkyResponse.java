package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.response.TaskBulkyDetail;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lid/anteraja/maa/agent/model/UpdateBulkyResponse;", BuildConfig.FLAVOR, "status", BuildConfig.FLAVOR, "info", "content", "Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;", "(Ljava/lang/String;Ljava/lang/String;Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;)V", "getContent", "()Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;", "getInfo", "()Ljava/lang/String;", "getStatus", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class UpdateBulkyResponse {
    private final TaskBulkyDetail content;
    private final String info;
    private final String status;

    public UpdateBulkyResponse(String str, String str2, TaskBulkyDetail taskBulkyDetail) {
        j.c(str, "status");
        j.c(str2, "info");
        j.c(taskBulkyDetail, "content");
        this.status = str;
        this.info = str2;
        this.content = taskBulkyDetail;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getInfo() {
        return this.info;
    }

    public final TaskBulkyDetail getContent() {
        return this.content;
    }
}
