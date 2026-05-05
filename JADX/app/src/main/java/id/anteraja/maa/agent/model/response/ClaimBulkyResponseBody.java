package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/response/ClaimBulkyResponseBody;", BuildConfig.FLAVOR, "claimkey", BuildConfig.FLAVOR, "status", "error", "order", "Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;)V", "getClaimkey", "()Ljava/lang/String;", "getError", "getOrder", "()Lid/anteraja/maa/agent/model/response/TaskBulkyDetail;", "getStatus", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ClaimBulkyResponseBody {

    @c(a = "claim_key")
    private final String claimkey;
    private final String error;
    private final TaskBulkyDetail order;
    private final String status;

    public ClaimBulkyResponseBody(String str, String str2, String str3, TaskBulkyDetail taskBulkyDetail) {
        j.c(str, "claimkey");
        j.c(str2, "status");
        j.c(str3, "error");
        j.c(taskBulkyDetail, "order");
        this.claimkey = str;
        this.status = str2;
        this.error = str3;
        this.order = taskBulkyDetail;
    }

    public final String getClaimkey() {
        return this.claimkey;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getError() {
        return this.error;
    }

    public final TaskBulkyDetail getOrder() {
        return this.order;
    }
}
