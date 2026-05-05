package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/request/ValidateRiderReq;", BuildConfig.FLAVOR, "taskNo", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "getTaskNo", "()Ljava/lang/String;", "component1", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class ValidateRiderReq {
    private final String taskNo;

    public static /* synthetic */ ValidateRiderReq copy$default(ValidateRiderReq validateRiderReq, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = validateRiderReq.taskNo;
        }
        return validateRiderReq.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskNo() {
        return this.taskNo;
    }

    public final ValidateRiderReq copy(String taskNo) {
        j.c(taskNo, "taskNo");
        return new ValidateRiderReq(taskNo);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof ValidateRiderReq) && j.a((Object) this.taskNo, (Object) ((ValidateRiderReq) other).taskNo);
        }
        return true;
    }

    public int hashCode() {
        String str = this.taskNo;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "ValidateRiderReq(taskNo=" + this.taskNo + ")";
    }

    public ValidateRiderReq(String str) {
        j.c(str, "taskNo");
        this.taskNo = str;
    }

    public final String getTaskNo() {
        return this.taskNo;
    }
}
