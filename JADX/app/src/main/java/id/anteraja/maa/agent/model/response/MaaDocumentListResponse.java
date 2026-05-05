package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J:\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R$\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaDocumentListResponse;", BuildConfig.FLAVOR, "status", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "content", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/MaaDocument;", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "getInfo", "()Ljava/lang/String;", "setInfo", "(Ljava/lang/String;)V", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lid/anteraja/maa/agent/model/response/MaaDocumentListResponse;", "equals", BuildConfig.FLAVOR, "other", "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaDocumentListResponse {
    private List<MaaDocument> content;
    private String info;
    private Integer status;

    public MaaDocumentListResponse() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaaDocumentListResponse copy$default(MaaDocumentListResponse maaDocumentListResponse, Integer num, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = maaDocumentListResponse.status;
        }
        if ((i & 2) != 0) {
            str = maaDocumentListResponse.info;
        }
        if ((i & 4) != 0) {
            list = maaDocumentListResponse.content;
        }
        return maaDocumentListResponse.copy(num, str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    public final List<MaaDocument> component3() {
        return this.content;
    }

    public final MaaDocumentListResponse copy(Integer status, String info, List<MaaDocument> content) {
        return new MaaDocumentListResponse(status, info, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaaDocumentListResponse)) {
            return false;
        }
        MaaDocumentListResponse maaDocumentListResponse = (MaaDocumentListResponse) other;
        return j.a(this.status, maaDocumentListResponse.status) && j.a((Object) this.info, (Object) maaDocumentListResponse.info) && j.a(this.content, maaDocumentListResponse.content);
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.info;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<MaaDocument> list = this.content;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "MaaDocumentListResponse(status=" + this.status + ", info=" + this.info + ", content=" + this.content + ")";
    }

    public MaaDocumentListResponse(Integer num, String str, List<MaaDocument> list) {
        this.status = num;
        this.info = str;
        this.content = list;
    }

    public /* synthetic */ MaaDocumentListResponse(Integer num, String str, List list, int i, g gVar) {
        this((i & 1) != 0 ? 0 : num, (i & 2) != 0 ? BuildConfig.FLAVOR : str, (i & 4) != 0 ? (List) null : list);
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final String getInfo() {
        return this.info;
    }

    public final void setInfo(String str) {
        this.info = str;
    }

    public final List<MaaDocument> getContent() {
        return this.content;
    }

    public final void setContent(List<MaaDocument> list) {
        this.content = list;
    }
}
