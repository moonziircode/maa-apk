package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lid/anteraja/maa/agent/model/response/SummaryResponseBody;", "Ljava/io/Serializable;", "status", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "content", "Lid/anteraja/maa/agent/model/response/SummaryResp;", "(ILjava/lang/String;Lid/anteraja/maa/agent/model/response/SummaryResp;)V", "getContent", "()Lid/anteraja/maa/agent/model/response/SummaryResp;", "setContent", "(Lid/anteraja/maa/agent/model/response/SummaryResp;)V", "getInfo", "()Ljava/lang/String;", "setInfo", "(Ljava/lang/String;)V", "getStatus", "()I", "setStatus", "(I)V", "component1", "component2", "component3", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class SummaryResponseBody implements Serializable {
    private SummaryResp content;
    private String info;
    private int status;

    public static /* synthetic */ SummaryResponseBody copy$default(SummaryResponseBody summaryResponseBody, int i, String str, SummaryResp summaryResp, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = summaryResponseBody.status;
        }
        if ((i2 & 2) != 0) {
            str = summaryResponseBody.info;
        }
        if ((i2 & 4) != 0) {
            summaryResp = summaryResponseBody.content;
        }
        return summaryResponseBody.copy(i, str, summaryResp);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SummaryResp getContent() {
        return this.content;
    }

    public final SummaryResponseBody copy(int status, String info, SummaryResp content) {
        j.c(info, "info");
        j.c(content, "content");
        return new SummaryResponseBody(status, info, content);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof SummaryResponseBody) {
                SummaryResponseBody summaryResponseBody = (SummaryResponseBody) other;
                if (!(this.status == summaryResponseBody.status) || !j.a((Object) this.info, (Object) summaryResponseBody.info) || !j.a(this.content, summaryResponseBody.content)) {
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
        SummaryResp summaryResp = this.content;
        return iHashCode + (summaryResp != null ? summaryResp.hashCode() : 0);
    }

    public String toString() {
        return "SummaryResponseBody(status=" + this.status + ", info=" + this.info + ", content=" + this.content + ")";
    }

    public SummaryResponseBody(int i, String str, SummaryResp summaryResp) {
        j.c(str, "info");
        j.c(summaryResp, "content");
        this.status = i;
        this.info = str;
        this.content = summaryResp;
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

    public final SummaryResp getContent() {
        return this.content;
    }

    public final void setContent(SummaryResp summaryResp) {
        j.c(summaryResp, "<set-?>");
        this.content = summaryResp;
    }
}
