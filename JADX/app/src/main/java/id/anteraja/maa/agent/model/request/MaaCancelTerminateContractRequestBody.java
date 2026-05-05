package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B%\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007R.\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lid/anteraja/maa/agent/model/request/MaaCancelTerminateContractRequestBody;", "Ljava/io/Serializable;", "submissionNo", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "submissionStatus", "(Ljava/util/ArrayList;Ljava/lang/String;)V", "getSubmissionNo", "()Ljava/util/ArrayList;", "setSubmissionNo", "(Ljava/util/ArrayList;)V", "getSubmissionStatus", "()Ljava/lang/String;", "setSubmissionStatus", "(Ljava/lang/String;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCancelTerminateContractRequestBody implements Serializable {

    @c(a = "submission_no")
    private ArrayList<String> submissionNo;

    @c(a = "submission_status")
    private String submissionStatus;

    public MaaCancelTerminateContractRequestBody(ArrayList<String> arrayList, String str) {
        j.c(arrayList, "submissionNo");
        j.c(str, "submissionStatus");
        this.submissionNo = arrayList;
        this.submissionStatus = str;
    }

    public final ArrayList<String> getSubmissionNo() {
        return this.submissionNo;
    }

    public final void setSubmissionNo(ArrayList<String> arrayList) {
        j.c(arrayList, "<set-?>");
        this.submissionNo = arrayList;
    }

    public final String getSubmissionStatus() {
        return this.submissionStatus;
    }

    public final void setSubmissionStatus(String str) {
        j.c(str, "<set-?>");
        this.submissionStatus = str;
    }
}
