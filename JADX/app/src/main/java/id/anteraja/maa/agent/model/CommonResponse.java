package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0001HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lid/anteraja/maa/agent/model/CommonResponse;", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "status", BuildConfig.FLAVOR, "content", "(Ljava/lang/String;ILjava/lang/Object;)V", "getContent", "()Ljava/lang/Object;", "getInfo", "()Ljava/lang/String;", "getStatus", "()I", "component1", "component2", "component3", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class CommonResponse {
    private final Object content;
    private final String info;
    private final int status;

    public static /* synthetic */ CommonResponse copy$default(CommonResponse commonResponse, String str, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            str = commonResponse.info;
        }
        if ((i2 & 2) != 0) {
            i = commonResponse.status;
        }
        if ((i2 & 4) != 0) {
            obj = commonResponse.content;
        }
        return commonResponse.copy(str, i, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getContent() {
        return this.content;
    }

    public final CommonResponse copy(String info, int status, Object content) {
        j.c(info, "info");
        j.c(content, "content");
        return new CommonResponse(info, status, content);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof CommonResponse) {
                CommonResponse commonResponse = (CommonResponse) other;
                if (j.a((Object) this.info, (Object) commonResponse.info)) {
                    if (!(this.status == commonResponse.status) || !j.a(this.content, commonResponse.content)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.info;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.status) * 31;
        Object obj = this.content;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "CommonResponse(info=" + this.info + ", status=" + this.status + ", content=" + this.content + ")";
    }

    public CommonResponse(String str, int i, Object obj) {
        j.c(str, "info");
        j.c(obj, "content");
        this.info = str;
        this.status = i;
        this.content = obj;
    }

    public final String getInfo() {
        return this.info;
    }

    public final int getStatus() {
        return this.status;
    }

    public final Object getContent() {
        return this.content;
    }
}
