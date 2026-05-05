package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lid/anteraja/maa/agent/model/request/MaaSendEmailRequestBody;", "Ljava/io/Serializable;", "email", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "setEmail", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSendEmailRequestBody implements Serializable {
    private String email;

    public MaaSendEmailRequestBody(String str) {
        j.c(str, "email");
        this.email = str;
    }

    public final String getEmail() {
        return this.email;
    }

    public final void setEmail(String str) {
        j.c(str, "<set-?>");
        this.email = str;
    }
}
