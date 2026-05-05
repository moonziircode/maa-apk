package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/agent/model/response/PaymentTaskDetailResponse;", "Ljava/io/Serializable;", "status", BuildConfig.FLAVOR, "info", "content", "Lid/anteraja/maa/agent/model/response/PaymentTaskDetailData;", "(Ljava/lang/String;Ljava/lang/String;Lid/anteraja/maa/agent/model/response/PaymentTaskDetailData;)V", "getContent", "()Lid/anteraja/maa/agent/model/response/PaymentTaskDetailData;", "getInfo", "()Ljava/lang/String;", "getStatus", "component1", "component2", "component3", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class PaymentTaskDetailResponse implements Serializable {
    private final PaymentTaskDetailData content;
    private final String info;
    private final String status;

    public static /* synthetic */ PaymentTaskDetailResponse copy$default(PaymentTaskDetailResponse paymentTaskDetailResponse, String str, String str2, PaymentTaskDetailData paymentTaskDetailData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentTaskDetailResponse.status;
        }
        if ((i & 2) != 0) {
            str2 = paymentTaskDetailResponse.info;
        }
        if ((i & 4) != 0) {
            paymentTaskDetailData = paymentTaskDetailResponse.content;
        }
        return paymentTaskDetailResponse.copy(str, str2, paymentTaskDetailData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaymentTaskDetailData getContent() {
        return this.content;
    }

    public final PaymentTaskDetailResponse copy(String status, String info, PaymentTaskDetailData content) {
        j.c(status, "status");
        j.c(info, "info");
        return new PaymentTaskDetailResponse(status, info, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentTaskDetailResponse)) {
            return false;
        }
        PaymentTaskDetailResponse paymentTaskDetailResponse = (PaymentTaskDetailResponse) other;
        return j.a((Object) this.status, (Object) paymentTaskDetailResponse.status) && j.a((Object) this.info, (Object) paymentTaskDetailResponse.info) && j.a(this.content, paymentTaskDetailResponse.content);
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.info;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        PaymentTaskDetailData paymentTaskDetailData = this.content;
        return iHashCode2 + (paymentTaskDetailData != null ? paymentTaskDetailData.hashCode() : 0);
    }

    public String toString() {
        return "PaymentTaskDetailResponse(status=" + this.status + ", info=" + this.info + ", content=" + this.content + ")";
    }

    public PaymentTaskDetailResponse(String str, String str2, PaymentTaskDetailData paymentTaskDetailData) {
        j.c(str, "status");
        j.c(str2, "info");
        this.status = str;
        this.info = str2;
        this.content = paymentTaskDetailData;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getInfo() {
        return this.info;
    }

    public final PaymentTaskDetailData getContent() {
        return this.content;
    }
}
