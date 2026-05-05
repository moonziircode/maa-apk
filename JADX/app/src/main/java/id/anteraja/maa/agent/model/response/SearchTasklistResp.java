package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.SearchTasklist;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lid/anteraja/maa/agent/model/response/SearchTasklistResp;", "Ljava/io/Serializable;", "status", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "content", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/SearchTasklist;", "(ILjava/lang/String;Ljava/util/List;)V", "getContent", "()Ljava/util/List;", "getInfo", "()Ljava/lang/String;", "getStatus", "()I", "component1", "component2", "component3", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class SearchTasklistResp implements Serializable {
    private final List<SearchTasklist> content;
    private final String info;
    private final int status;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchTasklistResp copy$default(SearchTasklistResp searchTasklistResp, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = searchTasklistResp.status;
        }
        if ((i2 & 2) != 0) {
            str = searchTasklistResp.info;
        }
        if ((i2 & 4) != 0) {
            list = searchTasklistResp.content;
        }
        return searchTasklistResp.copy(i, str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    public final List<SearchTasklist> component3() {
        return this.content;
    }

    public final SearchTasklistResp copy(int status, String info, List<SearchTasklist> content) {
        j.c(info, "info");
        j.c(content, "content");
        return new SearchTasklistResp(status, info, content);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof SearchTasklistResp) {
                SearchTasklistResp searchTasklistResp = (SearchTasklistResp) other;
                if (!(this.status == searchTasklistResp.status) || !j.a((Object) this.info, (Object) searchTasklistResp.info) || !j.a(this.content, searchTasklistResp.content)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.status * 31;
        String str = this.info;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        List<SearchTasklist> list = this.content;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SearchTasklistResp(status=" + this.status + ", info=" + this.info + ", content=" + this.content + ")";
    }

    public SearchTasklistResp(int i, String str, List<SearchTasklist> list) {
        j.c(str, "info");
        j.c(list, "content");
        this.status = i;
        this.info = str;
        this.content = list;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getInfo() {
        return this.info;
    }

    public final List<SearchTasklist> getContent() {
        return this.content;
    }
}
