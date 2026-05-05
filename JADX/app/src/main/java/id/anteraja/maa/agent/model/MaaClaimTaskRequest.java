package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lid/anteraja/maa/agent/model/MaaClaimTaskRequest;", "Ljava/io/Serializable;", "orderSource", BuildConfig.FLAVOR, "claimKey", "(Ljava/lang/String;Ljava/lang/String;)V", "getClaimKey", "()Ljava/lang/String;", "setClaimKey", "(Ljava/lang/String;)V", "getOrderSource", "setOrderSource", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaClaimTaskRequest implements Serializable {

    @c(a = "claim_key")
    private String claimKey;

    @c(a = "order_source")
    private String orderSource;

    public MaaClaimTaskRequest(String str, String str2) {
        j.c(str, "orderSource");
        j.c(str2, "claimKey");
        this.orderSource = str;
        this.claimKey = str2;
    }

    public final String getOrderSource() {
        return this.orderSource;
    }

    public final void setOrderSource(String str) {
        j.c(str, "<set-?>");
        this.orderSource = str;
    }

    public final String getClaimKey() {
        return this.claimKey;
    }

    public final void setClaimKey(String str) {
        j.c(str, "<set-?>");
        this.claimKey = str;
    }
}
