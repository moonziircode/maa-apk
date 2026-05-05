package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaSubmission;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/agent/model/request/MaaPartnerSubmissionRequestBody;", "Ljava/io/Serializable;", "agentStaffId", BuildConfig.FLAVOR, "type", "submission", "Lid/anteraja/maa/agent/model/MaaSubmission;", "(Ljava/lang/String;Ljava/lang/String;Lid/anteraja/maa/agent/model/MaaSubmission;)V", "getAgentStaffId", "()Ljava/lang/String;", "setAgentStaffId", "(Ljava/lang/String;)V", "getSubmission", "()Lid/anteraja/maa/agent/model/MaaSubmission;", "setSubmission", "(Lid/anteraja/maa/agent/model/MaaSubmission;)V", "getType", "setType", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPartnerSubmissionRequestBody implements Serializable {

    @c(a = "agent_staff_id")
    private String agentStaffId;
    private MaaSubmission submission;
    private String type;

    public MaaPartnerSubmissionRequestBody(String str, String str2, MaaSubmission maaSubmission) {
        j.c(str, "agentStaffId");
        j.c(maaSubmission, "submission");
        this.agentStaffId = str;
        this.type = str2;
        this.submission = maaSubmission;
    }

    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    public final void setAgentStaffId(String str) {
        j.c(str, "<set-?>");
        this.agentStaffId = str;
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final MaaSubmission getSubmission() {
        return this.submission;
    }

    public final void setSubmission(MaaSubmission maaSubmission) {
        j.c(maaSubmission, "<set-?>");
        this.submission = maaSubmission;
    }
}
