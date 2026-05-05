package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/response/DlvExcpRemark;", BuildConfig.FLAVOR, "opCode", BuildConfig.FLAVOR, "remarkCode", "remarkText", BuildConfig.FLAVOR, "handler", "(IILjava/lang/String;Ljava/lang/String;)V", "getHandler", "()Ljava/lang/String;", "getOpCode", "()I", "getRemarkCode", "getRemarkText", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DlvExcpRemark {
    private final String handler;
    private final int opCode;
    private final int remarkCode;
    private final String remarkText;

    public DlvExcpRemark(int i, int i2, String str, String str2) {
        j.c(str, "remarkText");
        j.c(str2, "handler");
        this.opCode = i;
        this.remarkCode = i2;
        this.remarkText = str;
        this.handler = str2;
    }

    public final int getOpCode() {
        return this.opCode;
    }

    public final int getRemarkCode() {
        return this.remarkCode;
    }

    public final String getRemarkText() {
        return this.remarkText;
    }

    public final String getHandler() {
        return this.handler;
    }
}
