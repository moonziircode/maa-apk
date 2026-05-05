package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bHÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bHÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lid/anteraja/maa/agent/model/PaymentStateRespBody;", "Ljava/io/Serializable;", "info", BuildConfig.FLAVOR, "status", "content", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/PaymentStateResp;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "getContent", "()Ljava/util/ArrayList;", "getInfo", "()Ljava/lang/String;", "getStatus", "component1", "component2", "component3", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class PaymentStateRespBody implements Serializable {
    private final ArrayList<PaymentStateResp> content;
    private final String info;
    private final String status;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentStateRespBody copy$default(PaymentStateRespBody paymentStateRespBody, String str, String str2, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentStateRespBody.info;
        }
        if ((i & 2) != 0) {
            str2 = paymentStateRespBody.status;
        }
        if ((i & 4) != 0) {
            arrayList = paymentStateRespBody.content;
        }
        return paymentStateRespBody.copy(str, str2, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final ArrayList<PaymentStateResp> component3() {
        return this.content;
    }

    public final PaymentStateRespBody copy(String info, String status, ArrayList<PaymentStateResp> content) {
        j.c(info, "info");
        j.c(status, "status");
        j.c(content, "content");
        return new PaymentStateRespBody(info, status, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentStateRespBody)) {
            return false;
        }
        PaymentStateRespBody paymentStateRespBody = (PaymentStateRespBody) other;
        return j.a((Object) this.info, (Object) paymentStateRespBody.info) && j.a((Object) this.status, (Object) paymentStateRespBody.status) && j.a(this.content, paymentStateRespBody.content);
    }

    public int hashCode() {
        String str = this.info;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.status;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        ArrayList<PaymentStateResp> arrayList = this.content;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "PaymentStateRespBody(info=" + this.info + ", status=" + this.status + ", content=" + this.content + ")";
    }

    public PaymentStateRespBody(String str, String str2, ArrayList<PaymentStateResp> arrayList) {
        j.c(str, "info");
        j.c(str2, "status");
        j.c(arrayList, "content");
        this.info = str;
        this.status = str2;
        this.content = arrayList;
    }

    public final String getInfo() {
        return this.info;
    }

    public final String getStatus() {
        return this.status;
    }

    public final ArrayList<PaymentStateResp> getContent() {
        return this.content;
    }
}
