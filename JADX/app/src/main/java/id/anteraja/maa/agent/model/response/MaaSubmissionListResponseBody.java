package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaSubmissionDetails;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0002\u0010\nR*\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaSubmissionListResponseBody;", "Ljava/io/Serializable;", "status", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "content", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaSubmissionDetails;", "Lkotlin/collections/ArrayList;", "(ILjava/lang/String;Ljava/util/ArrayList;)V", "getContent", "()Ljava/util/ArrayList;", "setContent", "(Ljava/util/ArrayList;)V", "getInfo", "()Ljava/lang/String;", "setInfo", "(Ljava/lang/String;)V", "getStatus", "()I", "setStatus", "(I)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSubmissionListResponseBody implements Serializable {
    private ArrayList<MaaSubmissionDetails> content;
    private String info;
    private int status;

    public MaaSubmissionListResponseBody(int i, String str, ArrayList<MaaSubmissionDetails> arrayList) {
        j.c(str, "info");
        j.c(arrayList, "content");
        this.status = i;
        this.info = str;
        this.content = arrayList;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final String getInfo() {
        return this.info;
    }

    public final void setInfo(String str) {
        j.c(str, "<set-?>");
        this.info = str;
    }

    public final ArrayList<MaaSubmissionDetails> getContent() {
        return this.content;
    }

    public final void setContent(ArrayList<MaaSubmissionDetails> arrayList) {
        j.c(arrayList, "<set-?>");
        this.content = arrayList;
    }
}
