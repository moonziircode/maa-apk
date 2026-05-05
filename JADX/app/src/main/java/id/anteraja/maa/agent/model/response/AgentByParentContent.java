package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lid/anteraja/maa/agent/model/response/AgentByParentContent;", "Ljava/io/Serializable;", "agentStaffId", BuildConfig.FLAVOR, "userId", "name", "phone", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAgentStaffId", "()Ljava/lang/String;", "getName", "getPhone", "getUserId", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class AgentByParentContent implements Serializable {
    private final String agentStaffId;
    private final String name;
    private final String phone;
    private final String userId;

    public AgentByParentContent(String str, String str2, String str3, String str4) {
        j.c(str, "agentStaffId");
        j.c(str2, "userId");
        j.c(str3, "name");
        j.c(str4, "phone");
        this.agentStaffId = str;
        this.userId = str2;
        this.name = str3;
        this.phone = str4;
    }

    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhone() {
        return this.phone;
    }
}
