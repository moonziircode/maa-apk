package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/request/RemoveTaskReqBody;", BuildConfig.FLAVOR, "taskcode", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "getTaskcode", "()Ljava/lang/String;", "component1", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class RemoveTaskReqBody {

    @c(a = "task_code")
    private final String taskcode;

    public static /* synthetic */ RemoveTaskReqBody copy$default(RemoveTaskReqBody removeTaskReqBody, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = removeTaskReqBody.taskcode;
        }
        return removeTaskReqBody.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskcode() {
        return this.taskcode;
    }

    public final RemoveTaskReqBody copy(String taskcode) {
        j.c(taskcode, "taskcode");
        return new RemoveTaskReqBody(taskcode);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof RemoveTaskReqBody) && j.a((Object) this.taskcode, (Object) ((RemoveTaskReqBody) other).taskcode);
        }
        return true;
    }

    public int hashCode() {
        String str = this.taskcode;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "RemoveTaskReqBody(taskcode=" + this.taskcode + ")";
    }

    public RemoveTaskReqBody(String str) {
        j.c(str, "taskcode");
        this.taskcode = str;
    }

    public final String getTaskcode() {
        return this.taskcode;
    }
}
