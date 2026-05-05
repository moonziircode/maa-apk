package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006\u001b"}, d2 = {"Lid/anteraja/maa/agent/model/MaaSubmissionDetails;", "Ljava/io/Serializable;", "submissionNo", BuildConfig.FLAVOR, "submissionBy", "type", "createdAt", "status", "submission", "Lid/anteraja/maa/agent/model/MaaSubmission;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lid/anteraja/maa/agent/model/MaaSubmission;)V", "getCreatedAt", "()Ljava/lang/String;", "setCreatedAt", "(Ljava/lang/String;)V", "getStatus", "setStatus", "getSubmission", "()Lid/anteraja/maa/agent/model/MaaSubmission;", "setSubmission", "(Lid/anteraja/maa/agent/model/MaaSubmission;)V", "getSubmissionBy", "setSubmissionBy", "getSubmissionNo", "setSubmissionNo", "getType", "setType", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSubmissionDetails implements Serializable {

    @c(a = "created_at")
    private String createdAt;
    private String status;
    private MaaSubmission submission;

    @c(a = "submitted_by")
    private String submissionBy;

    @c(a = "submission_no")
    private String submissionNo;
    private String type;

    public MaaSubmissionDetails(String str, String str2, String str3, String str4, String str5, MaaSubmission maaSubmission) {
        j.c(str, "submissionNo");
        j.c(str2, "submissionBy");
        j.c(str3, "type");
        j.c(str4, "createdAt");
        j.c(str5, "status");
        j.c(maaSubmission, "submission");
        this.submissionNo = str;
        this.submissionBy = str2;
        this.type = str3;
        this.createdAt = str4;
        this.status = str5;
        this.submission = maaSubmission;
    }

    public final String getSubmissionNo() {
        return this.submissionNo;
    }

    public final void setSubmissionNo(String str) {
        j.c(str, "<set-?>");
        this.submissionNo = str;
    }

    public final String getSubmissionBy() {
        return this.submissionBy;
    }

    public final void setSubmissionBy(String str) {
        j.c(str, "<set-?>");
        this.submissionBy = str;
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String str) {
        j.c(str, "<set-?>");
        this.type = str;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final void setCreatedAt(String str) {
        j.c(str, "<set-?>");
        this.createdAt = str;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String str) {
        j.c(str, "<set-?>");
        this.status = str;
    }

    public final MaaSubmission getSubmission() {
        return this.submission;
    }

    public final void setSubmission(MaaSubmission maaSubmission) {
        j.c(maaSubmission, "<set-?>");
        this.submission = maaSubmission;
    }
}
