package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lid/anteraja/maa/agent/model/response/BulkyResponseBody;", "Ljava/io/Serializable;", "status", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "content", "Lid/anteraja/maa/agent/model/response/BulkySummary;", "(ILjava/lang/String;Lid/anteraja/maa/agent/model/response/BulkySummary;)V", "getContent", "()Lid/anteraja/maa/agent/model/response/BulkySummary;", "getInfo", "()Ljava/lang/String;", "getStatus", "()I", "component1", "component2", "component3", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class BulkyResponseBody implements Serializable {
    private final BulkySummary content;
    private final String info;
    private final int status;

    public static /* synthetic */ BulkyResponseBody copy$default(BulkyResponseBody bulkyResponseBody, int i, String str, BulkySummary bulkySummary, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = bulkyResponseBody.status;
        }
        if ((i2 & 2) != 0) {
            str = bulkyResponseBody.info;
        }
        if ((i2 & 4) != 0) {
            bulkySummary = bulkyResponseBody.content;
        }
        return bulkyResponseBody.copy(i, str, bulkySummary);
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
    public final BulkySummary getContent() {
        return this.content;
    }

    public final BulkyResponseBody copy(int status, String info, BulkySummary content) {
        j.c(info, "info");
        j.c(content, "content");
        return new BulkyResponseBody(status, info, content);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof BulkyResponseBody) {
                BulkyResponseBody bulkyResponseBody = (BulkyResponseBody) other;
                if (!(this.status == bulkyResponseBody.status) || !j.a((Object) this.info, (Object) bulkyResponseBody.info) || !j.a(this.content, bulkyResponseBody.content)) {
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
        BulkySummary bulkySummary = this.content;
        return iHashCode + (bulkySummary != null ? bulkySummary.hashCode() : 0);
    }

    public String toString() {
        return "BulkyResponseBody(status=" + this.status + ", info=" + this.info + ", content=" + this.content + ")";
    }

    public BulkyResponseBody(int i, String str, BulkySummary bulkySummary) {
        j.c(str, "info");
        j.c(bulkySummary, "content");
        this.status = i;
        this.info = str;
        this.content = bulkySummary;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getInfo() {
        return this.info;
    }

    public final BulkySummary getContent() {
        return this.content;
    }
}
