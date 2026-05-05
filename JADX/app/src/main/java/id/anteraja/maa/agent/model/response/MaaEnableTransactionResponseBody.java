package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResponseBody;", "Ljava/io/Serializable;", "status", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "content", "Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResp;", "(ILjava/lang/String;Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResp;)V", "getContent", "()Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResp;", "setContent", "(Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResp;)V", "getInfo", "()Ljava/lang/String;", "setInfo", "(Ljava/lang/String;)V", "getStatus", "()I", "setStatus", "(I)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaEnableTransactionResponseBody implements Serializable {
    private MaaEnableTransactionResp content;
    private String info;
    private int status;

    public MaaEnableTransactionResponseBody(int i, String str, MaaEnableTransactionResp maaEnableTransactionResp) {
        j.c(str, "info");
        j.c(maaEnableTransactionResp, "content");
        this.status = i;
        this.info = str;
        this.content = maaEnableTransactionResp;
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

    public final MaaEnableTransactionResp getContent() {
        return this.content;
    }

    public final void setContent(MaaEnableTransactionResp maaEnableTransactionResp) {
        j.c(maaEnableTransactionResp, "<set-?>");
        this.content = maaEnableTransactionResp;
    }
}
