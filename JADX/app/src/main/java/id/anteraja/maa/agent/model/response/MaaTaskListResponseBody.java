package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaTaskList;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bHÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bHÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaTaskListResponseBody;", BuildConfig.FLAVOR, "status", BuildConfig.FLAVOR, "info", "content", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTaskList;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "getContent", "()Ljava/util/ArrayList;", "getInfo", "()Ljava/lang/String;", "getStatus", "component1", "component2", "component3", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaTaskListResponseBody {
    private final ArrayList<MaaTaskList> content;
    private final String info;
    private final String status;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaaTaskListResponseBody copy$default(MaaTaskListResponseBody maaTaskListResponseBody, String str, String str2, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = maaTaskListResponseBody.status;
        }
        if ((i & 2) != 0) {
            str2 = maaTaskListResponseBody.info;
        }
        if ((i & 4) != 0) {
            arrayList = maaTaskListResponseBody.content;
        }
        return maaTaskListResponseBody.copy(str, str2, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    public final ArrayList<MaaTaskList> component3() {
        return this.content;
    }

    public final MaaTaskListResponseBody copy(String status, String info, ArrayList<MaaTaskList> content) {
        j.c(status, "status");
        j.c(info, "info");
        j.c(content, "content");
        return new MaaTaskListResponseBody(status, info, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaaTaskListResponseBody)) {
            return false;
        }
        MaaTaskListResponseBody maaTaskListResponseBody = (MaaTaskListResponseBody) other;
        return j.a((Object) this.status, (Object) maaTaskListResponseBody.status) && j.a((Object) this.info, (Object) maaTaskListResponseBody.info) && j.a(this.content, maaTaskListResponseBody.content);
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.info;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        ArrayList<MaaTaskList> arrayList = this.content;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "MaaTaskListResponseBody(status=" + this.status + ", info=" + this.info + ", content=" + this.content + ")";
    }

    public MaaTaskListResponseBody(String str, String str2, ArrayList<MaaTaskList> arrayList) {
        j.c(str, "status");
        j.c(str2, "info");
        j.c(arrayList, "content");
        this.status = str;
        this.info = str2;
        this.content = arrayList;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getInfo() {
        return this.info;
    }

    public final ArrayList<MaaTaskList> getContent() {
        return this.content;
    }
}
